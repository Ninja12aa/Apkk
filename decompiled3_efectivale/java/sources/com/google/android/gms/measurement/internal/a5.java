package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class a5 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8040b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8041e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8042f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ o5 f8043g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a5(o5 o5Var, String str, String str2, String str3) {
        this.f8043g = o5Var;
        this.f8040b = str;
        this.f8041e = str2;
        this.f8042f = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8043g.f8510b;
        u9Var.e();
        u9Var2 = this.f8043g.f8510b;
        return u9Var2.W().d0(this.f8040b, this.f8041e, this.f8042f);
    }
}
