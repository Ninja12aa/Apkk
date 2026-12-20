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
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: TopicsSyncTask.java */
/* JADX INFO: loaded from: classes.dex */
public class L implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f22277f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f22278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Boolean f22279h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f22281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PowerManager.WakeLock f22282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f22283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f22284e;

    /* JADX INFO: compiled from: TopicsSyncTask.java */
    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public L f22285a;

        public a(L l9) {
            this.f22285a = l9;
        }

        public final void a() {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            L.this.f22280a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public final synchronized void onReceive(Context context, Intent intent) {
            try {
                L l9 = this.f22285a;
                if (l9 == null) {
                    return;
                }
                if (l9.d()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    L l10 = this.f22285a;
                    l10.f22283d.f22274e.schedule(l10, 0L, TimeUnit.SECONDS);
                    context.unregisterReceiver(this);
                    this.f22285a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public L(K k10, Context context, s sVar, long j10) {
        this.f22283d = k10;
        this.f22280a = context;
        this.f22284e = j10;
        this.f22281b = sVar;
        this.f22282c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (f22277f) {
            try {
                Boolean bool = f22279h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f22279h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z10;
    }

    public static boolean c(Context context) {
        boolean zBooleanValue;
        synchronized (f22277f) {
            try {
                Boolean bool = f22278g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f22278g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final synchronized boolean d() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f22280a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        K k10 = this.f22283d;
        Context context = this.f22280a;
        boolean zC = c(context);
        PowerManager.WakeLock wakeLock = this.f22282c;
        if (zC) {
            wakeLock.acquire(C2465d.f22327a);
        }
        try {
            k10.c(true);
            if (!this.f22281b.e()) {
                k10.c(false);
            } else if (a(context) && !d()) {
                new a(this).a();
            } else {
                if (k10.d()) {
                    k10.c(false);
                } else {
                    k10.e(this.f22284e);
                }
            }
        } catch (IOException e10) {
            Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
            k10.c(false);
        } finally {
            if (c(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
        }
    }
}
