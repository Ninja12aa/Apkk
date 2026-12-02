package O5;

import B.AbstractC0025m0;
import O2.U7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import t5.AbstractC1728g;
import t5.AbstractC1731j;

/* loaded from: classes.dex */
public abstract class h extends p {
    public static boolean h(CharSequence charSequence, CharSequence charSequence2, boolean z3) {
        G5.i.f("<this>", charSequence);
        G5.i.f("other", charSequence2);
        if (charSequence2 instanceof String) {
            if (l(charSequence, (String) charSequence2, 0, z3, 2) >= 0) {
                return true;
            }
        } else if (k(charSequence, charSequence2, 0, charSequence.length(), z3, false) >= 0) {
            return true;
        }
        return false;
    }

    public static final int i(CharSequence charSequence) {
        G5.i.f("<this>", charSequence);
        return charSequence.length() - 1;
    }

    public static final int j(CharSequence charSequence, String str, int i6, boolean z3) {
        G5.i.f("<this>", charSequence);
        G5.i.f("string", str);
        if (!z3 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i6);
        }
        return k(charSequence, str, i6, charSequence.length(), z3, false);
    }

    public static final int k(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z3, boolean z4) {
        L5.d dVar;
        if (!z4) {
            if (i6 < 0) {
                i6 = 0;
            }
            int length = charSequence.length();
            if (i7 > length) {
                i7 = length;
            }
            dVar = new L5.d(i6, i7, 1);
        } else {
            int i8 = i(charSequence);
            if (i6 > i8) {
                i6 = i8;
            }
            if (i7 < 0) {
                i7 = 0;
            }
            dVar = new L5.d(i6, i7, -1);
        }
        boolean z6 = charSequence instanceof String;
        int i9 = dVar.f1945M;
        int i10 = dVar.f1944L;
        int i11 = dVar.f1943H;
        if (z6 && (charSequence2 instanceof String)) {
            if ((i9 > 0 && i11 <= i10) || (i9 < 0 && i10 <= i11)) {
                int i12 = i11;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z7 = z3;
                    if (p.e(0, i12, str.length(), str, (String) charSequence, z7)) {
                        return i12;
                    }
                    if (i12 == i10) {
                        break;
                    }
                    i12 += i9;
                    z3 = z7;
                }
            }
        } else if ((i9 > 0 && i11 <= i10) || (i9 < 0 && i10 <= i11)) {
            while (!o(charSequence2, charSequence, i11, charSequence2.length(), z3)) {
                if (i11 != i10) {
                    i11 += i9;
                }
            }
            return i11;
        }
        return -1;
    }

    public static /* synthetic */ int l(CharSequence charSequence, String str, int i6, boolean z3, int i7) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z3 = false;
        }
        return j(charSequence, str, i6, z3);
    }

    public static boolean m(CharSequence charSequence) {
        G5.i.f("<this>", charSequence);
        for (int i6 = 0; i6 < charSequence.length(); i6++) {
            char charAt = charSequence.charAt(i6);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static char n(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(i(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static final boolean o(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z3) {
        char upperCase;
        char upperCase2;
        G5.i.f("<this>", charSequence);
        G5.i.f("other", charSequence2);
        if (i6 >= 0 && charSequence.length() - i7 >= 0 && i6 <= charSequence2.length() - i7) {
            for (int i8 = 0; i8 < i7; i8++) {
                char charAt = charSequence.charAt(i8);
                char charAt2 = charSequence2.charAt(i6 + i8);
                if (charAt == charAt2 || (z3 && ((upperCase = Character.toUpperCase(charAt)) == (upperCase2 = Character.toUpperCase(charAt2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void p(int i6) {
        if (i6 >= 0) {
        } else {
            throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Limit must be non-negative, but was ").toString());
        }
    }

    public static List q(CharSequence charSequence, String[] strArr, int i6, int i7) {
        boolean z3;
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        G5.i.f("<this>", charSequence);
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                p(i6);
                int j = j(charSequence, str, 0, false);
                if (j != -1 && i6 != 1) {
                    if (i6 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i8 = 10;
                    if (z3 && i6 <= 10) {
                        i8 = i6;
                    }
                    ArrayList arrayList = new ArrayList(i8);
                    int i9 = 0;
                    do {
                        arrayList.add(charSequence.subSequence(i9, j).toString());
                        i9 = str.length() + j;
                        if (z3 && arrayList.size() == i6 - 1) {
                            break;
                        }
                        j = j(charSequence, str, i9, false);
                    } while (j != -1);
                    arrayList.add(charSequence.subSequence(i9, charSequence.length()).toString());
                    return arrayList;
                }
                return U7.a(charSequence.toString());
            }
        }
        p(i6);
        N5.i iVar = new N5.i(new c(charSequence, i6, new q(0, AbstractC1728g.a(strArr))));
        ArrayList arrayList2 = new ArrayList(AbstractC1731j.f(iVar));
        Iterator it = iVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (bVar.hasNext()) {
                L5.e eVar = (L5.e) bVar.next();
                G5.i.f("range", eVar);
                arrayList2.add(charSequence.subSequence(eVar.f1943H, eVar.f1944L + 1).toString());
            } else {
                return arrayList2;
            }
        }
    }

    public static String r(String str, String str2) {
        G5.i.f("delimiter", str2);
        int l4 = l(str, str2, 0, false, 6);
        if (l4 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + l4, str.length());
        G5.i.e("substring(...)", substring);
        return substring;
    }

    public static String s(String str, String str2) {
        int lastIndexOf = str.lastIndexOf(46, i(str));
        if (lastIndexOf == -1) {
            return str2;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        G5.i.e("substring(...)", substring);
        return substring;
    }
}
