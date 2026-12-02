package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8549b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f8550e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzlc f8551f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ n8 f8552g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p7(n8 n8Var, zzq zzqVar, boolean z6, zzlc zzlcVar) {
        this.f8552g = n8Var;
        this.f8549b = zzqVar;
        this.f8550e = z6;
        this.f8551f = zzlcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        zzlc zzlcVar;
        n8 n8Var = this.f8552g;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        t1.e.m(this.f8549b);
        n8 n8Var2 = this.f8552g;
        if (this.f8550e) {
            zzlcVar = null;
        } else {
            zzlcVar = this.f8551f;
        }
        n8Var2.r(zzeeVar, zzlcVar, this.f8549b);
        this.f8552g.E();
    }
}
