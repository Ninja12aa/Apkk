package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzoz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f8663b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f8664e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f8665f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f8666g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ h f8667h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ z6 f8668i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t6(z6 z6Var, h hVar, int i6, long j6, boolean z6, h hVar2) {
        this.f8668i = z6Var;
        this.f8663b = hVar;
        this.f8664e = i6;
        this.f8665f = j6;
        this.f8666g = z6;
        this.f8667h = hVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8668i.J(this.f8663b);
        z6.c0(this.f8668i, this.f8663b, this.f8664e, this.f8665f, false, this.f8666g);
        zzoz.zzc();
        if (this.f8668i.f8546a.z().B(null, b3.f8103u0)) {
            z6.b0(this.f8668i, this.f8663b, this.f8667h);
        }
    }
}
