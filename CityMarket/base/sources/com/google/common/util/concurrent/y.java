package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: InterruptibleTask.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class y<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f21089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f21090b;

    /* JADX INFO: compiled from: InterruptibleTask.java */
    public static final class b extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y<?> f21091a;

        private b(y<?> yVar) {
            this.f21091a = yVar;
        }

        public static void a(b bVar, Thread thread) {
            bVar.setExclusiveOwnerThread(thread);
        }

        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return this.f21091a.toString();
        }
    }

    /* JADX INFO: compiled from: InterruptibleTask.java */
    public static final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    static {
        f21089a = new c();
        f21090b = new c();
    }

    public abstract void a(Throwable th);

    public abstract void b(T t10);

    public final void c() {
        c cVar = f21090b;
        c cVar2 = f21089a;
        Runnable runnable = get();
        if (runnable instanceof Thread) {
            b bVar = new b();
            b.a(bVar, Thread.currentThread());
            if (compareAndSet(runnable, bVar)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (getAndSet(cVar2) == cVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract T e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = get();
        b bVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof b;
            c cVar = f21090b;
            if (!z11 && runnable != cVar) {
                break;
            }
            if (z11) {
                bVar = (b) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == cVar || compareAndSet(runnable, cVar)) {
                z10 = Thread.interrupted() || z10;
                LockSupport.park(bVar);
            }
            runnable = get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        T tE = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zD = d();
            c cVar = f21089a;
            if (!zD) {
                try {
                    tE = e();
                } catch (Throwable th) {
                    if (!compareAndSet(threadCurrentThread, cVar)) {
                        g(threadCurrentThread);
                    }
                    if (zD) {
                        return;
                    }
                    a(th);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, cVar)) {
                g(threadCurrentThread);
            }
            if (zD) {
                return;
            }
            b(tE);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strK;
        Runnable runnable = get();
        if (runnable == f21089a) {
            strK = "running=[DONE]";
        } else if (runnable instanceof b) {
            strK = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strK = androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(21, name), "running=[RUNNING ON ", name, "]");
        } else {
            strK = "running=[NOT STARTED YET]";
        }
        String strF = f();
        return androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(p183l7.i.e(2, strK), strF), strK, ", ", strF);
    }
}
