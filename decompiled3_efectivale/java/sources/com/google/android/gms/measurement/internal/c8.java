package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8168b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f8169e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzaw f8170f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f8171g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n8 f8172h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c8(n8 n8Var, boolean z6, zzq zzqVar, boolean z7, zzaw zzawVar, String str) {
        this.f8172h = n8Var;
        this.f8168b = zzqVar;
        this.f8169e = z7;
        this.f8170f = zzawVar;
        this.f8171g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        zzaw zzawVar;
        n8 n8Var = this.f8172h;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        t1.e.m(this.f8168b);
        n8 n8Var2 = this.f8172h;
        if (this.f8169e) {
            zzawVar = null;
        } else {
            zzawVar = this.f8170f;
        }
        n8Var2.r(zzeeVar, zzawVar, this.f8168b);
        this.f8172h.E();
    }
}
