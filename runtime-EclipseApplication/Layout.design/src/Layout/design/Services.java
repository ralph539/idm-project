package Layout.design;

public class Services {
	public Object identity(Object self) {
		return self;
	}

	/**
	 * Apply the semantic (x,y) to the graphical view location.
	 *
	 * Works when elementView is a GMF Notation View (has getLayoutConstraint()).
	 */
	public Object applyXYToView(Object self, Object elementView) {
		if (self == null || elementView == null) return self;
		int x = (int) Math.round(getDouble(self, "getX"));
		int y = (int) Math.round(getDouble(self, "getY"));
		Object layout = getRef(elementView, "getLayoutConstraint");
		if (layout == null) {
			// Some views store constraint under a different accessor
			layout = getRef(elementView, "getConstraint");
		}
		setInt(layout, "setX", x);
		setInt(layout, "setY", y);
		return self;
	}

	/**
	 * Read the graphical view location and store it into semantic (x,y).
	 */
	public Object applyViewToXY(Object self, Object elementView) {
		if (self == null || elementView == null) return self;
		Object layout = getRef(elementView, "getLayoutConstraint");
		if (layout == null) {
			layout = getRef(elementView, "getConstraint");
		}
		int x = getInt(layout, "getX");
		int y = getInt(layout, "getY");
		setDouble(self, "setX", x);
		setDouble(self, "setY", y);
		return self;
	}

	public int footprintNodeSize(Object self) {
		Object empreinte = getEmpreinte(self);
		if (empreinte == null) return 5;
		double longueur = getDouble(empreinte, "getLongueur");
		double largeur = getDouble(empreinte, "getLargeur");
		double max = Math.max(longueur, largeur);
		// Scale down to keep diagram readable: 10.0mm -> size 5
		int size = (int) Math.round(max / 2.0d);
		return Math.max(2, size);
	}

	public String composantPositionLabel(Object self) {
		String nom = "?";
		Object instance = getRef(self, "getComposant");
		String instanceNom = getString(instance, "getNom");
		if (instanceNom != null && !instanceNom.isBlank()) nom = instanceNom;
		double x = getDouble(self, "getX");
		double y = getDouble(self, "getY");
		return nom + " (" + fmt(x) + "," + fmt(y) + ")";
	}

	public String composantPositionTooltip(Object self) {
		Object instance = getRef(self, "getComposant");
		Object definition = getRef(instance, "getDefinition");
		Object empreinte = getEmpreinte(self);
		String nom = coalesce(getString(instance, "getNom"), "?");
		String def = coalesce(getString(definition, "getIdentifiant"), "");
		double x = getDouble(self, "getX");
		double y = getDouble(self, "getY");
		String empreinteStr = (empreinte == null)
				? "(empreinte inconnue)"
				: (String.valueOf(getRef(empreinte, "getForme")) + " " + fmt(getDouble(empreinte, "getLongueur")) + "x" + fmt(getDouble(empreinte, "getLargeur")));
		return "Composant: " + nom
				+ (def.isEmpty() ? "" : "\nDéfinition: " + def)
				+ "\nPosition: (" + fmt(x) + "," + fmt(y) + ")"
				+ "\nEmpreinte: " + empreinteStr;
	}

	private static Object getEmpreinte(Object self) {
		Object instance = getRef(self, "getComposant");
		Object definition = getRef(instance, "getDefinition");
		return getRef(definition, "getEmpreinte");
	}

	private static Object getRef(Object target, String methodName) {
		if (target == null) return null;
		try {
			return target.getClass().getMethod(methodName).invoke(target);
		} catch (ReflectiveOperationException e) {
			return null;
		}
	}

	private static int getInt(Object target, String methodName) {
		Object value = getRef(target, methodName);
		if (value instanceof Number) return ((Number) value).intValue();
		return 0;
	}

	private static void setInt(Object target, String methodName, int value) {
		if (target == null) return;
		try {
			target.getClass().getMethod(methodName, int.class).invoke(target, value);
		} catch (ReflectiveOperationException e) {
			// ignore
		}
	}

	private static void setDouble(Object target, String methodName, double value) {
		if (target == null) return;
		try {
			target.getClass().getMethod(methodName, double.class).invoke(target, value);
		} catch (ReflectiveOperationException e) {
			// ignore
		}
	}

	private static String getString(Object target, String methodName) {
		Object value = getRef(target, methodName);
		return (value instanceof String) ? (String) value : null;
	}

	private static double getDouble(Object target, String methodName) {
		Object value = getRef(target, methodName);
		if (value instanceof Number) return ((Number) value).doubleValue();
		return 0.0d;
	}

	private static String coalesce(String value, String fallback) {
		return (value == null) ? fallback : value;
	}

	private static String fmt(double value) {
		// Keep it simple and stable (avoid locale issues)
		if (Double.isNaN(value) || Double.isInfinite(value)) {
			return "0";
		}
		double rounded = Math.round(value * 100.0d) / 100.0d;
		if (rounded == (long) rounded) {
			return Long.toString((long) rounded);
		}
		return Double.toString(rounded);
	}
}
