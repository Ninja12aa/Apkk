package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class y extends w {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Sequence {

        /* renamed from: a */
        final /* synthetic */ CharSequence f13389a;

        public a(CharSequence charSequence) {
            this.f13389a = charSequence;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return new f(this.f13389a);
        }
    }

    public static final boolean E(CharSequence charSequence, char c7, boolean z6) {
        s5.h.f(charSequence, "<this>");
        if (R(charSequence, c7, 0, z6, 2, null) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean F(CharSequence charSequence, CharSequence charSequence2, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (S(charSequence, (String) charSequence2, 0, z6, 2, null) < 0) {
                return false;
            }
            return true;
        }
        if (Q(charSequence, charSequence2, 0, charSequence.length(), z6, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ boolean G(CharSequence charSequence, char c7, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return E(charSequence, c7, z6);
    }

    public static /* synthetic */ boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return F(charSequence, charSequence2, z6);
    }

    public static final boolean I(CharSequence charSequence, char c7, boolean z6) {
        s5.h.f(charSequence, "<this>");
        if (charSequence.length() > 0 && c.d(charSequence.charAt(M(charSequence)), c7, z6)) {
            return true;
        }
        return false;
    }

    public static final boolean J(CharSequence charSequence, CharSequence charSequence2, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(charSequence2, "suffix");
        if (!z6 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return w.q((String) charSequence, (String) charSequence2, false, 2, null);
        }
        return h0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z6);
    }

    public static /* synthetic */ boolean K(CharSequence charSequence, char c7, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return I(charSequence, c7, z6);
    }

    public static /* synthetic */ boolean L(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return J(charSequence, charSequence2, z6);
    }

    public static final int M(CharSequence charSequence) {
        s5.h.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int N(CharSequence charSequence, char c7, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        if (!z6 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c7, i6);
        }
        return T(charSequence, new char[]{c7}, i6, z6);
    }

    public static final int O(CharSequence charSequence, String str, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(str, "string");
        if (!z6 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i6);
        }
        return Q(charSequence, str, i6, charSequence.length(), z6, false, 16, null);
    }

    private static final int P(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z6, boolean z7) {
        v5.a g6;
        if (!z7) {
            g6 = new v5.c(v5.d.b(i6, 0), v5.d.c(i7, charSequence.length()));
        } else {
            g6 = v5.d.g(v5.d.c(i6, M(charSequence)), v5.d.b(i7, 0));
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int a7 = g6.a();
            int b7 = g6.b();
            int c7 = g6.c();
            if ((c7 > 0 && a7 <= b7) || (c7 < 0 && b7 <= a7)) {
                int i8 = a7;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z8 = z6;
                    if (w.t(str, 0, (String) charSequence, i8, str.length(), z8)) {
                        return i8;
                    }
                    if (i8 != b7) {
                        i8 += c7;
                        z6 = z8;
                    } else {
                        return -1;
                    }
                }
            } else {
                return -1;
            }
        } else {
            boolean z9 = z6;
            int a8 = g6.a();
            int b8 = g6.b();
            int c8 = g6.c();
            if ((c8 > 0 && a8 <= b8) || (c8 < 0 && b8 <= a8)) {
                int i9 = a8;
                while (true) {
                    boolean z10 = z9;
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    z9 = z10;
                    if (h0(charSequence4, 0, charSequence3, i9, charSequence2.length(), z10)) {
                        return i9;
                    }
                    if (i9 != b8) {
                        i9 += c8;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return -1;
                    }
                }
            } else {
                return -1;
            }
        }
    }

    static /* synthetic */ int Q(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z6, boolean z7, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            z7 = false;
        }
        return P(charSequence, charSequence2, i6, i7, z6, z7);
    }

    public static /* synthetic */ int R(CharSequence charSequence, char c7, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return N(charSequence, c7, i6, z6);
    }

    public static /* synthetic */ int S(CharSequence charSequence, String str, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return O(charSequence, str, i6, z6);
    }

    public static final int T(CharSequence charSequence, char[] cArr, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(cArr, "chars");
        if (!z6 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.g.v(cArr), i6);
        }
        int b7 = v5.d.b(i6, 0);
        int M = M(charSequence);
        if (b7 > M) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(b7);
            for (char c7 : cArr) {
                if (c.d(c7, charAt, z6)) {
                    return b7;
                }
            }
            if (b7 != M) {
                b7++;
            } else {
                return -1;
            }
        }
    }

    public static final boolean U(CharSequence charSequence) {
        s5.h.f(charSequence, "<this>");
        for (int i6 = 0; i6 < charSequence.length(); i6++) {
            if (!b.c(charSequence.charAt(i6))) {
                return false;
            }
        }
        return true;
    }

    public static final int V(CharSequence charSequence, char c7, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        if (!z6 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c7, i6);
        }
        return Z(charSequence, new char[]{c7}, i6, z6);
    }

    public static final int W(CharSequence charSequence, String str, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(str, "string");
        if (!z6 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(str, i6);
        }
        return P(charSequence, str, i6, 0, z6, true);
    }

    public static /* synthetic */ int X(CharSequence charSequence, char c7, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = M(charSequence);
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return V(charSequence, c7, i6, z6);
    }

    public static /* synthetic */ int Y(CharSequence charSequence, String str, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = M(charSequence);
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return W(charSequence, str, i6, z6);
    }

    public static final int Z(CharSequence charSequence, char[] cArr, int i6, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(cArr, "chars");
        if (!z6 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.g.v(cArr), i6);
        }
        for (int c7 = v5.d.c(i6, M(charSequence)); -1 < c7; c7--) {
            char charAt = charSequence.charAt(c7);
            for (char c8 : cArr) {
                if (c.d(c8, charAt, z6)) {
                    return c7;
                }
            }
        }
        return -1;
    }

    public static final Sequence a0(CharSequence charSequence) {
        s5.h.f(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List b0(CharSequence charSequence) {
        s5.h.f(charSequence, "<this>");
        return w5.g.n(a0(charSequence));
    }

    public static final CharSequence c0(CharSequence charSequence, int i6, char c7) {
        s5.h.f(charSequence, "<this>");
        if (i6 >= 0) {
            if (i6 <= charSequence.length()) {
                return charSequence.subSequence(0, charSequence.length());
            }
            StringBuilder sb = new StringBuilder(i6);
            int length = i6 - charSequence.length();
            int i7 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c7);
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                }
            }
            sb.append(charSequence);
            return sb;
        }
        throw new IllegalArgumentException("Desired length " + i6 + " is less than zero.");
    }

    public static String d0(String str, int i6, char c7) {
        s5.h.f(str, "<this>");
        return c0(str, i6, c7).toString();
    }

    private static final Sequence e0(CharSequence charSequence, final char[] cArr, int i6, final boolean z6, int i7) {
        m0(i7);
        return new e(charSequence, i6, i7, new Function2() { // from class: kotlin.text.x
            @Override // kotlin.jvm.functions.Function2
            public final Object b(Object obj, Object obj2) {
                g5.k g02;
                g02 = y.g0(cArr, z6, (CharSequence) obj, ((Integer) obj2).intValue());
                return g02;
            }
        });
    }

    static /* synthetic */ Sequence f0(CharSequence charSequence, char[] cArr, int i6, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return e0(charSequence, cArr, i6, z6, i7);
    }

    public static final g5.k g0(char[] cArr, boolean z6, CharSequence charSequence, int i6) {
        s5.h.f(charSequence, "$this$DelimitedRangesSequence");
        int T = T(charSequence, cArr, i6, z6);
        if (T < 0) {
            return null;
        }
        return g5.o.a(Integer.valueOf(T), 1);
    }

    public static final boolean h0(CharSequence charSequence, int i6, CharSequence charSequence2, int i7, int i8, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(charSequence2, "other");
        if (i7 < 0 || i6 < 0 || i6 > charSequence.length() - i8 || i7 > charSequence2.length() - i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!c.d(charSequence.charAt(i6 + i9), charSequence2.charAt(i7 + i9), z6)) {
                return false;
            }
        }
        return true;
    }

    public static String i0(String str, CharSequence charSequence) {
        s5.h.f(str, "<this>");
        s5.h.f(charSequence, "prefix");
        if (t0(str, charSequence, false, 2, null)) {
            String substring = str.substring(charSequence.length());
            s5.h.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String j0(String str, CharSequence charSequence) {
        s5.h.f(str, "<this>");
        s5.h.f(charSequence, "suffix");
        if (L(str, charSequence, false, 2, null)) {
            String substring = str.substring(0, str.length() - charSequence.length());
            s5.h.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String k0(String str, CharSequence charSequence) {
        s5.h.f(str, "<this>");
        s5.h.f(charSequence, "delimiter");
        return l0(str, charSequence, charSequence);
    }

    public static final String l0(String str, CharSequence charSequence, CharSequence charSequence2) {
        s5.h.f(str, "<this>");
        s5.h.f(charSequence, "prefix");
        s5.h.f(charSequence2, "suffix");
        if (str.length() >= charSequence.length() + charSequence2.length() && t0(str, charSequence, false, 2, null) && L(str, charSequence2, false, 2, null)) {
            String substring = str.substring(charSequence.length(), str.length() - charSequence2.length());
            s5.h.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static final void m0(int i6) {
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i6).toString());
    }

    public static final List n0(CharSequence charSequence, char[] cArr, boolean z6, int i6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return o0(charSequence, String.valueOf(cArr[0]), z6, i6);
        }
        Iterable h6 = w5.g.h(f0(charSequence, cArr, 0, z6, i6, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.m.t(h6, 10));
        Iterator it = h6.iterator();
        while (it.hasNext()) {
            arrayList.add(u0(charSequence, (v5.c) it.next()));
        }
        return arrayList;
    }

    private static final List o0(CharSequence charSequence, String str, boolean z6, int i6) {
        boolean z7;
        m0(i6);
        int i7 = 0;
        int O = O(charSequence, str, 0, z6);
        if (O != -1 && i6 != 1) {
            if (i6 > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            int i8 = 10;
            if (z7) {
                i8 = v5.d.c(i6, 10);
            }
            ArrayList arrayList = new ArrayList(i8);
            do {
                arrayList.add(charSequence.subSequence(i7, O).toString());
                i7 = str.length() + O;
                if (z7 && arrayList.size() == i6 - 1) {
                    break;
                }
                O = O(charSequence, str, i7, z6);
            } while (O != -1);
            arrayList.add(charSequence.subSequence(i7, charSequence.length()).toString());
            return arrayList;
        }
        return kotlin.collections.m.d(charSequence.toString());
    }

    public static /* synthetic */ List p0(CharSequence charSequence, char[] cArr, boolean z6, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return n0(charSequence, cArr, z6, i6);
    }

    public static final boolean q0(CharSequence charSequence, char c7, boolean z6) {
        s5.h.f(charSequence, "<this>");
        if (charSequence.length() <= 0 || !c.d(charSequence.charAt(0), c7, z6)) {
            return false;
        }
        return true;
    }

    public static final boolean r0(CharSequence charSequence, CharSequence charSequence2, boolean z6) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(charSequence2, "prefix");
        if (!z6 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return w.C((String) charSequence, (String) charSequence2, false, 2, null);
        }
        return h0(charSequence, 0, charSequence2, 0, charSequence2.length(), z6);
    }

    public static /* synthetic */ boolean s0(CharSequence charSequence, char c7, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return q0(charSequence, c7, z6);
    }

    public static /* synthetic */ boolean t0(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return r0(charSequence, charSequence2, z6);
    }

    public static final String u0(CharSequence charSequence, v5.c cVar) {
        s5.h.f(charSequence, "<this>");
        s5.h.f(cVar, "range");
        return charSequence.subSequence(cVar.g().intValue(), cVar.f().intValue() + 1).toString();
    }

    public static final String v0(String str, char c7, String str2) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "missingDelimiterValue");
        int R = R(str, c7, 0, false, 6, null);
        if (R == -1) {
            return str2;
        }
        String substring = str.substring(R + 1, str.length());
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public static final String w0(String str, String str2, String str3) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "delimiter");
        s5.h.f(str3, "missingDelimiterValue");
        int S = S(str, str2, 0, false, 6, null);
        if (S == -1) {
            return str3;
        }
        String substring = str.substring(S + str2.length(), str.length());
        s5.h.e(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String x0(String str, char c7, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return v0(str, c7, str2);
    }

    public static /* synthetic */ String y0(String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str3 = str;
        }
        return w0(str, str2, str3);
    }

    public static CharSequence z0(CharSequence charSequence) {
        int i6;
        s5.h.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length) {
            if (!z6) {
                i6 = i7;
            } else {
                i6 = length;
            }
            boolean c7 = b.c(charSequence.charAt(i6));
            if (!z6) {
                if (!c7) {
                    z6 = true;
                } else {
                    i7++;
                }
            } else {
                if (!c7) {
                    break;
                }
                length--;
            }
        }
        return charSequence.subSequence(i7, length + 1);
    }
}
