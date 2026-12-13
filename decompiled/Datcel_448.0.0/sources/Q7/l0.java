package Q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class l0 extends V7.k implements InterfaceC0222e0, O, InterfaceC0216b0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f5578d;

    @Override // Q7.O
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        u0 j9 = j();
        while (true) {
            Object w9 = j9.w();
            if (w9 instanceof l0) {
                if (w9 != this) {
                    return;
                }
                Q q4 = E.f5519j;
                do {
                    atomicReferenceFieldUpdater2 = u0.f5613a;
                    if (atomicReferenceFieldUpdater2.compareAndSet(j9, w9, q4)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(j9) == w9);
            } else {
                if (!(w9 instanceof InterfaceC0216b0) || ((InterfaceC0216b0) w9).d() == null) {
                    return;
                }
                while (true) {
                    Object g2 = g();
                    if (g2 instanceof V7.q) {
                        V7.k kVar = ((V7.q) g2).f7149a;
                        return;
                    }
                    if (g2 == this) {
                        return;
                    }
                    kotlin.jvm.internal.k.d(g2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    V7.k kVar2 = (V7.k) g2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = V7.k.f7138c;
                    V7.q qVar = (V7.q) atomicReferenceFieldUpdater3.get(kVar2);
                    if (qVar == null) {
                        qVar = new V7.q(kVar2);
                        atomicReferenceFieldUpdater3.set(kVar2, qVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = V7.k.f7136a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, g2, qVar)) {
                            kVar2.e();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == g2);
                }
            }
        }
    }

    @Override // Q7.InterfaceC0216b0
    public final v0 d() {
        return null;
    }

    public InterfaceC0226g0 getParent() {
        return j();
    }

    @Override // Q7.InterfaceC0216b0
    public final boolean isActive() {
        return true;
    }

    public final u0 j() {
        u0 u0Var = this.f5578d;
        if (u0Var != null) {
            return u0Var;
        }
        kotlin.jvm.internal.k.k("job");
        throw null;
    }

    @Override // V7.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + E.j(this) + "[job@" + E.j(j()) + ']';
    }
}
