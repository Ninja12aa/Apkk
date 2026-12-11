package g3;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: g3.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1390o0 extends AbstractC1416x0 {

    /* renamed from: c0, reason: collision with root package name */
    public static final AtomicLong f9675c0 = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: U, reason: collision with root package name */
    public C1387n0 f9676U;

    /* renamed from: V, reason: collision with root package name */
    public C1387n0 f9677V;

    /* renamed from: W, reason: collision with root package name */
    public final PriorityBlockingQueue f9678W;

    /* renamed from: X, reason: collision with root package name */
    public final LinkedBlockingQueue f9679X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1381l0 f9680Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1381l0 f9681Z;

    /* renamed from: a0, reason: collision with root package name */
    public final Object f9682a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Semaphore f9683b0;

    public C1390o0(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9682a0 = new Object();
        this.f9683b0 = new Semaphore(2);
        this.f9678W = new PriorityBlockingQueue();
        this.f9679X = new LinkedBlockingQueue();
        this.f9680Y = new C1381l0(this, "Thread death: Uncaught exception on worker thread");
        this.f9681Z = new C1381l0(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // K3.e
    public final void C() {
        if (Thread.currentThread() != this.f9676U) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // g3.AbstractC1416x0
    public final boolean D() {
        return false;
    }

    public final void G() {
        if (Thread.currentThread() != this.f9677V) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void H() {
        if (Thread.currentThread() == this.f9676U) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean I() {
        return Thread.currentThread() == this.f9676U;
    }

    public final C1384m0 J(Callable callable) {
        E();
        C1384m0 c1384m0 = new C1384m0(this, callable, false);
        if (Thread.currentThread() != this.f9676U) {
            P(c1384m0);
            return c1384m0;
        }
        if (!this.f9678W.isEmpty()) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.a("Callable skipped the worker queue.");
        }
        c1384m0.run();
        return c1384m0;
    }

    public final C1384m0 K(Callable callable) {
        E();
        C1384m0 c1384m0 = new C1384m0(this, callable, true);
        if (Thread.currentThread() == this.f9676U) {
            c1384m0.run();
            return c1384m0;
        }
        P(c1384m0);
        return c1384m0;
    }

    public final void L(Runnable runnable) {
        E();
        F2.C.h(runnable);
        P(new C1384m0(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object M(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            C1390o0 c1390o0 = ((C1396q0) this.f2277S).f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                V v3 = x6.f9398a0;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                v3.a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            X x7 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x7);
            x7.f9398a0.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void N(Runnable runnable) {
        E();
        P(new C1384m0(this, runnable, true, "Task exception on worker thread"));
    }

    public final void O(Runnable runnable) {
        E();
        C1384m0 c1384m0 = new C1384m0(this, runnable, false, "Task exception on network thread");
        synchronized (this.f9682a0) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f9679X;
                linkedBlockingQueue.add(c1384m0);
                C1387n0 c1387n0 = this.f9677V;
                if (c1387n0 == null) {
                    C1387n0 c1387n02 = new C1387n0(this, "Measurement Network", linkedBlockingQueue);
                    this.f9677V = c1387n02;
                    c1387n02.setUncaughtExceptionHandler(this.f9681Z);
                    this.f9677V.start();
                } else {
                    Object obj = c1387n0.f9662S;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P(C1384m0 c1384m0) {
        synchronized (this.f9682a0) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f9678W;
                priorityBlockingQueue.add(c1384m0);
                C1387n0 c1387n0 = this.f9676U;
                if (c1387n0 == null) {
                    C1387n0 c1387n02 = new C1387n0(this, "Measurement Worker", priorityBlockingQueue);
                    this.f9676U = c1387n02;
                    c1387n02.setUncaughtExceptionHandler(this.f9680Y);
                    this.f9676U.start();
                } else {
                    Object obj = c1387n0.f9662S;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
