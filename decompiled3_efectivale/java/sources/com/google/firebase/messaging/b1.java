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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b1 implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    private static final Object f11021i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private static Boolean f11022j;

    /* renamed from: k, reason: collision with root package name */
    private static Boolean f11023k;

    /* renamed from: b, reason: collision with root package name */
    private final Context f11024b;

    /* renamed from: e, reason: collision with root package name */
    private final i0 f11025e;

    /* renamed from: f, reason: collision with root package name */
    private final PowerManager.WakeLock f11026f;

    /* renamed from: g, reason: collision with root package name */
    private final a1 f11027g;

    /* renamed from: h, reason: collision with root package name */
    private final long f11028h;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private b1 f11029a;

        public a(b1 b1Var) {
            this.f11029a = b1Var;
        }

        public void a() {
            b1.d();
            b1.this.f11024b.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            b1 b1Var = this.f11029a;
            if (b1Var == null) {
                return;
            }
            if (!b1Var.i()) {
                return;
            }
            b1.d();
            this.f11029a.f11027g.l(this.f11029a, 0L);
            context.unregisterReceiver(this);
            this.f11029a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(a1 a1Var, Context context, i0 i0Var, long j6) {
        this.f11027g = a1Var;
        this.f11024b = context;
        this.f11028h = j6;
        this.f11025e = i0Var;
        this.f11026f = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    static /* bridge */ /* synthetic */ boolean d() {
        return j();
    }

    private static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 142);
        sb.append("Missing Permission: ");
        sb.append(str);
        sb.append(". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        return sb.toString();
    }

    private static boolean f(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f11021i) {
            try {
                Boolean bool = f11023k;
                if (bool == null) {
                    booleanValue = g(context, "android.permission.ACCESS_NETWORK_STATE", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f11023k = valueOf;
                booleanValue2 = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue2;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        boolean z6;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context.checkCallingOrSelfPermission(str) == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6 && Log.isLoggable("FirebaseMessaging", 3)) {
            e(str);
            return false;
        }
        return z6;
    }

    private static boolean h(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f11021i) {
            try {
                Boolean bool = f11022j;
                if (bool == null) {
                    booleanValue = g(context, "android.permission.WAKE_LOCK", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f11022j = valueOf;
                booleanValue2 = valueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f11024b.getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } else {
                networkInfo = null;
            }
            if (networkInfo != null) {
                if (networkInfo.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean j() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (h(this.f11024b)) {
            this.f11026f.acquire(c.f11031a);
        }
        try {
            try {
                this.f11027g.n(true);
                if (!this.f11025e.g()) {
                    this.f11027g.n(false);
                    if (h(this.f11024b)) {
                        try {
                            this.f11026f.release();
                            return;
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                            return;
                        }
                    }
                    return;
                }
                if (f(this.f11024b) && !i()) {
                    new a(this).a();
                    if (h(this.f11024b)) {
                        try {
                            this.f11026f.release();
                            return;
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                            return;
                        }
                    }
                    return;
                }
                if (this.f11027g.r()) {
                    this.f11027g.n(false);
                } else {
                    this.f11027g.s(this.f11028h);
                }
                if (h(this.f11024b)) {
                    try {
                        this.f11026f.release();
                    } catch (RuntimeException unused3) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
            } catch (Throwable th) {
                if (h(this.f11024b)) {
                    try {
                        this.f11026f.release();
                    } catch (RuntimeException unused4) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            String valueOf = String.valueOf(e6.getMessage());
            if (valueOf.length() != 0) {
                str = "Failed to sync topics. Won't retry sync. ".concat(valueOf);
            } else {
                str = new String("Failed to sync topics. Won't retry sync. ");
            }
            Log.e("FirebaseMessaging", str);
            this.f11027g.n(false);
            if (h(this.f11024b)) {
                try {
                    this.f11026f.release();
                } catch (RuntimeException unused5) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
        }
    }
}
