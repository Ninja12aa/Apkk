package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ f7 f8332b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ f7 f8333e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f8334f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f8335g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n7 f8336h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i7(n7 n7Var, f7 f7Var, f7 f7Var2, long j6, boolean z6) {
        this.f8336h = n7Var;
        this.f8332b = f7Var;
        this.f8333e = f7Var2;
        this.f8334f = j6;
        this.f8335g = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8336h.o(this.f8332b, this.f8333e, this.f8334f, this.f8335g, null);
    }
}
