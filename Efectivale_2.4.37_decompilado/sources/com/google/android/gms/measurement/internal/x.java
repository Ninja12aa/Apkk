package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8815b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ long f8816e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ z1 f8817f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(z1 z1Var, String str, long j6) {
        this.f8817f = z1Var;
        this.f8815b = str;
        this.f8816e = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1.j(this.f8817f, this.f8815b, this.f8816e);
    }
}
