package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class b1 {

    /* renamed from: a, reason: collision with root package name */
    private static final long f11022a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    private static final Object f11023b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static s2.a f11024c;

    private static void a(Context context) {
        if (f11024c == null) {
            s2.a aVar = new s2.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f11024c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Intent intent) {
        synchronized (f11023b) {
            try {
                if (f11024c != null && c(intent)) {
                    d(intent, false);
                    f11024c.c();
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
        synchronized (f11023b) {
            try {
                a(context);
                boolean c7 = c(intent);
                d(intent, true);
                ComponentName startService = context.startService(intent);
                if (startService == null) {
                    return null;
                }
                if (!c7) {
                    f11024c.a(f11022a);
                }
                return startService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
