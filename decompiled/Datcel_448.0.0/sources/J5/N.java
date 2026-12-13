package J5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3880a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f3881b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static N3.a f3882c;

    public static void a(Context context) {
        if (f3882c == null) {
            N3.a aVar = new N3.a(context);
            f3882c = aVar;
            synchronized (aVar.f4705a) {
                aVar.f4711g = true;
            }
        }
    }

    public static void b(Intent intent) {
        synchronized (f3881b) {
            try {
                if (f3882c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f3882c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ComponentName c(Context context, Intent intent) {
        synchronized (f3881b) {
            try {
                a(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    f3882c.a(f3880a);
                }
                return startService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
