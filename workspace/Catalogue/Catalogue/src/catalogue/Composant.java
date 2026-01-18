/**
 */
package catalogue;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composant</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link catalogue.Composant#getIdentifiant <em>Identifiant</em>}</li>
 *   <li>{@link catalogue.Composant#getType <em>Type</em>}</li>
 *   <li>{@link catalogue.Composant#getValeur <em>Valeur</em>}</li>
 *   <li>{@link catalogue.Composant#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link catalogue.Composant#getDescription <em>Description</em>}</li>
 *   <li>{@link catalogue.Composant#getEmpreinte <em>Empreinte</em>}</li>
 *   <li>{@link catalogue.Composant#getMetadonnee <em>Metadonnee</em>}</li>
 *   <li>{@link catalogue.Composant#getContrainte <em>Contrainte</em>}</li>
 * </ul>
 *
 * @see catalogue.CataloguePackage#getComposant()
 * @model
 * @generated
 */
public interface Composant extends CatalogueElement {
	/**
	 * Returns the value of the '<em><b>Identifiant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Identifiant</em>' attribute.
	 * @see #setIdentifiant(String)
	 * @see catalogue.CataloguePackage#getComposant_Identifiant()
	 * @model id="true" required="true"
	 * @generated
	 */
	String getIdentifiant();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getIdentifiant <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Identifiant</em>' attribute.
	 * @see #getIdentifiant()
	 * @generated
	 */
	void setIdentifiant(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see #setType(String)
	 * @see catalogue.CataloguePackage#getComposant_Type()
	 * @model required="true"
	 * @generated
	 */
	String getType();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see #getType()
	 * @generated
	 */
	void setType(String value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see catalogue.CataloguePackage#getComposant_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(String value);

	/**
	 * Returns the value of the '<em><b>Materiau</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Materiau</em>' attribute.
	 * @see #setMateriau(String)
	 * @see catalogue.CataloguePackage#getComposant_Materiau()
	 * @model required="true"
	 * @generated
	 */
	String getMateriau();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getMateriau <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Materiau</em>' attribute.
	 * @see #getMateriau()
	 * @generated
	 */
	void setMateriau(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see catalogue.CataloguePackage#getComposant_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Empreinte</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Empreinte</em>' containment reference.
	 * @see #setEmpreinte(Empreinte)
	 * @see catalogue.CataloguePackage#getComposant_Empreinte()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Empreinte getEmpreinte();

	/**
	 * Sets the value of the '{@link catalogue.Composant#getEmpreinte <em>Empreinte</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Empreinte</em>' containment reference.
	 * @see #getEmpreinte()
	 * @generated
	 */
	void setEmpreinte(Empreinte value);

	/**
	 * Returns the value of the '<em><b>Metadonnee</b></em>' containment reference list.
	 * The list contents are of type {@link catalogue.Metadonnee}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metadonnee</em>' containment reference list.
	 * @see catalogue.CataloguePackage#getComposant_Metadonnee()
	 * @model containment="true"
	 * @generated
	 */
	EList<Metadonnee> getMetadonnee();

	/**
	 * Returns the value of the '<em><b>Contrainte</b></em>' containment reference list.
	 * The list contents are of type {@link catalogue.Contrainte}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Contrainte</em>' containment reference list.
	 * @see catalogue.CataloguePackage#getComposant_Contrainte()
	 * @model containment="true"
	 * @generated
	 */
	EList<Contrainte> getContrainte();

} // Composant
