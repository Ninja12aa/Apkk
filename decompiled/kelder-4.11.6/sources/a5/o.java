package a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class o extends m {
    public static boolean b(CharSequence charSequence, char c6) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        return f(charSequence, c6, 0, 2) >= 0;
    }

    public static boolean c(String str, String other) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        return g(str, other, 0, 2) >= 0;
    }

    public static int d(CharSequence charSequence) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int e(CharSequence charSequence, String string, int i5, boolean z2) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        kotlin.jvm.internal.l.f(string, "string");
        if (!z2 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i5);
        }
        int length = charSequence.length();
        if (i5 < 0) {
            i5 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        X4.c cVar = new X4.c(i5, length, 1);
        boolean z6 = charSequence instanceof String;
        int i6 = cVar.f4044U;
        int i7 = cVar.f4043T;
        int i8 = cVar.f4042S;
        if (!z6 || string == null) {
            boolean z7 = z2;
            if ((i6 <= 0 || i8 > i7) && (i6 >= 0 || i7 > i8)) {
                return -1;
            }
            while (true) {
                CharSequence charSequence2 = charSequence;
                boolean z8 = z7;
                z7 = z8;
                if (j(string, 0, charSequence2, i8, string.length(), z8)) {
                    return i8;
                }
                if (i8 == i7) {
                    return -1;
                }
                i8 += i6;
                charSequence = charSequence2;
            }
        } else {
            if ((i6 <= 0 || i8 > i7) && (i6 >= 0 || i7 > i8)) {
                return -1;
            }
            int i9 = i8;
            while (true) {
                String str = string;
                boolean z9 = z2;
                if (i(0, i9, string.length(), str, (String) charSequence, z9)) {
                    return i9;
                }
                if (i9 == i7) {
                    return -1;
                }
                i9 += i6;
                string = str;
                z2 = z9;
            }
        }
    }

    public static int f(CharSequence charSequence, char c6, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c6, i5);
        }
        char[] cArr = {c6};
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(cArr[0], i5);
        }
        if (i5 < 0) {
            i5 = 0;
        }
        int d4 = d(charSequence);
        if (i5 > d4) {
            return -1;
        }
        while (cArr[0] != charSequence.charAt(i5)) {
            if (i5 == d4) {
                return -1;
            }
            i5++;
        }
        return i5;
    }

    public static /* synthetic */ int g(CharSequence charSequence, String str, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        return e(charSequence, str, i5, false);
    }

    public static boolean h(CharSequence charSequence) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        for (int i5 = 0; i5 < charSequence.length(); i5++) {
            char charAt = charSequence.charAt(i5);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(int i5, int i6, int i7, String str, String other, boolean z2) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        return !z2 ? str.regionMatches(i5, other, i6, i7) : str.regionMatches(z2, i5, other, i6, i7);
    }

    public static final boolean j(String str, int i5, CharSequence other, int i6, int i7, boolean z2) {
        int i8;
        char upperCase;
        char upperCase2;
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        if (i6 >= 0 && i5 >= 0 && i5 <= str.length() - i7 && i6 <= other.length() - i7) {
            for (0; i8 < i7; i8 + 1) {
                char charAt = str.charAt(i5 + i8);
                char charAt2 = other.charAt(i6 + i8);
                i8 = (charAt == charAt2 || (z2 && ((upperCase = Character.toUpperCase(charAt)) == (upperCase2 = Character.toUpperCase(charAt2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) ? i8 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static String k(String str, String oldValue, String newValue) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(oldValue, "oldValue");
        kotlin.jvm.internal.l.f(newValue, "newValue");
        int e6 = e(str, oldValue, 0, false);
        if (e6 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i5 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i6 = 0;
        do {
            sb.append((CharSequence) str, i6, e6);
            sb.append(newValue);
            i6 = e6 + length;
            if (e6 >= str.length()) {
                break;
            }
            e6 = e(str, oldValue, e6 + i5, false);
        } while (e6 > 0);
        sb.append((CharSequence) str, i6, str.length());
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "toString(...)");
        return sb2;
    }

    public static final void l(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Limit must be non-negative, but was ").toString());
        }
    }

    public static List m(CharSequence charSequence, String[] strArr, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i5 = 0;
        }
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        int i7 = 10;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                l(i5);
                int e6 = e(charSequence, str, 0, false);
                if (e6 == -1 || i5 == 1) {
                    return G4.l.e(charSequence.toString());
                }
                boolean z2 = i5 > 0;
                if (z2 && i5 <= 10) {
                    i7 = i5;
                }
                ArrayList arrayList = new ArrayList(i7);
                int i8 = 0;
                do {
                    arrayList.add(charSequence.subSequence(i8, e6).toString());
                    i8 = str.length() + e6;
                    if (z2 && arrayList.size() == i5 - 1) {
                        break;
                    }
                    e6 = e(charSequence, str, i8, false);
                } while (e6 != -1);
                arrayList.add(charSequence.subSequence(i8, charSequence.length()).toString());
                return arrayList;
            }
        }
        l(i5);
        Z4.j jVar = new Z4.j(new c(charSequence, i5, new n(0, G4.j.b(strArr))));
        ArrayList arrayList2 = new ArrayList(G4.m.i(jVar, 10));
        Iterator it = jVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList2;
            }
            X4.c range = (X4.c) bVar.next();
            kotlin.jvm.internal.l.f(range, "range");
            arrayList2.add(charSequence.subSequence(range.f4042S, range.f4043T + 1).toString());
        }
    }

    public static boolean n(int i5, String str, String str2, boolean z2) {
        kotlin.jvm.internal.l.f(str, "<this>");
        return !z2 ? str.startsWith(str2, i5) : i(i5, 0, str2.length(), str, str2, z2);
    }

    public static boolean o(String str, String prefix) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(prefix, "prefix");
        return str.startsWith(prefix);
    }

    public static String p(String str, String delimiter) {
        kotlin.jvm.internal.l.f(delimiter, "delimiter");
        int g2 = g(str, delimiter, 0, 6);
        if (g2 == -1) {
            return str;
        }
        String substring = str.substring(delimiter.length() + g2, str.length());
        kotlin.jvm.internal.l.e(substring, "substring(...)");
        return substring;
    }

    public static Integer q(String str) {
        boolean z2;
        int i5;
        int i6;
        kotlin.jvm.internal.l.f(str, "<this>");
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i7 = 0;
        char charAt = str.charAt(0);
        int i8 = -2147483647;
        if (kotlin.jvm.internal.l.h(charAt, 48) < 0) {
            i5 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z2 = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i8 = Integer.MIN_VALUE;
                z2 = true;
            }
        } else {
            z2 = false;
            i5 = 0;
        }
        int i9 = -59652323;
        while (i5 < length) {
            int digit = Character.digit((int) str.charAt(i5), 10);
            if (digit < 0) {
                return null;
            }
            if ((i7 < i9 && (i9 != -59652323 || i7 < (i9 = i8 / 10))) || (i6 = i7 * 10) < i8 + digit) {
                return null;
            }
            i7 = i6 - digit;
            i5++;
        }
        return z2 ? Integer.valueOf(i7) : Integer.valueOf(-i7);
    }

    public static CharSequence r(String str) {
        kotlin.jvm.internal.l.f(str, "<this>");
        int length = str.length() - 1;
        int i5 = 0;
        boolean z2 = false;
        while (i5 <= length) {
            char charAt = str.charAt(!z2 ? i5 : length);
            boolean z6 = Character.isWhitespace(charAt) || Character.isSpaceChar(charAt);
            if (z2) {
                if (!z6) {
                    break;
                }
                length--;
            } else if (z6) {
                i5++;
            } else {
                z2 = true;
            }
        }
        return str.subSequence(i5, length + 1);
    }
}
