package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class h5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaw f8305b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzq f8306e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ o5 f8307f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h5(o5 o5Var, zzaw zzawVar, zzq zzqVar) {
        this.f8307f = o5Var;
        this.f8305b = zzawVar;
        this.f8306e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8307f.F0(this.f8307f.D0(this.f8305b, this.f8306e), this.f8306e);
    }
}
