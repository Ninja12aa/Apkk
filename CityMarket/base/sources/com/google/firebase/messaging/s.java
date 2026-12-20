package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22397e = 0;

    public s(Context context) {
        this.f22393a = context;
    }

    public static String b(p183l7.f fVar) {
        fVar.a();
        p183l7.k kVar = fVar.f33071c;
        String str = kVar.f33088e;
        if (str != null) {
            return str;
        }
        fVar.a();
        String str2 = kVar.f33085b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final synchronized String a() {
        try {
            if (this.f22394b == null) {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f22394b;
    }

    public final synchronized int c() {
        PackageInfo packageInfoD;
        try {
            if (this.f22396d == 0 && (packageInfoD = d("com.google.android.gms")) != null) {
                this.f22396d = packageInfoD.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f22396d;
    }

    public final PackageInfo d(String str) {
        try {
            return this.f22393a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    public final boolean e() {
        int i10;
        synchronized (this) {
            i10 = this.f22397e;
            if (i10 == 0) {
                PackageManager packageManager = this.f22393a.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i10 = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        this.f22397e = 2;
                    } else {
                        this.f22397e = 2;
                    }
                    i10 = 2;
                }
            }
        }
        return i10 != 0;
    }

    public final synchronized void f() {
        PackageInfo packageInfoD = d(this.f22393a.getPackageName());
        if (packageInfoD != null) {
            this.f22394b = Integer.toString(packageInfoD.versionCode);
            this.f22395c = packageInfoD.versionName;
        }
    }
}
