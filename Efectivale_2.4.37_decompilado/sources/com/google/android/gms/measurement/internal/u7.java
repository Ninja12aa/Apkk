package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcf f8688b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzaw f8689e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8690f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8691g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u7(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, zzaw zzawVar, String str) {
        this.f8691g = appMeasurementDynamiteService;
        this.f8688b = zzcfVar;
        this.f8689e = zzawVar;
        this.f8690f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8691g.f8020b.L().p(this.f8688b, this.f8689e, this.f8690f);
    }
}
