package ha;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o9.b0;
import o9.w;
import org.apache.commons.io.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class r extends q {

    static final class a extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ char[] f28747b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28748c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z10) {
            super(2);
            this.f28747b = cArr;
            this.f28748c = z10;
        }

        public final n9.m a(CharSequence charSequence, int i10) {
            aa.k.f(charSequence, "$this$$receiver");
            int S = r.S(charSequence, this.f28747b, i10, this.f28748c);
            if (S < 0) {
                return null;
            }
            return n9.q.a(Integer.valueOf(S), 1);
        }

        @Override // z9.p
        public /* bridge */ /* synthetic */ Object n(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends aa.l implements z9.p {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f28749b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28750c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, boolean z10) {
            super(2);
            this.f28749b = list;
            this.f28750c = z10;
        }

        public final n9.m a(CharSequence charSequence, int i10) {
            aa.k.f(charSequence, "$this$$receiver");
            n9.m J = r.J(charSequence, this.f28749b, i10, this.f28750c, false);
            if (J != null) {
                return n9.q.a(J.c(), Integer.valueOf(((String) J.d()).length()));
            }
            return null;
        }

        @Override // z9.p
        public /* bridge */ /* synthetic */ Object n(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class c extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f28751b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f28751b = charSequence;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String j(ea.d dVar) {
            aa.k.f(dVar, "it");
            return r.v0(this.f28751b, dVar);
        }
    }

    public static final String A0(String str, char c10, String str2) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "missingDelimiterValue");
        int Q = Q(str, c10, 0, false, 6, null);
        if (Q == -1) {
            return str2;
        }
        String substring = str.substring(0, Q);
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String B0(String str, String str2, String str3) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "delimiter");
        aa.k.f(str3, "missingDelimiterValue");
        int R = R(str, str2, 0, false, 6, null);
        if (R == -1) {
            return str3;
        }
        String substring = str.substring(0, R);
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String C0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return A0(str, c10, str2);
    }

    public static final boolean D(CharSequence charSequence, char c10, boolean z10) {
        aa.k.f(charSequence, "<this>");
        return Q(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static /* synthetic */ String D0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return B0(str, str2, str3);
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (R(charSequence, (String) charSequence2, 0, z10, 2, null) < 0) {
                return false;
            }
        } else if (P(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static boolean E0(String str) {
        aa.k.f(str, "<this>");
        if (aa.k.a(str, "true")) {
            return true;
        }
        if (aa.k.a(str, "false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return D(charSequence, c10, z10);
    }

    public static Boolean F0(String str) {
        aa.k.f(str, "<this>");
        if (aa.k.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (aa.k.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static /* synthetic */ boolean G(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return E(charSequence, charSequence2, z10);
    }

    public static CharSequence G0(CharSequence charSequence) {
        aa.k.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean c10 = ha.b.c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!c10) {
                    break;
                }
                length--;
            } else if (c10) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(charSequence2, "suffix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? q.m((String) charSequence, (String) charSequence2, false, 2, null) : g0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ boolean I(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return H(charSequence, charSequence2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        return n9.q.a(java.lang.Integer.valueOf(r12), r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final n9.m J(CharSequence charSequence, Collection collection, int i10, boolean z10, boolean z11) {
        int c10;
        ea.b f10;
        int o10;
        Object obj;
        String str;
        Object obj2;
        int b10;
        Object N;
        if (!z10 && collection.size() == 1) {
            N = w.N(collection);
            String str2 = (String) N;
            int R = !z11 ? R(charSequence, str2, i10, false, 4, null) : X(charSequence, str2, i10, false, 4, null);
            if (R < 0) {
                return null;
            }
            return n9.q.a(Integer.valueOf(R), str2);
        }
        if (z11) {
            c10 = ea.g.c(i10, L(charSequence));
            f10 = ea.g.f(c10, 0);
        } else {
            b10 = ea.g.b(i10, 0);
            f10 = new ea.d(b10, charSequence.length());
        }
        if (charSequence instanceof String) {
            o10 = f10.o();
            int q10 = f10.q();
            int s10 = f10.s();
            if ((s10 > 0 && o10 <= q10) || (s10 < 0 && q10 <= o10)) {
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        String str3 = (String) obj2;
                        if (q.r(str3, 0, (String) charSequence, o10, str3.length(), z10)) {
                            break;
                        }
                    }
                    str = (String) obj2;
                    if (str == null) {
                        if (o10 == q10) {
                            break;
                        }
                        o10 += s10;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        o10 = f10.o();
        int q11 = f10.q();
        int s11 = f10.s();
        if ((s11 > 0 && o10 <= q11) || (s11 < 0 && q11 <= o10)) {
            while (true) {
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    String str4 = (String) obj;
                    if (g0(str4, 0, charSequence, o10, str4.length(), z10)) {
                        break;
                    }
                }
                str = (String) obj;
                if (str == null) {
                    if (o10 == q11) {
                        break;
                    }
                    o10 += s11;
                } else {
                    break;
                }
            }
        }
        return null;
    }

    public static final ea.d K(CharSequence charSequence) {
        aa.k.f(charSequence, "<this>");
        return new ea.d(0, charSequence.length() - 1);
    }

    public static final int L(CharSequence charSequence) {
        aa.k.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int M(CharSequence charSequence, char c10, int i10, boolean z10) {
        aa.k.f(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? S(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static final int N(CharSequence charSequence, String str, int i10, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(str, "string");
        return (z10 || !(charSequence instanceof String)) ? P(charSequence, str, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(str, i10);
    }

    private static final int O(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        int c10;
        int b10;
        ea.b f10;
        int b11;
        int c11;
        if (z11) {
            c10 = ea.g.c(i10, L(charSequence));
            b10 = ea.g.b(i11, 0);
            f10 = ea.g.f(c10, b10);
        } else {
            b11 = ea.g.b(i10, 0);
            c11 = ea.g.c(i11, charSequence.length());
            f10 = new ea.d(b11, c11);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int o10 = f10.o();
            int q10 = f10.q();
            int s10 = f10.s();
            if ((s10 <= 0 || o10 > q10) && (s10 >= 0 || q10 > o10)) {
                return -1;
            }
            while (!q.r((String) charSequence2, 0, (String) charSequence, o10, charSequence2.length(), z10)) {
                if (o10 == q10) {
                    return -1;
                }
                o10 += s10;
            }
            return o10;
        }
        int o11 = f10.o();
        int q11 = f10.q();
        int s11 = f10.s();
        if ((s11 <= 0 || o11 > q11) && (s11 >= 0 || q11 > o11)) {
            return -1;
        }
        while (!g0(charSequence2, 0, charSequence, o11, charSequence2.length(), z10)) {
            if (o11 == q11) {
                return -1;
            }
            o11 += s11;
        }
        return o11;
    }

    static /* synthetic */ int P(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        return O(charSequence, charSequence2, i10, i11, z10, (i12 & 16) != 0 ? false : z11);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return M(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return N(charSequence, str, i10, z10);
    }

    public static final int S(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        int b10;
        char s10;
        aa.k.f(charSequence, "<this>");
        aa.k.f(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            s10 = o9.k.s(cArr);
            return ((String) charSequence).indexOf(s10, i10);
        }
        b10 = ea.g.b(i10, 0);
        b0 it = new ea.d(b10, L(charSequence)).iterator();
        while (it.hasNext()) {
            int a10 = it.a();
            char charAt = charSequence.charAt(a10);
            for (char c10 : cArr) {
                if (ha.c.d(c10, charAt, z10)) {
                    return a10;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int T(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return S(charSequence, cArr, i10, z10);
    }

    public static final int U(CharSequence charSequence, char c10, int i10, boolean z10) {
        aa.k.f(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? Y(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int V(CharSequence charSequence, String str, int i10, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(str, "string");
        return (z10 || !(charSequence instanceof String)) ? O(charSequence, str, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(str, i10);
    }

    public static /* synthetic */ int W(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = L(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return U(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int X(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = L(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return V(charSequence, str, i10, z10);
    }

    public static final int Y(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        int c10;
        char s10;
        aa.k.f(charSequence, "<this>");
        aa.k.f(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            s10 = o9.k.s(cArr);
            return ((String) charSequence).lastIndexOf(s10, i10);
        }
        for (c10 = ea.g.c(i10, L(charSequence)); -1 < c10; c10--) {
            char charAt = charSequence.charAt(c10);
            for (char c11 : cArr) {
                if (ha.c.d(c11, charAt, z10)) {
                    return c10;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int Z(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = L(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return Y(charSequence, cArr, i10, z10);
    }

    public static final ga.d a0(CharSequence charSequence) {
        aa.k.f(charSequence, "<this>");
        return s0(charSequence, new String[]{IOUtils.LINE_SEPARATOR_WINDOWS, IOUtils.LINE_SEPARATOR_UNIX, "\r"}, false, 0, 6, null);
    }

    public static final List b0(CharSequence charSequence) {
        List l10;
        aa.k.f(charSequence, "<this>");
        l10 = ga.l.l(a0(charSequence));
        return l10;
    }

    private static final ga.d c0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        l0(i11);
        return new e(charSequence, i10, i11, new a(cArr, z10));
    }

    private static final ga.d d0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        List b10;
        l0(i11);
        b10 = o9.j.b(strArr);
        return new e(charSequence, i10, i11, new b(b10, z10));
    }

    static /* synthetic */ ga.d e0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return c0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ ga.d f0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return d0(charSequence, strArr, i10, z10, i11);
    }

    public static final boolean g0(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(charSequence2, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!ha.c.d(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String h0(String str, CharSequence charSequence) {
        aa.k.f(str, "<this>");
        aa.k.f(charSequence, "prefix");
        if (!u0(str, charSequence, false, 2, null)) {
            return str;
        }
        String substring = str.substring(charSequence.length());
        aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static String i0(String str, CharSequence charSequence) {
        aa.k.f(str, "<this>");
        aa.k.f(charSequence, "suffix");
        if (!I(str, charSequence, false, 2, null)) {
            return str;
        }
        String substring = str.substring(0, str.length() - charSequence.length());
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static String j0(String str, CharSequence charSequence) {
        aa.k.f(str, "<this>");
        aa.k.f(charSequence, "delimiter");
        return k0(str, charSequence, charSequence);
    }

    public static final String k0(String str, CharSequence charSequence, CharSequence charSequence2) {
        aa.k.f(str, "<this>");
        aa.k.f(charSequence, "prefix");
        aa.k.f(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !u0(str, charSequence, false, 2, null) || !I(str, charSequence2, false, 2, null)) {
            return str;
        }
        String substring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final void l0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List m0(CharSequence charSequence, char[] cArr, boolean z10, int i10) {
        Iterable e10;
        aa.k.f(charSequence, "<this>");
        aa.k.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return o0(charSequence, String.valueOf(cArr[0]), z10, i10);
        }
        e10 = ga.l.e(e0(charSequence, cArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(o9.p.p(e10, 10));
        Iterator it = e10.iterator();
        while (it.hasNext()) {
            arrayList.add(v0(charSequence, (ea.d) it.next()));
        }
        return arrayList;
    }

    public static final List n0(CharSequence charSequence, String[] strArr, boolean z10, int i10) {
        Iterable e10;
        aa.k.f(charSequence, "<this>");
        aa.k.f(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return o0(charSequence, str, z10, i10);
            }
        }
        e10 = ga.l.e(f0(charSequence, strArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(o9.p.p(e10, 10));
        Iterator it = e10.iterator();
        while (it.hasNext()) {
            arrayList.add(v0(charSequence, (ea.d) it.next()));
        }
        return arrayList;
    }

    private static final List o0(CharSequence charSequence, String str, boolean z10, int i10) {
        l0(i10);
        int i11 = 0;
        int N = N(charSequence, str, 0, z10);
        if (N == -1 || i10 == 1) {
            return o9.n.d(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? ea.g.c(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(i11, N).toString());
            i11 = str.length() + N;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            N = N(charSequence, str, i11, z10);
        } while (N != -1);
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List p0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List q0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return n0(charSequence, strArr, z10, i10);
    }

    public static final ga.d r0(CharSequence charSequence, String[] strArr, boolean z10, int i10) {
        ga.d j10;
        aa.k.f(charSequence, "<this>");
        aa.k.f(strArr, "delimiters");
        j10 = ga.l.j(f0(charSequence, strArr, 0, z10, i10, 2, null), new c(charSequence));
        return j10;
    }

    public static /* synthetic */ ga.d s0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return r0(charSequence, strArr, z10, i10);
    }

    public static final boolean t0(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(charSequence2, "prefix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? q.B((String) charSequence, (String) charSequence2, false, 2, null) : g0(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ boolean u0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return t0(charSequence, charSequence2, z10);
    }

    public static final String v0(CharSequence charSequence, ea.d dVar) {
        aa.k.f(charSequence, "<this>");
        aa.k.f(dVar, "range");
        return charSequence.subSequence(dVar.l().intValue(), dVar.m().intValue() + 1).toString();
    }

    public static final String w0(String str, String str2, String str3) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "delimiter");
        aa.k.f(str3, "missingDelimiterValue");
        int R = R(str, str2, 0, false, 6, null);
        if (R == -1) {
            return str3;
        }
        String substring = str.substring(R + str2.length(), str.length());
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String x0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return w0(str, str2, str3);
    }

    public static final String y0(String str, char c10, String str2) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "missingDelimiterValue");
        int W = W(str, c10, 0, false, 6, null);
        if (W == -1) {
            return str2;
        }
        String substring = str.substring(W + 1, str.length());
        aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String z0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return y0(str, c10, str2);
    }
}
