package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class i5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaw f8327b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8328e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ o5 f8329f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i5(o5 o5Var, zzaw zzawVar, String str) {
        this.f8329f = o5Var;
        this.f8327b = zzawVar;
        this.f8328e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8329f.f8510b;
        u9Var.e();
        u9Var2 = this.f8329f.f8510b;
        u9Var2.k(this.f8327b, this.f8328e);
    }
}
