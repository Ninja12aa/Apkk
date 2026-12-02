package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzoz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f8640b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ long f8641e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f8642f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f8643g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f8644h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ h f8645i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ z6 f8646j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s6(z6 z6Var, h hVar, long j6, int i6, long j7, boolean z6, h hVar2) {
        this.f8646j = z6Var;
        this.f8640b = hVar;
        this.f8641e = j6;
        this.f8642f = i6;
        this.f8643g = j7;
        this.f8644h = z6;
        this.f8645i = hVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8646j.J(this.f8640b);
        this.f8646j.z(this.f8641e, false);
        z6.c0(this.f8646j, this.f8640b, this.f8642f, this.f8643g, true, this.f8644h);
        zzoz.zzc();
        if (this.f8646j.f8546a.z().B(null, b3.f8103u0)) {
            z6.b0(this.f8646j, this.f8640b, this.f8645i);
        }
    }
}
