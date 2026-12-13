package J5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes.dex */
public final class L implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f3870f = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static Boolean f3871t;

    /* renamed from: u, reason: collision with root package name */
    public static Boolean f3872u;

    /* renamed from: a, reason: collision with root package name */
    public final Context f3873a;

    /* renamed from: b, reason: collision with root package name */
    public final v f3874b;

    /* renamed from: c, reason: collision with root package name */
    public final PowerManager.WakeLock f3875c;

    /* renamed from: d, reason: collision with root package name */
    public final J f3876d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3877e;

    public L(J j9, Context context, v vVar, long j10) {
        this.f3876d = j9;
        this.f3873a = context;
        this.f3877e = j10;
        this.f3874b = vVar;
        this.f3875c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean booleanValue;
        synchronized (f3870f) {
            try {
                Boolean bool = f3872u;
                Boolean valueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f3872u = valueOf;
                booleanValue = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    public static boolean b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z8 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z8 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z8;
    }

    public static boolean c(Context context) {
        boolean booleanValue;
        synchronized (f3870f) {
            try {
                Boolean bool = f3871t;
                Boolean valueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f3871t = valueOf;
                booleanValue = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    public final synchronized boolean d() {
        boolean z8;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f3873a.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                z8 = activeNetworkInfo.isConnected();
            }
        } catch (Throwable th) {
            throw th;
        }
        return z8;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        J j9 = this.f3876d;
        Context context = this.f3873a;
        boolean c3 = c(context);
        PowerManager.WakeLock wakeLock = this.f3875c;
        if (c3) {
            wakeLock.acquire(AbstractC0128f.f3912a);
        }
        try {
            try {
                try {
                    j9.e(true);
                    if (!this.f3874b.d()) {
                        j9.e(false);
                        if (!c(context)) {
                            return;
                        }
                    } else if (!a(context) || d()) {
                        if (j9.g()) {
                            j9.e(false);
                        } else {
                            j9.h(this.f3877e);
                        }
                        if (!c(context)) {
                            return;
                        }
                    } else {
                        new K(this, this).a();
                        if (!c(context)) {
                            return;
                        }
                    }
                    wakeLock.release();
                } catch (IOException e9) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e9.getMessage());
                    j9.e(false);
                    if (c(context)) {
                        wakeLock.release();
                    }
                }
            } catch (Throwable th) {
                if (c(context)) {
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
                throw th;
            }
        } catch (RuntimeException unused2) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
