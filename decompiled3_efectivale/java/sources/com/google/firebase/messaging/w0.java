package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class w0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final long f11128b;

    /* renamed from: e, reason: collision with root package name */
    private final PowerManager.WakeLock f11129e;

    /* renamed from: f, reason: collision with root package name */
    private final FirebaseMessaging f11130f;

    /* renamed from: g, reason: collision with root package name */
    ExecutorService f11131g = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b2.b("firebase-iid-executor"));

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private w0 f11132a;

        public a(w0 w0Var) {
            this.f11132a = w0Var;
        }

        public void a() {
            w0.c();
            this.f11132a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            w0 w0Var = this.f11132a;
            if (w0Var == null || !w0Var.d()) {
                return;
            }
            w0.c();
            this.f11132a.f11130f.d(this.f11132a, 0L);
            this.f11132a.b().unregisterReceiver(this);
            this.f11132a = null;
        }
    }

    public w0(FirebaseMessaging firebaseMessaging, long j6) {
        this.f11130f = firebaseMessaging;
        this.f11128b = j6;
        PowerManager.WakeLock newWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f11129e = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return false;
    }

    Context b() {
        return this.f11130f.e();
    }

    boolean d() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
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

    boolean e() {
        try {
            if (this.f11130f.c() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            return true;
        } catch (IOException e6) {
            if (d0.f(e6.getMessage())) {
                String message = e6.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 52);
                sb.append("Token retrieval failed: ");
                sb.append(message);
                sb.append(". Will retry token retrieval");
                Log.w("FirebaseMessaging", sb.toString());
                return false;
            }
            if (e6.getMessage() == null) {
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            throw e6;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (s0.b().e(b())) {
            this.f11129e.acquire();
        }
        try {
            try {
                this.f11130f.v(true);
                if (!this.f11130f.n()) {
                    this.f11130f.v(false);
                    if (!s0.b().e(b())) {
                        return;
                    }
                } else if (s0.b().d(b()) && !d()) {
                    new a(this).a();
                    if (!s0.b().e(b())) {
                        return;
                    }
                } else {
                    if (e()) {
                        this.f11130f.v(false);
                    } else {
                        this.f11130f.z(this.f11128b);
                    }
                    if (!s0.b().e(b())) {
                        return;
                    }
                }
            } catch (IOException e6) {
                String message = e6.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 93);
                sb.append("Topic sync or token retrieval failed on hard failure exceptions: ");
                sb.append(message);
                sb.append(". Won't retry the operation.");
                Log.e("FirebaseMessaging", sb.toString());
                this.f11130f.v(false);
                if (!s0.b().e(b())) {
                    return;
                }
            }
            this.f11129e.release();
        } catch (Throwable th) {
            if (s0.b().e(b())) {
                this.f11129e.release();
            }
            throw th;
        }
    }
}
