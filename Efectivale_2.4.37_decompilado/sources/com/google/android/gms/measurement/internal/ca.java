package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class ca implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcf f8174b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8175e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8176f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8177g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ca(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2) {
        this.f8177g = appMeasurementDynamiteService;
        this.f8174b = zzcfVar;
        this.f8175e = str;
        this.f8176f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8177g.f8020b.L().T(this.f8174b, this.f8175e, this.f8176f);
    }
}
