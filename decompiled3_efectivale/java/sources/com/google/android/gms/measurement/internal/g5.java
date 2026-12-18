package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class g5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8281b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o5 f8282e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g5(o5 o5Var, zzq zzqVar) {
        this.f8282e = o5Var;
        this.f8281b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8282e.f8510b;
        u9Var.e();
        u9Var2 = this.f8282e.f8510b;
        zzq zzqVar = this.f8281b;
        u9Var2.a().h();
        u9Var2.g();
        t1.e.g(zzqVar.f8911b);
        h b7 = h.b(zzqVar.f8932y);
        h V = u9Var2.V(zzqVar.f8911b);
        u9Var2.b().v().c("Setting consent, package, consent", zzqVar.f8911b, b7);
        u9Var2.A(zzqVar.f8911b, b7);
        if (b7.k(V)) {
            u9Var2.v(zzqVar);
        }
    }
}
