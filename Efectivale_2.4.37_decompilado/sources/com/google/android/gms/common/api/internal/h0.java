package com.google.android.gms.common.api.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7217b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ k0 f7218e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(k0 k0Var, int i6) {
        this.f7218e = k0Var;
        this.f7217b = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7218e.h(this.f7217b);
    }
}
