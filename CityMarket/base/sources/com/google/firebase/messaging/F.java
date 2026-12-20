package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SyncTask.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f22226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FirebaseMessaging f22227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"ThreadPoolCreation"})
    public final ThreadPoolExecutor f22228d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new p386y5.b("firebase-iid-executor"));

    /* JADX INFO: compiled from: SyncTask.java */
    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f22229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Context f22230b;

        public a(F f10) {
            this.f22229a = f10;
        }

        public final void a() {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            F f10 = this.f22229a;
            if (f10 != null) {
                Context context = f10.f22227c.f22237c;
                this.f22230b = context;
                context.registerReceiver(this, intentFilter);
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            F f10 = this.f22229a;
            if (f10 != null && f10.a()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                F f11 = this.f22229a;
                f11.f22227c.getClass();
                FirebaseMessaging.b(f11, 0L);
                Context context2 = this.f22230b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f22229a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    public F(FirebaseMessaging firebaseMessaging, long j10) {
        this.f22227c = firebaseMessaging;
        this.f22225a = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f22237c.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f22226b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f22227c.f22237c.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() throws IOException {
        try {
            if (this.f22227c.a(false) == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public final void run() {
        C cA = C.a();
        FirebaseMessaging firebaseMessaging = this.f22227c;
        boolean zC = cA.c(firebaseMessaging.f22237c);
        PowerManager.WakeLock wakeLock = this.f22226b;
        if (zC) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f22246l = true;
                }
                if (!firebaseMessaging.f22244j.e()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f22246l = false;
                    }
                    if (C.a().c(firebaseMessaging.f22237c)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (C.a().b(firebaseMessaging.f22237c) && !a()) {
                    new a(this).a();
                    if (C.a().c(firebaseMessaging.f22237c)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (b()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f22246l = false;
                    }
                } else {
                    firebaseMessaging.i(this.f22225a);
                }
                if (!C.a().c(firebaseMessaging.f22237c)) {
                    return;
                }
                wakeLock.release();
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f22246l = false;
                    if (!C.a().c(firebaseMessaging.f22237c)) {
                    }
                }
            }
        } catch (Throwable th) {
            if (C.a().c(firebaseMessaging.f22237c)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
