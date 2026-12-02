package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8358b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8359e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8360f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ z6 f8361g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j6(z6 z6Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f8361g = z6Var;
        this.f8358b = atomicReference;
        this.f8359e = str2;
        this.f8360f = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8361g.f8546a.L().U(this.f8358b, null, this.f8359e, this.f8360f);
    }
}
