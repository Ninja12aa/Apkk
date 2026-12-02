package io.sentry.android.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: b, reason: collision with root package name */
    public static final Q f8966b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public Object f8967a;

    public Q() {
        this.f8967a = new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, io.sentry.android.core.Q] */
    public static Q c(Activity activity, C1110e c1110e) {
        if (!(activity instanceof e.l)) {
            return null;
        }
        g.g c6 = ((e.l) activity).f7221a0.c("sentry_user_feedback_screenshot_picker", new B0.T(1), new Z(4, c1110e));
        ?? obj = new Object();
        obj.f8967a = c6;
        return obj;
    }

    public Activity a() {
        WeakReference weakReference = (WeakReference) this.f8967a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public Boolean b() {
        boolean z3;
        try {
            if (Build.BRAND.startsWith("generic")) {
                if (!Build.DEVICE.startsWith("generic")) {
                }
                z3 = true;
                return Boolean.valueOf(z3);
            }
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.startsWith("unknown")) {
                String str2 = Build.HARDWARE;
                if (!str2.contains("goldfish") && !str2.contains("ranchu")) {
                    String str3 = Build.MODEL;
                    if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.contains("sdk_google") && !str4.contains("google_sdk") && !str4.contains(SentryBaseEvent.JsonKeys.SDK) && !str4.contains("sdk_x86") && !str4.contains("vbox86p") && !str4.contains("emulator") && !str4.contains("simulator")) {
                            z3 = false;
                            return Boolean.valueOf(z3);
                        }
                    }
                }
            }
            z3 = true;
            return Boolean.valueOf(z3);
        } catch (Throwable th) {
            ((ILogger) this.f8967a).E(SentryLevel.ERROR, "Error checking whether application is running in an emulator.", th);
            return null;
        }
    }

    public void d(Activity activity) {
        WeakReference weakReference = (WeakReference) this.f8967a;
        if (weakReference != null && weakReference.get() == activity) {
            return;
        }
        this.f8967a = new WeakReference(activity);
    }

    public Q(ILogger iLogger) {
        io.sentry.util.a.s("The ILogger object is required.", iLogger);
        this.f8967a = iLogger;
    }
}
