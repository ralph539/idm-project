/**
 */
package netlist;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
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
 * @see netlist.NetlistFactory
 * @model kind="package"
 * @generated
 */
public interface NetlistPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "netlist";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://netlist";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "netlist";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	NetlistPackage eINSTANCE = netlist.impl.NetlistPackageImpl.init();

	/**
	 * The meta object id for the '{@link netlist.impl.NetlistImpl <em>Netlist</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see netlist.impl.NetlistImpl
	 * @see netlist.impl.NetlistPackageImpl#getNetlist()
	 * @generated
	 */
	int NETLIST = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST__NOM = 0;

	/**
	 * The feature id for the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST__COMMENTAIRE = 1;

	/**
	 * The feature id for the '<em><b>Elements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST__ELEMENTS = 2;

	/**
	 * The feature id for the '<em><b>Connexions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST__CONNEXIONS = 3;

	/**
	 * The number of structural features of the '<em>Netlist</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Netlist</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NETLIST_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link netlist.impl.ComposantInstanceImpl <em>Composant Instance</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see netlist.impl.ComposantInstanceImpl
	 * @see netlist.impl.NetlistPackageImpl#getComposantInstance()
	 * @generated
	 */
	int COMPOSANT_INSTANCE = 1;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE__VALEUR = 1;

	/**
	 * The feature id for the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE__COMMENTAIRE = 2;

	/**
	 * The feature id for the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE__DEFINITION = 3;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE__PORTS = 4;

	/**
	 * The number of structural features of the '<em>Composant Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Composant Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_INSTANCE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link netlist.impl.ConnectableImpl <em>Connectable</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see netlist.impl.ConnectableImpl
	 * @see netlist.impl.NetlistPackageImpl#getConnectable()
	 * @generated
	 */
	int CONNECTABLE = 4;

	/**
	 * The number of structural features of the '<em>Connectable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTABLE_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Connectable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNECTABLE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link netlist.impl.PortInstanceImpl <em>Port Instance</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see netlist.impl.PortInstanceImpl
	 * @see netlist.impl.NetlistPackageImpl#getPortInstance()
	 * @generated
	 */
	int PORT_INSTANCE = 2;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_INSTANCE__NOM = CONNECTABLE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_INSTANCE__DEFINITION = CONNECTABLE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Composant</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_INSTANCE__COMPOSANT = CONNECTABLE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Port Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_INSTANCE_FEATURE_COUNT = CONNECTABLE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Port Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_INSTANCE_OPERATION_COUNT = CONNECTABLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link netlist.impl.ConnexionImpl <em>Connexion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see netlist.impl.ConnexionImpl
	 * @see netlist.impl.NetlistPackageImpl#getConnexion()
	 * @generated
	 */
	int CONNEXION = 3;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNEXION__NOM = CONNECTABLE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNEXION__SOURCE = CONNECTABLE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNEXION__TARGET = CONNECTABLE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Connexion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNEXION_FEATURE_COUNT = CONNECTABLE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Connexion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONNEXION_OPERATION_COUNT = CONNECTABLE_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link netlist.Netlist <em>Netlist</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Netlist</em>'.
	 * @see netlist.Netlist
	 * @generated
	 */
	EClass getNetlist();

	/**
	 * Returns the meta object for the attribute '{@link netlist.Netlist#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see netlist.Netlist#getNom()
	 * @see #getNetlist()
	 * @generated
	 */
	EAttribute getNetlist_Nom();

	/**
	 * Returns the meta object for the attribute '{@link netlist.Netlist#getCommentaire <em>Commentaire</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Commentaire</em>'.
	 * @see netlist.Netlist#getCommentaire()
	 * @see #getNetlist()
	 * @generated
	 */
	EAttribute getNetlist_Commentaire();

	/**
	 * Returns the meta object for the containment reference list '{@link netlist.Netlist#getElements <em>Elements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Elements</em>'.
	 * @see netlist.Netlist#getElements()
	 * @see #getNetlist()
	 * @generated
	 */
	EReference getNetlist_Elements();

	/**
	 * Returns the meta object for the containment reference list '{@link netlist.Netlist#getConnexions <em>Connexions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Connexions</em>'.
	 * @see netlist.Netlist#getConnexions()
	 * @see #getNetlist()
	 * @generated
	 */
	EReference getNetlist_Connexions();

	/**
	 * Returns the meta object for class '{@link netlist.ComposantInstance <em>Composant Instance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composant Instance</em>'.
	 * @see netlist.ComposantInstance
	 * @generated
	 */
	EClass getComposantInstance();

	/**
	 * Returns the meta object for the attribute '{@link netlist.ComposantInstance#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see netlist.ComposantInstance#getNom()
	 * @see #getComposantInstance()
	 * @generated
	 */
	EAttribute getComposantInstance_Nom();

	/**
	 * Returns the meta object for the attribute '{@link netlist.ComposantInstance#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see netlist.ComposantInstance#getValeur()
	 * @see #getComposantInstance()
	 * @generated
	 */
	EAttribute getComposantInstance_Valeur();

	/**
	 * Returns the meta object for the attribute '{@link netlist.ComposantInstance#getCommentaire <em>Commentaire</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Commentaire</em>'.
	 * @see netlist.ComposantInstance#getCommentaire()
	 * @see #getComposantInstance()
	 * @generated
	 */
	EAttribute getComposantInstance_Commentaire();

	/**
	 * Returns the meta object for the reference '{@link netlist.ComposantInstance#getDefinition <em>Definition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Definition</em>'.
	 * @see netlist.ComposantInstance#getDefinition()
	 * @see #getComposantInstance()
	 * @generated
	 */
	EReference getComposantInstance_Definition();

	/**
	 * Returns the meta object for the containment reference list '{@link netlist.ComposantInstance#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ports</em>'.
	 * @see netlist.ComposantInstance#getPorts()
	 * @see #getComposantInstance()
	 * @generated
	 */
	EReference getComposantInstance_Ports();

	/**
	 * Returns the meta object for class '{@link netlist.PortInstance <em>Port Instance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Port Instance</em>'.
	 * @see netlist.PortInstance
	 * @generated
	 */
	EClass getPortInstance();

	/**
	 * Returns the meta object for the attribute '{@link netlist.PortInstance#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see netlist.PortInstance#getNom()
	 * @see #getPortInstance()
	 * @generated
	 */
	EAttribute getPortInstance_Nom();

	/**
	 * Returns the meta object for the reference '{@link netlist.PortInstance#getDefinition <em>Definition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Definition</em>'.
	 * @see netlist.PortInstance#getDefinition()
	 * @see #getPortInstance()
	 * @generated
	 */
	EReference getPortInstance_Definition();

	/**
	 * Returns the meta object for the container reference '{@link netlist.PortInstance#getComposant <em>Composant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Composant</em>'.
	 * @see netlist.PortInstance#getComposant()
	 * @see #getPortInstance()
	 * @generated
	 */
	EReference getPortInstance_Composant();

	/**
	 * Returns the meta object for class '{@link netlist.Connexion <em>Connexion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Connexion</em>'.
	 * @see netlist.Connexion
	 * @generated
	 */
	EClass getConnexion();

	/**
	 * Returns the meta object for the attribute '{@link netlist.Connexion#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see netlist.Connexion#getNom()
	 * @see #getConnexion()
	 * @generated
	 */
	EAttribute getConnexion_Nom();

	/**
	 * Returns the meta object for the reference '{@link netlist.Connexion#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Source</em>'.
	 * @see netlist.Connexion#getSource()
	 * @see #getConnexion()
	 * @generated
	 */
	EReference getConnexion_Source();

	/**
	 * Returns the meta object for the reference '{@link netlist.Connexion#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see netlist.Connexion#getTarget()
	 * @see #getConnexion()
	 * @generated
	 */
	EReference getConnexion_Target();

	/**
	 * Returns the meta object for class '{@link netlist.Connectable <em>Connectable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Connectable</em>'.
	 * @see netlist.Connectable
	 * @generated
	 */
	EClass getConnectable();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	NetlistFactory getNetlistFactory();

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
		 * The meta object literal for the '{@link netlist.impl.NetlistImpl <em>Netlist</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see netlist.impl.NetlistImpl
		 * @see netlist.impl.NetlistPackageImpl#getNetlist()
		 * @generated
		 */
		EClass NETLIST = eINSTANCE.getNetlist();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NETLIST__NOM = eINSTANCE.getNetlist_Nom();

		/**
		 * The meta object literal for the '<em><b>Commentaire</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NETLIST__COMMENTAIRE = eINSTANCE.getNetlist_Commentaire();

		/**
		 * The meta object literal for the '<em><b>Elements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NETLIST__ELEMENTS = eINSTANCE.getNetlist_Elements();

		/**
		 * The meta object literal for the '<em><b>Connexions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NETLIST__CONNEXIONS = eINSTANCE.getNetlist_Connexions();

		/**
		 * The meta object literal for the '{@link netlist.impl.ComposantInstanceImpl <em>Composant Instance</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see netlist.impl.ComposantInstanceImpl
		 * @see netlist.impl.NetlistPackageImpl#getComposantInstance()
		 * @generated
		 */
		EClass COMPOSANT_INSTANCE = eINSTANCE.getComposantInstance();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_INSTANCE__NOM = eINSTANCE.getComposantInstance_Nom();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_INSTANCE__VALEUR = eINSTANCE.getComposantInstance_Valeur();

		/**
		 * The meta object literal for the '<em><b>Commentaire</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_INSTANCE__COMMENTAIRE = eINSTANCE.getComposantInstance_Commentaire();

		/**
		 * The meta object literal for the '<em><b>Definition</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT_INSTANCE__DEFINITION = eINSTANCE.getComposantInstance_Definition();

		/**
		 * The meta object literal for the '<em><b>Ports</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT_INSTANCE__PORTS = eINSTANCE.getComposantInstance_Ports();

		/**
		 * The meta object literal for the '{@link netlist.impl.PortInstanceImpl <em>Port Instance</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see netlist.impl.PortInstanceImpl
		 * @see netlist.impl.NetlistPackageImpl#getPortInstance()
		 * @generated
		 */
		EClass PORT_INSTANCE = eINSTANCE.getPortInstance();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT_INSTANCE__NOM = eINSTANCE.getPortInstance_Nom();

		/**
		 * The meta object literal for the '<em><b>Definition</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PORT_INSTANCE__DEFINITION = eINSTANCE.getPortInstance_Definition();

		/**
		 * The meta object literal for the '<em><b>Composant</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PORT_INSTANCE__COMPOSANT = eINSTANCE.getPortInstance_Composant();

		/**
		 * The meta object literal for the '{@link netlist.impl.ConnexionImpl <em>Connexion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see netlist.impl.ConnexionImpl
		 * @see netlist.impl.NetlistPackageImpl#getConnexion()
		 * @generated
		 */
		EClass CONNEXION = eINSTANCE.getConnexion();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONNEXION__NOM = eINSTANCE.getConnexion_Nom();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONNEXION__SOURCE = eINSTANCE.getConnexion_Source();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONNEXION__TARGET = eINSTANCE.getConnexion_Target();

		/**
		 * The meta object literal for the '{@link netlist.impl.ConnectableImpl <em>Connectable</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see netlist.impl.ConnectableImpl
		 * @see netlist.impl.NetlistPackageImpl#getConnectable()
		 * @generated
		 */
		EClass CONNECTABLE = eINSTANCE.getConnectable();

	}

} //NetlistPackage
