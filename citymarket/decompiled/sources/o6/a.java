package o6;

import p6.b;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(String str) {
        b().b(str);
    }

    private static p6.a b() {
        return c("");
    }

    private static p6.a c(String str) {
        return (str == null || str.length() <= 0) ? d() : b.b(str);
    }

    public static p6.a d() {
        return b.b("com.genexus.logging");
    }
}
