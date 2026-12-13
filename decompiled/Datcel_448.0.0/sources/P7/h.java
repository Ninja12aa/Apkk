package P7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import r2.AbstractC1198l;
import x7.C1496e;

/* loaded from: classes.dex */
public abstract class h extends p {
    public static boolean E(CharSequence charSequence, String other) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(other, "other");
        return I(charSequence, other, 0, 2) >= 0;
    }

    public static String F(String str) {
        int length = str.length() - 1;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(U4.e.g("Requested character count ", length, " is less than zero.").toString());
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        String substring = str.substring(0, length);
        kotlin.jvm.internal.k.e(substring, "substring(...)");
        return substring;
    }

    public static final int G(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int H(CharSequence charSequence, String string, int i9, boolean z8) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(string, "string");
        if (!z8 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i9);
        }
        int length = charSequence.length();
        if (i9 < 0) {
            i9 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        M7.f fVar = new M7.f(i9, length, 1);
        boolean z9 = charSequence instanceof String;
        int i10 = fVar.f4413c;
        int i11 = fVar.f4412b;
        int i12 = fVar.f4411a;
        if (!z9 || string == null) {
            if ((i10 <= 0 || i12 > i11) && (i10 >= 0 || i11 > i12)) {
                return -1;
            }
            while (!L(string, charSequence, i12, string.length(), z8)) {
                if (i12 == i11) {
                    return -1;
                }
                i12 += i10;
            }
            return i12;
        }
        if ((i10 <= 0 || i12 > i11) && (i10 >= 0 || i11 > i12)) {
            return -1;
        }
        int i13 = i12;
        while (true) {
            String str = string;
            boolean z10 = z8;
            if (p.B(0, i13, string.length(), str, (String) charSequence, z10)) {
                return i13;
            }
            if (i13 == i11) {
                return -1;
            }
            i13 += i10;
            string = str;
            z8 = z10;
        }
    }

    public static /* synthetic */ int I(CharSequence charSequence, String str, int i9, int i10) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return H(charSequence, str, i9, false);
    }

    public static boolean J(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        for (int i9 = 0; i9 < charSequence.length(); i9++) {
            char charAt = charSequence.charAt(i9);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static String K(int i9, String str) {
        CharSequence charSequence;
        kotlin.jvm.internal.k.f(str, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(U4.e.g("Desired length ", i9, " is less than zero."));
        }
        if (i9 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i9);
            sb.append((CharSequence) str);
            int length = i9 - str.length();
            int i10 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static final boolean L(String str, CharSequence other, int i9, int i10, boolean z8) {
        int i11;
        char upperCase;
        char upperCase2;
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(other, "other");
        if (i9 >= 0 && str.length() - i10 >= 0 && i9 <= other.length() - i10) {
            for (0; i11 < i10; i11 + 1) {
                char charAt = str.charAt(i11);
                char charAt2 = other.charAt(i9 + i11);
                i11 = (charAt == charAt2 || (z8 && ((upperCase = Character.toUpperCase(charAt)) == (upperCase2 = Character.toUpperCase(charAt2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) ? i11 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static final void M(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(h.e.i(i9, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List N(int i9, CharSequence charSequence, String str) {
        M(i9);
        int H8 = H(charSequence, str, 0, false);
        if (H8 == -1 || i9 == 1) {
            return AbstractC1198l.m(charSequence.toString());
        }
        boolean z8 = i9 > 0;
        int i10 = 10;
        if (z8 && i9 <= 10) {
            i10 = i9;
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        do {
            arrayList.add(charSequence.subSequence(i11, H8).toString());
            i11 = str.length() + H8;
            if (z8 && arrayList.size() == i9 - 1) {
                break;
            }
            H8 = H(charSequence, str, i11, false);
        } while (H8 != -1);
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    public static List O(CharSequence charSequence, String[] strArr, int i9, int i10) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return N(i9, charSequence, str);
            }
        }
        M(i9);
        final List y8 = y7.f.y(strArr);
        O7.l lVar = new O7.l(new c(charSequence, i9, new I7.p() { // from class: P7.q
            /* JADX WARN: Removed duplicated region for block: B:10:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x00e9 A[RETURN] */
            @Override // I7.p
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj, Object obj2) {
                Object obj3;
                C1496e c1496e;
                Object obj4;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.k.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = y8;
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str2 = (String) list.get(0);
                    int I8 = h.I(DelimitedRangesSequence, str2, intValue, 4);
                    if (I8 >= 0) {
                        c1496e = new C1496e(Integer.valueOf(I8), str2);
                        if (c1496e != null) {
                            return null;
                        }
                        return new C1496e(c1496e.f17658a, Integer.valueOf(((String) c1496e.f17659b).length()));
                    }
                    c1496e = null;
                    if (c1496e != null) {
                    }
                } else {
                    if (intValue < 0) {
                        intValue = 0;
                    }
                    M7.f fVar = new M7.f(intValue, DelimitedRangesSequence.length(), 1);
                    boolean z8 = DelimitedRangesSequence instanceof String;
                    int i11 = fVar.f4413c;
                    int i12 = fVar.f4412b;
                    if (z8) {
                        if ((i11 > 0 && intValue <= i12) || (i11 < 0 && i12 <= intValue)) {
                            int i13 = intValue;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj4 = null;
                                        break;
                                    }
                                    obj4 = it.next();
                                    String str3 = (String) obj4;
                                    if (p.B(0, i13, str3.length(), str3, (String) DelimitedRangesSequence, false)) {
                                        break;
                                    }
                                }
                                String str4 = (String) obj4;
                                if (str4 == null) {
                                    if (i13 == i12) {
                                        break;
                                    }
                                    i13 += i11;
                                } else {
                                    c1496e = new C1496e(Integer.valueOf(i13), str4);
                                    break;
                                }
                            }
                        }
                        c1496e = null;
                        if (c1496e != null) {
                        }
                    } else {
                        if ((i11 > 0 && intValue <= i12) || (i11 < 0 && i12 <= intValue)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = it2.next();
                                    String str5 = (String) obj3;
                                    if (h.L(str5, DelimitedRangesSequence, intValue, str5.length(), false)) {
                                        break;
                                    }
                                }
                                String str6 = (String) obj3;
                                if (str6 == null) {
                                    if (intValue == i12) {
                                        break;
                                    }
                                    intValue += i11;
                                } else {
                                    c1496e = new C1496e(Integer.valueOf(intValue), str6);
                                    break;
                                }
                            }
                        }
                        c1496e = null;
                        if (c1496e != null) {
                        }
                    }
                }
            }
        }));
        ArrayList arrayList = new ArrayList(y7.i.L(lVar));
        Iterator it = lVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            M7.f range = (M7.f) bVar.next();
            kotlin.jvm.internal.k.f(range, "range");
            arrayList.add(charSequence.subSequence(range.f4411a, range.f4412b + 1).toString());
        }
    }

    public static String P(String str, String delimiter, String str2) {
        kotlin.jvm.internal.k.f(delimiter, "delimiter");
        int I8 = I(str, delimiter, 0, 6);
        if (I8 == -1) {
            return str2;
        }
        String substring = str.substring(delimiter.length() + I8, str.length());
        kotlin.jvm.internal.k.e(substring, "substring(...)");
        return substring;
    }

    public static String Q(String str, char c3, String str2) {
        int lastIndexOf = str.lastIndexOf(c3, G(str));
        if (lastIndexOf == -1) {
            return str2;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        kotlin.jvm.internal.k.e(substring, "substring(...)");
        return substring;
    }
}
