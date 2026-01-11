package catalogue.validation;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;

import catalogue.Catalogue;
import catalogue.Composant;
import catalogue.Contrainte;
import catalogue.Empreinte;
import catalogue.Port;
import catalogue.util.CatalogueSwitch;

public class CatalogueValidator extends CatalogueSwitch<Boolean> {
	
	private ValidationResult result = null;
	
	public CatalogueValidator() {}
	
	public ValidationResult validate(Resource resource) {
		this.result = new ValidationResult();
		for (EObject object : resource.getContents()) {
			this.doSwitch(object);
		}
		return this.result;
	}

	@Override
	public Boolean caseCatalogue(Catalogue object) {
		java.util.Map<String, Composant> seenIds = new java.util.HashMap<>();
		for (Composant c : object.getComposants()) {
			String id = (c.getIdentifiant() == null) ? null : c.getIdentifiant().trim();
			if (id != null && !id.isBlank()) {
				Composant previous = seenIds.putIfAbsent(id, c);
				this.result.recordIfFailed(previous == null, c,
						"Identifiant dupliqué dans le catalogue : '" + id + "'");
			}
		}

		for (Composant c : object.getComposants()) {
			this.doSwitch(c);
		}
		return null;
	}

	@Override
	public Boolean caseComposant(Composant object) {
		boolean idValide = object.getIdentifiant() != null && !object.getIdentifiant().isBlank();
		this.result.recordIfFailed(idValide, object, "Le composant doit avoir un identifiant non vide");

		this.result.recordIfFailed(object.getType() != null && !object.getType().isBlank(), object,
				"Le type du composant est obligatoire");
		this.result.recordIfFailed(object.getMateriau() != null && !object.getMateriau().isBlank(), object,
				"Le matériau du composant est obligatoire");

		this.result.recordIfFailed(object.getEmpreinte() != null, object, "Le composant doit définir une empreinte");
		if (object.getEmpreinte() != null) {
			this.result.recordIfFailed(object.getEmpreinte().getForme() != null, object.getEmpreinte(),
					"La forme de l'empreinte est obligatoire");

			if (isResistance(object)) {
				int nbPorts = (object.getEmpreinte().getPort() == null) ? 0 : object.getEmpreinte().getPort().size();
				this.result.recordIfFailed(nbPorts == 2, object,
						"Une résistance doit avoir exactement 2 ports (actuel: " + nbPorts + ")");
			}

			this.doSwitch(object.getEmpreinte());
		}

		for (Contrainte c : object.getContrainte()) {
			this.doSwitch(c);
		}
		
		return null;
	}

	private static boolean isResistance(Composant c) {
		String type = (c.getType() == null) ? "" : c.getType();
		String identifiant = (c.getIdentifiant() == null) ? "" : c.getIdentifiant();
		String normType = normalize(type).toLowerCase();
		String normId = normalize(identifiant).toLowerCase();
		return normType.equals("resistance") || normType.startsWith("resistance") || normId.startsWith("r");
	}

	private static String normalize(String s) {
		if (s == null) {
			return "";
		}
		try {
			return java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD)
					.replaceAll("\\p{M}", "");
		} catch (Exception e) {
			return s;
		}
	}


	@Override
	public Boolean caseEmpreinte(Empreinte object) {
		this.result.recordIfFailed(
				object.getLongueur() > 0 && object.getLargeur() > 0, 
				object, 
				"Les dimensions de l'empreinte doivent être strictement positives");

		this.result.recordIfFailed(object.getPort() != null && !object.getPort().isEmpty(), object,
				"Une empreinte doit contenir au moins un port");

		java.util.Set<String> portNames = new java.util.HashSet<>();
		for (Port p : object.getPort()) {
			this.result.recordIfFailed(p.getNom() != null && !p.getNom().isBlank(), p,
					"Le nom du port est obligatoire");

			if (p.getNom() != null && !p.getNom().isBlank()) {
				this.result.recordIfFailed(portNames.add(p.getNom()), p,
						"Nom de port dupliqué dans l'empreinte : '" + p.getNom() + "'");
			}

			if (object.getLongueur() > 0 && object.getLargeur() > 0) {
				double x = p.getPosX();
				double y = p.getPosY();
				this.result.recordIfFailed(x >= 0 && x <= object.getLongueur(), p,
						"La position X du port doit être comprise entre 0 et la longueur de l'empreinte");
				this.result.recordIfFailed(y >= 0 && y <= object.getLargeur(), p,
						"La position Y du port doit être comprise entre 0 et la largeur de l'empreinte");
			}
		}
		
		return null;
	}

	@Override
	public Boolean caseContrainte(Contrainte object) {
		this.result.recordIfFailed(object.getNom() != null && !object.getNom().isBlank(), object,
				"Le nom de la contrainte ne doit pas être vide");
		this.result.recordIfFailed(object.getExpression() != null && !object.getExpression().isBlank(), object,
				"L'expression de la contrainte ne doit pas être vide");
		this.result.recordIfFailed(object.getType() != null, object,
				"Le type de contrainte doit être renseigné");
		return null;
	}

	@Override
	public Boolean defaultCase(EObject object) {
		return null;
	}
}