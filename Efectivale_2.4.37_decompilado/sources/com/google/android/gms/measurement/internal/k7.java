package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f8387b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n7 f8388e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k7(n7 n7Var, long j6) {
        this.f8388e = n7Var;
        this.f8387b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8388e.f8546a.y().n(this.f8387b);
        this.f8388e.f8480e = null;
    }
}
