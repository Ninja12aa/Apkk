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

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class J2 extends G1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Set<String> f27779x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2841x3 f27780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AbstractC2722d3 f27781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final T1 f27782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b5 f27783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b5 f27784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b5 f27785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f27786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b5 f27787v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b5 f27788w;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2757j2 f27789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2841x3 f27790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public B1 f27791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f27792d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public HashSet f27793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public URI f27794f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AbstractC2722d3 f27795g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public URI f27796h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public b5 f27797i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public b5 f27798j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public LinkedList f27799k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f27800l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public AbstractC2722d3 f27801m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public T1 f27802n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public b5 f27803o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b5 f27804p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public b5 f27805q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f27806r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public b5 f27807s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public b5 f27808t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public HashMap f27809u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public b5 f27810v;

        public a(C2757j2 c2757j2, C2841x3 c2841x3) {
            if (c2757j2.f27867a.equals(M.f27866b.f27867a)) {
                throw new IllegalArgumentException("The JWE algorithm \"alg\" cannot be \"none\"");
            }
            this.f27789a = c2757j2;
            if (c2841x3 == null) {
                throw new IllegalArgumentException("The encryption method \"enc\" parameter must not be null");
            }
            this.f27790b = c2841x3;
        }

        public final J2 a() {
            return new J2(this.f27789a, this.f27790b, this.f27791c, this.f27792d, this.f27793e, this.f27794f, this.f27795g, this.f27796h, this.f27797i, this.f27798j, this.f27799k, this.f27800l, this.f27801m, this.f27802n, this.f27803o, this.f27804p, this.f27805q, this.f27806r, this.f27807s, this.f27808t, this.f27809u, this.f27810v);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("enc");
        hashSet.add("epk");
        hashSet.add("zip");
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
        hashSet.add("apu");
        hashSet.add("apv");
        hashSet.add("p2s");
        hashSet.add("p2c");
        hashSet.add("iv");
        hashSet.add("authTag");
        f27779x = Collections.unmodifiableSet(hashSet);
    }

    public J2(M m10, C2841x3 c2841x3, B1 b10, String str, Set<String> set, URI uri, AbstractC2722d3 abstractC2722d3, URI uri2, b5 b5Var, b5 b5Var2, List<Q4> list, String str2, AbstractC2722d3 abstractC2722d4, T1 t10, b5 b5Var3, b5 b5Var4, b5 b5Var5, int i10, b5 b5Var6, b5 b5Var7, Map<String, Object> map, b5 b5Var8) {
        super(m10, b10, str, set, uri, abstractC2722d3, uri2, b5Var, b5Var2, list, str2, map, b5Var8);
        if (m10.f27867a.equals(M.f27866b.f27867a)) {
            throw new IllegalArgumentException("The JWE algorithm cannot be \"none\"");
        }
        if (c2841x3 == null) {
            throw new IllegalArgumentException("The encryption method \"enc\" parameter must not be null");
        }
        if (abstractC2722d4 != null && abstractC2722d4.d()) {
            throw new IllegalArgumentException("Ephemeral public key should not be a private key");
        }
        this.f27780o = c2841x3;
        this.f27781p = abstractC2722d4;
        this.f27782q = t10;
        this.f27783r = b5Var3;
        this.f27784s = b5Var4;
        this.f27785t = b5Var5;
        this.f27786u = i10;
        this.f27787v = b5Var6;
        this.f27788w = b5Var7;
    }

    public static J2 c(b5 b5Var) throws ParseException {
        N1 n1E = C2813t.e(new String(b5Var.a(), C2760k.f28305a));
        M mA = J.a(n1E);
        if (!(mA instanceof C2757j2)) {
            throw new ParseException("The algorithm \"alg\" header parameter must be for encryption", 0);
        }
        String str = (String) C2813t.i(n1E, "enc", String.class);
        C2841x3 c2841x3 = C2841x3.f28504d;
        if (!str.equals(c2841x3.f27867a)) {
            c2841x3 = C2841x3.f28505e;
            if (!str.equals(c2841x3.f27867a)) {
                c2841x3 = C2841x3.f28506f;
                if (!str.equals(c2841x3.f27867a)) {
                    c2841x3 = C2841x3.f28509i;
                    if (!str.equals(c2841x3.f27867a)) {
                        c2841x3 = C2841x3.f28510j;
                        if (!str.equals(c2841x3.f27867a)) {
                            c2841x3 = C2841x3.f28511k;
                            if (!str.equals(c2841x3.f27867a)) {
                                c2841x3 = C2841x3.f28507g;
                                if (!str.equals(c2841x3.f27867a)) {
                                    c2841x3 = C2841x3.f28508h;
                                    if (!str.equals(c2841x3.f27867a)) {
                                        c2841x3 = new C2841x3(str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        a aVar = new a((C2757j2) mA, c2841x3);
        aVar.f27810v = b5Var;
        for (String str2 : n1E.keySet()) {
            if (!"alg".equals(str2) && !"enc".equals(str2)) {
                if ("typ".equals(str2)) {
                    aVar.f27791c = new B1((String) C2813t.i(n1E, str2, String.class));
                } else if ("cty".equals(str2)) {
                    aVar.f27792d = (String) C2813t.i(n1E, str2, String.class);
                } else if ("crit".equals(str2)) {
                    aVar.f27793e = new HashSet(C2813t.p(n1E, str2));
                } else if ("jku".equals(str2)) {
                    aVar.f27794f = C2813t.q(n1E, str2);
                } else if ("jwk".equals(str2)) {
                    aVar.f27795g = AbstractC2722d3.a((N1) C2813t.i(n1E, str2, N1.class));
                } else if ("x5u".equals(str2)) {
                    aVar.f27796h = C2813t.q(n1E, str2);
                } else if ("x5t".equals(str2)) {
                    aVar.f27797i = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("x5t#S256".equals(str2)) {
                    aVar.f27798j = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("x5c".equals(str2)) {
                    aVar.f27799k = C2852z2.i((H1) C2813t.i(n1E, str2, H1.class));
                } else if ("kid".equals(str2)) {
                    aVar.f27800l = (String) C2813t.i(n1E, str2, String.class);
                } else if ("epk".equals(str2)) {
                    aVar.f27801m = AbstractC2722d3.a((N1) C2813t.i(n1E, str2, N1.class));
                } else if ("zip".equals(str2)) {
                    aVar.f27802n = new T1((String) C2813t.i(n1E, str2, String.class));
                } else if ("apu".equals(str2)) {
                    aVar.f27803o = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("apv".equals(str2)) {
                    aVar.f27804p = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("p2s".equals(str2)) {
                    aVar.f27805q = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("p2c".equals(str2)) {
                    Number number = (Number) C2813t.i(n1E, str2, Number.class);
                    if (number == null) {
                        throw new ParseException(c.k("JSON object member with key \"", str2, "\" is missing or null"), 0);
                    }
                    int iIntValue = number.intValue();
                    if (iIntValue < 0) {
                        throw new IllegalArgumentException("The PBES2 count parameter must not be negative");
                    }
                    aVar.f27806r = iIntValue;
                } else if ("iv".equals(str2)) {
                    aVar.f27807s = new b5((String) C2813t.i(n1E, str2, String.class));
                } else if ("tag".equals(str2)) {
                    aVar.f27808t = new b5((String) C2813t.i(n1E, str2, String.class));
                } else {
                    Object obj = n1E.get(str2);
                    if (f27779x.contains(str2)) {
                        throw new IllegalArgumentException(c.k("The parameter name \"", str2, "\" matches a registered name"));
                    }
                    if (aVar.f27809u == null) {
                        aVar.f27809u = new HashMap();
                    }
                    aVar.f27809u.put(str2, obj);
                }
            }
        }
        return aVar.a();
    }

    @Override // p107gc.G1, p107gc.J
    public final N1 b() {
        N1 n1B = super.b();
        C2841x3 c2841x3 = this.f27780o;
        if (c2841x3 != null) {
            n1B.put("enc", c2841x3.f27867a);
        }
        AbstractC2722d3 abstractC2722d3 = this.f27781p;
        if (abstractC2722d3 != null) {
            n1B.put("epk", abstractC2722d3.e());
        }
        T1 t10 = this.f27782q;
        if (t10 != null) {
            n1B.put("zip", t10.f27983a);
        }
        b5 b5Var = this.f27783r;
        if (b5Var != null) {
            n1B.put("apu", b5Var.f27951a);
        }
        b5 b5Var2 = this.f27784s;
        if (b5Var2 != null) {
            n1B.put("apv", b5Var2.f27951a);
        }
        b5 b5Var3 = this.f27785t;
        if (b5Var3 != null) {
            n1B.put("p2s", b5Var3.f27951a);
        }
        int i10 = this.f27786u;
        if (i10 > 0) {
            n1B.put("p2c", Integer.valueOf(i10));
        }
        b5 b5Var4 = this.f27787v;
        if (b5Var4 != null) {
            n1B.put("iv", b5Var4.f27951a);
        }
        b5 b5Var5 = this.f27788w;
        if (b5Var5 != null) {
            n1B.put("tag", b5Var5.f27951a);
        }
        return n1B;
    }
}
