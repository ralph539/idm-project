/**
 */
package layout;

import netlist.Connexion;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Piste</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link layout.Piste#getConnexion <em>Connexion</em>}</li>
 *   <li>{@link layout.Piste#getPoints <em>Points</em>}</li>
 * </ul>
 *
 * @see layout.LayoutPackage#getPiste()
 * @model
 * @generated
 */
public interface Piste extends EObject {
	/**
	 * Returns the value of the '<em><b>Connexion</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Connexion</em>' reference.
	 * @see #setConnexion(Connexion)
	 * @see layout.LayoutPackage#getPiste_Connexion()
	 * @model required="true"
	 * @generated
	 */
	Connexion getConnexion();

	/**
	 * Sets the value of the '{@link layout.Piste#getConnexion <em>Connexion</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Connexion</em>' reference.
	 * @see #getConnexion()
	 * @generated
	 */
	void setConnexion(Connexion value);

	/**
	 * Returns the value of the '<em><b>Points</b></em>' containment reference list.
	 * The list contents are of type {@link layout.Point}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Points</em>' containment reference list.
	 * @see layout.LayoutPackage#getPiste_Points()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<Point> getPoints();

} // Piste
