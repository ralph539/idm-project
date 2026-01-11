/**
 */
package catalogue.impl;

import catalogue.CataloguePackage;
import catalogue.Composant;
import catalogue.Contrainte;
import catalogue.Empreinte;
import catalogue.Metadonnee;
import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Composant</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link catalogue.impl.ComposantImpl#getIdentifiant <em>Identifiant</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getType <em>Type</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getValeur <em>Valeur</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getEmpreinte <em>Empreinte</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getMetadonnee <em>Metadonnee</em>}</li>
 *   <li>{@link catalogue.impl.ComposantImpl#getContrainte <em>Contrainte</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComposantImpl extends CatalogueElementImpl implements Composant {
	/**
	 * The default value of the '{@link #getIdentifiant() <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIdentifiant()
	 * @generated
	 * @ordered
	 */
	protected static final String IDENTIFIANT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getIdentifiant() <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIdentifiant()
	 * @generated
	 * @ordered
	 */
	protected String identifiant = IDENTIFIANT_EDEFAULT;

	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final String TYPE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected String type = TYPE_EDEFAULT;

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
	 * The default value of the '{@link #getMateriau() <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMateriau()
	 * @generated
	 * @ordered
	 */
	protected static final String MATERIAU_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMateriau() <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMateriau()
	 * @generated
	 * @ordered
	 */
	protected String materiau = MATERIAU_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getEmpreinte() <em>Empreinte</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmpreinte()
	 * @generated
	 * @ordered
	 */
	protected Empreinte empreinte;

	/**
	 * The cached value of the '{@link #getMetadonnee() <em>Metadonnee</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetadonnee()
	 * @generated
	 * @ordered
	 */
	protected EList<Metadonnee> metadonnee;

	/**
	 * The cached value of the '{@link #getContrainte() <em>Contrainte</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getContrainte()
	 * @generated
	 * @ordered
	 */
	protected EList<Contrainte> contrainte;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComposantImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CataloguePackage.Literals.COMPOSANT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getIdentifiant() {
		return identifiant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIdentifiant(String newIdentifiant) {
		String oldIdentifiant = identifiant;
		identifiant = newIdentifiant;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__IDENTIFIANT, oldIdentifiant, identifiant));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(String newType) {
		String oldType = type;
		type = newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__TYPE, oldType, type));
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
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__VALEUR, oldValeur, valeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMateriau() {
		return materiau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMateriau(String newMateriau) {
		String oldMateriau = materiau;
		materiau = newMateriau;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__MATERIAU, oldMateriau, materiau));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Empreinte getEmpreinte() {
		return empreinte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEmpreinte(Empreinte newEmpreinte, NotificationChain msgs) {
		Empreinte oldEmpreinte = empreinte;
		empreinte = newEmpreinte;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__EMPREINTE, oldEmpreinte, newEmpreinte);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEmpreinte(Empreinte newEmpreinte) {
		if (newEmpreinte != empreinte) {
			NotificationChain msgs = null;
			if (empreinte != null)
				msgs = ((InternalEObject)empreinte).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - CataloguePackage.COMPOSANT__EMPREINTE, null, msgs);
			if (newEmpreinte != null)
				msgs = ((InternalEObject)newEmpreinte).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - CataloguePackage.COMPOSANT__EMPREINTE, null, msgs);
			msgs = basicSetEmpreinte(newEmpreinte, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, CataloguePackage.COMPOSANT__EMPREINTE, newEmpreinte, newEmpreinte));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Metadonnee> getMetadonnee() {
		if (metadonnee == null) {
			metadonnee = new EObjectContainmentEList<Metadonnee>(Metadonnee.class, this, CataloguePackage.COMPOSANT__METADONNEE);
		}
		return metadonnee;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Contrainte> getContrainte() {
		if (contrainte == null) {
			contrainte = new EObjectContainmentEList<Contrainte>(Contrainte.class, this, CataloguePackage.COMPOSANT__CONTRAINTE);
		}
		return contrainte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CataloguePackage.COMPOSANT__EMPREINTE:
				return basicSetEmpreinte(null, msgs);
			case CataloguePackage.COMPOSANT__METADONNEE:
				return ((InternalEList<?>)getMetadonnee()).basicRemove(otherEnd, msgs);
			case CataloguePackage.COMPOSANT__CONTRAINTE:
				return ((InternalEList<?>)getContrainte()).basicRemove(otherEnd, msgs);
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
			case CataloguePackage.COMPOSANT__IDENTIFIANT:
				return getIdentifiant();
			case CataloguePackage.COMPOSANT__TYPE:
				return getType();
			case CataloguePackage.COMPOSANT__VALEUR:
				return getValeur();
			case CataloguePackage.COMPOSANT__MATERIAU:
				return getMateriau();
			case CataloguePackage.COMPOSANT__DESCRIPTION:
				return getDescription();
			case CataloguePackage.COMPOSANT__EMPREINTE:
				return getEmpreinte();
			case CataloguePackage.COMPOSANT__METADONNEE:
				return getMetadonnee();
			case CataloguePackage.COMPOSANT__CONTRAINTE:
				return getContrainte();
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
			case CataloguePackage.COMPOSANT__IDENTIFIANT:
				setIdentifiant((String)newValue);
				return;
			case CataloguePackage.COMPOSANT__TYPE:
				setType((String)newValue);
				return;
			case CataloguePackage.COMPOSANT__VALEUR:
				setValeur((String)newValue);
				return;
			case CataloguePackage.COMPOSANT__MATERIAU:
				setMateriau((String)newValue);
				return;
			case CataloguePackage.COMPOSANT__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case CataloguePackage.COMPOSANT__EMPREINTE:
				setEmpreinte((Empreinte)newValue);
				return;
			case CataloguePackage.COMPOSANT__METADONNEE:
				getMetadonnee().clear();
				getMetadonnee().addAll((Collection<? extends Metadonnee>)newValue);
				return;
			case CataloguePackage.COMPOSANT__CONTRAINTE:
				getContrainte().clear();
				getContrainte().addAll((Collection<? extends Contrainte>)newValue);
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
			case CataloguePackage.COMPOSANT__IDENTIFIANT:
				setIdentifiant(IDENTIFIANT_EDEFAULT);
				return;
			case CataloguePackage.COMPOSANT__TYPE:
				setType(TYPE_EDEFAULT);
				return;
			case CataloguePackage.COMPOSANT__VALEUR:
				setValeur(VALEUR_EDEFAULT);
				return;
			case CataloguePackage.COMPOSANT__MATERIAU:
				setMateriau(MATERIAU_EDEFAULT);
				return;
			case CataloguePackage.COMPOSANT__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case CataloguePackage.COMPOSANT__EMPREINTE:
				setEmpreinte((Empreinte)null);
				return;
			case CataloguePackage.COMPOSANT__METADONNEE:
				getMetadonnee().clear();
				return;
			case CataloguePackage.COMPOSANT__CONTRAINTE:
				getContrainte().clear();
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
			case CataloguePackage.COMPOSANT__IDENTIFIANT:
				return IDENTIFIANT_EDEFAULT == null ? identifiant != null : !IDENTIFIANT_EDEFAULT.equals(identifiant);
			case CataloguePackage.COMPOSANT__TYPE:
				return TYPE_EDEFAULT == null ? type != null : !TYPE_EDEFAULT.equals(type);
			case CataloguePackage.COMPOSANT__VALEUR:
				return VALEUR_EDEFAULT == null ? valeur != null : !VALEUR_EDEFAULT.equals(valeur);
			case CataloguePackage.COMPOSANT__MATERIAU:
				return MATERIAU_EDEFAULT == null ? materiau != null : !MATERIAU_EDEFAULT.equals(materiau);
			case CataloguePackage.COMPOSANT__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case CataloguePackage.COMPOSANT__EMPREINTE:
				return empreinte != null;
			case CataloguePackage.COMPOSANT__METADONNEE:
				return metadonnee != null && !metadonnee.isEmpty();
			case CataloguePackage.COMPOSANT__CONTRAINTE:
				return contrainte != null && !contrainte.isEmpty();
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
		result.append(" (identifiant: ");
		result.append(identifiant);
		result.append(", type: ");
		result.append(type);
		result.append(", valeur: ");
		result.append(valeur);
		result.append(", materiau: ");
		result.append(materiau);
		result.append(", description: ");
		result.append(description);
		result.append(')');
		return result.toString();
	}

} //ComposantImpl
