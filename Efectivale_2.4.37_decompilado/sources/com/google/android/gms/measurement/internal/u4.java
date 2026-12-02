package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u4 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x5 f8682b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ v4 f8683e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u4(v4 v4Var, x5 x5Var) {
        this.f8683e = v4Var;
        this.f8682b = x5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4.e(this.f8683e, this.f8682b);
        this.f8683e.m(this.f8682b.f8828g);
    }
}
