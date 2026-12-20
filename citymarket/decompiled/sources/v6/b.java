package v6;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static Pattern f34678a = Pattern.compile(";{2,}");

    public static String a(String str) {
        if (str.length() <= 1) {
            return str;
        }
        String replaceAll = f34678a.matcher(str).replaceAll(";");
        return replaceAll.charAt(0) == ';' ? replaceAll.substring(1) : replaceAll;
    }

    public static String b(String str) {
        return a(str);
    }
}
