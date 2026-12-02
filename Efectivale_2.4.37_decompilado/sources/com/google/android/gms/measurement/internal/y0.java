package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
