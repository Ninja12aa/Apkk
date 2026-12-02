package O3;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final long f3157H;

    /* renamed from: L, reason: collision with root package name */
    public final PowerManager.WakeLock f3158L;

    /* renamed from: M, reason: collision with root package name */
    public final FirebaseMessaging f3159M;

    /* renamed from: Q, reason: collision with root package name */
    public final ThreadPoolExecutor f3160Q = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new D2.a("firebase-iid-executor"));

    public C(FirebaseMessaging firebaseMessaging, long j) {
        this.f3159M = firebaseMessaging;
        this.f3157H = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.f7090b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f3158L = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f3159M.f7090b.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        try {
            if (this.f3159M.a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Token successfully retrieved");
                return true;
            }
            return true;
        } catch (IOException e5) {
            String message = e5.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e5.getMessage() == null) {
                    Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                    return false;
                }
                throw e5;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e5.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock = this.f3158L;
        y v6 = y.v();
        FirebaseMessaging firebaseMessaging = this.f3159M;
        if (v6.y(firebaseMessaging.f7090b)) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.j = true;
                }
                if (!firebaseMessaging.f7097i.d()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.j = false;
                    }
                    if (y.v().y(firebaseMessaging.f7090b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (y.v().x(firebaseMessaging.f7090b) && !a()) {
                    B b6 = new B();
                    b6.f3155b = this;
                    b6.a();
                    if (y.v().y(firebaseMessaging.f7090b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (b()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.j = false;
                    }
                } else {
                    firebaseMessaging.l(this.f3157H);
                }
                if (y.v().y(firebaseMessaging.f7090b)) {
                    wakeLock.release();
                }
            } catch (IOException e5) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e5.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.j = false;
                    if (y.v().y(firebaseMessaging.f7090b)) {
                        wakeLock.release();
                    }
                }
            }
        } catch (Throwable th) {
            if (y.v().y(firebaseMessaging.f7090b)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
