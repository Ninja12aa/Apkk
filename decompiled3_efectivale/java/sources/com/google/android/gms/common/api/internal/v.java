package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class v implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f7284b;

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        Lock lock2;
        e0 e0Var;
        Lock lock3;
        lock = this.f7284b.f7287b;
        lock.lock();
        try {
            try {
                if (Thread.interrupted()) {
                    lock3 = this.f7284b.f7287b;
                } else {
                    a();
                    lock3 = this.f7284b.f7287b;
                }
            } catch (RuntimeException e6) {
                e0Var = this.f7284b.f7286a;
                e0Var.l(e6);
                lock3 = this.f7284b.f7287b;
            }
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = this.f7284b.f7287b;
            lock2.unlock();
            throw th;
        }
    }
}
