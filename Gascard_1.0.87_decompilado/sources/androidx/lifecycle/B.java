package androidx.lifecycle;

import B.AbstractC0025m0;
import B0.RunnableC0053p;
import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import o.C1490a;
import p.C1530b;
import p.C1531c;
import p.C1532d;
import p.C1534f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f5979k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f5980a;

    /* renamed from: b, reason: collision with root package name */
    public final C1534f f5981b;

    /* renamed from: c, reason: collision with root package name */
    public int f5982c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5983d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f5984e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f5985f;

    /* renamed from: g, reason: collision with root package name */
    public int f5986g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5987h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5988i;
    public final RunnableC0053p j;

    public B(Object obj) {
        this.f5980a = new Object();
        this.f5981b = new C1534f();
        this.f5982c = 0;
        this.f5985f = f5979k;
        this.j = new RunnableC0053p(12, this);
        this.f5984e = obj;
        this.f5986g = 0;
    }

    public static void a(String str) {
        C1490a.a().f12164a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException(AbstractC0025m0.D("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(A a6) {
        if (a6.f5976L) {
            if (!a6.d()) {
                a6.a(false);
                return;
            }
            int i6 = a6.f5977M;
            int i7 = this.f5986g;
            if (i6 >= i7) {
                return;
            }
            a6.f5977M = i7;
            a6.f5975H.a(this.f5984e);
        }
    }

    public final void c(A a6) {
        if (this.f5987h) {
            this.f5988i = true;
            return;
        }
        this.f5987h = true;
        do {
            this.f5988i = false;
            if (a6 != null) {
                b(a6);
                a6 = null;
            } else {
                C1534f c1534f = this.f5981b;
                c1534f.getClass();
                C1532d c1532d = new C1532d(c1534f);
                c1534f.f12336M.put(c1532d, Boolean.FALSE);
                while (c1532d.hasNext()) {
                    b((A) ((Map.Entry) c1532d.next()).getValue());
                    if (this.f5988i) {
                        break;
                    }
                }
            }
        } while (this.f5988i);
        this.f5987h = false;
    }

    public Object d() {
        Object obj = this.f5984e;
        if (obj != f5979k) {
            return obj;
        }
        return null;
    }

    public final void e(InterfaceC0722u interfaceC0722u, E e5) {
        Object obj;
        a("observe");
        if (interfaceC0722u.a().f6056c != EnumC0717o.DESTROYED) {
            C0727z c0727z = new C0727z(this, interfaceC0722u, e5);
            C1534f c1534f = this.f5981b;
            C1531c d6 = c1534f.d(e5);
            if (d6 != null) {
                obj = d6.f12328L;
            } else {
                C1531c c1531c = new C1531c(e5, c0727z);
                c1534f.f12337Q++;
                C1531c c1531c2 = c1534f.f12335L;
                if (c1531c2 == null) {
                    c1534f.f12334H = c1531c;
                    c1534f.f12335L = c1531c;
                } else {
                    c1531c2.f12329M = c1531c;
                    c1531c.f12330Q = c1531c2;
                    c1534f.f12335L = c1531c;
                }
                obj = null;
            }
            A a6 = (A) obj;
            if (a6 != null && !a6.c(interfaceC0722u)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (a6 != null) {
                return;
            }
            interfaceC0722u.a().a(c0727z);
        }
    }

    public final void f(E e5) {
        Object obj;
        a("observeForever");
        A a6 = new A(this, e5);
        C1534f c1534f = this.f5981b;
        C1531c d6 = c1534f.d(e5);
        if (d6 != null) {
            obj = d6.f12328L;
        } else {
            C1531c c1531c = new C1531c(e5, a6);
            c1534f.f12337Q++;
            C1531c c1531c2 = c1534f.f12335L;
            if (c1531c2 == null) {
                c1534f.f12334H = c1531c;
                c1534f.f12335L = c1531c;
            } else {
                c1531c2.f12329M = c1531c;
                c1531c.f12330Q = c1531c2;
                c1534f.f12335L = c1531c;
            }
            obj = null;
        }
        A a7 = (A) obj;
        if (!(a7 instanceof C0727z)) {
            if (a7 != null) {
                return;
            }
            a6.a(true);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    public void i(Object obj) {
        boolean z3;
        synchronized (this.f5980a) {
            if (this.f5985f == f5979k) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f5985f = obj;
        }
        if (!z3) {
            return;
        }
        C1490a a6 = C1490a.a();
        RunnableC0053p runnableC0053p = this.j;
        o.b bVar = a6.f12164a;
        if (bVar.f12167c == null) {
            synchronized (bVar.f12165a) {
                try {
                    if (bVar.f12167c == null) {
                        bVar.f12167c = o.b.a(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        bVar.f12167c.post(runnableC0053p);
    }

    public void j(E e5) {
        a("removeObserver");
        A a6 = (A) this.f5981b.e(e5);
        if (a6 == null) {
            return;
        }
        a6.b();
        a6.a(false);
    }

    public final void k(InterfaceC0722u interfaceC0722u) {
        a("removeObservers");
        Iterator it = this.f5981b.iterator();
        while (true) {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                Map.Entry entry = (Map.Entry) c1530b.next();
                if (((A) entry.getValue()).c(interfaceC0722u)) {
                    j((E) entry.getKey());
                }
            } else {
                return;
            }
        }
    }

    public void l(Object obj) {
        a("setValue");
        this.f5986g++;
        this.f5984e = obj;
        c(null);
    }

    public B() {
        this.f5980a = new Object();
        this.f5981b = new C1534f();
        this.f5982c = 0;
        Object obj = f5979k;
        this.f5985f = obj;
        this.j = new RunnableC0053p(12, this);
        this.f5984e = obj;
        this.f5986g = -1;
    }

    public void g() {
    }

    public void h() {
    }
}
