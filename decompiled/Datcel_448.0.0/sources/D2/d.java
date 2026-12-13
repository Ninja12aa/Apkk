package D2;

import J2.C0091s;
import J2.EnumC0090q;
import android.app.Application;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1386a;

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f1387b;

    /* renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f1388c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile ScheduledFuture f1389d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f1390e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f1391f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile n f1392g;

    /* renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f1393h;

    /* renamed from: i, reason: collision with root package name */
    public static String f1394i;

    /* renamed from: j, reason: collision with root package name */
    public static long f1395j;

    /* renamed from: k, reason: collision with root package name */
    public static int f1396k;
    public static WeakReference l;
    public static String m;

    static {
        String canonicalName = d.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f1386a = canonicalName;
        f1387b = Executors.newSingleThreadScheduledExecutor();
        f1388c = Executors.newSingleThreadScheduledExecutor();
        f1390e = new Object();
        f1391f = new AtomicInteger(0);
        f1393h = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (f1390e) {
            try {
                if (f1389d != null && (scheduledFuture = f1389d) != null) {
                    scheduledFuture.cancel(false);
                }
                f1389d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final UUID b() {
        n nVar;
        if (f1392g == null || (nVar = f1392g) == null) {
            return null;
        }
        return (UUID) nVar.f1418e;
    }

    public static final void c(Application application, String str) {
        kotlin.jvm.internal.k.f(application, "application");
        if (f1393h.compareAndSet(false, true)) {
            C0091s.a(new D0.c(24), EnumC0090q.CodelessEvents);
            f1394i = str;
            application.registerActivityLifecycleCallbacks(new c(0));
        }
    }
}
