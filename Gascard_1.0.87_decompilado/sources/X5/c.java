package X5;

import P2.AbstractC0468h;
import P5.AbstractC0603x;
import P5.C0587g;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends g implements a {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5209g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = d.f5210a;

    public final Object c(AbstractC1903c abstractC1903c) {
        boolean d6 = d();
        C1686n c1686n = C1686n.f12852a;
        if (!d6) {
            C0587g e5 = AbstractC0603x.e(AbstractC0468h.a(abstractC1903c));
            try {
                a(new b(this, e5));
                Object r6 = e5.r();
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                if (r6 != enumC1877a) {
                    r6 = c1686n;
                }
                if (r6 == enumC1877a) {
                    return r6;
                }
            } catch (Throwable th) {
                e5.y();
                throw th;
            }
        }
        return c1686n;
    }

    public final boolean d() {
        int i6;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g.f5217f;
            int i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 > 1) {
                do {
                    i6 = atomicIntegerFieldUpdater.get(this);
                    if (i6 > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 1));
            } else {
                if (i7 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i7, i7 - 1)) {
                    f5209g.set(this, null);
                    return true;
                }
            }
        }
    }

    public final void e(Object obj) {
        while (Math.max(g.f5217f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5209g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            U3.f fVar = d.f5210a;
            if (obj2 != fVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, fVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                b();
                return;
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0603x.d(this));
        sb.append("[isLocked=");
        boolean z3 = false;
        if (Math.max(g.f5217f.get(this), 0) == 0) {
            z3 = true;
        }
        sb.append(z3);
        sb.append(",owner=");
        sb.append(f5209g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
