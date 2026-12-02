package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class i8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ComponentName f8337b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ m8 f8338e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i8(m8 m8Var, ComponentName componentName) {
        this.f8338e = m8Var;
        this.f8337b = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n8.M(this.f8338e.f8447c, this.f8337b);
    }
}
