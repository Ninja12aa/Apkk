package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11076a;

    /* renamed from: b, reason: collision with root package name */
    private String f11077b;

    /* renamed from: c, reason: collision with root package name */
    private String f11078c;

    /* renamed from: d, reason: collision with root package name */
    private int f11079d;

    /* renamed from: e, reason: collision with root package name */
    private int f11080e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(Context context) {
        this.f11076a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(FirebaseApp firebaseApp) {
        String d6 = firebaseApp.m().d();
        if (d6 != null) {
            return d6;
        }
        String c7 = firebaseApp.m().c();
        if (!c7.startsWith("1:")) {
            return c7;
        }
        String[] split = c7.split(":");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f11076a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e6) {
            Log.w("FirebaseMessaging", "Failed to find package ".concat(e6.toString()));
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo f6 = f(this.f11076a.getPackageName());
        if (f6 != null) {
            this.f11077b = Integer.toString(f6.versionCode);
            this.f11078c = f6.versionName;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String a() {
        try {
            if (this.f11077b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11077b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String b() {
        try {
            if (this.f11078c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11078c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int d() {
        PackageInfo f6;
        try {
            if (this.f11079d == 0 && (f6 = f("com.google.android.gms")) != null) {
                this.f11079d = f6.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11079d;
    }

    synchronized int e() {
        int i6 = this.f11080e;
        if (i6 != 0) {
            return i6;
        }
        PackageManager packageManager = this.f11076a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i7 = 1;
        if (!a2.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.f11080e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
            this.f11080e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (a2.m.h()) {
            this.f11080e = 2;
            i7 = 2;
        } else {
            this.f11080e = 1;
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        if (e() != 0) {
            return true;
        }
        return false;
    }
}
