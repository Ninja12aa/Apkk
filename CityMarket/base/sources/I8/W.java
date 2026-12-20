package I8;

/* JADX INFO: loaded from: classes3.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f3017a = new E();

    public static void a(String str) {
        if (!f3017a.b(3) || str == null) {
            return;
        }
        E.a(3, "hmsSdk", str);
    }

    public static void b(String str, String str2) {
        if (!f3017a.b(6) || str2 == null) {
            return;
        }
        E.a(6, str, str2);
    }

    public static void c(String str, String str2) {
        if (!f3017a.b(4) || str2 == null) {
            return;
        }
        f3017a.getClass();
        E.a(4, str, str2);
    }

    public static void d(String str) {
        if (str != null) {
            f3017a.getClass();
            E.a(4, "hmsSdk", str);
        }
    }

    public static void e(String str, String str2) {
        if (str2 != null) {
            f3017a.getClass();
            E.a(5, str, str2);
        }
    }

    public static void f(String str, String str2) {
        if (!f3017a.b(5) || str2 == null) {
            return;
        }
        E.a(5, str, str2);
    }
}
