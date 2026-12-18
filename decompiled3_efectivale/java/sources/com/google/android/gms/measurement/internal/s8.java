package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
