package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class w8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8812b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ d9 f8813e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w8(d9 d9Var, long j6) {
        this.f8813e = d9Var;
        this.f8812b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9.q(this.f8813e, this.f8812b);
    }
}
