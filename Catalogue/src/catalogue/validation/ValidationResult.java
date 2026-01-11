package catalogue.validation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

/**
 * Stocke les erreurs trouvées lors de la validation.
 */
public class ValidationResult {
	
	public static class ValidationError {
		public final EObject object;
		public final String error;
		
		public ValidationError(EObject object, String error) {
			this.object = object;
			this.error = error;
		}
		
		@Override
		public String toString() {
			return "Erreur sur " + Utils.guessName(this.object) + ": " + this.error;
		}
	}
	
	private List<ValidationError> recordedErrors = new ArrayList<>();
	
	public ValidationResult() {}
	
	public void recordError(EObject object, String error) {
		this.recordedErrors.add(new ValidationError(object, error));
	}
	
	/**
	 * Enregistre l'erreur SI le test est FAUX.
	 */
	public void recordIfFailed(boolean test, EObject object, String error) {
		if (!test) {
			this.recordError(object, error);
		}
	}
	
	public List<ValidationError> getRecordedErrors() {
		return Collections.unmodifiableList(this.recordedErrors);
	}
	
	public List<ValidationError> getRecordedErrorsFor(EClass filter) {
		return this.recordedErrors.stream().filter(v -> v.object.eClass().equals(filter)).toList();
	}
	
	public List<ValidationError> getRecordedErrorsFor(int classId) {
		return this.recordedErrors.stream().filter(v -> v.object.eClass().getClassifierID() == classId).toList();
	}
}