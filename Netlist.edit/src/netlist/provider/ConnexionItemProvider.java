/**
 */
package netlist.provider;


import java.util.Collection;
import java.util.List;

import netlist.Connectable;
import netlist.Connexion;
import netlist.NetlistPackage;
import netlist.PortInstance;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import com.sun.jdi.connect.spi.Connection;

/**
 * This is the item provider adapter for a {@link netlist.Connexion} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ConnexionItemProvider 
	extends ConnectableItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ConnexionItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * Compatibility constructor (some runtimes may have been compiled against a more specific
	 * factory type). Delegates to {@link #ConnexionItemProvider(AdapterFactory)}.
	 */
	public ConnexionItemProvider(NetlistItemProviderAdapterFactory adapterFactory) {
		this((AdapterFactory) adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addNomPropertyDescriptor(object);
			addSourcePropertyDescriptor(object);
			addTargetPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Nom feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addNomPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Connexion_nom_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Connexion_nom_feature", "_UI_Connexion_type"),
				 NetlistPackage.Literals.CONNEXION__NOM,
				 true,
				 false,
				 false,
				 ItemPropertyDescriptor.GENERIC_VALUE_IMAGE,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Source feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addSourcePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Connexion_source_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Connexion_source_feature", "_UI_Connexion_type"),
				 NetlistPackage.Literals.CONNEXION__SOURCE,
				 true,
				 false,
				 true,
				 null,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Target feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addTargetPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Connexion_target_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Connexion_target_feature", "_UI_Connexion_type"),
				 NetlistPackage.Literals.CONNEXION__TARGET,
				 true,
				 false,
				 true,
				 null,
				 null,
				 null));
	}

	/**
	 * This returns Connexion.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/Connexion"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getText(Object object) {
		Connexion connexion = (Connexion) object;
		
		// 1. Récupération des extrémités (qui sont des Connectable)
		Connectable source = connexion.getSource();
		Connectable target = connexion.getTarget();
		
		// 2. Calcul du nom de la Source
		String nomSource = "?";
		if (source instanceof PortInstance) {
			// Si c'est un Port, on veut le nom de son COMPOSANT
			PortInstance port = (PortInstance) source;
			if (port.getComposant() != null && port.getComposant().getNom() != null) {
				nomSource = connexion.getNom() + " : " + port.getComposant().getNom();
			}
		} else if (source instanceof Connexion) {
			// Si c'est une Connexion, on veut son nom de FIL
			String nomFil = "(cnx " + ((Connexion) source).getNom()+ ")";
			if (nomFil != null) {
				nomSource = connexion.getNom() + " : " + nomFil; // Ex: "Net_A"
			}
		}

		// 3. Calcul du nom de la Cible (même logique)
		String nomCible = "?";
		if (target instanceof PortInstance) {
			PortInstance port = (PortInstance) target;
			if (port.getComposant() != null && port.getComposant().getNom() != null) {
				nomCible = port.getComposant().getNom();
			}
		} else if (target instanceof Connexion) {
			String nomFil = "(cnx " + ((Connexion) target).getNom()+ ")";
			if (nomFil != null) {
				nomCible = nomFil;
			}
		}

		// 4. On retourne la chaine formatée
		// Résultat : "C1 --> C2" ou "C1 --> Net_X"
		return "Connexion " + nomSource + " --> " + nomCible;
	}

	private String computeLabelFromPorts(Connexion connexion) {
		if (connexion == null) {
			return null;
		}
		
		// 1. On utilise le type parent 'Connectable'
		Connectable source = connexion.getSource();
		Connectable target = connexion.getTarget();

		if (source == null || target == null) {
			return null;
		}

		// 2. On calcule le nom de la Source (selon si c'est un Port ou un Fil)
		String sourceLabel = getConnectableLabel(source);
		
		// 3. On calcule le nom de la Cible
		String targetLabel = getConnectableLabel(target);

		return "Net_" + sourceLabel + "_to_" + targetLabel;
	}

	// Petite fonction utilitaire pour gérer le polymorphisme
	private String getConnectableLabel(Connectable c) {
		if (c instanceof PortInstance) {
			// C'est un Port : on garde votre logique (Composant.Port)
			PortInstance p = (PortInstance) c;
			String compName = (p.getComposant() != null && p.getComposant().getNom() != null) ? p.getComposant().getNom() : "?";
			String portName = (p.getNom() != null) ? p.getNom() : "?";
			return compName + "." + portName;
		} else if (c instanceof Connexion) {
			// C'est une Connexion (un fil) : on prend juste son nom
			Connexion con = (Connexion) c;
			return (con.getNom() != null) ? con.getNom() : "Wire";
		}
		return "?";
	}


	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(Connexion.class)) {
			case NetlistPackage.CONNEXION__NOM:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
				return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);
	}

}
