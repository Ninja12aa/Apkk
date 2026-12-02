package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.FirebaseApp;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10494a;

    /* renamed from: b, reason: collision with root package name */
    private final FirebaseApp f10495b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f10496c;

    /* renamed from: d, reason: collision with root package name */
    com.google.android.gms.tasks.d f10497d;

    /* renamed from: e, reason: collision with root package name */
    boolean f10498e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f10499f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f10500g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.tasks.d f10501h;

    public p(FirebaseApp firebaseApp) {
        Object obj = new Object();
        this.f10496c = obj;
        this.f10497d = new com.google.android.gms.tasks.d();
        this.f10498e = false;
        this.f10499f = false;
        this.f10501h = new com.google.android.gms.tasks.d();
        Context j6 = firebaseApp.j();
        this.f10495b = firebaseApp;
        this.f10494a = g.r(j6);
        Boolean b7 = b();
        this.f10500g = b7 == null ? a(j6) : b7;
        synchronized (obj) {
            try {
                if (d()) {
                    this.f10497d.e(null);
                    this.f10498e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean f6 = f(context);
        if (f6 == null) {
            this.f10499f = false;
            return null;
        }
        this.f10499f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(f6));
    }

    private Boolean b() {
        if (this.f10494a.contains("firebase_crashlytics_collection_enabled")) {
            this.f10499f = false;
            return Boolean.valueOf(this.f10494a.getBoolean("firebase_crashlytics_collection_enabled", true));
        }
        return null;
    }

    private void e(boolean z6) {
        String str;
        String str2;
        if (z6) {
            str = "ENABLED";
        } else {
            str = "DISABLED";
        }
        if (this.f10500g == null) {
            str2 = "global Firebase setting";
        } else if (this.f10499f) {
            str2 = "firebase_crashlytics_collection_enabled manifest flag";
        } else {
            str2 = "API";
        }
        n3.e.f().b(String.format("Crashlytics automatic data collection %s by %s.", str, str2));
    }

    private static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            }
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            n3.e.f().e("Could not read data collection permission from manifest", e6);
            return null;
        }
    }

    public void c(boolean z6) {
        if (z6) {
            this.f10501h.e(null);
            return;
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public synchronized boolean d() {
        boolean s6;
        try {
            Boolean bool = this.f10500g;
            if (bool != null) {
                s6 = bool.booleanValue();
            } else {
                s6 = this.f10495b.s();
            }
            e(s6);
        } catch (Throwable th) {
            throw th;
        }
        return s6;
    }

    public com.google.android.gms.tasks.c g() {
        com.google.android.gms.tasks.c a7;
        synchronized (this.f10496c) {
            a7 = this.f10497d.a();
        }
        return a7;
    }

    public com.google.android.gms.tasks.c h() {
        return e0.d(this.f10501h.a(), g());
    }
}
