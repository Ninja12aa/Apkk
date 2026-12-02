package O3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I implements Runnable {

    /* renamed from: Y, reason: collision with root package name */
    public static final Object f3183Y = new Object();

    /* renamed from: Z, reason: collision with root package name */
    public static Boolean f3184Z;

    /* renamed from: a0, reason: collision with root package name */
    public static Boolean f3185a0;

    /* renamed from: H, reason: collision with root package name */
    public final Context f3186H;

    /* renamed from: L, reason: collision with root package name */
    public final s f3187L;

    /* renamed from: M, reason: collision with root package name */
    public final PowerManager.WakeLock f3188M;

    /* renamed from: Q, reason: collision with root package name */
    public final G f3189Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f3190X;

    public I(G g6, Context context, s sVar, long j) {
        this.f3189Q = g6;
        this.f3186H = context;
        this.f3190X = j;
        this.f3187L = sVar;
        this.f3188M = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f3183Y) {
            try {
                Boolean bool = f3185a0;
                if (bool == null) {
                    booleanValue = b(context, "android.permission.ACCESS_NETWORK_STATE", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f3185a0 = valueOf;
                booleanValue2 = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue2;
    }

    public static boolean b(Context context, String str, Boolean bool) {
        boolean z3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context.checkCallingOrSelfPermission(str) == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z3;
    }

    public static boolean c(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f3183Y) {
            try {
                Boolean bool = f3184Z;
                if (bool == null) {
                    booleanValue = b(context, "android.permission.WAKE_LOCK", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f3184Z = valueOf;
                booleanValue2 = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue2;
    }

    public final synchronized boolean d() {
        NetworkInfo networkInfo;
        boolean z3;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f3186H.getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } else {
                networkInfo = null;
            }
            if (networkInfo != null) {
                if (networkInfo.isConnected()) {
                    z3 = true;
                }
            }
            z3 = false;
        } catch (Throwable th) {
            throw th;
        }
        return z3;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        G g6 = this.f3189Q;
        Context context = this.f3186H;
        boolean c6 = c(context);
        PowerManager.WakeLock wakeLock = this.f3188M;
        if (c6) {
            wakeLock.acquire(AbstractC0418f.f3224a);
        }
        try {
            try {
                try {
                    g6.e(true);
                    if (!this.f3187L.d()) {
                        g6.e(false);
                        if (c(context)) {
                            try {
                                wakeLock.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (a(context) && !d()) {
                        new H(this, this).a();
                        if (c(context)) {
                            try {
                                wakeLock.release();
                                return;
                            } catch (RuntimeException unused2) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (g6.g()) {
                        g6.e(false);
                    } else {
                        g6.h(this.f3190X);
                    }
                    if (c(context)) {
                        wakeLock.release();
                    }
                } catch (IOException e5) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e5.getMessage());
                    g6.e(false);
                    if (c(context)) {
                        wakeLock.release();
                    }
                }
            } catch (RuntimeException unused3) {
                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
            }
        } catch (Throwable th) {
            if (c(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
