/**
 */
package layout;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Layer Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see layout.LayoutPackage#getLayerType()
 * @model
 * @generated
 */
public enum LayerType implements Enumerator {
	/**
	 * The '<em><b>FACE DESSUS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FACE_DESSUS_VALUE
	 * @generated
	 * @ordered
	 */
	FACE_DESSUS(0, "FACE_DESSUS", "FACE_DESSUS"),

	/**
	 * The '<em><b>FACE DESSOUS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FACE_DESSOUS_VALUE
	 * @generated
	 * @ordered
	 */
	FACE_DESSOUS(1, "FACE_DESSOUS", "FACE_DESSOUS"),

	/**
	 * The '<em><b>INTERNE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTERNE_VALUE
	 * @generated
	 * @ordered
	 */
	INTERNE(2, "INTERNE", "INTERNE");

	/**
	 * The '<em><b>FACE DESSUS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FACE_DESSUS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int FACE_DESSUS_VALUE = 0;

	/**
	 * The '<em><b>FACE DESSOUS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FACE_DESSOUS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int FACE_DESSOUS_VALUE = 1;

	/**
	 * The '<em><b>INTERNE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INTERNE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int INTERNE_VALUE = 2;

	/**
	 * An array of all the '<em><b>Layer Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final LayerType[] VALUES_ARRAY =
		new LayerType[] {
			FACE_DESSUS,
			FACE_DESSOUS,
			INTERNE,
		};

	/**
	 * A public read-only list of all the '<em><b>Layer Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<LayerType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Layer Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static LayerType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			LayerType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Layer Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static LayerType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			LayerType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Layer Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static LayerType get(int value) {
		switch (value) {
			case FACE_DESSUS_VALUE: return FACE_DESSUS;
			case FACE_DESSOUS_VALUE: return FACE_DESSOUS;
			case INTERNE_VALUE: return INTERNE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private LayerType(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //LayerType
