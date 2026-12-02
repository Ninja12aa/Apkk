package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class v8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8787b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ d9 f8788e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v8(d9 d9Var, long j6) {
        this.f8788e = d9Var;
        this.f8787b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9.r(this.f8788e, this.f8787b);
    }
}
