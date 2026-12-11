package r3;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class P extends AtomicReference implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public static final E2.y f11631S = new E2.y(3);

    /* renamed from: T, reason: collision with root package name */
    public static final E2.y f11632T = new E2.y(3);

    public abstract void a(Throwable th);

    public abstract void b(Object obj);

    public final void c() {
        E2.y yVar = f11632T;
        E2.y yVar2 = f11631S;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            O o6 = new O(this);
            O.a(o6, Thread.currentThread());
            if (compareAndSet(runnable, o6)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(yVar2)) == yVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract Object e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = (Runnable) get();
        O o6 = null;
        boolean z2 = false;
        int i5 = 0;
        while (true) {
            boolean z6 = runnable instanceof O;
            E2.y yVar = f11632T;
            if (!z6 && runnable != yVar) {
                break;
            }
            if (z6) {
                o6 = (O) runnable;
            }
            i5++;
            if (i5 <= 1000) {
                Thread.yield();
            } else if (runnable == yVar || compareAndSet(runnable, yVar)) {
                z2 = Thread.interrupted() || z2;
                LockSupport.park(o6);
            }
            runnable = (Runnable) get();
        }
        if (z2) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean d4 = d();
            E2.y yVar = f11631S;
            if (!d4) {
                try {
                    obj = e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, yVar)) {
                            g(currentThread);
                        }
                        if (d4) {
                            return;
                        }
                        a(th);
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, yVar)) {
                            g(currentThread);
                        }
                        if (!d4) {
                            b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f11631S) {
            str = "running=[DONE]";
        } else if (runnable instanceof O) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + f();
    }
}
