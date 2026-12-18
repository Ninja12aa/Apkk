package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8283b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8284e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g6(z6 z6Var, long j6) {
        this.f8284e = z6Var;
        this.f8283b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8284e.z(this.f8283b, true);
        this.f8284e.f8546a.L().S(new AtomicReference());
    }
}
