package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class s8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ u9 f8650b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Runnable f8651e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s8(t8 t8Var, u9 u9Var, Runnable runnable) {
        this.f8650b = u9Var;
        this.f8651e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8650b.e();
        this.f8650b.l0(this.f8651e);
        this.f8650b.C();
    }
}
