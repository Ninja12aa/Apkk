package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class l5 implements Callable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8407b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ o5 f8408e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l5(o5 o5Var, String str) {
        this.f8408e = o5Var;
        this.f8407b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        u9 u9Var;
        u9 u9Var2;
        u9Var = this.f8408e.f8510b;
        u9Var.e();
        u9Var2 = this.f8408e.f8510b;
        return u9Var2.W().c0(this.f8407b);
    }
}
