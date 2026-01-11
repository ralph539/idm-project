package catalogue.validation;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EObject;

public final class Utils {
	private Utils() {}
	
	// Liste des attributs qu'on cherche pour afficher un "Joli nom" à l'utilisateur
	private static final Set<String> NamingAttributes = Set.of(
			"name", "nom", "id", "identifiant" 
		);

	public static String guessName(EObject object) {
		List<EAttribute> attributes = object.eClass().getEAttributes();
		Iterator<EAttribute> it = attributes.iterator();
		String name = null;
		
		while (it.hasNext() && name == null) {
			EAttribute a = it.next();
			if (NamingAttributes.contains(a.getName())) {
				Object val = object.eGet(a);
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