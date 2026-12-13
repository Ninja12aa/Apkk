package Z7;

import Q7.C0234m;
import Q7.E;
import V7.v;
import a.AbstractC0345a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;

/* loaded from: classes.dex */
public final class d extends h implements a {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8232g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = e.f8233a;

    public final Object c(B7.c cVar) {
        boolean d4 = d();
        C1502k c1502k = C1502k.f17666a;
        if (!d4) {
            C0234m k2 = E.k(AbstractC0345a.m(cVar));
            try {
                a(new c(this, k2));
                Object q4 = k2.q();
                A7.a aVar = A7.a.f168a;
                if (q4 != aVar) {
                    q4 = c1502k;
                }
                if (q4 == aVar) {
                    return q4;
                }
            } catch (Throwable th) {
                k2.x();
                throw th;
            }
        }
        return c1502k;
    }

    public final boolean d() {
        int i9;
        char c3;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f8240f;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > 1) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1));
            } else {
                if (i10 <= 0) {
                    c3 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    f8232g.set(this, null);
                    c3 = 0;
                    break;
                }
            }
        }
        if (c3 == 0) {
            return true;
        }
        if (c3 == 1) {
            return false;
        }
        if (c3 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    public final void e(Object obj) {
        while (Math.max(h.f8240f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8232g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            v vVar = e.f8233a;
            if (obj2 != vVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, vVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(E.j(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f8240f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f8232g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
