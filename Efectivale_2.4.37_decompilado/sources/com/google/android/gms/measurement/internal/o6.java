package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8513b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8514e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o6(z6 z6Var, AtomicReference atomicReference) {
        this.f8514e = z6Var;
        this.f8513b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8513b) {
            try {
                try {
                    this.f8513b.set(Long.valueOf(this.f8514e.f8546a.z().r(this.f8514e.f8546a.B().s(), b3.N)));
                } finally {
                    this.f8513b.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
