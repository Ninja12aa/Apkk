package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Boolean f8605b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8606e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r6(z6 z6Var, Boolean bool) {
        this.f8606e = z6Var;
        this.f8605b = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8606e.O(this.f8605b, true);
    }
}
