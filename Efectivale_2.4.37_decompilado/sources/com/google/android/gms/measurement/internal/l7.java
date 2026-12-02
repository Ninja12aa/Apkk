package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ f7 f8414b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ long f8415e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ n7 f8416f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l7(n7 n7Var, f7 f7Var, long j6) {
        this.f8416f = n7Var;
        this.f8414b = f7Var;
        this.f8415e = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8416f.p(this.f8414b, false, this.f8415e);
        n7 n7Var = this.f8416f;
        n7Var.f8480e = null;
        n7Var.f8546a.L().u(null);
    }
}
