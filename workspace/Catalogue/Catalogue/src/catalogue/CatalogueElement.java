/**
 */
package catalogue;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link catalogue.CatalogueElement#getCatalogue <em>Catalogue</em>}</li>
 * </ul>
 *
 * @see catalogue.CataloguePackage#getCatalogueElement()
 * @model abstract="true"
 * @generated
 */
public interface CatalogueElement extends EObject {
	/**
	 * Returns the value of the '<em><b>Catalogue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Catalogue</em>' reference.
	 * @see #setCatalogue(Catalogue)
	 * @see catalogue.CataloguePackage#getCatalogueElement_Catalogue()
	 * @model
	 * @generated
	 */
	Catalogue getCatalogue();

	/**
	 * Sets the value of the '{@link catalogue.CatalogueElement#getCatalogue <em>Catalogue</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalogue</em>' reference.
	 * @see #getCatalogue()
	 * @generated
	 */
	void setCatalogue(Catalogue value);

} // CatalogueElement
