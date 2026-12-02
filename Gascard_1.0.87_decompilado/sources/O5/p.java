package O5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class p extends o {
    public static boolean d(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean e(int i6, int i7, int i8, String str, String str2, boolean z3) {
        G5.i.f("<this>", str);
        G5.i.f("other", str2);
        if (!z3) {
            return str.regionMatches(i6, str2, i7, i8);
        }
        return str.regionMatches(z3, i6, str2, i7, i8);
    }

    public static String f(String str, String str2, String str3) {
        G5.i.f("<this>", str);
        G5.i.f("oldValue", str2);
        G5.i.f("newValue", str3);
        int j = h.j(str, str2, 0, false);
        if (j < 0) {
            return str;
        }
        int length = str2.length();
        int i6 = 1;
        if (length >= 1) {
            i6 = length;
        }
        int length2 = str3.length() + (str.length() - length);
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            int i7 = 0;
            do {
                sb.append((CharSequence) str, i7, j);
                sb.append(str3);
                i7 = j + length;
                if (j >= str.length()) {
                    break;
                }
                j = h.j(str, str2, j + i6, false);
            } while (j > 0);
            sb.append((CharSequence) str, i7, str.length());
            String sb2 = sb.toString();
            G5.i.e("toString(...)", sb2);
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static boolean g(String str, String str2) {
        G5.i.f("<this>", str);
        G5.i.f("prefix", str2);
        return str.startsWith(str2);
    }
}
