package J5;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class F implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f3842a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f3843b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseMessaging f3844c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadPoolExecutor f3845d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C3.a("firebase-iid-executor"));

    public F(FirebaseMessaging firebaseMessaging, long j9) {
        this.f3844c = firebaseMessaging;
        this.f3842a = j9;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.f10961b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f3843b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f3844c.f10961b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() {
        try {
            if (this.f3844c.a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e9) {
            String message = e9.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e9.getMessage() != null) {
                    throw e9;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e9.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        B q4 = B.q();
        FirebaseMessaging firebaseMessaging = this.f3844c;
        boolean t5 = q4.t(firebaseMessaging.f10961b);
        PowerManager.WakeLock wakeLock = this.f3843b;
        if (t5) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f10969j = true;
                }
                if (!firebaseMessaging.f10968i.d()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f10969j = false;
                    }
                    if (B.q().t(firebaseMessaging.f10961b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (B.q().s(firebaseMessaging.f10961b) && !a()) {
                    E e9 = new E();
                    e9.f3840b = this;
                    e9.a();
                    if (B.q().t(firebaseMessaging.f10961b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (b()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f10969j = false;
                    }
                } else {
                    firebaseMessaging.l(this.f3842a);
                }
                if (B.q().t(firebaseMessaging.f10961b)) {
                    wakeLock.release();
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f10969j = false;
                    if (B.q().t(firebaseMessaging.f10961b)) {
                        wakeLock.release();
                    }
                }
            }
        } catch (Throwable th) {
            if (B.q().t(firebaseMessaging.f10961b)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
