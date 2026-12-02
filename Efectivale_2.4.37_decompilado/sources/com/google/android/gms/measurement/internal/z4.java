package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class z4 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzac f8862b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o5 f8863e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z4(o5 o5Var, zzac zzacVar) {
        this.f8863e = o5Var;
        this.f8862b = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9 u9Var3;
        u9Var = this.f8863e.f8510b;
        u9Var.e();
        if (this.f8862b.f8890f.t0() == null) {
            u9Var3 = this.f8863e.f8510b;
            u9Var3.s(this.f8862b);
        } else {
            u9Var2 = this.f8863e.f8510b;
            u9Var2.y(this.f8862b);
        }
    }
}
