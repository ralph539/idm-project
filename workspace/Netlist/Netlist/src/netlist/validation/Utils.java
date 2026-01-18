package netlist.validation;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EObject;

public final class Utils {
	private Utils() {}

	private static final Set<String> NAMING_ATTRIBUTES = Set.of(
			"name", "nom", "id", "identifiant"
	);

	public static String guessName(EObject object) {
		List<EAttribute> attributes = object.eClass().getEAttributes();
		Iterator<EAttribute> it = attributes.iterator();
		String name = null;

		while (it.hasNext() && name == null) {
			EAttribute attribute = it.next();
			if (NAMING_ATTRIBUTES.contains(attribute.getName())) {
				Object val = object.eGet(attribute);
				if (val != null) {
					name = val.toString() + " [" + object.toString() + "]";
				}
			}
		}

		if (name == null) {
			name = object.toString();
		}
		return name;
	}
}
