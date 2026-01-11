/**
 */
package netlist;

import catalogue.Composant;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composant Instance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link netlist.ComposantInstance#getNom <em>Nom</em>}</li>
 *   <li>{@link netlist.ComposantInstance#getValeur <em>Valeur</em>}</li>
 *   <li>{@link netlist.ComposantInstance#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link netlist.ComposantInstance#getDefinition <em>Definition</em>}</li>
 *   <li>{@link netlist.ComposantInstance#getPorts <em>Ports</em>}</li>
 * </ul>
 *
 * @see netlist.NetlistPackage#getComposantInstance()
 * @model
 * @generated
 */
public interface ComposantInstance extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see netlist.NetlistPackage#getComposantInstance_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link netlist.ComposantInstance#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see netlist.NetlistPackage#getComposantInstance_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link netlist.ComposantInstance#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(String value);

	/**
	 * Returns the value of the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Commentaire</em>' attribute.
	 * @see #setCommentaire(String)
	 * @see netlist.NetlistPackage#getComposantInstance_Commentaire()
	 * @model
	 * @generated
	 */
	String getCommentaire();

	/**
	 * Sets the value of the '{@link netlist.ComposantInstance#getCommentaire <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Commentaire</em>' attribute.
	 * @see #getCommentaire()
	 * @generated
	 */
	void setCommentaire(String value);

	/**
	 * Returns the value of the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Definition</em>' reference.
	 * @see #setDefinition(Composant)
	 * @see netlist.NetlistPackage#getComposantInstance_Definition()
	 * @model
	 * @generated
	 */
	Composant getDefinition();

	/**
	 * Sets the value of the '{@link netlist.ComposantInstance#getDefinition <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Definition</em>' reference.
	 * @see #getDefinition()
	 * @generated
	 */
	void setDefinition(Composant value);

	/**
	 * Returns the value of the '<em><b>Ports</b></em>' containment reference list.
	 * The list contents are of type {@link netlist.PortInstance}.
	 * It is bidirectional and its opposite is '{@link netlist.PortInstance#getComposant <em>Composant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ports</em>' containment reference list.
	 * @see netlist.NetlistPackage#getComposantInstance_Ports()
	 * @see netlist.PortInstance#getComposant
	 * @model opposite="composant" containment="true" required="true"
	 * @generated
	 */
	EList<PortInstance> getPorts();

} // ComposantInstance
