/**
 */
package netlist.impl;

import catalogue.Composant;
import catalogue.Port;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import netlist.ComposantInstance;
import netlist.NetlistFactory;
import netlist.NetlistPackage;
import netlist.PortInstance;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Composant Instance</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link netlist.impl.ComposantInstanceImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link netlist.impl.ComposantInstanceImpl#getValeur <em>Valeur</em>}</li>
 *   <li>{@link netlist.impl.ComposantInstanceImpl#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link netlist.impl.ComposantInstanceImpl#getDefinition <em>Definition</em>}</li>
 *   <li>{@link netlist.impl.ComposantInstanceImpl#getPorts <em>Ports</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComposantInstanceImpl extends MinimalEObjectImpl.Container implements ComposantInstance {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected static final String VALEUR_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected String valeur = VALEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #getCommentaire() <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCommentaire()
	 * @generated
	 * @ordered
	 */
	protected static final String COMMENTAIRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCommentaire() <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCommentaire()
	 * @generated
	 * @ordered
	 */
	protected String commentaire = COMMENTAIRE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getDefinition() <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefinition()
	 * @generated
	 * @ordered
	 */
	protected Composant definition;

	/**
	 * The cached value of the '{@link #getPorts() <em>Ports</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPorts()
	 * @generated
	 * @ordered
	 */
	protected EList<PortInstance> ports;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComposantInstanceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return NetlistPackage.Literals.COMPOSANT_INSTANCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NetlistPackage.COMPOSANT_INSTANCE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getValeur() {
		return valeur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValeur(String newValeur) {
		String oldValeur = valeur;
		valeur = newValeur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NetlistPackage.COMPOSANT_INSTANCE__VALEUR, oldValeur, valeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCommentaire() {
		return commentaire;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCommentaire(String newCommentaire) {
		String oldCommentaire = commentaire;
		commentaire = newCommentaire;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NetlistPackage.COMPOSANT_INSTANCE__COMMENTAIRE, oldCommentaire, commentaire));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Composant getDefinition() {
		if (definition != null && definition.eIsProxy()) {
			InternalEObject oldDefinition = (InternalEObject)definition;
			definition = (Composant)eResolveProxy(oldDefinition);
			if (definition != oldDefinition) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, NetlistPackage.COMPOSANT_INSTANCE__DEFINITION, oldDefinition, definition));
			}
		}
		return definition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Composant basicGetDefinition() {
		return definition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void setDefinition(Composant newDefinition) {
		Composant oldDefinition = definition;
		definition = newDefinition;
		if (eNotificationRequired()) {
			// Si la définition change, on met à jour les ports
			if (oldDefinition != newDefinition) {
				syncPortsFromDefinition();
			}
	
			// (VERSION HEAD GARDÉE) : On copie les infos pratiques
			if (newDefinition != null) {
		        this.setValeur(newDefinition.getValeur());
		        this.setNom(newDefinition.getIdentifiant());
		    }
		}	
		
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NetlistPackage.COMPOSANT_INSTANCE__DEFINITION, oldDefinition, definition));
	}

	/**
	 * Synchronise les ports. (VERSION HEAD GARDÉE : Avec nettoyage)
	 */
	private void syncPortsFromDefinition() {
		// 1. Sécurité
		if (definition == null || definition.getEmpreinte() == null) {
			getPorts().clear();
			return;
		}

		List<PortInstance> portsA_Garder = new ArrayList<>();

		// 2. Création / Mise à jour
        for (Port cataloguePort : definition.getEmpreinte().getPort()) {
            
            if (cataloguePort == null) continue;

            PortInstance existing = null;

            for (PortInstance portInstance : getPorts()) {
            	// Comparaison stricte (Catalogue Fixe)
                if (portInstance.getDefinition() == cataloguePort) {
                    existing = portInstance;
                    break;
                }
            }

            if (existing == null) {
            	// Création
                PortInstance newPortInstance = NetlistFactory.eINSTANCE.createPortInstance();
                
                newPortInstance.setNom(cataloguePort.getNom());
                newPortInstance.setDefinition(cataloguePort); 
                
                getPorts().add(newPortInstance);
                portsA_Garder.add(newPortInstance);
            } else {
            	// On garde l'existant
                portsA_Garder.add(existing);
            }
        }

       // 3. Nettoyage des orphelins
        List<PortInstance> tousLesPorts = new ArrayList<>(getPorts());
        for (PortInstance p : tousLesPorts) {
            if (!portsA_Garder.contains(p)) {
                getPorts().remove(p);
            }
        }
    }
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PortInstance> getPorts() {
		if (ports == null) {
			ports = new EObjectContainmentWithInverseEList<PortInstance>(PortInstance.class, this, NetlistPackage.COMPOSANT_INSTANCE__PORTS, NetlistPackage.PORT_INSTANCE__COMPOSANT);
		}
		return ports;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getPorts()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				return ((InternalEList<?>)getPorts()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__NOM:
				return getNom();
			case NetlistPackage.COMPOSANT_INSTANCE__VALEUR:
				return getValeur();
			case NetlistPackage.COMPOSANT_INSTANCE__COMMENTAIRE:
				return getCommentaire();
			case NetlistPackage.COMPOSANT_INSTANCE__DEFINITION:
				if (resolve) return getDefinition();
				return basicGetDefinition();
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				return getPorts();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__NOM:
				setNom((String)newValue);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__VALEUR:
				setValeur((String)newValue);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__COMMENTAIRE:
				setCommentaire((String)newValue);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__DEFINITION:
				setDefinition((Composant)newValue);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				getPorts().clear();
				getPorts().addAll((Collection<? extends PortInstance>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__VALEUR:
				setValeur(VALEUR_EDEFAULT);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__COMMENTAIRE:
				setCommentaire(COMMENTAIRE_EDEFAULT);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__DEFINITION:
				setDefinition((Composant)null);
				return;
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				getPorts().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case NetlistPackage.COMPOSANT_INSTANCE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case NetlistPackage.COMPOSANT_INSTANCE__VALEUR:
				return VALEUR_EDEFAULT == null ? valeur != null : !VALEUR_EDEFAULT.equals(valeur);
			case NetlistPackage.COMPOSANT_INSTANCE__COMMENTAIRE:
				return COMMENTAIRE_EDEFAULT == null ? commentaire != null : !COMMENTAIRE_EDEFAULT.equals(commentaire);
			case NetlistPackage.COMPOSANT_INSTANCE__DEFINITION:
				return definition != null;
			case NetlistPackage.COMPOSANT_INSTANCE__PORTS:
				return ports != null && !ports.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (nom: ");
		result.append(nom);
		result.append(", valeur: ");
		result.append(valeur);
		result.append(", commentaire: ");
		result.append(commentaire);
		result.append(')');
		return result.toString();
	}

} //ComposantInstanceImpl
