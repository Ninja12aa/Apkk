package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n9 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8495b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ u9 f8496e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n9(u9 u9Var, zzq zzqVar) {
        this.f8496e = u9Var;
        this.f8495b = zzqVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        h V = this.f8496e.V((String) t1.e.m(this.f8495b.f8911b));
        g gVar = g.ANALYTICS_STORAGE;
        if (V.i(gVar) && h.b(this.f8495b.f8932y).i(gVar)) {
            return this.f8496e.S(this.f8495b).e0();
        }
        this.f8496e.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
