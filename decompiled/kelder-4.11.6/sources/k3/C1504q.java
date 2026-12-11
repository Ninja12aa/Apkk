package k3;

import B.C0010d;
import F2.C;
import com.google.android.gms.internal.measurement.H7;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: k3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1504q extends AbstractC1497j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10514a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C0010d f10515b = new C0010d();

    /* renamed from: c, reason: collision with root package name */
    public boolean f10516c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f10517d;

    /* renamed from: e, reason: collision with root package name */
    public Object f10518e;

    /* renamed from: f, reason: collision with root package name */
    public Exception f10519f;

    @Override // k3.AbstractC1497j
    public final C1504q a(Executor executor, InterfaceC1490c interfaceC1490c) {
        this.f10515b.k(new C1502o(executor, interfaceC1490c));
        t();
        return this;
    }

    @Override // k3.AbstractC1497j
    public final C1504q b(Executor executor, InterfaceC1491d interfaceC1491d) {
        this.f10515b.k(new C1502o(executor, interfaceC1491d));
        t();
        return this;
    }

    @Override // k3.AbstractC1497j
    public final C1504q c(InterfaceC1491d interfaceC1491d) {
        this.f10515b.k(new C1502o(AbstractC1499l.f10496a, interfaceC1491d));
        t();
        return this;
    }

    @Override // k3.AbstractC1497j
    public final C1504q d(Executor executor, InterfaceC1492e interfaceC1492e) {
        this.f10515b.k(new C1502o(executor, interfaceC1492e));
        t();
        return this;
    }

    @Override // k3.AbstractC1497j
    public final C1504q e(Executor executor, InterfaceC1493f interfaceC1493f) {
        this.f10515b.k(new C1502o(executor, interfaceC1493f));
        t();
        return this;
    }

    @Override // k3.AbstractC1497j
    public final C1504q f(Executor executor, InterfaceC1489b interfaceC1489b) {
        C1504q c1504q = new C1504q();
        this.f10515b.k(new C1501n(executor, interfaceC1489b, c1504q, 0));
        t();
        return c1504q;
    }

    @Override // k3.AbstractC1497j
    public final C1504q g(Executor executor, InterfaceC1489b interfaceC1489b) {
        C1504q c1504q = new C1504q();
        this.f10515b.k(new C1501n(executor, interfaceC1489b, c1504q, 1));
        t();
        return c1504q;
    }

    @Override // k3.AbstractC1497j
    public final Exception h() {
        Exception exc;
        synchronized (this.f10514a) {
            exc = this.f10519f;
        }
        return exc;
    }

    @Override // k3.AbstractC1497j
    public final Object i() {
        Object obj;
        synchronized (this.f10514a) {
            try {
                C.k(this.f10516c, "Task is not yet complete");
                if (this.f10517d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f10519f;
                if (exc != null) {
                    throw new C1495h(exc);
                }
                obj = this.f10518e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // k3.AbstractC1497j
    public final boolean j() {
        boolean z2;
        synchronized (this.f10514a) {
            z2 = this.f10516c;
        }
        return z2;
    }

    @Override // k3.AbstractC1497j
    public final boolean k() {
        boolean z2;
        synchronized (this.f10514a) {
            try {
                z2 = false;
                if (this.f10516c && !this.f10517d && this.f10519f == null) {
                    z2 = true;
                }
            } finally {
            }
        }
        return z2;
    }

    @Override // k3.AbstractC1497j
    public final C1504q l(Executor executor, InterfaceC1496i interfaceC1496i) {
        C1504q c1504q = new C1504q();
        this.f10515b.k(new C1502o(executor, interfaceC1496i, c1504q));
        t();
        return c1504q;
    }

    @Override // k3.AbstractC1497j
    public final C1504q m(InterfaceC1496i interfaceC1496i) {
        G.a aVar = AbstractC1499l.f10496a;
        C1504q c1504q = new C1504q();
        this.f10515b.k(new C1502o(aVar, interfaceC1496i, c1504q));
        t();
        return c1504q;
    }

    public final C1504q n(InterfaceC1492e interfaceC1492e) {
        d(AbstractC1499l.f10496a, interfaceC1492e);
        return this;
    }

    public final void o(Object obj) {
        synchronized (this.f10514a) {
            s();
            this.f10516c = true;
            this.f10518e = obj;
        }
        this.f10515b.l(this);
    }

    public final boolean p(Object obj) {
        synchronized (this.f10514a) {
            try {
                if (this.f10516c) {
                    return false;
                }
                this.f10516c = true;
                this.f10518e = obj;
                this.f10515b.l(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Exception exc) {
        C.i(exc, "Exception must not be null");
        synchronized (this.f10514a) {
            s();
            this.f10516c = true;
            this.f10519f = exc;
        }
        this.f10515b.l(this);
    }

    public final void r() {
        synchronized (this.f10514a) {
            try {
                if (this.f10516c) {
                    return;
                }
                this.f10516c = true;
                this.f10517d = true;
                this.f10515b.l(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        if (this.f10516c) {
            int i5 = H7.f6878S;
            if (!j()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception h6 = h();
        }
    }

    public final void t() {
        synchronized (this.f10514a) {
            try {
                if (this.f10516c) {
                    this.f10515b.l(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
