package v6;

import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    private static Vector f34679a = new Vector();

    /* renamed from: b, reason: collision with root package name */
    private static Vector f34680b = new Vector();

    /* renamed from: c, reason: collision with root package name */
    private static int f34681c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static Object f34682d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static boolean f34683e = false;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f34684f = false;

    /* renamed from: g, reason: collision with root package name */
    private static int f34685g = 0;

    /* renamed from: h, reason: collision with root package name */
    static Hashtable f34686h = new Hashtable();

    public static boolean a() {
        return f34684f;
    }

    public static void b() {
        f34684f = true;
        f34685g++;
    }

    public static synchronized void c() {
        synchronized (b0.class) {
            try {
                if (f34681c > 0) {
                    System.err.println("Waiting for " + f34681c + " submitted procs to end...");
                }
                while (true) {
                    if ((!f34683e || f34685g <= 0) && f34681c > 0 && f34685g != l6.v.f30554b.f().d()) {
                        try {
                            b0.class.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
