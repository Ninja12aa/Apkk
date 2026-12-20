package x3;

import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final String f36072a = System.getProperty("line.separator");

    /* renamed from: b, reason: collision with root package name */
    public static final String f36073b = System.getProperty("file.separator");

    public static boolean a(String str, String str2) {
        return b(str, str2, false);
    }

    public static boolean b(String str, String str2, boolean z10) {
        return str != null ? z10 ? str.equalsIgnoreCase(str2) : str.equals(str2) : str2 == null;
    }

    public static boolean c(String[] strArr, String str, boolean z10) {
        for (String str2 : strArr) {
            if (b(str2, str, z10)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? false : true;
    }

    public static boolean e(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static String[] f(Set set) {
        return (String[]) set.toArray(new String[set.size()]);
    }

    public static Set g(String... strArr) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (strArr != null) {
            Collections.addAll(treeSet, strArr);
        }
        return treeSet;
    }

    public static boolean h(String str, String str2) {
        if (str == null || str2 == null || str.length() < str2.length()) {
            return false;
        }
        return str.substring(0, str2.length()).equalsIgnoreCase(str2);
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.US);
    }

    public static String j(Object obj) {
        return k(obj, null);
    }

    public static String k(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }

    public static String l(String str) {
        if (str == null) {
            return null;
        }
        return str.replace(String.valueOf((char) 160), " ").trim();
    }
}
