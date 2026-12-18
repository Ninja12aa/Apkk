package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final zabf f7162a;

    /* JADX INFO: Access modifiers changed from: protected */
    public c0(zabf zabfVar) {
        this.f7162a = zabfVar;
    }

    protected abstract void a();

    public final void b(e0 e0Var) {
        Lock lock;
        Lock lock2;
        zabf zabfVar;
        Lock lock3;
        lock = e0Var.f7189b;
        lock.lock();
        try {
            zabfVar = e0Var.f7199n;
            if (zabfVar != this.f7162a) {
                lock3 = e0Var.f7189b;
            } else {
                a();
                lock3 = e0Var.f7189b;
            }
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = e0Var.f7189b;
            lock2.unlock();
            throw th;
        }
    }
}
