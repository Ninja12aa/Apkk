package k3;

/* loaded from: classes.dex */
abstract class u {
    private static boolean a(p pVar, String str, boolean z10) {
        return u3.g0.f34473r.y(g(pVar, str), z10);
    }

    public static String b(p pVar) {
        return u3.g0.f34463h.d(g(pVar, "@caption"));
    }

    public static String c(p pVar) {
        return l3.i.g(g(pVar, "@disabledImage"));
    }

    public static String d(p pVar) {
        return l3.i.g(g(pVar, "@highlightedImage"));
    }

    public static String e(p pVar) {
        return l3.i.g(g(pVar, "@image"));
    }

    public static int f(p pVar) {
        return f3.a.a(g(pVar, "@imagePosition"));
    }

    public static String g(p pVar, String str) {
        e3.a G;
        String str2 = (String) n5.d.a(String.class, pVar.a(str));
        return (str2 != null || (G = pVar.G()) == null) ? str2 : G.k(str);
    }

    public static p3.j h(p pVar) {
        return u3.g0.f34475t.i(g(pVar, "@class"));
    }

    public static boolean i(p pVar) {
        return a(pVar, "@enabled", true);
    }

    public static boolean j(p pVar) {
        return a(pVar, "@visible", true);
    }
}
