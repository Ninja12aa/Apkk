package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class v6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcf f8783b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8784e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v6(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.f8784e = appMeasurementDynamiteService;
        this.f8783b = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8784e.f8020b.L().R(this.f8783b);
    }
}
