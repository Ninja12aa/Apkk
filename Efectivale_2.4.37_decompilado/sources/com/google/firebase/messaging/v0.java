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
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final long f11117b;

    /* renamed from: e, reason: collision with root package name */
    private final PowerManager.WakeLock f11118e;

    /* renamed from: f, reason: collision with root package name */
    private final FirebaseMessaging f11119f;

    /* renamed from: g, reason: collision with root package name */
    ExecutorService f11120g = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b2.b("firebase-iid-executor"));

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private v0 f11121a;

        public a(v0 v0Var) {
            this.f11121a = v0Var;
        }

        public void a() {
            v0.c();
            this.f11121a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            v0 v0Var = this.f11121a;
            if (v0Var == null || !v0Var.d()) {
                return;
            }
            v0.c();
            this.f11121a.f11119f.d(this.f11121a, 0L);
            this.f11121a.b().unregisterReceiver(this);
            this.f11121a = null;
        }
    }

    public v0(FirebaseMessaging firebaseMessaging, long j6) {
        this.f11119f = firebaseMessaging;
        this.f11117b = j6;
        PowerManager.WakeLock newWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f11118e = newWakeLock;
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
        return this.f11119f.e();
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
            if (this.f11119f.c() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            return true;
        } catch (IOException e6) {
            if (c0.f(e6.getMessage())) {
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
        if (r0.b().e(b())) {
            this.f11118e.acquire();
        }
        try {
            try {
                this.f11119f.t(true);
                if (!this.f11119f.m()) {
                    this.f11119f.t(false);
                    if (!r0.b().e(b())) {
                        return;
                    }
                } else if (r0.b().d(b()) && !d()) {
                    new a(this).a();
                    if (!r0.b().e(b())) {
                        return;
                    }
                } else {
                    if (e()) {
                        this.f11119f.t(false);
                    } else {
                        this.f11119f.w(this.f11117b);
                    }
                    if (!r0.b().e(b())) {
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
                this.f11119f.t(false);
                if (!r0.b().e(b())) {
                    return;
                }
            }
            this.f11118e.release();
        } catch (Throwable th) {
            if (r0.b().e(b())) {
                this.f11118e.release();
            }
            throw th;
        }
    }
}
