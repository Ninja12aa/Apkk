package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class Y extends h5.k implements F, P {

    /* renamed from: V, reason: collision with root package name */
    public c0 f6586V;

    @Override // c5.P
    public final boolean a() {
        return true;
    }

    @Override // c5.P
    public final d0 c() {
        return null;
    }

    @Override // c5.F
    public final void dispose() {
        c0 i5 = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c0.f6600S;
            Object obj = atomicReferenceFieldUpdater.get(i5);
            if (obj instanceof Y) {
                if (obj != this) {
                    return;
                }
                G g2 = AbstractC0767v.j;
                while (!atomicReferenceFieldUpdater.compareAndSet(i5, obj, g2)) {
                    if (atomicReferenceFieldUpdater.get(i5) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof P) || ((P) obj).c() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h5.k.f9935S;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof h5.p) {
                    h5.k kVar = ((h5.p) obj2).f9948a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                h5.k kVar2 = (h5.k) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = h5.k.f9937U;
                h5.p pVar = (h5.p) atomicReferenceFieldUpdater3.get(kVar2);
                if (pVar == null) {
                    pVar = new h5.p(kVar2);
                    atomicReferenceFieldUpdater3.set(kVar2, pVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                kVar2.e();
                return;
            }
        }
    }

    public U getParent() {
        return i();
    }

    public final c0 i() {
        c0 c0Var = this.f6586V;
        if (c0Var != null) {
            return c0Var;
        }
        kotlin.jvm.internal.l.k("job");
        throw null;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    @Override // h5.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0767v.g(this) + "[job@" + AbstractC0767v.g(i()) + ']';
    }
}
