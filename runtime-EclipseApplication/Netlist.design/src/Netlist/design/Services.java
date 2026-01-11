package Netlist.design;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.common.util.URI;

import catalogue.Composant;
import catalogue.Metadonnee;
import netlist.ComposantInstance;
import netlist.Netlist;

public class Services {
	public EObject identity(EObject self) {
		return self;
	}

	/**
	 * Display value with unit when relevant (e.g., resistors => Ω).
	 * Used from Sirius AQL: aql:service:displayValue(self)
	 */
	public String displayValue(EObject self) {
		if (self instanceof ComposantInstance) {
			return formatValueWithUnit((ComposantInstance) self);
		}
		return "";
	}

	/**
	 * Export BOM to a CSV file next to the netlist model.
	 * Columns include common fields + every metadata key found in the referenced catalogue components.
	 */
	public EObject exportBOM(EObject self) {
		if (!(self instanceof Netlist)) {
			log("Export BOM skipped: context is not a Netlist");
			return self;
		}
		Netlist netlist = (Netlist) self;
		Resource res = netlist.eResource();
		if (res == null || res.getURI() == null) {
			log("Export BOM skipped: netlist has no resource URI");
			return self;
		}
		URI uri = res.getURI();
		String baseName = uri.trimFileExtension().lastSegment();
		if (baseName == null || baseName.trim().isEmpty()) {
			baseName = "netlist";
		}
		String outName = baseName + "_BOM.csv";
		URI outUri = uri.trimSegments(1).appendSegment(outName);

		try {
			String csv = buildBomCsv(netlist);
			byte[] bytes = csv.getBytes(StandardCharsets.UTF_8);
			writeUri(res, outUri, bytes);
			log("Export BOM OK: " + outUri);
			return self;
		} catch (Exception e) {
			log("Export BOM ERROR: " + e.getMessage());
			return self;
		}
	}

	private static void writeUri(Resource contextResource, URI targetUri, byte[] content) throws IOException {
		org.eclipse.emf.ecore.resource.ResourceSet rs = contextResource.getResourceSet();
		org.eclipse.emf.ecore.resource.URIConverter converter = (rs != null)
			? rs.getURIConverter()
			: new org.eclipse.emf.ecore.resource.impl.ResourceSetImpl().getURIConverter();
		try (OutputStream out = converter.createOutputStream(targetUri)) {
			out.write(content);
			out.flush();
		} catch (Exception first) {
			// Fallback (in case the URIConverter can't handle this URI scheme)
			if (targetUri.isFile()) {
				java.nio.file.Files.write(java.nio.file.Paths.get(targetUri.toFileString()), content);
				return;
			}
			IOException ioe = new IOException("Cannot write to URI: " + targetUri, first);
			throw ioe;
		}
	}

	private static String buildBomCsv(Netlist netlist) {
		List<ComposantInstance> instances = new ArrayList<>(netlist.getElements());

		// Quantity per catalogue definition
		Map<Composant, Integer> qtyByDef = new LinkedHashMap<>();
		for (ComposantInstance ci : instances) {
			if (ci == null) {
				continue;
			}
			Composant def = ci.getDefinition();
			if (def == null || def.eIsProxy()) {
				continue;
			}
			qtyByDef.put(def, qtyByDef.getOrDefault(def, 0) + 1);
		}

		// Collect all metadata keys (user-defined => effectively "selected" by user via catalogue)
		Set<String> metaKeys = new LinkedHashSet<>();
		for (ComposantInstance ci : instances) {
			Composant def = ci != null ? ci.getDefinition() : null;
			if (def == null || def.eIsProxy() || def.getMetadonnee() == null) {
				continue;
			}
			for (Metadonnee m : def.getMetadonnee()) {
				if (m == null || m.getCle() == null || m.getCle().isBlank()) {
					continue;
				}
				metaKeys.add(m.getCle().trim());
			}
		}

		StringBuilder sb = new StringBuilder();
		// Header (match the assignment table naming; extra columns may follow)
		sb.append("ID,Composant,Valeur,Matériau,Remarque,Qté");
		for (String k : metaKeys) {
			sb.append(',').append(csv(k));
		}
		sb.append('\n');

		// Rows
		for (ComposantInstance ci : instances) {
			if (ci == null) {
				continue;
			}
			Composant def = ci.getDefinition();
			String ref = (def != null && !def.eIsProxy() && def.getIdentifiant() != null) ? def.getIdentifiant() : "";
			String valeur = formatValueWithUnit(ci);
			String materiau = (def != null && !def.eIsProxy() && def.getMateriau() != null) ? def.getMateriau() : "";
			String commentaire = ci.getCommentaire() != null ? ci.getCommentaire() : "";
			String qte = (def != null && !def.eIsProxy()) ? String.valueOf(qtyByDef.getOrDefault(def, 0)) : "";

			sb.append(csv(ci.getNom()))
				.append(',').append(csv(ref))
				.append(',').append(csv(valeur))
				.append(',').append(csv(materiau))
				.append(',').append(csv(commentaire))
				.append(',').append(csv(qte));

			Map<String, String> meta = new LinkedHashMap<>();
			if (def != null && !def.eIsProxy() && def.getMetadonnee() != null) {
				for (Metadonnee m : def.getMetadonnee()) {
					if (m == null || m.getCle() == null || m.getCle().isBlank()) {
						continue;
					}
					String key = m.getCle().trim();
					String val = m.getValeur() != null ? m.getValeur() : "";
					meta.putIfAbsent(key, val);
				}
			}
			for (String k : metaKeys) {
				sb.append(',').append(csv(meta.getOrDefault(k, "")));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	private static String formatValueWithUnit(ComposantInstance ci) {
		if (ci == null) {
			return "";
		}
		String value = ci.getValeur() != null ? ci.getValeur() : "";
		if (value.trim().isEmpty()) {
			return value;
		}
		// Avoid double-appending
		if (value.contains("Ω")) {
			return value;
		}
		Composant def = ci.getDefinition();
		if (def == null || def.eIsProxy()) {
			return value;
		}
		String ident = def.getIdentifiant() != null ? def.getIdentifiant().toLowerCase() : "";
		String type = def.getType() != null ? def.getType().toLowerCase() : "";
		boolean isResistor = ident.startsWith("r") || type.startsWith("r") || ident.contains("res") || type.contains("res");
		return isResistor ? (value + "Ω") : value;
	}

	private static String csv(String s) {
		String v = s == null ? "" : s;
		// Simple CSV escaping (comma/newline/quote)
		boolean needsQuotes = v.contains(",") || v.contains("\n") || v.contains("\r") || v.contains("\"");
		if (!needsQuotes) {
			return v;
		}
		String escaped = v.replace("\"", "\"\"");
		return "\"" + escaped + "\"";
	}

	private static void log(String message) {
		System.out.println(message);
	}
}
