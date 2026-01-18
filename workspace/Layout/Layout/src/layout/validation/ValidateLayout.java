package layout.validation;

import java.util.List;
import java.util.Map;

import java.io.File;
import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import layout.LayoutPackage;

public class ValidateLayout {
	private static void configurerMappingPlatformResource(ResourceSet resSet) {
		// Permet de charger des URI du type platform:/resource/... même en dehors d'Eclipse/PDE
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

		// 1) Chemin fichier (absolu ou relatif) si ça existe vraiment
		java.io.File f = new java.io.File(arg);
		if (f.exists() && f.isFile()) {
			return URI.createFileURI(f.getAbsolutePath());
		}

		// 2) Fallback: si on passe juste un nom (ex: testLayout.xmi), on suppose qu'il est dans Layout/model/
		String normalized = arg.replace('\\', '/');
		boolean isSimpleName = !normalized.contains("/");
		if (isSimpleName) {
			if ("testLayout_KO.xmi".equals(normalized) || "tetsLayout_KO.xmi".equals(normalized)) {
				// Alias pratique vers le fichier réellement présent dans le projet
				return URI.createURI("platform:/resource/Layout/model/test_Layout_KO.xmi", true);
			}
			return URI.createURI("platform:/resource/Layout/model/" + normalized, true);
		}

		// 3) Chemin relatif dans le projet Layout (ex: model/testLayout.xmi)
		if (normalized.startsWith("Layout/")) {
			normalized = normalized.substring("Layout/".length());
		}
		return URI.createURI("platform:/resource/Layout/" + normalized, true);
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
		afficherErreurs("- Cartes", resultat.getRecordedErrorsFor(LayoutPackage.BOARD));
		afficherErreurs("- Couches", resultat.getRecordedErrorsFor(LayoutPackage.LAYER));
		afficherErreurs("- Composants", resultat.getRecordedErrorsFor(LayoutPackage.COMPOSANT_POSITION));
		afficherErreurs("- Pistes", resultat.getRecordedErrorsFor(LayoutPackage.PISTE));
	}

	public static void main(String... args) {
		@SuppressWarnings("unused")
		LayoutPackage packageInstance = LayoutPackage.eINSTANCE;

		Resource.Factory.Registry reg = Resource.Factory.Registry.INSTANCE;
		Map<String, Object> m = reg.getExtensionToFactoryMap();
		m.put("xmi", new XMIResourceFactoryImpl());

		ResourceSet resSet = new ResourceSetImpl();
		configurerMappingPlatformResource(resSet);

		LayoutValidator validator = new LayoutValidator();

		String[] fichiersTest = (args != null && args.length > 0)
				? args
				: new String[] {
						"platform:/resource/Layout/model/testLayout.xmi",
						"platform:/resource/Layout/model/test_Layout_KO.xmi"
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
