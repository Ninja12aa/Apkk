package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8385b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8386e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k6(z6 z6Var, AtomicReference atomicReference) {
        this.f8386e = z6Var;
        this.f8385b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8385b) {
            try {
                try {
                    this.f8385b.set(Boolean.valueOf(this.f8386e.f8546a.z().B(this.f8386e.f8546a.B().s(), b3.L)));
                } finally {
                    this.f8385b.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
