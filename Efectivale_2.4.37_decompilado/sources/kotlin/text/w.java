package kotlin.text;

import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class w extends v {
    public static boolean A(String str, String str2, boolean z6) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "prefix");
        if (!z6) {
            return str.startsWith(str2);
        }
        return t(str, 0, str2, 0, str2.length(), z6);
    }

    public static /* synthetic */ boolean B(String str, String str2, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return z(str, str2, i6, z6);
    }

    public static /* synthetic */ boolean C(String str, String str2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return A(str, str2, z6);
    }

    public static String n(char[] cArr) {
        s5.h.f(cArr, "<this>");
        return new String(cArr);
    }

    public static String o(char[] cArr, int i6, int i7) {
        s5.h.f(cArr, "<this>");
        kotlin.collections.c.f13318b.a(i6, i7, cArr.length);
        return new String(cArr, i6, i7 - i6);
    }

    public static boolean p(String str, String str2, boolean z6) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "suffix");
        if (!z6) {
            return str.endsWith(str2);
        }
        return t(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean q(String str, String str2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return p(str, str2, z6);
    }

    public static boolean r(String str, String str2, boolean z6) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        if (!z6) {
            return str.equals(str2);
        }
        return str.equalsIgnoreCase(str2);
    }

    public static Comparator s(s5.s sVar) {
        s5.h.f(sVar, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        s5.h.e(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static boolean t(String str, int i6, String str2, int i7, int i8, boolean z6) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "other");
        if (!z6) {
            return str.regionMatches(i6, str2, i7, i8);
        }
        return str.regionMatches(z6, i6, str2, i7, i8);
    }

    public static String u(CharSequence charSequence, int i6) {
        s5.h.f(charSequence, "<this>");
        if (i6 >= 0) {
            if (i6 == 0) {
                return "";
            }
            int i7 = 1;
            if (i6 != 1) {
                int length = charSequence.length();
                if (length == 0) {
                    return "";
                }
                if (length != 1) {
                    StringBuilder sb = new StringBuilder(charSequence.length() * i6);
                    if (1 <= i6) {
                        while (true) {
                            sb.append(charSequence);
                            if (i7 == i6) {
                                break;
                            }
                            i7++;
                        }
                    }
                    String sb2 = sb.toString();
                    s5.h.c(sb2);
                    return sb2;
                }
                char charAt = charSequence.charAt(0);
                char[] cArr = new char[i6];
                for (int i8 = 0; i8 < i6; i8++) {
                    cArr[i8] = charAt;
                }
                return new String(cArr);
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i6 + '.').toString());
    }

    public static final String v(String str, char c7, char c8, boolean z6) {
        s5.h.f(str, "<this>");
        if (!z6) {
            String replace = str.replace(c7, c8);
            s5.h.e(replace, "replace(...)");
            return replace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            char charAt = str.charAt(i6);
            if (c.d(charAt, c7, z6)) {
                charAt = c8;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final String w(String str, String str2, String str3, boolean z6) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "oldValue");
        s5.h.f(str3, "newValue");
        int i6 = 0;
        int O = y.O(str, str2, 0, z6);
        if (O < 0) {
            return str;
        }
        int length = str2.length();
        int b7 = v5.d.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i6, O);
                sb.append(str3);
                i6 = O + length;
                if (O >= str.length()) {
                    break;
                }
                O = y.O(str, str2, O + b7, z6);
            } while (O > 0);
            sb.append((CharSequence) str, i6, str.length());
            String sb2 = sb.toString();
            s5.h.e(sb2, "toString(...)");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String x(String str, char c7, char c8, boolean z6, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return v(str, c7, c8, z6);
    }

    public static /* synthetic */ String y(String str, String str2, String str3, boolean z6, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return w(str, str2, str3, z6);
    }

    public static boolean z(String str, String str2, int i6, boolean z6) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "prefix");
        if (!z6) {
            return str.startsWith(str2, i6);
        }
        return t(str, i6, str2, 0, str2.length(), z6);
    }
}
