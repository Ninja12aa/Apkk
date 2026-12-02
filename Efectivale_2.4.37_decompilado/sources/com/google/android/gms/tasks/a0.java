package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a0 extends c {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8944a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final x f8945b = new x();

    /* renamed from: c, reason: collision with root package name */
    private boolean f8946c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f8947d;

    /* renamed from: e, reason: collision with root package name */
    private Object f8948e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f8949f;

    private final void v() {
        t1.e.r(this.f8946c, "Task is not yet complete");
    }

    private final void w() {
        if (!this.f8947d) {
        } else {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void x() {
        if (!this.f8946c) {
        } else {
            throw a.a(this);
        }
    }

    private final void y() {
        synchronized (this.f8944a) {
            try {
                if (!this.f8946c) {
                    return;
                }
                this.f8945b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.c
    public final c a(Executor executor, OnCanceledListener onCanceledListener) {
        this.f8945b.a(new o(executor, onCanceledListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.c
    public final c b(OnCompleteListener onCompleteListener) {
        this.f8945b.a(new q(e.f8953a, onCompleteListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.c
    public final c c(Executor executor, OnCompleteListener onCompleteListener) {
        this.f8945b.a(new q(executor, onCompleteListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.c
    public final c d(Executor executor, OnFailureListener onFailureListener) {
        this.f8945b.a(new s(executor, onFailureListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.c
    public final c e(Executor executor, OnSuccessListener onSuccessListener) {
        this.f8945b.a(new u(executor, onSuccessListener));
        y();
        return this;
    }

    @Override // com.google.android.gms.tasks.c
    public final c f(Continuation continuation) {
        return g(e.f8953a, continuation);
    }

    @Override // com.google.android.gms.tasks.c
    public final c g(Executor executor, Continuation continuation) {
        a0 a0Var = new a0();
        this.f8945b.a(new k(executor, continuation, a0Var));
        y();
        return a0Var;
    }

    @Override // com.google.android.gms.tasks.c
    public final c h(Executor executor, Continuation continuation) {
        a0 a0Var = new a0();
        this.f8945b.a(new m(executor, continuation, a0Var));
        y();
        return a0Var;
    }

    @Override // com.google.android.gms.tasks.c
    public final Exception i() {
        Exception exc;
        synchronized (this.f8944a) {
            exc = this.f8949f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.c
    public final Object j() {
        Object obj;
        synchronized (this.f8944a) {
            try {
                v();
                w();
                Exception exc = this.f8949f;
                if (exc == null) {
                    obj = this.f8948e;
                } else {
                    throw new b(exc);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.c
    public final Object k(Class cls) {
        Object obj;
        synchronized (this.f8944a) {
            try {
                v();
                w();
                if (!cls.isInstance(this.f8949f)) {
                    Exception exc = this.f8949f;
                    if (exc == null) {
                        obj = this.f8948e;
                    } else {
                        throw new b(exc);
                    }
                } else {
                    throw ((Throwable) cls.cast(this.f8949f));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.c
    public final boolean l() {
        return this.f8947d;
    }

    @Override // com.google.android.gms.tasks.c
    public final boolean m() {
        boolean z6;
        synchronized (this.f8944a) {
            z6 = this.f8946c;
        }
        return z6;
    }

    @Override // com.google.android.gms.tasks.c
    public final boolean n() {
        boolean z6;
        synchronized (this.f8944a) {
            try {
                z6 = false;
                if (this.f8946c && !this.f8947d && this.f8949f == null) {
                    z6 = true;
                }
            } finally {
            }
        }
        return z6;
    }

    @Override // com.google.android.gms.tasks.c
    public final c o(SuccessContinuation successContinuation) {
        Executor executor = e.f8953a;
        a0 a0Var = new a0();
        this.f8945b.a(new w(executor, successContinuation, a0Var));
        y();
        return a0Var;
    }

    @Override // com.google.android.gms.tasks.c
    public final c p(Executor executor, SuccessContinuation successContinuation) {
        a0 a0Var = new a0();
        this.f8945b.a(new w(executor, successContinuation, a0Var));
        y();
        return a0Var;
    }

    public final void q(Exception exc) {
        t1.e.n(exc, "Exception must not be null");
        synchronized (this.f8944a) {
            x();
            this.f8946c = true;
            this.f8949f = exc;
        }
        this.f8945b.b(this);
    }

    public final void r(Object obj) {
        synchronized (this.f8944a) {
            x();
            this.f8946c = true;
            this.f8948e = obj;
        }
        this.f8945b.b(this);
    }

    public final boolean s() {
        synchronized (this.f8944a) {
            try {
                if (this.f8946c) {
                    return false;
                }
                this.f8946c = true;
                this.f8947d = true;
                this.f8945b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean t(Exception exc) {
        t1.e.n(exc, "Exception must not be null");
        synchronized (this.f8944a) {
            try {
                if (this.f8946c) {
                    return false;
                }
                this.f8946c = true;
                this.f8949f = exc;
                this.f8945b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean u(Object obj) {
        synchronized (this.f8944a) {
            try {
                if (this.f8946c) {
                    return false;
                }
                this.f8946c = true;
                this.f8948e = obj;
                this.f8945b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
