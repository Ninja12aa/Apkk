package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class y0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8835b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z1 f8836e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(z1 z1Var, long j6) {
        this.f8836e = z1Var;
        this.f8835b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8836e.q(this.f8835b);
    }
}
