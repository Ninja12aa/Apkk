package c0;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N {

    /* renamed from: d, reason: collision with root package name */
    public static String f6313d;

    /* renamed from: g, reason: collision with root package name */
    public static M f6316g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f6317a;

    /* renamed from: b, reason: collision with root package name */
    public final NotificationManager f6318b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f6312c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static HashSet f6314e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f6315f = new Object();

    public N(Context context) {
        this.f6317a = context;
        this.f6318b = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(int i6, String str) {
        this.f6318b.cancel(str, i6);
    }

    public final void b(String str, int i6, Notification notification) {
        NotificationManager notificationManager = this.f6318b;
        Bundle bundle = notification.extras;
        if (bundle != null && bundle.getBoolean("android.support.useSideChannel")) {
            C0751J c0751j = new C0751J(this.f6317a.getPackageName(), i6, str, notification);
            synchronized (f6315f) {
                try {
                    if (f6316g == null) {
                        f6316g = new M(this.f6317a.getApplicationContext());
                    }
                    f6316g.f6309b.obtainMessage(0, c0751j).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            notificationManager.cancel(str, i6);
            return;
        }
        notificationManager.notify(str, i6, notification);
    }
}
