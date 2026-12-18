package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class e5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8220b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o5 f8221e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e5(o5 o5Var, zzq zzqVar) {
        this.f8221e = o5Var;
        this.f8220b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8221e.f8510b;
        u9Var.e();
        u9Var2 = this.f8221e.f8510b;
        u9Var2.v(this.f8220b);
    }
}
