package t6;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static a f34249a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f34250b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f34251c;

    /* renamed from: d, reason: collision with root package name */
    private static Object f34252d = new Object();

    public static a a() {
        if (f34249a == null) {
            synchronized (f34252d) {
                try {
                    if (f34249a == null) {
                        f34249a = new b();
                    }
                } finally {
                }
            }
        }
        return f34249a;
    }

    public static boolean b() {
        return false;
    }

    public static boolean c() {
        if (f34250b == null) {
            f34250b = new Boolean(System.getProperty("java.vendor").toUpperCase().indexOf("MICROSOFT") >= 0);
        }
        return f34250b.booleanValue();
    }

    public static boolean d() {
        if (f34251c == null) {
            f34251c = new Boolean(System.getProperty("os.name", "NONE").toLowerCase().indexOf("windows") >= 0);
        }
        return f34251c.booleanValue();
    }
}
