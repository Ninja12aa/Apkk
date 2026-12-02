package b3;

import B.C0006d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6244a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C0006d f6245b = new C0006d();

    /* renamed from: c, reason: collision with root package name */
    public boolean f6246c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f6247d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6248e;

    /* renamed from: f, reason: collision with root package name */
    public Exception f6249f;

    @Override // b3.i
    public final o a(Executor executor, e eVar) {
        this.f6245b.n(new m(executor, eVar));
        t();
        return this;
    }

    @Override // b3.i
    public final o b(Executor executor, f fVar) {
        this.f6245b.n(new m(executor, fVar));
        t();
        return this;
    }

    @Override // b3.i
    public final Exception c() {
        Exception exc;
        synchronized (this.f6244a) {
            exc = this.f6249f;
        }
        return exc;
    }

    @Override // b3.i
    public final Object d() {
        Object obj;
        synchronized (this.f6244a) {
            try {
                v.i("Task is not yet complete", this.f6246c);
                if (!this.f6247d) {
                    Exception exc = this.f6249f;
                    if (exc == null) {
                        obj = this.f6248e;
                    } else {
                        throw new RuntimeException(exc);
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // b3.i
    public final Object e(Class cls) {
        Object obj;
        synchronized (this.f6244a) {
            try {
                v.i("Task is not yet complete", this.f6246c);
                if (!this.f6247d) {
                    if (!cls.isInstance(this.f6249f)) {
                        Exception exc = this.f6249f;
                        if (exc == null) {
                            obj = this.f6248e;
                        } else {
                            throw new RuntimeException(exc);
                        }
                    } else {
                        throw ((Throwable) cls.cast(this.f6249f));
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // b3.i
    public final boolean f() {
        boolean z3;
        synchronized (this.f6244a) {
            z3 = this.f6246c;
        }
        return z3;
    }

    @Override // b3.i
    public final boolean g() {
        boolean z3;
        synchronized (this.f6244a) {
            try {
                z3 = false;
                if (this.f6246c && !this.f6247d && this.f6249f == null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    public final o h(d dVar) {
        this.f6245b.n(new m(k.f6234a, dVar));
        t();
        return this;
    }

    public final o i(Executor executor, d dVar) {
        this.f6245b.n(new m(executor, dVar));
        t();
        return this;
    }

    public final o j(e eVar) {
        a(k.f6234a, eVar);
        return this;
    }

    public final o k(Executor executor, InterfaceC0734a interfaceC0734a) {
        o oVar = new o();
        this.f6245b.n(new l(executor, interfaceC0734a, oVar, 0));
        t();
        return oVar;
    }

    public final o l(Executor executor, InterfaceC0734a interfaceC0734a) {
        o oVar = new o();
        this.f6245b.n(new l(executor, interfaceC0734a, oVar, 1));
        t();
        return oVar;
    }

    public final o m(h hVar) {
        J.e eVar = k.f6234a;
        o oVar = new o();
        this.f6245b.n(new m(eVar, hVar, oVar));
        t();
        return oVar;
    }

    public final o n(Executor executor, h hVar) {
        o oVar = new o();
        this.f6245b.n(new m(executor, hVar, oVar));
        t();
        return oVar;
    }

    public final void o(Exception exc) {
        v.h("Exception must not be null", exc);
        synchronized (this.f6244a) {
            s();
            this.f6246c = true;
            this.f6249f = exc;
        }
        this.f6245b.o(this);
    }

    public final void p(Object obj) {
        synchronized (this.f6244a) {
            s();
            this.f6246c = true;
            this.f6248e = obj;
        }
        this.f6245b.o(this);
    }

    public final void q() {
        synchronized (this.f6244a) {
            try {
                if (this.f6246c) {
                    return;
                }
                this.f6246c = true;
                this.f6247d = true;
                this.f6245b.o(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r(Object obj) {
        synchronized (this.f6244a) {
            try {
                if (this.f6246c) {
                    return false;
                }
                this.f6246c = true;
                this.f6248e = obj;
                this.f6245b.o(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        String str;
        if (this.f6246c) {
            int i6 = b.f6232H;
            if (f()) {
                Exception c6 = c();
                if (c6 == null) {
                    if (!g()) {
                        if (this.f6247d) {
                            str = "cancellation";
                        } else {
                            str = "unknown issue";
                        }
                    } else {
                        str = "result ".concat(String.valueOf(d()));
                    }
                } else {
                    str = "failure";
                }
                throw new IllegalStateException("Complete with: ".concat(str), c6);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    public final void t() {
        synchronized (this.f6244a) {
            try {
                if (!this.f6246c) {
                    return;
                }
                this.f6245b.o(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
