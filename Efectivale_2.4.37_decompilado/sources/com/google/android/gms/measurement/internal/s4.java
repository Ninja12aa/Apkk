package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s4 extends q5 {

    /* renamed from: l, reason: collision with root package name */
    private static final AtomicLong f8626l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c, reason: collision with root package name */
    private r4 f8627c;

    /* renamed from: d, reason: collision with root package name */
    private r4 f8628d;

    /* renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f8629e;

    /* renamed from: f, reason: collision with root package name */
    private final BlockingQueue f8630f;

    /* renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f8631g;

    /* renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f8632h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f8633i;

    /* renamed from: j, reason: collision with root package name */
    private final Semaphore f8634j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f8635k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s4(v4 v4Var) {
        super(v4Var);
        this.f8633i = new Object();
        this.f8634j = new Semaphore(2);
        this.f8629e = new PriorityBlockingQueue();
        this.f8630f = new LinkedBlockingQueue();
        this.f8631g = new p4(this, "Thread death: Uncaught exception on worker thread");
        this.f8632h = new p4(this, "Thread death: Uncaught exception on network thread");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean B(s4 s4Var) {
        boolean z6 = s4Var.f8635k;
        return false;
    }

    private final void D(q4 q4Var) {
        synchronized (this.f8633i) {
            try {
                this.f8629e.add(q4Var);
                r4 r4Var = this.f8627c;
                if (r4Var == null) {
                    r4 r4Var2 = new r4(this, "Measurement Worker", this.f8629e);
                    this.f8627c = r4Var2;
                    r4Var2.setUncaughtExceptionHandler(this.f8631g);
                    this.f8627c.start();
                } else {
                    r4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) {
        k();
        t1.e.m(runnable);
        D(new q4(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        if (Thread.currentThread() == this.f8627c) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.p5
    public final void g() {
        if (Thread.currentThread() == this.f8628d) {
        } else {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.p5
    public final void h() {
        if (Thread.currentThread() == this.f8627c) {
        } else {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object r(AtomicReference atomicReference, long j6, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f8546a.a().z(runnable);
            try {
                atomicReference.wait(j6);
            } catch (InterruptedException unused) {
                this.f8546a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f8546a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        t1.e.m(callable);
        q4 q4Var = new q4(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f8627c) {
            if (!this.f8629e.isEmpty()) {
                this.f8546a.b().w().a("Callable skipped the worker queue.");
            }
            q4Var.run();
            return q4Var;
        }
        D(q4Var);
        return q4Var;
    }

    public final Future t(Callable callable) {
        k();
        t1.e.m(callable);
        q4 q4Var = new q4(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f8627c) {
            q4Var.run();
            return q4Var;
        }
        D(q4Var);
        return q4Var;
    }

    public final void y(Runnable runnable) {
        k();
        t1.e.m(runnable);
        q4 q4Var = new q4(this, runnable, false, "Task exception on network thread");
        synchronized (this.f8633i) {
            try {
                this.f8630f.add(q4Var);
                r4 r4Var = this.f8628d;
                if (r4Var == null) {
                    r4 r4Var2 = new r4(this, "Measurement Network", this.f8630f);
                    this.f8628d = r4Var2;
                    r4Var2.setUncaughtExceptionHandler(this.f8632h);
                    this.f8628d.start();
                } else {
                    r4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        t1.e.m(runnable);
        D(new q4(this, runnable, false, "Task exception on worker thread"));
    }
}
