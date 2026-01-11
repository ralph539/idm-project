package Catalogue.design;

import org.eclipse.emf.ecore.EObject;

/**
 * The services class used by VSM.
 */
public class Services {
    
    /**
    * See http://help.eclipse.org/neon/index.jsp?topic=%2Forg.eclipse.sirius.doc%2Fdoc%2Findex.html&cp=24 for documentation on how to write service methods.
    */
    public EObject myService(EObject self, String arg) {
       // TODO Auto-generated code
      return self;
    }

  /**
   * Valide la ressource EMF courante (catalogue) et, en cas d'erreur, lève une exception.
   * Sirius affichera alors le message dans l'UI.
   */
  public EObject validateOrThrow(EObject self) {
    if (self == null || self.eResource() == null) {
      return self;
    }

    try {
      // Reflection-based call to avoid PDE "not API" restrictions at compile time.
      Class<?> validatorClass = Class.forName("catalogue.validation.CatalogueValidator");
      Object validator = validatorClass.getDeclaredConstructor().newInstance();
      Object result = validatorClass.getMethod("validate", org.eclipse.emf.ecore.resource.Resource.class)
          .invoke(validator, self.eResource());

      java.util.List<?> errors = (java.util.List<?>) result.getClass().getMethod("getRecordedErrors")
          .invoke(result);
      if (errors == null || errors.isEmpty()) {
        return self;
      }

      StringBuilder sb = new StringBuilder();
      sb.append("Validation Catalogue: ").append(errors.size()).append(" erreur(s)\n\n");
      int limit = Math.min(errors.size(), 30);
      for (int i = 0; i < limit; i++) {
        Object err = errors.get(i);
        sb.append("- ").append(String.valueOf(err)).append("\n");
      }
      if (errors.size() > limit) {
        sb.append("... (").append(errors.size() - limit).append(" restantes)\n");
      }
      throw new IllegalStateException(sb.toString());
    } catch (RuntimeException e) {
      throw e;
    } catch (Exception e) {
      throw new IllegalStateException("Impossible d'exécuter la validation Catalogue (erreur technique)", e);
    }
  }
}
