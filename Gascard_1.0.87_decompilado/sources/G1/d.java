package G1;

import M1.C0150w;
import M1.EnumC0147t;
import android.app.Application;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1054a;

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f1055b;

    /* renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f1056c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile ScheduledFuture f1057d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f1058e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f1059f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile n f1060g;

    /* renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f1061h;

    /* renamed from: i, reason: collision with root package name */
    public static String f1062i;
    public static long j;

    /* renamed from: k, reason: collision with root package name */
    public static int f1063k;

    /* renamed from: l, reason: collision with root package name */
    public static WeakReference f1064l;

    /* renamed from: m, reason: collision with root package name */
    public static String f1065m;

    static {
        String canonicalName = d.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f1054a = canonicalName;
        f1055b = Executors.newSingleThreadScheduledExecutor();
        f1056c = Executors.newSingleThreadScheduledExecutor();
        f1058e = new Object();
        f1059f = new AtomicInteger(0);
        f1061h = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (f1058e) {
            try {
                if (f1057d != null && (scheduledFuture = f1057d) != null) {
                    scheduledFuture.cancel(false);
                }
                f1057d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final UUID b() {
        n nVar;
        if (f1060g == null || (nVar = f1060g) == null) {
            return null;
        }
        return (UUID) nVar.f1083e;
    }

    public static final void c(Application application, String str) {
        G5.i.f("application", application);
        if (!f1061h.compareAndSet(false, true)) {
            return;
        }
        C0150w.a(new B1.a(2), EnumC0147t.CodelessEvents);
        f1062i = str;
        application.registerActivityLifecycleCallbacks(new c(0));
    }
}
