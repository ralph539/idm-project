/**
 */
package catalogue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Type Contrainte</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see catalogue.CataloguePackage#getTypeContrainte()
 * @model
 * @generated
 */
public enum TypeContrainte implements Enumerator {
	/**
	 * The '<em><b>GEOMETRIQUE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GEOMETRIQUE_VALUE
	 * @generated
	 * @ordered
	 */
	GEOMETRIQUE(0, "GEOMETRIQUE", "GEOMETRIQUE"),

	/**
	 * The '<em><b>REDONDANCE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #REDONDANCE_VALUE
	 * @generated
	 * @ordered
	 */
	REDONDANCE(1, "REDONDANCE", "REDONDANCE"),

	/**
	 * The '<em><b>EXTERNE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXTERNE_VALUE
	 * @generated
	 * @ordered
	 */
	EXTERNE(2, "EXTERNE", "EXTERNE"),

	/**
	 * The '<em><b>METADONNE CARTE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #METADONNE_CARTE_VALUE
	 * @generated
	 * @ordered
	 */
	METADONNE_CARTE(3, "METADONNE_CARTE", "METADONNE_CARTE");

	/**
	 * The '<em><b>GEOMETRIQUE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GEOMETRIQUE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int GEOMETRIQUE_VALUE = 0;

	/**
	 * The '<em><b>REDONDANCE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #REDONDANCE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int REDONDANCE_VALUE = 1;

	/**
	 * The '<em><b>EXTERNE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXTERNE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int EXTERNE_VALUE = 2;

	/**
	 * The '<em><b>METADONNE CARTE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #METADONNE_CARTE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int METADONNE_CARTE_VALUE = 3;

	/**
	 * An array of all the '<em><b>Type Contrainte</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final TypeContrainte[] VALUES_ARRAY =
		new TypeContrainte[] {
			GEOMETRIQUE,
			REDONDANCE,
			EXTERNE,
			METADONNE_CARTE,
		};

	/**
	 * A public read-only list of all the '<em><b>Type Contrainte</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<TypeContrainte> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Type Contrainte</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeContrainte get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TypeContrainte result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Type Contrainte</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeContrainte getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TypeContrainte result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Type Contrainte</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeContrainte get(int value) {
		switch (value) {
			case GEOMETRIQUE_VALUE: return GEOMETRIQUE;
			case REDONDANCE_VALUE: return REDONDANCE;
			case EXTERNE_VALUE: return EXTERNE;
			case METADONNE_CARTE_VALUE: return METADONNE_CARTE;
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
	private TypeContrainte(int value, String name, String literal) {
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
	
} //TypeContrainte
