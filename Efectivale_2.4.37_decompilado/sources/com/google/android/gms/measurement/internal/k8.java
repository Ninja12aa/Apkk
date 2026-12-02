package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
