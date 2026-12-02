package O3;

import a3.C0670a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3191a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f3192b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static C0670a f3193c;

    public static void a(Context context) {
        if (f3193c == null) {
            C0670a c0670a = new C0670a(context);
            f3193c = c0670a;
            synchronized (c0670a.f5462a) {
                c0670a.f5468g = true;
            }
        }
    }

    public static void b(Intent intent) {
        synchronized (f3192b) {
            try {
                if (f3193c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f3193c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ComponentName c(Context context, Intent intent) {
        synchronized (f3192b) {
            try {
                a(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    f3193c.a(f3191a);
                }
                return startService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
