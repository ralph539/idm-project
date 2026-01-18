package netlist.validation;

import java.util.List;
import java.util.Map;

import java.io.File;
import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import netlist.NetlistPackage;

public class ValidateNetlist {
	private static void configurerMappingPlatformResource(ResourceSet resSet) {
		File root = guessWorkspaceRoot();
		URI platformBase = URI.createURI("platform:/resource/");
		URI fileBase = URI.createFileURI(root.getAbsolutePath() + File.separator);
		resSet.getURIConverter().getURIMap().put(platformBase, fileBase);
	}

	private static File guessWorkspaceRoot() {
		File dir;
		try {
			dir = new File(System.getProperty("user.dir", ".")).getCanonicalFile();
		} catch (IOException e) {
			dir = new File(System.getProperty("user.dir", ".")).getAbsoluteFile();
		}

		File current = dir;
		while (current != null) {
			boolean hasLayout = new File(current, "Layout").isDirectory();
			boolean hasNetlist = new File(current, "Netlist").isDirectory();
			boolean hasCatalogue = new File(current, "Catalogue").isDirectory();
			boolean hasReadme = new File(current, "README.md").isFile();

			if ((hasLayout || hasNetlist || hasCatalogue) && hasReadme) {
				return current;
			}
			if (hasLayout && hasNetlist && hasCatalogue) {
				return current;
			}
			current = current.getParentFile();
		}

		return dir;
	}

	private static URI toEmfUri(String arg) {
		if (arg == null || arg.isBlank()) {
			throw new IllegalArgumentException("Chemin/URI vide");
		}
		if (arg.contains(":/")) {
			return URI.createURI(arg, true);
		}

		java.io.File f = new java.io.File(arg);
		if (f.exists() && f.isFile()) {
			return URI.createFileURI(f.getAbsolutePath());
		}

		String normalized = arg.replace('\\', '/');
		boolean isSimpleName = !normalized.contains("/");
		if (isSimpleName) {
			return URI.createURI("platform:/resource/Netlist/" + normalized, true);
		}

		if (normalized.startsWith("Netlist/")) {
			normalized = normalized.substring("Netlist/".length());
		}
		return URI.createURI("platform:/resource/Netlist/" + normalized, true);
	}

	private static void afficherErreurs(String prefix, List<ValidationResult.ValidationError> errors) {
		System.out.print(prefix + ":");
		if (errors.isEmpty()) {
			System.out.println(" OK");
		} else {
			System.out.println(" " + errors.size() + " erreurs trouvées");
			for (ValidationResult.ValidationError error : errors) {
				System.out.println("=> " + error);
			}
		}
	}

	private static void afficherResultat(ValidationResult resultat) {
		afficherErreurs("- Composants", resultat.getRecordedErrorsFor(NetlistPackage.COMPOSANT_INSTANCE));
		afficherErreurs("- Ports", resultat.getRecordedErrorsFor(NetlistPackage.PORT_INSTANCE));
		afficherErreurs("- Connexions", resultat.getRecordedErrorsFor(NetlistPackage.CONNEXION));
	}

	public static void main(String... args) {
		@SuppressWarnings("unused")
		NetlistPackage packageInstance = NetlistPackage.eINSTANCE;

		Resource.Factory.Registry reg = Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
		m.put("xmi", new XMIResourceFactoryImpl());

		ResourceSet resSet = new ResourceSetImpl();
		configurerMappingPlatformResource(resSet);

		NetlistValidator validator = new NetlistValidator();

		String[] fichiersTest = (args != null && args.length > 0)
				? args
				: new String[] {
						"platform:/resource/Netlist/testNetlist.xmi",
						"platform:/resource/Netlist/testNetlist_KO.xmi"
				};

		for (String model : fichiersTest) {
			System.out.println("Chargement de " + model);
			URI modelURI = toEmfUri(model);
			try {
				Resource resource = resSet.getResource(modelURI, true);
				ValidationResult resultat = validator.validate(resource);

				System.out.println("Résultat de validation pour " + model + ":");
				afficherResultat(resultat);
			} catch (Exception e) {
				System.err.println("Erreur lors du chargement du fichier " + model);
				e.printStackTrace();
			}
		}

		System.out.println("Fin.");
	}
}
