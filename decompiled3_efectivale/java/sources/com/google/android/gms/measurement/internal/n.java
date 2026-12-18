package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzgt f8451b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o f8452e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(o oVar, zzgt zzgtVar) {
        this.f8452e = oVar;
        this.f8451b = zzgtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8451b.d();
        if (c.a()) {
            this.f8451b.a().z(this);
            return;
        }
        boolean e6 = this.f8452e.e();
        this.f8452e.f8506c = 0L;
        if (e6) {
            this.f8452e.c();
        }
    }
}
