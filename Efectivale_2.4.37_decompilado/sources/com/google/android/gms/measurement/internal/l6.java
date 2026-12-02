package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8409b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8410e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8411f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f8412g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ z6 f8413h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l6(z6 z6Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z6) {
        this.f8413h = z6Var;
        this.f8409b = atomicReference;
        this.f8410e = str2;
        this.f8411f = str3;
        this.f8412g = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8413h.f8546a.L().W(this.f8409b, null, this.f8410e, this.f8411f, this.f8412g);
    }
}
