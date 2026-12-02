package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class f5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8248b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o5 f8249e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f5(o5 o5Var, zzq zzqVar) {
        this.f8249e = o5Var;
        this.f8248b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8249e.f8510b;
        u9Var.e();
        u9Var2 = this.f8249e.f8510b;
        zzq zzqVar = this.f8248b;
        u9Var2.a().h();
        u9Var2.g();
        t1.e.g(zzqVar.f8911b);
        u9Var2.S(zzqVar);
    }
}
