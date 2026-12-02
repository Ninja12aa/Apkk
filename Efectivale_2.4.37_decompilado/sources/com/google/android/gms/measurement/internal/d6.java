package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class d6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8187b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8188e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d6(z6 z6Var, long j6) {
        this.f8188e = z6Var;
        this.f8187b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8188e.f8546a.F().f8123k.b(this.f8187b);
        this.f8188e.f8546a.b().q().b("Session timeout duration set", Long.valueOf(this.f8187b));
    }
}
