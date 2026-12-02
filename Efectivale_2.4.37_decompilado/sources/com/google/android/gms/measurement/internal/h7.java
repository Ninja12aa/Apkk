package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f8310b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ f7 f8311e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ f7 f8312f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f8313g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n7 f8314h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h7(n7 n7Var, Bundle bundle, f7 f7Var, f7 f7Var2, long j6) {
        this.f8314h = n7Var;
        this.f8310b = bundle;
        this.f8311e = f7Var;
        this.f8312f = f7Var2;
        this.f8313g = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n7.w(this.f8314h, this.f8310b, this.f8311e, this.f8312f, this.f8313g);
    }
}
