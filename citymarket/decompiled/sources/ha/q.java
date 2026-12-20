package ha;

import aa.x;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import o9.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class q extends p {
    public static /* synthetic */ boolean A(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return y(str, str2, i10, z10);
    }

    public static /* synthetic */ boolean B(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return z(str, str2, z10);
    }

    public static final boolean l(String str, String str2, boolean z10) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "suffix");
        return !z10 ? str.endsWith(str2) : r(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean m(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return l(str, str2, z10);
    }

    public static boolean n(String str, String str2, boolean z10) {
        return str == null ? str2 == null : !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean o(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return n(str, str2, z10);
    }

    public static Comparator p(x xVar) {
        aa.k.f(xVar, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        aa.k.e(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static boolean q(CharSequence charSequence) {
        aa.k.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable K = r.K(charSequence);
            if (!(K instanceof Collection) || !((Collection) K).isEmpty()) {
                Iterator it = K.iterator();
                while (it.hasNext()) {
                    if (!b.c(charSequence.charAt(((b0) it).a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean r(String str, int i10, String str2, int i11, int i12, boolean z10) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "other");
        return !z10 ? str.regionMatches(i10, str2, i11, i12) : str.regionMatches(z10, i10, str2, i11, i12);
    }

    public static String t(CharSequence charSequence, int i10) {
        aa.k.f(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cArr[i11] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        b0 it = new ea.d(1, i10).iterator();
        while (it.hasNext()) {
            it.a();
            sb2.append(charSequence);
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "{\n                    va…tring()\n                }");
        return sb3;
    }

    public static final String u(String str, char c10, char c11, boolean z10) {
        String sb2;
        String str2;
        aa.k.f(str, "<this>");
        if (z10) {
            StringBuilder sb3 = new StringBuilder(str.length());
            for (int i10 = 0; i10 < str.length(); i10++) {
                char charAt = str.charAt(i10);
                if (c.d(charAt, c10, z10)) {
                    charAt = c11;
                }
                sb3.append(charAt);
            }
            sb2 = sb3.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        } else {
            sb2 = str.replace(c10, c11);
            str2 = "this as java.lang.String…replace(oldChar, newChar)";
        }
        aa.k.e(sb2, str2);
        return sb2;
    }

    public static final String v(String str, String str2, String str3, boolean z10) {
        int b10;
        aa.k.f(str, "<this>");
        aa.k.f(str2, "oldValue");
        aa.k.f(str3, "newValue");
        int i10 = 0;
        int N = r.N(str, str2, 0, z10);
        if (N < 0) {
            return str;
        }
        int length = str2.length();
        b10 = ea.g.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, N);
            sb2.append(str3);
            i10 = N + length;
            if (N >= str.length()) {
                break;
            }
            N = r.N(str, str2, N + b10, z10);
        } while (N > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String sb3 = sb2.toString();
        aa.k.e(sb3, "stringBuilder.append(this, i, length).toString()");
        return sb3;
    }

    public static /* synthetic */ String w(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return u(str, c10, c11, z10);
    }

    public static /* synthetic */ String x(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return v(str, str2, str3, z10);
    }

    public static boolean y(String str, String str2, int i10, boolean z10) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "prefix");
        return !z10 ? str.startsWith(str2, i10) : r(str, i10, str2, 0, str2.length(), z10);
    }

    public static boolean z(String str, String str2, boolean z10) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "prefix");
        return !z10 ? str.startsWith(str2) : r(str, 0, str2, 0, str2.length(), z10);
    }
}
