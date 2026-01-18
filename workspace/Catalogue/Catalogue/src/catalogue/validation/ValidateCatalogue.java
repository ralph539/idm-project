package catalogue.validation;

import java.util.List;
import java.util.Map;

import java.io.File;
import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

// IMPORTS SPECIFIQUES
import catalogue.CataloguePackage;

public class ValidateCatalogue {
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
		// Accepte platform:/resource, file:/, http:/... ou un chemin relatif
		if (arg.contains(":/")) {
			return URI.createURI(arg, true);
		}

		// Chemin fichier si ça existe
		java.io.File f = new java.io.File(arg);
		if (f.exists() && f.isFile()) {
			return URI.createFileURI(f.getAbsolutePath());
		}

		// Nom simple: on suppose que le fichier est dans le projet Catalogue/
		String normalized = arg.replace('\\', '/');
		boolean isSimpleName = !normalized.contains("/");
		if (isSimpleName) {
			return URI.createURI("platform:/resource/Catalogue/" + normalized, true);
		}

		// Chemin relatif dans le projet Catalogue (ex: Catalogue/testCatalogue.xmi ou testCatalogue.xmi déjà géré plus haut)
		if (normalized.startsWith("Catalogue/")) {
			normalized = normalized.substring("Catalogue/".length());
		}
		return URI.createURI("platform:/resource/Catalogue/" + normalized, true);
	}

	
	private static void afficherErreurs(String prefix, List<ValidationResult.ValidationError> errors) {
		System.out.print(prefix + ":");
		if (errors.isEmpty()) {
			System.out.println(" OK");
		} else {
			System.out.println(" " + errors.size() + " erreurs trouvées");
			for (ValidationResult.ValidationError error : errors) {
				System.out.println("=> " + error.toString());
			}
		}
	}
	
	private static void afficherResultat(ValidationResult resultat) {
		// Adapte ici avec les IDs de tes classes (disponibles dans CataloguePackage)
		afficherErreurs("- Composants", resultat.getRecordedErrorsFor(CataloguePackage.COMPOSANT));
		afficherErreurs("- Empreintes", resultat.getRecordedErrorsFor(CataloguePackage.EMPREINTE));
		afficherErreurs("- Ports", resultat.getRecordedErrorsFor(CataloguePackage.PORT));
		afficherErreurs("- Contraintes", resultat.getRecordedErrorsFor(CataloguePackage.CONTRAINTE));
	}

	public static void main(String... args) {
		// 1. Charger le package EMF pour qu'il soit reconnu
		@SuppressWarnings("unused")
		CataloguePackage packageInstance = CataloguePackage.eINSTANCE;
		
		// 2. Enregistrer l'extension .xmi
		Resource.Factory.Registry reg = Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
		m.put("xmi", new XMIResourceFactoryImpl());
		
		ResourceSet resSet = new ResourceSetImpl();
		configurerMappingPlatformResource(resSet);
		
		// 3. Préparer le validateur
		CatalogueValidator validator = new CatalogueValidator();

		// 4. Fichiers à tester
		// - Recommandé dans Eclipse : passer en args des URI du type platform:/resource/Catalogue/testCatalogue.xmi
		// - Par défaut on teste un OK + un KO
		String[] fichiersTest = (args != null && args.length > 0)
				? args
				: new String[] {
						"platform:/resource/Catalogue/testCatalogue.xmi",
						"platform:/resource/Catalogue/testCatalogue_KO.xmi"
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