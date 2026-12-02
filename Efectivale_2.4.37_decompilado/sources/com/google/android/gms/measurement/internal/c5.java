package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c5 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8163b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8164e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8165f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ o5 f8166g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c5(o5 o5Var, String str, String str2, String str3) {
        this.f8166g = o5Var;
        this.f8163b = str;
        this.f8164e = str2;
        this.f8165f = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8166g.f8510b;
        u9Var.e();
        u9Var2 = this.f8166g.f8510b;
        return u9Var2.W().a0(this.f8163b, this.f8164e, this.f8165f);
    }
}
