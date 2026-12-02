package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8189b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f8190e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzac f8191f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzac f8192g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n8 f8193h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d8(n8 n8Var, boolean z6, zzq zzqVar, boolean z7, zzac zzacVar, zzac zzacVar2) {
        this.f8193h = n8Var;
        this.f8189b = zzqVar;
        this.f8190e = z7;
        this.f8191f = zzacVar;
        this.f8192g = zzacVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        zzac zzacVar;
        n8 n8Var = this.f8193h;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        t1.e.m(this.f8189b);
        n8 n8Var2 = this.f8193h;
        if (this.f8190e) {
            zzacVar = null;
        } else {
            zzacVar = this.f8191f;
        }
        n8Var2.r(zzeeVar, zzacVar, this.f8189b);
        this.f8193h.E();
    }
}
