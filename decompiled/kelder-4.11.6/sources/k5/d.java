package k5;

import F4.p;
import H0.o;
import X2.B2;
import c5.AbstractC0767v;
import c5.C0754h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class d extends h implements a {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10531g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = e.f10532a;

    public final boolean c() {
        return Math.max(h.f10539f.get(this), 0) == 0;
    }

    public final Object d(K4.c cVar) {
        boolean e6 = e();
        p pVar = p.f1660a;
        if (!e6) {
            C0754h h6 = AbstractC0767v.h(B2.b(cVar));
            try {
                a(new c(this, h6));
                Object q2 = h6.q();
                J4.a aVar = J4.a.f2168S;
                if (q2 != aVar) {
                    q2 = pVar;
                }
                if (q2 == aVar) {
                    return q2;
                }
            } catch (Throwable th) {
                h6.x();
                throw th;
            }
        }
        return pVar;
    }

    public final boolean e() {
        int i5;
        char c6;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f10539f;
            int i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 > 1) {
                do {
                    i5 = atomicIntegerFieldUpdater.get(this);
                    if (i5 > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1));
            } else {
                if (i6 <= 0) {
                    c6 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i6, i6 - 1)) {
                    f10531g.set(this, null);
                    c6 = 0;
                    break;
                }
            }
        }
        if (c6 == 0) {
            return true;
        }
        if (c6 == 1) {
            return false;
        }
        if (c6 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    public final void f(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10531g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            o oVar = e.f10532a;
            if (obj2 != oVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, oVar)) {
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
        return "Mutex@" + AbstractC0767v.g(this) + "[isLocked=" + c() + ",owner=" + f10531g.get(this) + ']';
    }
}
