package com.google.android.gms.common;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class w {

    /* renamed from: e, reason: collision with root package name */
    private static final w f7580e = new w(true, 3, 1, null, null);

    /* renamed from: a, reason: collision with root package name */
    final boolean f7581a;

    /* renamed from: b, reason: collision with root package name */
    final String f7582b;

    /* renamed from: c, reason: collision with root package name */
    final Throwable f7583c;

    /* renamed from: d, reason: collision with root package name */
    final int f7584d;

    private w(boolean z6, int i6, int i7, String str, Throwable th) {
        this.f7581a = z6;
        this.f7584d = i6;
        this.f7582b = str;
        this.f7583c = th;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w b() {
        return f7580e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w c(String str) {
        return new w(false, 1, 5, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w d(String str, Throwable th) {
        return new w(false, 1, 5, str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w f(int i6) {
        return new w(true, i6, 1, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w g(int i6, int i7, String str, Throwable th) {
        return new w(false, i6, i7, str, th);
    }

    String a() {
        return this.f7582b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        if (!this.f7581a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (this.f7583c != null) {
                a();
            } else {
                a();
            }
        }
    }
}
