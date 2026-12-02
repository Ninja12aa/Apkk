package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ a0 f8950b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Callable f8951e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(a0 a0Var, Callable callable) {
        this.f8950b = a0Var;
        this.f8951e = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f8950b.r(this.f8951e.call());
        } catch (Exception e6) {
            this.f8950b.q(e6);
        } catch (Throwable th) {
            this.f8950b.q(new RuntimeException(th));
        }
    }
}
