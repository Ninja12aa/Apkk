package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzcf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcf f8692b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8693e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8694f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f8695g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8696h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u8(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, String str, String str2, boolean z6) {
        this.f8696h = appMeasurementDynamiteService;
        this.f8692b = zzcfVar;
        this.f8693e = str;
        this.f8694f = str2;
        this.f8695g = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8696h.f8020b.L().V(this.f8692b, this.f8693e, this.f8694f, this.f8695g);
    }
}
