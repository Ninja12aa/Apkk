package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8547b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8548e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p6(z6 z6Var, AtomicReference atomicReference) {
        this.f8548e = z6Var;
        this.f8547b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8547b) {
            try {
                try {
                    this.f8547b.set(Integer.valueOf(this.f8548e.f8546a.z().o(this.f8548e.f8546a.B().s(), b3.O)));
                } finally {
                    this.f8547b.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
