package m6;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static String f31161a = "com.artech.layers.LocalUtils";

    public static void a() {
        try {
            Class.forName(f31161a).getMethod("beginTransaction", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void b() {
        try {
            Class.forName(f31161a).getMethod("endTransaction", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
