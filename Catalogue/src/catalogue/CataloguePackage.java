/**
 */
package catalogue;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see catalogue.CatalogueFactory
 * @model kind="package"
 * @generated
 */
public interface CataloguePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "catalogue";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://catalogue";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "catalogue";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	CataloguePackage eINSTANCE = catalogue.impl.CataloguePackageImpl.init();

	/**
	 * The meta object id for the '{@link catalogue.impl.CatalogueImpl <em>Catalogue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.CatalogueImpl
	 * @see catalogue.impl.CataloguePackageImpl#getCatalogue()
	 * @generated
	 */
	int CATALOGUE = 0;

	/**
	 * The feature id for the '<em><b>Composants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__COMPOSANTS = 0;

	/**
	 * The number of structural features of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.CatalogueElementImpl <em>Element</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.CatalogueElementImpl
	 * @see catalogue.impl.CataloguePackageImpl#getCatalogueElement()
	 * @generated
	 */
	int CATALOGUE_ELEMENT = 6;

	/**
	 * The feature id for the '<em><b>Catalogue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_ELEMENT__CATALOGUE = 0;

	/**
	 * The number of structural features of the '<em>Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_ELEMENT_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_ELEMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.ComposantImpl <em>Composant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.ComposantImpl
	 * @see catalogue.impl.CataloguePackageImpl#getComposant()
	 * @generated
	 */
	int COMPOSANT = 1;

	/**
	 * The feature id for the '<em><b>Catalogue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__CATALOGUE = CATALOGUE_ELEMENT__CATALOGUE;

	/**
	 * The feature id for the '<em><b>Identifiant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__IDENTIFIANT = CATALOGUE_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__TYPE = CATALOGUE_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__VALEUR = CATALOGUE_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Materiau</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__MATERIAU = CATALOGUE_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__DESCRIPTION = CATALOGUE_ELEMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Empreinte</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__EMPREINTE = CATALOGUE_ELEMENT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Metadonnee</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__METADONNEE = CATALOGUE_ELEMENT_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Contrainte</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__CONTRAINTE = CATALOGUE_ELEMENT_FEATURE_COUNT + 7;

	/**
	 * The number of structural features of the '<em>Composant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_FEATURE_COUNT = CATALOGUE_ELEMENT_FEATURE_COUNT + 8;

	/**
	 * The number of operations of the '<em>Composant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_OPERATION_COUNT = CATALOGUE_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.EmpreinteImpl <em>Empreinte</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.EmpreinteImpl
	 * @see catalogue.impl.CataloguePackageImpl#getEmpreinte()
	 * @generated
	 */
	int EMPREINTE = 2;

	/**
	 * The feature id for the '<em><b>Longueur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE__LONGUEUR = 0;

	/**
	 * The feature id for the '<em><b>Largeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE__LARGEUR = 1;

	/**
	 * The feature id for the '<em><b>Forme</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE__FORME = 2;

	/**
	 * The feature id for the '<em><b>Port</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE__PORT = 3;

	/**
	 * The number of structural features of the '<em>Empreinte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Empreinte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPREINTE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.PortImpl <em>Port</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.PortImpl
	 * @see catalogue.impl.CataloguePackageImpl#getPort()
	 * @generated
	 */
	int PORT = 3;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__NOM = 0;

	/**
	 * The feature id for the '<em><b>Numero</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__NUMERO = 1;

	/**
	 * The feature id for the '<em><b>Pos X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__POS_X = 2;

	/**
	 * The feature id for the '<em><b>Pos Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__POS_Y = 3;

	/**
	 * The number of structural features of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.MetadonneeImpl <em>Metadonnee</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.MetadonneeImpl
	 * @see catalogue.impl.CataloguePackageImpl#getMetadonnee()
	 * @generated
	 */
	int METADONNEE = 4;

	/**
	 * The feature id for the '<em><b>Catalogue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METADONNEE__CATALOGUE = CATALOGUE_ELEMENT__CATALOGUE;

	/**
	 * The feature id for the '<em><b>Cle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METADONNEE__CLE = CATALOGUE_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METADONNEE__VALEUR = CATALOGUE_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Metadonnee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METADONNEE_FEATURE_COUNT = CATALOGUE_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Metadonnee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METADONNEE_OPERATION_COUNT = CATALOGUE_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link catalogue.impl.ContrainteImpl <em>Contrainte</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.impl.ContrainteImpl
	 * @see catalogue.impl.CataloguePackageImpl#getContrainte()
	 * @generated
	 */
	int CONTRAINTE = 5;

	/**
	 * The feature id for the '<em><b>Catalogue</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE__CATALOGUE = CATALOGUE_ELEMENT__CATALOGUE;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE__NOM = CATALOGUE_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE__EXPRESSION = CATALOGUE_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE__TYPE = CATALOGUE_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Contrainte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE_FEATURE_COUNT = CATALOGUE_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Contrainte</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTRAINTE_OPERATION_COUNT = CATALOGUE_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link catalogue.FormeEmpreinte <em>Forme Empreinte</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.FormeEmpreinte
	 * @see catalogue.impl.CataloguePackageImpl#getFormeEmpreinte()
	 * @generated
	 */
	int FORME_EMPREINTE = 7;

	/**
	 * The meta object id for the '{@link catalogue.TypeContrainte <em>Type Contrainte</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see catalogue.TypeContrainte
	 * @see catalogue.impl.CataloguePackageImpl#getTypeContrainte()
	 * @generated
	 */
	int TYPE_CONTRAINTE = 8;


	/**
	 * Returns the meta object for class '{@link catalogue.Catalogue <em>Catalogue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Catalogue</em>'.
	 * @see catalogue.Catalogue
	 * @generated
	 */
	EClass getCatalogue();

	/**
	 * Returns the meta object for the containment reference list '{@link catalogue.Catalogue#getComposants <em>Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Composants</em>'.
	 * @see catalogue.Catalogue#getComposants()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Composants();

	/**
	 * Returns the meta object for class '{@link catalogue.Composant <em>Composant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composant</em>'.
	 * @see catalogue.Composant
	 * @generated
	 */
	EClass getComposant();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Composant#getIdentifiant <em>Identifiant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Identifiant</em>'.
	 * @see catalogue.Composant#getIdentifiant()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Identifiant();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Composant#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see catalogue.Composant#getType()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Type();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Composant#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see catalogue.Composant#getValeur()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Valeur();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Composant#getMateriau <em>Materiau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Materiau</em>'.
	 * @see catalogue.Composant#getMateriau()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Materiau();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Composant#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see catalogue.Composant#getDescription()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Description();

	/**
	 * Returns the meta object for the containment reference '{@link catalogue.Composant#getEmpreinte <em>Empreinte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Empreinte</em>'.
	 * @see catalogue.Composant#getEmpreinte()
	 * @see #getComposant()
	 * @generated
	 */
	EReference getComposant_Empreinte();

	/**
	 * Returns the meta object for the containment reference list '{@link catalogue.Composant#getMetadonnee <em>Metadonnee</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Metadonnee</em>'.
	 * @see catalogue.Composant#getMetadonnee()
	 * @see #getComposant()
	 * @generated
	 */
	EReference getComposant_Metadonnee();

	/**
	 * Returns the meta object for the containment reference list '{@link catalogue.Composant#getContrainte <em>Contrainte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Contrainte</em>'.
	 * @see catalogue.Composant#getContrainte()
	 * @see #getComposant()
	 * @generated
	 */
	EReference getComposant_Contrainte();

	/**
	 * Returns the meta object for class '{@link catalogue.Empreinte <em>Empreinte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Empreinte</em>'.
	 * @see catalogue.Empreinte
	 * @generated
	 */
	EClass getEmpreinte();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Empreinte#getLongueur <em>Longueur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Longueur</em>'.
	 * @see catalogue.Empreinte#getLongueur()
	 * @see #getEmpreinte()
	 * @generated
	 */
	EAttribute getEmpreinte_Longueur();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Empreinte#getLargeur <em>Largeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Largeur</em>'.
	 * @see catalogue.Empreinte#getLargeur()
	 * @see #getEmpreinte()
	 * @generated
	 */
	EAttribute getEmpreinte_Largeur();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Empreinte#getForme <em>Forme</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Forme</em>'.
	 * @see catalogue.Empreinte#getForme()
	 * @see #getEmpreinte()
	 * @generated
	 */
	EAttribute getEmpreinte_Forme();

	/**
	 * Returns the meta object for the containment reference list '{@link catalogue.Empreinte#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Port</em>'.
	 * @see catalogue.Empreinte#getPort()
	 * @see #getEmpreinte()
	 * @generated
	 */
	EReference getEmpreinte_Port();

	/**
	 * Returns the meta object for class '{@link catalogue.Port <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Port</em>'.
	 * @see catalogue.Port
	 * @generated
	 */
	EClass getPort();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Port#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see catalogue.Port#getNom()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_Nom();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Port#getNumero <em>Numero</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Numero</em>'.
	 * @see catalogue.Port#getNumero()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_Numero();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Port#getPosX <em>Pos X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pos X</em>'.
	 * @see catalogue.Port#getPosX()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_PosX();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Port#getPosY <em>Pos Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pos Y</em>'.
	 * @see catalogue.Port#getPosY()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_PosY();

	/**
	 * Returns the meta object for class '{@link catalogue.Metadonnee <em>Metadonnee</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Metadonnee</em>'.
	 * @see catalogue.Metadonnee
	 * @generated
	 */
	EClass getMetadonnee();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Metadonnee#getCle <em>Cle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cle</em>'.
	 * @see catalogue.Metadonnee#getCle()
	 * @see #getMetadonnee()
	 * @generated
	 */
	EAttribute getMetadonnee_Cle();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Metadonnee#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see catalogue.Metadonnee#getValeur()
	 * @see #getMetadonnee()
	 * @generated
	 */
	EAttribute getMetadonnee_Valeur();

	/**
	 * Returns the meta object for class '{@link catalogue.Contrainte <em>Contrainte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Contrainte</em>'.
	 * @see catalogue.Contrainte
	 * @generated
	 */
	EClass getContrainte();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Contrainte#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see catalogue.Contrainte#getNom()
	 * @see #getContrainte()
	 * @generated
	 */
	EAttribute getContrainte_Nom();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Contrainte#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Expression</em>'.
	 * @see catalogue.Contrainte#getExpression()
	 * @see #getContrainte()
	 * @generated
	 */
	EAttribute getContrainte_Expression();

	/**
	 * Returns the meta object for the attribute '{@link catalogue.Contrainte#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see catalogue.Contrainte#getType()
	 * @see #getContrainte()
	 * @generated
	 */
	EAttribute getContrainte_Type();

	/**
	 * Returns the meta object for class '{@link catalogue.CatalogueElement <em>Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Element</em>'.
	 * @see catalogue.CatalogueElement
	 * @generated
	 */
	EClass getCatalogueElement();

	/**
	 * Returns the meta object for the reference '{@link catalogue.CatalogueElement#getCatalogue <em>Catalogue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Catalogue</em>'.
	 * @see catalogue.CatalogueElement#getCatalogue()
	 * @see #getCatalogueElement()
	 * @generated
	 */
	EReference getCatalogueElement_Catalogue();

	/**
	 * Returns the meta object for enum '{@link catalogue.FormeEmpreinte <em>Forme Empreinte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Forme Empreinte</em>'.
	 * @see catalogue.FormeEmpreinte
	 * @generated
	 */
	EEnum getFormeEmpreinte();

	/**
	 * Returns the meta object for enum '{@link catalogue.TypeContrainte <em>Type Contrainte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Type Contrainte</em>'.
	 * @see catalogue.TypeContrainte
	 * @generated
	 */
	EEnum getTypeContrainte();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	CatalogueFactory getCatalogueFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link catalogue.impl.CatalogueImpl <em>Catalogue</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.CatalogueImpl
		 * @see catalogue.impl.CataloguePackageImpl#getCatalogue()
		 * @generated
		 */
		EClass CATALOGUE = eINSTANCE.getCatalogue();

		/**
		 * The meta object literal for the '<em><b>Composants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__COMPOSANTS = eINSTANCE.getCatalogue_Composants();

		/**
		 * The meta object literal for the '{@link catalogue.impl.ComposantImpl <em>Composant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.ComposantImpl
		 * @see catalogue.impl.CataloguePackageImpl#getComposant()
		 * @generated
		 */
		EClass COMPOSANT = eINSTANCE.getComposant();

		/**
		 * The meta object literal for the '<em><b>Identifiant</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__IDENTIFIANT = eINSTANCE.getComposant_Identifiant();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__TYPE = eINSTANCE.getComposant_Type();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__VALEUR = eINSTANCE.getComposant_Valeur();

		/**
		 * The meta object literal for the '<em><b>Materiau</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__MATERIAU = eINSTANCE.getComposant_Materiau();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__DESCRIPTION = eINSTANCE.getComposant_Description();

		/**
		 * The meta object literal for the '<em><b>Empreinte</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT__EMPREINTE = eINSTANCE.getComposant_Empreinte();

		/**
		 * The meta object literal for the '<em><b>Metadonnee</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT__METADONNEE = eINSTANCE.getComposant_Metadonnee();

		/**
		 * The meta object literal for the '<em><b>Contrainte</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT__CONTRAINTE = eINSTANCE.getComposant_Contrainte();

		/**
		 * The meta object literal for the '{@link catalogue.impl.EmpreinteImpl <em>Empreinte</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.EmpreinteImpl
		 * @see catalogue.impl.CataloguePackageImpl#getEmpreinte()
		 * @generated
		 */
		EClass EMPREINTE = eINSTANCE.getEmpreinte();

		/**
		 * The meta object literal for the '<em><b>Longueur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EMPREINTE__LONGUEUR = eINSTANCE.getEmpreinte_Longueur();

		/**
		 * The meta object literal for the '<em><b>Largeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EMPREINTE__LARGEUR = eINSTANCE.getEmpreinte_Largeur();

		/**
		 * The meta object literal for the '<em><b>Forme</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EMPREINTE__FORME = eINSTANCE.getEmpreinte_Forme();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EMPREINTE__PORT = eINSTANCE.getEmpreinte_Port();

		/**
		 * The meta object literal for the '{@link catalogue.impl.PortImpl <em>Port</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.PortImpl
		 * @see catalogue.impl.CataloguePackageImpl#getPort()
		 * @generated
		 */
		EClass PORT = eINSTANCE.getPort();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__NOM = eINSTANCE.getPort_Nom();

		/**
		 * The meta object literal for the '<em><b>Numero</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__NUMERO = eINSTANCE.getPort_Numero();

		/**
		 * The meta object literal for the '<em><b>Pos X</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__POS_X = eINSTANCE.getPort_PosX();

		/**
		 * The meta object literal for the '<em><b>Pos Y</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__POS_Y = eINSTANCE.getPort_PosY();

		/**
		 * The meta object literal for the '{@link catalogue.impl.MetadonneeImpl <em>Metadonnee</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.MetadonneeImpl
		 * @see catalogue.impl.CataloguePackageImpl#getMetadonnee()
		 * @generated
		 */
		EClass METADONNEE = eINSTANCE.getMetadonnee();

		/**
		 * The meta object literal for the '<em><b>Cle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute METADONNEE__CLE = eINSTANCE.getMetadonnee_Cle();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute METADONNEE__VALEUR = eINSTANCE.getMetadonnee_Valeur();

		/**
		 * The meta object literal for the '{@link catalogue.impl.ContrainteImpl <em>Contrainte</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.ContrainteImpl
		 * @see catalogue.impl.CataloguePackageImpl#getContrainte()
		 * @generated
		 */
		EClass CONTRAINTE = eINSTANCE.getContrainte();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTRAINTE__NOM = eINSTANCE.getContrainte_Nom();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTRAINTE__EXPRESSION = eINSTANCE.getContrainte_Expression();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTRAINTE__TYPE = eINSTANCE.getContrainte_Type();

		/**
		 * The meta object literal for the '{@link catalogue.impl.CatalogueElementImpl <em>Element</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.impl.CatalogueElementImpl
		 * @see catalogue.impl.CataloguePackageImpl#getCatalogueElement()
		 * @generated
		 */
		EClass CATALOGUE_ELEMENT = eINSTANCE.getCatalogueElement();

		/**
		 * The meta object literal for the '<em><b>Catalogue</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE_ELEMENT__CATALOGUE = eINSTANCE.getCatalogueElement_Catalogue();

		/**
		 * The meta object literal for the '{@link catalogue.FormeEmpreinte <em>Forme Empreinte</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.FormeEmpreinte
		 * @see catalogue.impl.CataloguePackageImpl#getFormeEmpreinte()
		 * @generated
		 */
		EEnum FORME_EMPREINTE = eINSTANCE.getFormeEmpreinte();

		/**
		 * The meta object literal for the '{@link catalogue.TypeContrainte <em>Type Contrainte</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see catalogue.TypeContrainte
		 * @see catalogue.impl.CataloguePackageImpl#getTypeContrainte()
		 * @generated
		 */
		EEnum TYPE_CONTRAINTE = eINSTANCE.getTypeContrainte();

	}

} //CataloguePackage
