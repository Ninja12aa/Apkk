package p107gc;

import android.support.v4.media.session.c;
import java.net.URI;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2847y3 extends G1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Set<String> f28521o;

    /* JADX INFO: renamed from: gc.y3$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2800q3 f28522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public B1 f28523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f28524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashSet f28525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public URI f28526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public AbstractC2722d3 f28527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public URI f28528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Deprecated
        public b5 f28529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public b5 f28530i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public LinkedList f28531j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f28532k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public HashMap f28533l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public b5 f28534m;

        public a(C2800q3 c2800q3) {
            if (c2800q3.f27867a.equals(M.f27866b.f27867a)) {
                throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
            }
            this.f28522a = c2800q3;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("jku");
        hashSet.add("jwk");
        hashSet.add("x5u");
        hashSet.add("x5t");
        hashSet.add("x5t#S256");
        hashSet.add("x5c");
        hashSet.add("kid");
        hashSet.add("typ");
        hashSet.add("cty");
        hashSet.add("crit");
        f28521o = Collections.unmodifiableSet(hashSet);
    }

    public C2847y3(C2800q3 c2800q3, B1 b10, String str, Set<String> set, URI uri, AbstractC2722d3 abstractC2722d3, URI uri2, b5 b5Var, b5 b5Var2, List<Q4> list, String str2, Map<String, Object> map, b5 b5Var3) {
        super(c2800q3, b10, str, set, uri, abstractC2722d3, uri2, b5Var, b5Var2, list, str2, map, b5Var3);
        if (c2800q3.f27867a.equals(M.f27866b.f27867a)) {
            throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
        }
    }

    public static C2847y3 c(b5 b5Var) throws ParseException {
        N1 n1E = C2813t.e(new String(b5Var.a(), C2760k.f28305a));
        M mA = J.a(n1E);
        if (!(mA instanceof C2800q3)) {
            throw new ParseException("The algorithm \"alg\" header parameter must be for signatures", 0);
        }
        a aVar = new a((C2800q3) mA);
        aVar.f28534m = b5Var;
        for (String str : n1E.keySet()) {
            if (!"alg".equals(str)) {
                if ("typ".equals(str)) {
                    aVar.f28523b = new B1((String) C2813t.i(n1E, str, String.class));
                } else if ("cty".equals(str)) {
                    aVar.f28524c = (String) C2813t.i(n1E, str, String.class);
                } else if ("crit".equals(str)) {
                    aVar.f28525d = new HashSet(C2813t.p(n1E, str));
                } else if ("jku".equals(str)) {
                    aVar.f28526e = C2813t.q(n1E, str);
                } else if ("jwk".equals(str)) {
                    aVar.f28527f = AbstractC2722d3.a((N1) C2813t.i(n1E, str, N1.class));
                } else if ("x5u".equals(str)) {
                    aVar.f28528g = C2813t.q(n1E, str);
                } else if ("x5t".equals(str)) {
                    aVar.f28529h = new b5((String) C2813t.i(n1E, str, String.class));
                } else if ("x5t#S256".equals(str)) {
                    aVar.f28530i = new b5((String) C2813t.i(n1E, str, String.class));
                } else if ("x5c".equals(str)) {
                    aVar.f28531j = C2852z2.i((H1) C2813t.i(n1E, str, H1.class));
                } else if ("kid".equals(str)) {
                    aVar.f28532k = (String) C2813t.i(n1E, str, String.class);
                } else {
                    Object obj = n1E.get(str);
                    if (f28521o.contains(str)) {
                        throw new IllegalArgumentException(c.k("The parameter name \"", str, "\" matches a registered name"));
                    }
                    if (aVar.f28533l == null) {
                        aVar.f28533l = new HashMap();
                    }
                    aVar.f28533l.put(str, obj);
                }
            }
        }
        return new C2847y3(aVar.f28522a, aVar.f28523b, aVar.f28524c, aVar.f28525d, aVar.f28526e, aVar.f28527f, aVar.f28528g, aVar.f28529h, aVar.f28530i, aVar.f28531j, aVar.f28532k, aVar.f28533l, aVar.f28534m);
    }
}
