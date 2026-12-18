package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class s3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f8624b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ t3 f8625e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s3(t3 t3Var, boolean z6) {
        this.f8625e = t3Var;
        this.f8624b = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9Var = this.f8625e.f8655a;
        u9Var.o(this.f8624b);
    }
}
