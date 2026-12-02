package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final long f8849b;

    /* renamed from: e, reason: collision with root package name */
    final long f8850e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ z8 f8851f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y8(z8 z8Var, long j6, long j7) {
        this.f8851f = z8Var;
        this.f8849b = j6;
        this.f8850e = j7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8851f.f8882b.f8546a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.x8
            @Override // java.lang.Runnable
            public final void run() {
                y8 y8Var = y8.this;
                z8 z8Var = y8Var.f8851f;
                long j6 = y8Var.f8849b;
                long j7 = y8Var.f8850e;
                z8Var.f8882b.h();
                z8Var.f8882b.f8546a.b().q().a("Application going to the background");
                z8Var.f8882b.f8546a.F().f8129q.a(true);
                Bundle bundle = new Bundle();
                if (!z8Var.f8882b.f8546a.z().D()) {
                    z8Var.f8882b.f8196e.b(j7);
                    z8Var.f8882b.f8196e.d(false, false, j7);
                }
                z8Var.f8882b.f8546a.I().v("auto", "_ab", j6, bundle);
            }
        });
    }
}
