package p107gc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class J implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<String, Object> f27770g = Collections.unmodifiableMap(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f27771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B1 f27772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f27774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, Object> f27775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b5 f27776f;

    public J(M m10, B1 b10, String str, Set<String> set, Map<String, Object> map, b5 b5Var) {
        if (m10 == null) {
            throw new IllegalArgumentException("The algorithm \"alg\" header parameter must not be null");
        }
        this.f27771a = m10;
        this.f27772b = b10;
        this.f27773c = str;
        this.f27774d = set != null ? Collections.unmodifiableSet(new HashSet(set)) : null;
        this.f27775e = map != null ? Collections.unmodifiableMap(new HashMap(map)) : f27770g;
        this.f27776f = b5Var;
    }

    public static M a(N1 n10) {
        String str = (String) C2813t.i(n10, "alg", String.class);
        M m10 = M.f27866b;
        if (str.equals(m10.f27867a)) {
            return m10;
        }
        if (!n10.containsKey("enc")) {
            C2800q3 c2800q3 = C2800q3.f28388c;
            if (str.equals(c2800q3.f27867a)) {
                return c2800q3;
            }
            C2800q3 c2800q4 = C2800q3.f28389d;
            if (str.equals(c2800q4.f27867a)) {
                return c2800q4;
            }
            C2800q3 c2800q5 = C2800q3.f28390e;
            if (str.equals(c2800q5.f27867a)) {
                return c2800q5;
            }
            C2800q3 c2800q6 = C2800q3.f28391f;
            if (str.equals(c2800q6.f27867a)) {
                return c2800q6;
            }
            C2800q3 c2800q7 = C2800q3.f28392g;
            if (str.equals(c2800q7.f27867a)) {
                return c2800q7;
            }
            C2800q3 c2800q8 = C2800q3.f28393h;
            if (str.equals(c2800q8.f27867a)) {
                return c2800q8;
            }
            C2800q3 c2800q9 = C2800q3.f28394i;
            if (str.equals(c2800q9.f27867a)) {
                return c2800q9;
            }
            C2800q3 c2800q10 = C2800q3.f28395j;
            if (str.equals(c2800q10.f27867a)) {
                return c2800q10;
            }
            C2800q3 c2800q11 = C2800q3.f28396k;
            if (str.equals(c2800q11.f27867a)) {
                return c2800q11;
            }
            C2800q3 c2800q12 = C2800q3.f28397l;
            if (str.equals(c2800q12.f27867a)) {
                return c2800q12;
            }
            C2800q3 c2800q13 = C2800q3.f28398m;
            if (str.equals(c2800q13.f27867a)) {
                return c2800q13;
            }
            C2800q3 c2800q14 = C2800q3.f28399n;
            if (str.equals(c2800q14.f27867a)) {
                return c2800q14;
            }
            C2800q3 c2800q15 = C2800q3.f28400o;
            if (str.equals(c2800q15.f27867a)) {
                return c2800q15;
            }
            C2800q3 c2800q16 = C2800q3.f28401p;
            return str.equals(c2800q16.f27867a) ? c2800q16 : new C2800q3(str);
        }
        C2757j2 c2757j2 = C2757j2.f28278c;
        if (str.equals(c2757j2.f27867a)) {
            return c2757j2;
        }
        C2757j2 c2757j3 = C2757j2.f28279d;
        if (str.equals(c2757j3.f27867a)) {
            return c2757j3;
        }
        C2757j2 c2757j4 = C2757j2.f28280e;
        if (str.equals(c2757j4.f27867a)) {
            return c2757j4;
        }
        C2757j2 c2757j5 = C2757j2.f28281f;
        if (str.equals(c2757j5.f27867a)) {
            return c2757j5;
        }
        C2757j2 c2757j6 = C2757j2.f28282g;
        if (str.equals(c2757j6.f27867a)) {
            return c2757j6;
        }
        C2757j2 c2757j7 = C2757j2.f28283h;
        if (str.equals(c2757j7.f27867a)) {
            return c2757j7;
        }
        C2757j2 c2757j8 = C2757j2.f28284i;
        if (str.equals(c2757j8.f27867a)) {
            return c2757j8;
        }
        C2757j2 c2757j9 = C2757j2.f28285j;
        if (str.equals(c2757j9.f27867a)) {
            return c2757j9;
        }
        C2757j2 c2757j10 = C2757j2.f28286k;
        if (str.equals(c2757j10.f27867a)) {
            return c2757j10;
        }
        C2757j2 c2757j11 = C2757j2.f28287l;
        if (str.equals(c2757j11.f27867a)) {
            return c2757j11;
        }
        C2757j2 c2757j12 = C2757j2.f28288m;
        if (str.equals(c2757j12.f27867a)) {
            return c2757j12;
        }
        C2757j2 c2757j13 = C2757j2.f28289n;
        if (str.equals(c2757j13.f27867a)) {
            return c2757j13;
        }
        C2757j2 c2757j14 = C2757j2.f28290o;
        if (str.equals(c2757j14.f27867a)) {
            return c2757j14;
        }
        C2757j2 c2757j15 = C2757j2.f28291p;
        if (str.equals(c2757j15.f27867a)) {
            return c2757j15;
        }
        C2757j2 c2757j16 = C2757j2.f28292q;
        if (str.equals(c2757j16.f27867a)) {
            return c2757j16;
        }
        C2757j2 c2757j17 = C2757j2.f28293r;
        if (str.equals(c2757j17.f27867a)) {
            return c2757j17;
        }
        C2757j2 c2757j18 = C2757j2.f28294s;
        return str.equals(c2757j18.f27867a) ? c2757j18 : new C2757j2(str);
    }

    public N1 b() {
        N1 n10 = new N1(this.f27775e);
        n10.put("alg", this.f27771a.f27867a);
        B1 b10 = this.f27772b;
        if (b10 != null) {
            n10.put("typ", b10.f27637a);
        }
        String str = this.f27773c;
        if (str != null) {
            n10.put("cty", str);
        }
        Set<String> set = this.f27774d;
        if (set != null && !set.isEmpty()) {
            n10.put("crit", new ArrayList(set));
        }
        return n10;
    }

    public final String toString() {
        return b().toString();
    }
}
