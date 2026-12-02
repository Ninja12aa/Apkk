package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
