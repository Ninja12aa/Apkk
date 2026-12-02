package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k9 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f8390b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ u9 f8391e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k9(u9 u9Var, w9 w9Var) {
        this.f8391e = u9Var;
        this.f8390b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9.k0(this.f8391e, this.f8390b);
        this.f8391e.x();
    }
}
