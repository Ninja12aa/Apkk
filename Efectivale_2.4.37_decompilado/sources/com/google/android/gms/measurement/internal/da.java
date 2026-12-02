package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class da implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcf f8198b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8199e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public da(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar) {
        this.f8199e = appMeasurementDynamiteService;
        this.f8198b = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8199e.f8020b.N().D(this.f8198b, this.f8199e.f8020b.n());
    }
}
