package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class y4 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzac f8838b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzq f8839e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ o5 f8840f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y4(o5 o5Var, zzac zzacVar, zzq zzqVar) {
        this.f8840f = o5Var;
        this.f8838b = zzacVar;
        this.f8839e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9 u9Var3;
        u9Var = this.f8840f.f8510b;
        u9Var.e();
        if (this.f8838b.f8890f.t0() == null) {
            u9Var3 = this.f8840f.f8510b;
            u9Var3.t(this.f8838b, this.f8839e);
        } else {
            u9Var2 = this.f8840f.f8510b;
            u9Var2.z(this.f8838b, this.f8839e);
        }
    }
}
