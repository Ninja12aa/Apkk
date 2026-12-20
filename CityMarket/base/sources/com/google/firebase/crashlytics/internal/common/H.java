package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f21509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p183l7.f f21510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1246k<Void> f21512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f21515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1246k<Void> f21516h;

    public H(p183l7.f fVar) {
        Boolean boolValueOf;
        Object obj = new Object();
        this.f21511c = obj;
        this.f21512d = new C1246k<>();
        this.f21513e = false;
        this.f21514f = false;
        this.f21516h = new C1246k<>();
        fVar.a();
        Context context = fVar.f33069a;
        this.f21510b = fVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f21509a = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f21514f = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        this.f21515g = boolValueOf == null ? a(context) : boolValueOf;
        synchronized (obj) {
            try {
                if (b()) {
                    this.f21512d.d(null);
                    this.f21513e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Boolean a(Context context) {
        Boolean boolValueOf;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e10) {
            p293s7.f.f35828b.c("Could not read data collection permission from manifest", e10);
        }
        if (boolValueOf == null) {
            this.f21514f = false;
            return null;
        }
        this.f21514f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolValueOf));
    }

    public final synchronized boolean b() {
        boolean zK;
        String str;
        Boolean bool = this.f21515g;
        if (bool != null) {
            zK = bool.booleanValue();
        } else {
            try {
                zK = this.f21510b.k();
            } catch (IllegalStateException unused) {
                zK = false;
            }
        }
        String str2 = zK ? "ENABLED" : "DISABLED";
        if (this.f21515g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f21514f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        p293s7.f.f35828b.b(androidx.camera.camera2.pipe.internal.j.n("Crashlytics automatic data collection ", str2, " by ", str, "."), null);
        return zK;
    }
}
