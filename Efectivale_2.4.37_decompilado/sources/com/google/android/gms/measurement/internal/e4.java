package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e4 {

    /* renamed from: a, reason: collision with root package name */
    final v4 f8219a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e4(u9 u9Var) {
        this.f8219a = u9Var.c0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        try {
            c2.b a7 = c2.c.a(this.f8219a.f());
            if (a7 == null) {
                this.f8219a.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            }
            if (a7.e("com.android.vending", 128).versionCode < 80837300) {
                return false;
            }
            return true;
        } catch (Exception e6) {
            this.f8219a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e6);
            return false;
        }
    }
}
