package h2;

import java.io.File;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static Pattern f28522a = Pattern.compile("(^" + c() + ":)(.+)");

    public static String a(String str, String str2) {
        if (str.trim().length() == 0) {
            return "";
        }
        String replaceAll = UUID.randomUUID().toString().replaceAll("-", "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("_");
        sb2.append(replaceAll);
        sb2.append(str2.trim().length() != 0 ? "." : "");
        sb2.append(str2);
        return sb2.toString();
    }

    public static String b(String str) {
        return n6.h.a(str);
    }

    public static String c() {
        return "gxdbfile";
    }

    public static String d(String str, p0 p0Var) {
        if (str.startsWith("http:") || str.startsWith("https:")) {
            return str;
        }
        s6.e eVar = (s6.e) p0Var;
        if (eVar.l() != null) {
            return eVar.n(p0Var.h(str));
        }
        try {
            return new File(str).toURL().toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
