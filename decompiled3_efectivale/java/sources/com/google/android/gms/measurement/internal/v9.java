package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class v9 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ea f8789b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8790e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v9(AppMeasurementDynamiteService appMeasurementDynamiteService, ea eaVar) {
        this.f8790e = appMeasurementDynamiteService;
        this.f8789b = eaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8790e.f8020b.I().H(this.f8789b);
    }
}
