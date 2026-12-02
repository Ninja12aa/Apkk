package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b5 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8136b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8137e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8138f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ o5 f8139g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5(o5 o5Var, String str, String str2, String str3) {
        this.f8139g = o5Var;
        this.f8136b = str;
        this.f8137e = str2;
        this.f8138f = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8139g.f8510b;
        u9Var.e();
        u9Var2 = this.f8139g.f8510b;
        return u9Var2.W().d0(this.f8136b, this.f8137e, this.f8138f);
    }
}
