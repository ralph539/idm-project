/**
 */
package layout;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Layer</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link layout.Layer#getNom <em>Nom</em>}</li>
 *   <li>{@link layout.Layer#getType <em>Type</em>}</li>
 *   <li>{@link layout.Layer#getComposants <em>Composants</em>}</li>
 *   <li>{@link layout.Layer#getPistes <em>Pistes</em>}</li>
 * </ul>
 *
 * @see layout.LayoutPackage#getLayer()
 * @model
 * @generated
 */
public interface Layer extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see layout.LayoutPackage#getLayer_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link layout.Layer#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link layout.LayerType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see layout.LayerType
	 * @see #setType(LayerType)
	 * @see layout.LayoutPackage#getLayer_Type()
	 * @model required="true"
	 * @generated
	 */
	LayerType getType();

	/**
	 * Sets the value of the '{@link layout.Layer#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see layout.LayerType
	 * @see #getType()
	 * @generated
	 */
	void setType(LayerType value);

	/**
	 * Returns the value of the '<em><b>Composants</b></em>' containment reference list.
	 * The list contents are of type {@link layout.ComposantPosition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Composants</em>' containment reference list.
	 * @see layout.LayoutPackage#getLayer_Composants()
	 * @model containment="true"
	 * @generated
	 */
	EList<ComposantPosition> getComposants();

	/**
	 * Returns the value of the '<em><b>Pistes</b></em>' containment reference list.
	 * The list contents are of type {@link layout.Piste}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pistes</em>' containment reference list.
	 * @see layout.LayoutPackage#getLayer_Pistes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Piste> getPistes();

} // Layer
