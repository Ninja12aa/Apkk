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
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a1 implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    private static final Object f11007i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private static Boolean f11008j;

    /* renamed from: k, reason: collision with root package name */
    private static Boolean f11009k;

    /* renamed from: b, reason: collision with root package name */
    private final Context f11010b;

    /* renamed from: e, reason: collision with root package name */
    private final h0 f11011e;

    /* renamed from: f, reason: collision with root package name */
    private final PowerManager.WakeLock f11012f;

    /* renamed from: g, reason: collision with root package name */
    private final z0 f11013g;

    /* renamed from: h, reason: collision with root package name */
    private final long f11014h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private a1 f11015a;

        public a(a1 a1Var) {
            this.f11015a = a1Var;
        }

        public void a() {
            a1.d();
            a1.this.f11010b.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            a1 a1Var = this.f11015a;
            if (a1Var == null) {
                return;
            }
            if (!a1Var.i()) {
                return;
            }
            a1.d();
            this.f11015a.f11013g.k(this.f11015a, 0L);
            context.unregisterReceiver(this);
            this.f11015a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(z0 z0Var, Context context, h0 h0Var, long j6) {
        this.f11013g = z0Var;
        this.f11010b = context;
        this.f11014h = j6;
        this.f11011e = h0Var;
        this.f11012f = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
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
        synchronized (f11007i) {
            try {
                Boolean bool = f11009k;
                if (bool == null) {
                    booleanValue = g(context, "android.permission.ACCESS_NETWORK_STATE", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f11009k = valueOf;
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
        synchronized (f11007i) {
            try {
                Boolean bool = f11008j;
                if (bool == null) {
                    booleanValue = g(context, "android.permission.WAKE_LOCK", bool);
                } else {
                    booleanValue = bool.booleanValue();
                }
                Boolean valueOf = Boolean.valueOf(booleanValue);
                f11008j = valueOf;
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
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f11010b.getSystemService("connectivity");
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
        if (h(this.f11010b)) {
            this.f11012f.acquire(c.f11025a);
        }
        try {
            try {
                this.f11013g.l(true);
                if (!this.f11011e.g()) {
                    this.f11013g.l(false);
                    if (h(this.f11010b)) {
                        try {
                            this.f11012f.release();
                            return;
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                            return;
                        }
                    }
                    return;
                }
                if (f(this.f11010b) && !i()) {
                    new a(this).a();
                    if (h(this.f11010b)) {
                        try {
                            this.f11012f.release();
                            return;
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                            return;
                        }
                    }
                    return;
                }
                if (this.f11013g.o()) {
                    this.f11013g.l(false);
                } else {
                    this.f11013g.p(this.f11014h);
                }
                if (h(this.f11010b)) {
                    try {
                        this.f11012f.release();
                    } catch (RuntimeException unused3) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
            } catch (Throwable th) {
                if (h(this.f11010b)) {
                    try {
                        this.f11012f.release();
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
            this.f11013g.l(false);
            if (h(this.f11010b)) {
                try {
                    this.f11012f.release();
                } catch (RuntimeException unused5) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
        }
    }
}
