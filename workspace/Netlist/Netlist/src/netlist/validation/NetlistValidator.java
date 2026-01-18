package netlist.validation;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;

import catalogue.Composant;
import catalogue.Contrainte;
import catalogue.Empreinte;
import catalogue.Port;
import catalogue.TypeContrainte;
import netlist.ComposantInstance;
import netlist.Connectable;
import netlist.Connexion;
import netlist.Netlist;
import netlist.PortInstance;
import netlist.util.NetlistSwitch;

public class NetlistValidator extends NetlistSwitch<Boolean> {
	private ValidationResult result;
	private Netlist currentNetlist;

	private final Map<Composant, Integer> instanceCountByDefinition = new HashMap<>();

	private final Set<String> composantInstanceNames = new HashSet<>();
	private final Set<String> connexionNames = new HashSet<>();
	private final Map<ComposantInstance, Set<String>> portNamesByComponent = new HashMap<>();

	public ValidationResult validate(Resource resource) {
		result = new ValidationResult();
		currentNetlist = null;
		composantInstanceNames.clear();
		connexionNames.clear();
		portNamesByComponent.clear();
		instanceCountByDefinition.clear();

		for (EObject object : resource.getContents()) {
			doSwitch(object);
		}
		return result;
	}

	@Override
	public Boolean caseNetlist(Netlist object) {
		currentNetlist = object;

		result.recordIfFailed(
				object.getNom() != null && !object.getNom().isBlank(),
				object,
				"Le nom de la netlist est obligatoire");

		for (ComposantInstance ci : object.getElements()) {
			doSwitch(ci);
		}
		for (Connexion c : object.getConnexions()) {
			doSwitch(c);
		}

		for (Map.Entry<Composant, Integer> e : instanceCountByDefinition.entrySet()) {
			Composant def = e.getKey();
			int count = e.getValue();
			if (def == null || def.eIsProxy()) {
				continue;
			}
			for (Contrainte c : def.getContrainte()) {
				if (c != null && c.getType() == TypeContrainte.REDONDANCE) {
					Integer required = parseRequiredRedundancy(c.getExpression());
					if (required != null) {
						result.recordIfFailed(count >= required, object,
								"Contrainte de redondance non respectée pour le composant '" + def.getIdentifiant()
										+ "' : " + required + " instance(s) requise(s), " + count + " trouvée(s)");
					}
				}
			}
		}

		return null;
	}

	private static Integer parseRequiredRedundancy(String expression) {
		if (expression == null) {
			return null;
		}
		String s = expression.trim();
		if (s.isEmpty()) {
			return null;
		}
		java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+)").matcher(s);
		if (m.find()) {
			try {
				return Integer.parseInt(m.group(1));
			} catch (NumberFormatException ex) {
				return null;
			}
		}
		return null;
	}

	@Override
	public Boolean caseComposantInstance(ComposantInstance object) {
		String name = object.getNom();
		result.recordIfFailed(name != null && !name.isBlank(), object, "Le nom de l'instance de composant est obligatoire");
		if (name != null && !name.isBlank()) {
			result.recordIfFailed(composantInstanceNames.add(name), object, "Nom d'instance de composant dupliqué : '" + name + "'");
		}

		Composant definition = object.getDefinition();
		result.recordIfFailed(definition != null, object, "L'instance de composant doit référencer un composant du catalogue (definition)");
		if (definition != null) {
			result.recordIfFailed(!definition.eIsProxy(), object, "La référence 'definition' n'est pas résolue (proxy) vers le catalogue");
			if (!definition.eIsProxy()) {
				instanceCountByDefinition.put(definition, instanceCountByDefinition.getOrDefault(definition, 0) + 1);
			}
		}

		portNamesByComponent.putIfAbsent(object, new HashSet<>());
		java.util.Set<Port> usedDefinitions = new java.util.HashSet<>();
		for (PortInstance pi : object.getPorts()) {
			doSwitch(pi);

			String portName = pi.getNom();
			result.recordIfFailed(portName != null && !portName.isBlank(), pi, "Le nom du port est obligatoire");
			if (portName != null && !portName.isBlank()) {
				result.recordIfFailed(portNamesByComponent.get(object).add(portName), pi, "Nom de port dupliqué dans le composant : '" + portName + "'");
			}

			if (pi.getDefinition() != null && !pi.getDefinition().eIsProxy()) {
				result.recordIfFailed(usedDefinitions.add(pi.getDefinition()), pi,
						"Le même port du catalogue est utilisé plusieurs fois dans la même instance");
			}

			if (definition != null && !definition.eIsProxy() && pi.getDefinition() != null && !pi.getDefinition().eIsProxy()) {
				Empreinte empreinte = definition.getEmpreinte();
				Port portDef = pi.getDefinition();
				if (empreinte != null) {
					boolean belongs = empreinte.getPort().contains(portDef);
					result.recordIfFailed(belongs, pi, "Le port référencé n'appartient pas à l'empreinte du composant défini (mauvais lien catalogue/netlist)");
				}
			}
		}

		if (definition != null && !definition.eIsProxy() && definition.getEmpreinte() != null) {
			Empreinte empreinte = definition.getEmpreinte();
			int expected = empreinte.getPort() != null ? empreinte.getPort().size() : 0;
			int actual = object.getPorts() != null ? object.getPorts().size() : 0;
			result.recordIfFailed(expected == actual, object,
					"Nombre de ports incohérent pour l'instance : " + actual + " port(s) dans la netlist, " + expected + " attendu(s) d'après l'empreinte");

			java.util.Set<Port> defs = new java.util.HashSet<>();
			for (PortInstance pi : object.getPorts()) {
				if (pi.getDefinition() != null && !pi.getDefinition().eIsProxy()) {
					defs.add(pi.getDefinition());
				}
			}
			for (Port p : empreinte.getPort()) {
				result.recordIfFailed(defs.contains(p), object,
						"Port du catalogue manquant dans l'instance : '" + p.getNom() + "'");
			}
		}

		return null;
	}

	@Override
	public Boolean casePortInstance(PortInstance object) {
		result.recordIfFailed(object.getComposant() != null, object, "Un PortInstance doit appartenir à un ComposantInstance (composant)" );

		Port def = object.getDefinition();
		result.recordIfFailed(def != null, object, "Un PortInstance doit référencer un Port du catalogue (definition)");
		if (def != null) {
			result.recordIfFailed(!def.eIsProxy(), object, "La référence 'definition' du port n'est pas résolue (proxy)");
			if (object.getNom() != null && !object.getNom().isBlank() && def.getNom() != null && !def.getNom().isBlank()) {
				result.recordIfFailed(object.getNom().equals(def.getNom()), object,
						"Le nom du port instance ('" + object.getNom() + "') devrait correspondre au port du catalogue ('" + def.getNom() + "')");
			}
		}

		EObject root = EcoreUtil.getRootContainer(object);
		if (currentNetlist != null) {
			result.recordIfFailed(root == currentNetlist, object, "PortInstance n'appartient pas à la netlist courante");
		}

		return null;
	}

	@Override
	public Boolean caseConnexion(Connexion object) {
		String name = object.getNom();
		result.recordIfFailed(name != null && !name.isBlank(), object, "Le nom de la connexion est obligatoire");
		if (name != null && !name.isBlank()) {
			result.recordIfFailed(connexionNames.add(name), object, "Nom de connexion dupliqué : '" + name + "'");
		}

		Connectable source = object.getSource();
		Connectable target = object.getTarget();

		result.recordIfFailed(source != null, object, "La connexion doit avoir une source (Port ou Connexion)");
		result.recordIfFailed(target != null, object, "La connexion doit avoir une cible (Port ou Connexion)");

		 if (source != null && target != null) {
			result.recordIfFailed(source != target, object, "Une connexion ne peut pas se relier à elle-même");
		}

		if (currentNetlist != null && source != null) {
			result.recordIfFailed(EcoreUtil.getRootContainer(source) == currentNetlist, object, "La source n'appartient pas à la netlist courante");
		}
		if (currentNetlist != null && target != null) {
			result.recordIfFailed(EcoreUtil.getRootContainer(target) == currentNetlist, object, "La cible n'appartient pas à la netlist courante");
		}

		return null;
	}

	@Override
	public Boolean defaultCase(EObject object) {
		return null;
	}
}
