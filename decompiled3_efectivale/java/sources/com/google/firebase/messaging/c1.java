package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class c1 {

    /* renamed from: a, reason: collision with root package name */
    private static final long f11033a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    private static final Object f11034b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static s2.a f11035c;

    private static void a(Context context) {
        if (f11035c == null) {
            s2.a aVar = new s2.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f11035c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Intent intent) {
        synchronized (f11034b) {
            try {
                if (f11035c != null && c(intent)) {
                    d(intent, false);
                    f11035c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean c(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    private static void d(Intent intent, boolean z6) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ComponentName e(Context context, Intent intent) {
        synchronized (f11034b) {
            try {
                a(context);
                boolean c7 = c(intent);
                d(intent, true);
                ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                if (!c7) {
                    f11035c.a(f11033a);
                }
                return startService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
