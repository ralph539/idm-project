package layout.validation;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;

import catalogue.Composant;
import catalogue.Contrainte;
import catalogue.Empreinte;
import catalogue.Metadonnee;
import layout.Board;
import layout.ComposantPosition;
import layout.Layer;
import layout.LayerType;
import layout.Layout;
import layout.Piste;
import layout.Point;
import layout.util.LayoutSwitch;
import netlist.Connectable;
import netlist.ComposantInstance;
import netlist.Connexion;
import netlist.Netlist;
import netlist.PortInstance;

public class LayoutValidator extends LayoutSwitch<Boolean> {
	private ValidationResult result;

	private final Set<ComposantInstance> placedComponents = new HashSet<>();
	private final Set<Connexion> routedConnections = new HashSet<>();
	private final Map<Netlist, Set<ComposantInstance>> placedByNetlist = new HashMap<>();
	private final Map<Netlist, Set<Connexion>> routedByNetlist = new HashMap<>();

	public ValidationResult validate(Resource resource) {
		result = new ValidationResult();
		placedComponents.clear();
		routedConnections.clear();
		placedByNetlist.clear();
		routedByNetlist.clear();

		for (EObject object : resource.getContents()) {
			doSwitch(object);
		}

		for (Map.Entry<Netlist, Set<ComposantInstance>> e : placedByNetlist.entrySet()) {
			Netlist netlist = e.getKey();
			Set<ComposantInstance> placed = e.getValue();
			for (ComposantInstance ci : netlist.getElements()) {
				result.recordIfFailed(placed.contains(ci), ci, "Composant présent dans la netlist mais non placé dans le layout");
			}
		}

		for (Map.Entry<Netlist, Set<Connexion>> e : routedByNetlist.entrySet()) {
			Netlist netlist = e.getKey();
			Set<Connexion> routed = e.getValue();
			for (Connexion c : netlist.getConnexions()) {
				result.recordIfFailed(routed.contains(c), c, "Connexion présente dans la netlist mais aucune piste ne la matérialise dans le layout");
			}
		}

		for (Connexion c : routedConnections) {
			ComposantInstance sourceComp = resolveComposant(c.getSource());
			if (sourceComp != null) {
				result.recordIfFailed(placedComponents.contains(sourceComp), c,
						"La piste référence une connexion dont le composant source n'est pas placé dans le layout");
			}
			ComposantInstance targetComp = resolveComposant(c.getTarget());
			if (targetComp != null) {
				result.recordIfFailed(placedComponents.contains(targetComp), c,
						"La piste référence une connexion dont le composant cible n'est pas placé dans le layout");
			}
		}

		return result;
	}

	private static ComposantInstance resolveComposant(Connectable endpoint) {
		return resolveComposant(endpoint, new HashSet<Connectable>());
	}

	private static ComposantInstance resolveComposant(Connectable endpoint, Set<Connectable> visited) {
		if (endpoint == null || endpoint.eIsProxy()) {
			return null;
		}
		if (!visited.add(endpoint)) {
			return null;
		}
		if (endpoint instanceof PortInstance) {
			return ((PortInstance) endpoint).getComposant();
		}
		if (endpoint instanceof Connexion) {
			Connexion c = (Connexion) endpoint;
			ComposantInstance fromSource = resolveComposant(c.getSource(), visited);
			if (fromSource != null) {
				return fromSource;
			}
			return resolveComposant(c.getTarget(), visited);
		}
		return null;
	}

	@Override
	public Boolean caseLayout(Layout object) {
		for (Board b : object.getBoards()) {
			doSwitch(b);
		}
		return null;
	}

	@Override
	public Boolean caseBoard(Board object) {
		int externalCount = 0;
		boolean hasTop = false;
		boolean hasBottom = false;
		Set<String> layerNames = new HashSet<>();

		for (Layer layer : object.getLayers()) {
			String name = layer.getNom();
			if (name != null && !name.isBlank()) {
				result.recordIfFailed(layerNames.add(name), layer, "Nom de couche dupliqué dans la carte : '" + name + "'");
			}

			LayerType type = layer.getType();
			if (type == LayerType.FACE_DESSUS || type == LayerType.FACE_DESSOUS) {
				externalCount++;
				if (type == LayerType.FACE_DESSUS) {
					result.recordIfFailed(!hasTop, layer, "Il ne peut y avoir qu'une seule couche FACE_DESSUS par carte");
					hasTop = true;
				}
				if (type == LayerType.FACE_DESSOUS) {
					result.recordIfFailed(!hasBottom, layer, "Il ne peut y avoir qu'une seule couche FACE_DESSOUS par carte");
					hasBottom = true;
				}
			}

			doSwitch(layer);
		}

		result.recordIfFailed(externalCount <= 2, object, "Une carte ne peut pas avoir plus de 2 couches externes (dessus/dessous)");
		return null;
	}

	@Override
	public Boolean caseLayer(Layer object) {
		if (object.getType() == LayerType.INTERNE) {
			result.recordIfFailed(object.getComposants().isEmpty(), object, "Les couches internes ne doivent pas contenir de composants");
		}

		if (object.getType() == LayerType.FACE_DESSUS || object.getType() == LayerType.FACE_DESSOUS) {
			verifierChevauchements(object);
		}

		for (ComposantPosition cp : object.getComposants()) {
			doSwitch(cp);
		}
		for (Piste p : object.getPistes()) {
			doSwitch(p);
		}
		return null;
	}

	private void verifierChevauchements(Layer layer) {
		List<ComposantPosition> cps = layer.getComposants();
		if (cps == null || cps.size() < 2) {
			return;
		}

		for (int i = 0; i < cps.size(); i++) {
			ComposantPosition a = cps.get(i);
			Rect ra = computeRect(a);
			if (ra == null) {
				continue;
			}
			for (int j = i + 1; j < cps.size(); j++) {
				ComposantPosition b = cps.get(j);
				Rect rb = computeRect(b);
				if (rb == null) {
					continue;
				}
				if (ra.overlaps(rb)) {
					String aName = a.getComposant() != null ? a.getComposant().getNom() : "?";
					String bName = b.getComposant() != null ? b.getComposant().getNom() : "?";
					result.recordError(a, "Chevauchement détecté avec le composant '" + bName + "' sur la même couche");
					result.recordError(b, "Chevauchement détecté avec le composant '" + aName + "' sur la même couche");
				}
			}
		}
	}

	private static Rect computeRect(ComposantPosition cp) {
		if (cp == null || cp.getComposant() == null) {
			return null;
		}
		Composant def;
		try {
			def = cp.getComposant().getDefinition();
		} catch (Exception e) {
			return null;
		}
		if (def == null || def.eIsProxy()) {
			return null;
		}
		Empreinte e = def.getEmpreinte();
		if (e == null) {
			return null;
		}
		double l = e.getLongueur();
		double w = e.getLargeur();
		if (!(l > 0) || !(w > 0)) {
			return null;
		}

		double rot = cp.getRotation();
		double r = Math.abs(rot % 360.0);
		boolean swap = Math.abs(r - 90.0) < 1e-6 || Math.abs(r - 270.0) < 1e-6;
		double dx = swap ? w : l;
		double dy = swap ? l : w;

		double halfX = dx / 2.0;
		double halfY = dy / 2.0;
		return new Rect(cp.getX() - halfX, cp.getX() + halfX, cp.getY() - halfY, cp.getY() + halfY);
	}

	private static final class Rect {
		final double minX;
		final double maxX;
		final double minY;
		final double maxY;

		Rect(double minX, double maxX, double minY, double maxY) {
			this.minX = minX;
			this.maxX = maxX;
			this.minY = minY;
			this.maxY = maxY;
		}

		boolean overlaps(Rect other) {
			return this.minX < other.maxX && this.maxX > other.minX && this.minY < other.maxY && this.maxY > other.minY;
		}

		double distanceTo(Rect other) {
			double dx = 0.0;
			if (this.maxX < other.minX) {
				dx = other.minX - this.maxX;
			} else if (other.maxX < this.minX) {
				dx = this.minX - other.maxX;
			}
			double dy = 0.0;
			if (this.maxY < other.minY) {
				dy = other.minY - this.maxY;
			} else if (other.maxY < this.minY) {
				dy = this.minY - other.maxY;
			}
			return Math.hypot(dx, dy);
		}
	}

	@Override
	public Boolean caseComposantPosition(ComposantPosition object) {
		ComposantInstance ci = object.getComposant();
		result.recordIfFailed(ci != null, object, "Un ComposantPosition doit référencer un ComposantInstance (netlist)");
		if (ci != null) {
			result.recordIfFailed(!ci.eIsProxy(), object, "La référence vers le ComposantInstance (netlist) n'est pas résolue (proxy)");
			result.recordIfFailed(placedComponents.add(ci), object, "Le même composant netlist est placé plusieurs fois dans le layout");

			Netlist netlist = findRootNetlist(ci);
			if (netlist != null) {
				placedByNetlist.computeIfAbsent(netlist, k -> new HashSet<>()).add(ci);
			}

			evaluerContraintesCatalogue(object);
		}
		return null;
	}

	@Override
	public Boolean casePiste(Piste object) {
		Connexion connexion = object.getConnexion();
		result.recordIfFailed(connexion != null, object, "Une piste doit référencer une Connexion (netlist)");
		if (connexion != null) {
			result.recordIfFailed(!connexion.eIsProxy(), object, "La référence vers la Connexion (netlist) n'est pas résolue (proxy)");
			result.recordIfFailed(routedConnections.add(connexion), object, "La même connexion est utilisé par plusieurs pistes");

			Netlist netlist = findRootNetlist(connexion);
			if (netlist != null) {
				routedByNetlist.computeIfAbsent(netlist, k -> new HashSet<>()).add(connexion);
			}
		}

		List<Point> pts = object.getPoints();
		result.recordIfFailed(pts != null && pts.size() >= 2, object, "Une piste doit avoir au moins 2 points");
		if (pts != null && pts.size() >= 2) {
			for (int i = 1; i < pts.size(); i++) {
				Point prev = pts.get(i - 1);
				Point curr = pts.get(i);
				boolean same = prev.getX() == curr.getX() && prev.getY() == curr.getY();
				result.recordIfFailed(!same, object, "Deux points consécutifs de la piste sont identiques (segment nul)");
			}
		}

		return null;
	}

	@Override
	public Boolean defaultCase(EObject object) {
		return null;
	}

	private void evaluerContraintesCatalogue(ComposantPosition cp) {
		if (cp == null || cp.getComposant() == null || cp.getComposant().eIsProxy()) {
			return;
		}

		Composant def;
		try {
			def = cp.getComposant().getDefinition();
		} catch (Exception e) {
			return;
		}
		if (def == null || def.eIsProxy()) {
			return;
		}

		List<Contrainte> contraintes = def.getContrainte();
		if (contraintes == null || contraintes.isEmpty()) {
			return;
		}

		Layer layer = cp.eContainer() instanceof Layer l ? l : null;
		Netlist netlist = findRootNetlist(cp.getComposant());
		ConstraintContext ctx = new ConstraintContext(cp, layer, netlist);

		for (Contrainte c : contraintes) {
			if (c == null) {
				continue;
			}
			String expr = c.getExpression();
			if (expr == null || expr.isBlank()) {
				result.recordError(cp, "Contrainte '" + safe(c.getNom()) + "' sans expression (non évaluée)");
				continue;
			}
			try {
				ConstraintExpression parsed = new ConstraintParser(expr).parseExpression();
				ConstraintEvaluation eval = parsed.evaluate(ctx);
				if (!eval.ok) {
					String reason = (eval.reason != null && !eval.reason.isBlank()) ? (": " + eval.reason) : "";
					result.recordError(cp, "Contrainte non respectée '" + safe(c.getNom()) + "' (" + c.getType() + ") -> " + expr + reason);
				}
			} catch (RuntimeException ex) {
				result.recordError(cp, "Expression de contrainte invalide '" + safe(c.getNom()) + "' -> " + expr + " (" + ex.getMessage() + ")");
			}
		}
	}

	private static String safe(String s) {
		return (s == null || s.isBlank()) ? "(sans nom)" : s;
	}

	private record ConstraintContext(ComposantPosition cp, Layer layer, Netlist netlist) {}

	private static final class ConstraintEvaluation {
		final boolean ok;
		final String reason;

		private ConstraintEvaluation(boolean ok, String reason) {
			this.ok = ok;
			this.reason = reason;
		}

		static ConstraintEvaluation ok() {
			return new ConstraintEvaluation(true, null);
		}

		static ConstraintEvaluation fail(String reason) {
			return new ConstraintEvaluation(false, reason);
		}
	}

	private interface ConstraintExpression {
		ConstraintEvaluation evaluate(ConstraintContext ctx);
	}

	private static final class AndExpr implements ConstraintExpression {
		private final ConstraintExpression left;
		private final ConstraintExpression right;

		AndExpr(ConstraintExpression left, ConstraintExpression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			ConstraintEvaluation l = left.evaluate(ctx);
			if (!l.ok) {
				return l;
			}
			return right.evaluate(ctx);
		}
	}

	private static final class OrExpr implements ConstraintExpression {
		private final ConstraintExpression left;
		private final ConstraintExpression right;

		OrExpr(ConstraintExpression left, ConstraintExpression right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			ConstraintEvaluation l = left.evaluate(ctx);
			if (l.ok) {
				return l;
			}
			ConstraintEvaluation r = right.evaluate(ctx);
			return r.ok ? r : ConstraintEvaluation.fail("aucune des alternatives n'est satisfaite");
		}
	}

	private static final class NotExpr implements ConstraintExpression {
		private final ConstraintExpression inner;

		NotExpr(ConstraintExpression inner) {
			this.inner = inner;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			ConstraintEvaluation ev = inner.evaluate(ctx);
			return ev.ok ? ConstraintEvaluation.fail("NOT(...) est faux") : ConstraintEvaluation.ok();
		}
	}

	private static final class AtomExpr implements ConstraintExpression {
		private final Atom atom;

		AtomExpr(Atom atom) {
			this.atom = atom;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			return atom.evaluate(ctx);
		}
	}

	private interface Atom {
		ConstraintEvaluation evaluate(ConstraintContext ctx);
	}

	private static final class LayerAtom implements Atom {
		private final LayerType expected;

		LayerAtom(LayerType expected) {
			this.expected = expected;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			if (ctx.layer == null) {
				return ConstraintEvaluation.fail("couche inconnue");
			}
			return ctx.layer.getType() == expected ? ConstraintEvaluation.ok()
					: ConstraintEvaluation.fail("couche=" + ctx.layer.getType() + ", attendu=" + expected);
		}
	}

	private static final class RedundancyAtom implements Atom {
		private final int minCount;

		RedundancyAtom(int minCount) {
			this.minCount = minCount;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			if (ctx.netlist == null || ctx.cp == null || ctx.cp.getComposant() == null) {
				return ConstraintEvaluation.fail("netlist introuvable pour vérifier la redondance");
			}
			Composant def;
			try {
				def = ctx.cp.getComposant().getDefinition();
			} catch (Exception e) {
				return ConstraintEvaluation.fail("définition catalogue absente");
			}
			if (def == null || def.eIsProxy()) {
				return ConstraintEvaluation.fail("définition catalogue absente/proxy");
			}
			long count = ctx.netlist.getElements().stream()
					.filter(Objects::nonNull)
					.filter(ci -> {
						try {
							return ci.getDefinition() == def;
						} catch (Exception e) {
							return false;
						}
					})
					.count();
			return count >= minCount ? ConstraintEvaluation.ok()
					: ConstraintEvaluation.fail("redondance insuffisante: " + count + " < " + minCount);
		}
	}

	private static final class MinDistanceAtom implements Atom {
		private final double minDistance;

		MinDistanceAtom(double minDistance) {
			this.minDistance = minDistance;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			if (ctx.layer == null) {
				return ConstraintEvaluation.fail("couche inconnue pour calculer les distances");
			}
			Rect self = computeRect(ctx.cp);
			if (self == null) {
				return ConstraintEvaluation.fail("empreinte invalide pour calculer l'encombrement");
			}
			double best = Double.POSITIVE_INFINITY;
			for (ComposantPosition other : ctx.layer.getComposants()) {
				if (other == null || other == ctx.cp) {
					continue;
				}
				Rect r = computeRect(other);
				if (r == null) {
					continue;
				}
				best = Math.min(best, self.distanceTo(r));
			}
			if (Double.isInfinite(best)) {
				return ConstraintEvaluation.ok();
			}
			return best >= minDistance ? ConstraintEvaluation.ok()
					: ConstraintEvaluation.fail("distance min=" + best + " < " + minDistance);
		}
	}

	private static final class MinDistanceToMetaAtom implements Atom {
		private final String key;
		private final String value;
		private final double minDistance;

		MinDistanceToMetaAtom(String key, String value, double minDistance) {
			this.key = key;
			this.value = value;
			this.minDistance = minDistance;
		}

		@Override
		public ConstraintEvaluation evaluate(ConstraintContext ctx) {
			if (ctx.layer == null) {
				return ConstraintEvaluation.fail("couche inconnue pour calculer les distances");
			}
			Rect self = computeRect(ctx.cp);
			if (self == null) {
				return ConstraintEvaluation.fail("empreinte invalide pour calculer l'encombrement");
			}

			double best = Double.POSITIVE_INFINITY;
			for (ComposantPosition other : ctx.layer.getComposants()) {
				if (other == null || other == ctx.cp || other.getComposant() == null) {
					continue;
				}
				Composant def;
				try {
					def = other.getComposant().getDefinition();
				} catch (Exception e) {
					continue;
				}
				if (def == null || def.eIsProxy() || !hasMetadata(def, key, value)) {
					continue;
				}
				Rect r = computeRect(other);
				if (r == null) {
					continue;
				}
				best = Math.min(best, self.distanceTo(r));
			}

			if (Double.isInfinite(best)) {
				return ConstraintEvaluation.fail("aucun composant cible avec meta(" + key + "=" + value + ")");
			}
			return best >= minDistance ? ConstraintEvaluation.ok()
					: ConstraintEvaluation.fail("distance min=" + best + " < " + minDistance);
		}
	}

	private static boolean hasMetadata(Composant def, String key, String value) {
		if (def == null || def.getMetadonnee() == null) {
			return false;
		}
		String k = key == null ? "" : key.toLowerCase(Locale.ROOT);
		String v = value == null ? "" : value.toLowerCase(Locale.ROOT);
		for (Metadonnee m : def.getMetadonnee()) {
			if (m == null || m.getCle() == null || m.getValeur() == null) {
				continue;
			}
			if (m.getCle().toLowerCase(Locale.ROOT).equals(k) && m.getValeur().toLowerCase(Locale.ROOT).equals(v)) {
				return true;
			}
		}
		return false;
	}

	private static final class ConstraintParser {
		private final String input;
		private int pos;

		ConstraintParser(String input) {
			this.input = input;
		}

		ConstraintExpression parseExpression() {
			ConstraintExpression e = parseOr();
			skipWs();
			if (pos != input.length()) {
				throw new IllegalArgumentException("caractères inattendus à la fin");
			}
			return e;
		}

		private ConstraintExpression parseOr() {
			ConstraintExpression left = parseAnd();
			while (true) {
				skipWs();
				if (matchKeyword("or") || match("||")) {
					ConstraintExpression right = parseAnd();
					left = new OrExpr(left, right);
					continue;
				}
				return left;
			}
		}

		private ConstraintExpression parseAnd() {
			ConstraintExpression left = parseNot();
			while (true) {
				skipWs();
				if (matchKeyword("and") || match("&&")) {
					ConstraintExpression right = parseNot();
					left = new AndExpr(left, right);
					continue;
				}
				return left;
			}
		}

		private ConstraintExpression parseNot() {
			skipWs();
			if (matchKeyword("not") || match("!")) {
				return new NotExpr(parseNot());
			}
			return parsePrimary();
		}

		private ConstraintExpression parsePrimary() {
			skipWs();
			if (match("(")) {
				ConstraintExpression inner = parseOr();
				skipWs();
				if (!match(")")) {
					throw new IllegalArgumentException("parenthèse fermante manquante");
				}
				return inner;
			}
			return new AtomExpr(parseAtom());
		}

		private Atom parseAtom() {
			skipWs();
			String ident = parseIdentifier();
			String id = ident.toLowerCase(Locale.ROOT);

			skipWs();
			if (id.equals("layer")) {
				expect("=");
				String val = parseIdentifier();
				LayerType t;
				try {
					t = LayerType.valueOf(val);
				} catch (Exception e) {
					throw new IllegalArgumentException("type de couche inconnu: " + val);
				}
				return new LayerAtom(t);
			}

			if (id.equals("redundancy") || id.equals("redondance")) {
				expect(">=");
				int n = (int) parseNumber();
				return new RedundancyAtom(n);
			}

			if (id.equals("mindistance") || id.equals("mindist")) {
				expect(">=");
				double d = parseNumber();
				return new MinDistanceAtom(d);
			}

			if (id.equals("mindistancetometa") || id.equals("mindisttometa")) {
				expect("(");
				String key = parseIdentifier();
				expect("=");
				String value = parseIdentifier();
				expect(")");
				expect(">=");
				double d = parseNumber();
				return new MinDistanceToMetaAtom(key, value, d);
			}

			if (id.equals("true") || id.equals("always")) {
				return ctx -> ConstraintEvaluation.ok();
			}
			if (id.equals("false") || id.equals("never")) {
				return ctx -> ConstraintEvaluation.fail("FALSE");
			}

			throw new IllegalArgumentException("atome inconnu: " + ident);
		}

		private void skipWs() {
			while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) {
				pos++;
			}
		}

		private boolean match(String s) {
			skipWs();
			if (input.regionMatches(pos, s, 0, s.length())) {
				pos += s.length();
				return true;
			}
			return false;
		}

		private boolean matchKeyword(String kw) {
			skipWs();
			int start = pos;
			if (!input.regionMatches(true, pos, kw, 0, kw.length())) {
				return false;
			}
			pos += kw.length();
			if (pos < input.length() && (Character.isLetterOrDigit(input.charAt(pos)) || input.charAt(pos) == '_')) {
				pos = start;
				return false;
			}
			return true;
		}

		private void expect(String s) {
			skipWs();
			if (!match(s)) {
				throw new IllegalArgumentException("attendu '" + s + "'");
			}
		}

		private String parseIdentifier() {
			skipWs();
			int start = pos;
			while (pos < input.length()) {
				char c = input.charAt(pos);
				boolean ok = Character.isLetterOrDigit(c) || c == '_' || c == '-' || c == ':';
				if (!ok) {
					break;
				}
				pos++;
			}
			if (start == pos) {
				throw new IllegalArgumentException("identifiant attendu");
			}
			return input.substring(start, pos);
		}

		private double parseNumber() {
			skipWs();
			int start = pos;
			boolean dotSeen = false;
			while (pos < input.length()) {
				char c = input.charAt(pos);
				if (Character.isDigit(c)) {
					pos++;
					continue;
				}
				if (c == '.' && !dotSeen) {
					dotSeen = true;
					pos++;
					continue;
				}
				break;
			}
			if (start == pos) {
				throw new IllegalArgumentException("nombre attendu");
			}
			return Double.parseDouble(input.substring(start, pos));
		}
	}

	private static Netlist findRootNetlist(EObject object) {
		EObject current = object;
		while (current != null) {
			if (current instanceof Netlist n) {
				return n;
			}
			current = current.eContainer();
		}
		return null;
	}
}
