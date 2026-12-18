package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class k8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ m8 f8389b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k8(m8 m8Var) {
        this.f8389b = m8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8 n8Var = this.f8389b.f8447c;
        Context f6 = n8Var.f8546a.f();
        this.f8389b.f8447c.f8546a.d();
        n8.M(n8Var, new ComponentName(f6, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
