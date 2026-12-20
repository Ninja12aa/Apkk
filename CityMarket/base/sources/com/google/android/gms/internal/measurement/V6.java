package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V6 extends S5.W3 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLong f17757k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U6 f17758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U6 f17759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue f17760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f17761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S6 f17762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final S6 f17763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f17764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Semaphore f17765j;

    public V6(C1178s3 c1178s3) {
        super(c1178s3);
        this.f17764i = new Object();
        this.f17765j = new Semaphore(2);
        this.f17760e = new PriorityBlockingQueue();
        this.f17761f = new LinkedBlockingQueue();
        this.f17762g = new S6(this, "Thread death: Uncaught exception on worker thread");
        this.f17763h = new S6(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // S5.V3
    public final void g() {
        if (Thread.currentThread() != this.f17758c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // S5.W3
    public final boolean h() {
        return false;
    }

    public final void k(T6 t10) {
        synchronized (this.f17764i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f17760e;
                priorityBlockingQueue.add(t10);
                U6 u10 = this.f17758c;
                if (u10 == null) {
                    U6 u11 = new U6(this, "Measurement Worker", priorityBlockingQueue);
                    this.f17758c = u11;
                    u11.setUncaughtExceptionHandler(this.f17762g);
                    this.f17758c.start();
                } else {
                    Object obj = u10.f17737a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        if (Thread.currentThread() != this.f17759d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void m() {
        if (Thread.currentThread() == this.f17758c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean n() {
        return Thread.currentThread() == this.f17758c;
    }

    public final T6 o(Callable callable) {
        i();
        T6 t10 = new T6(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f17758c) {
            if (!this.f17760e.isEmpty()) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6998i.a("Callable skipped the worker queue.");
            }
            t10.run();
        } else {
            k(t10);
        }
        return t10;
    }

    public final T6 p(Callable callable) {
        i();
        T6 t10 = new T6(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f17758c) {
            t10.run();
        } else {
            k(t10);
        }
        return t10;
    }

    public final void q(Runnable runnable) {
        i();
        k(new T6(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object r(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            V6 v10 = this.f7124a.f7581g;
            C1178s3.m(v10);
            v10.q(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                S5.L2 l9 = n10.f6998i;
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                l9.a(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            S5.N2 n11 = this.f7124a.f7580f;
            C1178s3.m(n11);
            n11.f6998i.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void s(Runnable runnable) {
        i();
        k(new T6(this, runnable, true, "Task exception on worker thread"));
    }

    public final void t(Runnable runnable) {
        i();
        T6 t10 = new T6(this, runnable, false, "Task exception on network thread");
        synchronized (this.f17764i) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f17761f;
                linkedBlockingQueue.add(t10);
                U6 u10 = this.f17759d;
                if (u10 == null) {
                    U6 u11 = new U6(this, "Measurement Network", linkedBlockingQueue);
                    this.f17759d = u11;
                    u11.setUncaughtExceptionHandler(this.f17763h);
                    this.f17759d.start();
                } else {
                    Object obj = u10.f17737a;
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
