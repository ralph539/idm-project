/**
 */
package netlist;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Connexion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link netlist.Connexion#getNom <em>Nom</em>}</li>
 *   <li>{@link netlist.Connexion#getSource <em>Source</em>}</li>
 *   <li>{@link netlist.Connexion#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see netlist.NetlistPackage#getConnexion()
 * @model
 * @generated
 */
public interface Connexion extends Connectable {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see netlist.NetlistPackage#getConnexion_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link netlist.Connexion#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' reference.
	 * @see #setSource(Connectable)
	 * @see netlist.NetlistPackage#getConnexion_Source()
	 * @model required="true"
	 * @generated
	 */
	Connectable getSource();

	/**
	 * Sets the value of the '{@link netlist.Connexion#getSource <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(Connectable value);

	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Connectable)
	 * @see netlist.NetlistPackage#getConnexion_Target()
	 * @model required="true"
	 * @generated
	 */
	Connectable getTarget();

	/**
	 * Sets the value of the '{@link netlist.Connexion#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Connectable value);

} // Connexion
