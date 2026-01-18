/**
 */
package netlist;

import catalogue.Port;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Port Instance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link netlist.PortInstance#getNom <em>Nom</em>}</li>
 *   <li>{@link netlist.PortInstance#getDefinition <em>Definition</em>}</li>
 *   <li>{@link netlist.PortInstance#getComposant <em>Composant</em>}</li>
 * </ul>
 *
 * @see netlist.NetlistPackage#getPortInstance()
 * @model
 * @generated
 */
public interface PortInstance extends Connectable {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see netlist.NetlistPackage#getPortInstance_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link netlist.PortInstance#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Definition</em>' reference.
	 * @see #setDefinition(Port)
	 * @see netlist.NetlistPackage#getPortInstance_Definition()
	 * @model required="true"
	 * @generated
	 */
	Port getDefinition();

	/**
	 * Sets the value of the '{@link netlist.PortInstance#getDefinition <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Definition</em>' reference.
	 * @see #getDefinition()
	 * @generated
	 */
	void setDefinition(Port value);

	/**
	 * Returns the value of the '<em><b>Composant</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link netlist.ComposantInstance#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Composant</em>' container reference.
	 * @see #setComposant(ComposantInstance)
	 * @see netlist.NetlistPackage#getPortInstance_Composant()
	 * @see netlist.ComposantInstance#getPorts
	 * @model opposite="ports" required="true" transient="false"
	 * @generated
	 */
	ComposantInstance getComposant();

	/**
	 * Sets the value of the '{@link netlist.PortInstance#getComposant <em>Composant</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Composant</em>' container reference.
	 * @see #getComposant()
	 * @generated
	 */
	void setComposant(ComposantInstance value);

} // PortInstance
