package p107gc;

import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.io.Serializable;
import java.net.URI;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: gc.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2722d3 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2848y4 f28190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G4 f28191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<KeyOperation> f28192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f28193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final URI f28195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final b5 f28196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b5 f28197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<Q4> f28198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedList f28199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final KeyStore f28200k;

    public AbstractC2722d3(C2848y4 c2848y4, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var, b5 b5Var2, List<Q4> list, KeyStore keyStore) {
        if (c2848y4 == null) {
            throw new IllegalArgumentException("The key type \"kty\" parameter must not be null");
        }
        this.f28190a = c2848y4;
        Map<G4, Set<KeyOperation>> map = M4.f27880a;
        if (!((g10 == null || set == null) ? true : M4.f27880a.get(g10).containsAll(set))) {
            throw new IllegalArgumentException("The key use \"use\" and key options \"key_opts\" parameters are not consistent, see RFC 7517, section 4.3");
        }
        this.f28191b = g10;
        this.f28192c = set;
        this.f28193d = m10;
        this.f28194e = str;
        this.f28195f = uri;
        this.f28196g = b5Var;
        this.f28197h = b5Var2;
        if (list != null && list.isEmpty()) {
            throw new IllegalArgumentException("The X.509 certificate chain \"x5c\" must not be empty");
        }
        this.f28198i = list;
        try {
            this.f28199j = C2852z2.j(list);
            this.f28200k = keyStore;
        } catch (ParseException e10) {
            throw new IllegalArgumentException("Invalid X.509 certificate chain \"x5c\": " + e10.getMessage(), e10);
        }
    }

    public static AbstractC2722d3 a(N1 n10) throws ParseException {
        C2848y4 c2848y4A = C2848y4.a(C2813t.o(n10, "kty"));
        C2848y4 c2848y4 = C2848y4.f28535b;
        ArrayList arrayList = null;
        if (c2848y4A == c2848y4) {
            Set<C2758j3> set = V2.f28040q;
            C2758j3 c2758j3A = C2758j3.a((String) C2813t.i(n10, "crv", String.class));
            b5 b5Var = new b5((String) C2813t.i(n10, "x", String.class));
            b5 b5Var2 = new b5((String) C2813t.i(n10, "y", String.class));
            if (C2848y4.a((String) C2813t.i(n10, "kty", String.class)) != c2848y4) {
                throw new ParseException("The key type \"kty\" must be EC", 0);
            }
            b5 b5Var3 = n10.get("d") != null ? new b5((String) C2813t.i(n10, "d", String.class)) : null;
            try {
                return b5Var3 == null ? new V2(c2758j3A, b5Var, b5Var2, C2852z2.v(n10), C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), null) : new V2(c2758j3A, b5Var, b5Var2, b5Var3, C2852z2.v(n10), (Set<KeyOperation>) C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), (KeyStore) null);
            } catch (IllegalArgumentException e10) {
                throw new ParseException(e10.getMessage(), 0);
            }
        }
        C2848y4 c2848y5 = C2848y4.f28536c;
        if (c2848y4A != c2848y5) {
            C2848y4 c2848y6 = C2848y4.f28537d;
            if (c2848y4A == c2848y6) {
                b5 b5Var4 = new b5((String) C2813t.i(n10, "k", String.class));
                if (C2848y4.a((String) C2813t.i(n10, "kty", String.class)) == c2848y6) {
                    return new C2805r3(b5Var4, C2852z2.v(n10), C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), null);
                }
                throw new ParseException("The key type \"kty\" must be oct", 0);
            }
            C2848y4 c2848y7 = C2848y4.f28538e;
            if (c2848y4A != c2848y7) {
                throw new ParseException("Unsupported key type \"kty\" parameter: " + c2848y4A, 0);
            }
            Set<C2758j3> set2 = C2764k3.f28313o;
            C2758j3 c2758j3A2 = C2758j3.a((String) C2813t.i(n10, "crv", String.class));
            b5 b5Var5 = new b5((String) C2813t.i(n10, "x", String.class));
            if (C2848y4.a((String) C2813t.i(n10, "kty", String.class)) != c2848y7) {
                throw new ParseException("The key type \"kty\" must be OKP", 0);
            }
            b5 b5Var6 = n10.get("d") != null ? new b5((String) C2813t.i(n10, "d", String.class)) : null;
            try {
                return b5Var6 == null ? new C2764k3(c2758j3A2, b5Var5, C2852z2.v(n10), C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), null) : new C2764k3(c2758j3A2, b5Var5, b5Var6, C2852z2.v(n10), C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), null);
            } catch (IllegalArgumentException e11) {
                throw new ParseException(e11.getMessage(), 0);
            }
        }
        b5 b5Var7 = new b5((String) C2813t.i(n10, "n", String.class));
        b5 b5Var8 = new b5((String) C2813t.i(n10, "e", String.class));
        if (C2848y4.a((String) C2813t.i(n10, "kty", String.class)) != c2848y5) {
            throw new ParseException("The key type \"kty\" must be RSA", 0);
        }
        b5 b5Var9 = n10.containsKey("d") ? new b5((String) C2813t.i(n10, "d", String.class)) : null;
        b5 b5Var10 = n10.containsKey("p") ? new b5((String) C2813t.i(n10, "p", String.class)) : null;
        b5 b5Var11 = n10.containsKey("q") ? new b5((String) C2813t.i(n10, "q", String.class)) : null;
        b5 b5Var12 = n10.containsKey("dp") ? new b5((String) C2813t.i(n10, "dp", String.class)) : null;
        b5 b5Var13 = n10.containsKey("dq") ? new b5((String) C2813t.i(n10, "dq", String.class)) : null;
        b5 b5Var14 = n10.containsKey("qi") ? new b5((String) C2813t.i(n10, "qi", String.class)) : null;
        if (n10.containsKey("oth")) {
            H1 h10 = (H1) C2813t.i(n10, "oth", H1.class);
            arrayList = new ArrayList(h10.size());
            for (Object obj : h10) {
                if (obj instanceof N1) {
                    N1 n11 = (N1) obj;
                    arrayList.add(new P1.a(new b5(C2813t.o(n11, "r")), new b5((String) C2813t.i(n11, "dq", String.class)), new b5((String) C2813t.i(n11, "t", String.class))));
                }
            }
        }
        try {
            return new P1(b5Var7, b5Var8, b5Var9, b5Var10, b5Var11, b5Var12, b5Var13, b5Var14, arrayList, null, C2852z2.v(n10), C2852z2.t(n10), C2852z2.b(n10), C2852z2.q(n10), C2852z2.z(n10), C2852z2.y(n10), C2852z2.x(n10), C2852z2.w(n10), null);
        } catch (IllegalArgumentException e12) {
            throw new ParseException(e12.getMessage(), 0);
        }
    }

    public static AbstractC2722d3 b(String str) {
        return a(C2813t.e(str));
    }

    public final List<X509Certificate> c() {
        LinkedList linkedList = this.f28199j;
        if (linkedList == null) {
            return null;
        }
        return Collections.unmodifiableList(linkedList);
    }

    public abstract boolean d();

    public N1 e() {
        N1 n10 = new N1();
        n10.put("kty", this.f28190a.f28539a);
        G4 g10 = this.f28191b;
        if (g10 != null) {
            n10.put("use", g10.f27731a);
        }
        Set<KeyOperation> set = this.f28192c;
        if (set != null) {
            ArrayList arrayList = new ArrayList(set.size());
            Iterator<KeyOperation> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().identifier());
            }
            n10.put("key_ops", arrayList);
        }
        M m10 = this.f28193d;
        if (m10 != null) {
            n10.put("alg", m10.f27867a);
        }
        String str = this.f28194e;
        if (str != null) {
            n10.put("kid", str);
        }
        URI uri = this.f28195f;
        if (uri != null) {
            n10.put("x5u", uri.toString());
        }
        b5 b5Var = this.f28196g;
        if (b5Var != null) {
            n10.put("x5t", b5Var.f27951a);
        }
        b5 b5Var2 = this.f28197h;
        if (b5Var2 != null) {
            n10.put("x5t#S256", b5Var2.f27951a);
        }
        List<Q4> list = this.f28198i;
        if (list != null) {
            n10.put("x5c", list);
        }
        return n10;
    }

    public final String toString() {
        return e().toString();
    }
}
