package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzlc f8382b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzq f8383e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ o5 f8384f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k5(o5 o5Var, zzlc zzlcVar, zzq zzqVar) {
        this.f8384f = o5Var;
        this.f8382b = zzlcVar;
        this.f8383e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9 u9Var3;
        u9Var = this.f8384f.f8510b;
        u9Var.e();
        if (this.f8382b.t0() == null) {
            u9Var3 = this.f8384f.f8510b;
            u9Var3.u(this.f8382b, this.f8383e);
        } else {
            u9Var2 = this.f8384f.f8510b;
            u9Var2.B(this.f8382b, this.f8383e);
        }
    }
}
