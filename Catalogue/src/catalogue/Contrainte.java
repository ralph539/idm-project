/**
 */
package catalogue;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Contrainte</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link catalogue.Contrainte#getNom <em>Nom</em>}</li>
 *   <li>{@link catalogue.Contrainte#getExpression <em>Expression</em>}</li>
 *   <li>{@link catalogue.Contrainte#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see catalogue.CataloguePackage#getContrainte()
 * @model
 * @generated
 */
public interface Contrainte extends CatalogueElement {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see catalogue.CataloguePackage#getContrainte_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link catalogue.Contrainte#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Expression</em>' attribute.
	 * @see #setExpression(String)
	 * @see catalogue.CataloguePackage#getContrainte_Expression()
	 * @model
	 * @generated
	 */
	String getExpression();

	/**
	 * Sets the value of the '{@link catalogue.Contrainte#getExpression <em>Expression</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Expression</em>' attribute.
	 * @see #getExpression()
	 * @generated
	 */
	void setExpression(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link catalogue.TypeContrainte}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see catalogue.TypeContrainte
	 * @see #setType(TypeContrainte)
	 * @see catalogue.CataloguePackage#getContrainte_Type()
	 * @model
	 * @generated
	 */
	TypeContrainte getType();

	/**
	 * Sets the value of the '{@link catalogue.Contrainte#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see catalogue.TypeContrainte
	 * @see #getType()
	 * @generated
	 */
	void setType(TypeContrainte value);

} // Contrainte
