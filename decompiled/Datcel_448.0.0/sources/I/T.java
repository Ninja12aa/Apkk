package I;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: d, reason: collision with root package name */
    public static String f2911d;

    /* renamed from: g, reason: collision with root package name */
    public static S f2914g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2915a;

    /* renamed from: b, reason: collision with root package name */
    public final NotificationManager f2916b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f2910c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static HashSet f2912e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f2913f = new Object();

    public T(Context context) {
        this.f2915a = context;
        this.f2916b = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(int i9, String str) {
        this.f2916b.cancel(str, i9);
    }

    public final void b(String str, int i9, Notification notification) {
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = this.f2916b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(str, i9, notification);
            return;
        }
        O o8 = new O(this.f2915a.getPackageName(), i9, str, notification);
        synchronized (f2913f) {
            try {
                if (f2914g == null) {
                    f2914g = new S(this.f2915a.getApplicationContext());
                }
                f2914g.f2907b.obtainMessage(0, o8).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        notificationManager.cancel(str, i9);
    }
}
