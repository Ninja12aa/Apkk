package P5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class W extends U5.k implements F, O {

    /* renamed from: d, reason: collision with root package name */
    public a0 f3769d;

    @Override // P5.O
    public final boolean a() {
        return true;
    }

    @Override // P5.F
    public final void b() {
        a0 j = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a0.f3780H;
            Object obj = atomicReferenceFieldUpdater.get(j);
            if (obj instanceof W) {
                if (obj == this) {
                    H h6 = AbstractC0603x.f3826i;
                    while (!atomicReferenceFieldUpdater.compareAndSet(j, obj, h6)) {
                        if (atomicReferenceFieldUpdater.get(j) != obj) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof O) || ((O) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = U5.k.f4514a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (!(obj2 instanceof U5.p)) {
                    if (obj2 == this) {
                        return;
                    }
                    G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
                    U5.k kVar = (U5.k) obj2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = U5.k.f4516c;
                    U5.p pVar = (U5.p) atomicReferenceFieldUpdater3.get(kVar);
                    if (pVar == null) {
                        pVar = new U5.p(kVar);
                        atomicReferenceFieldUpdater3.set(kVar, pVar);
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            break;
                        }
                    }
                    kVar.f();
                    return;
                }
                return;
            }
        }
    }

    @Override // P5.O
    public final c0 d() {
        return null;
    }

    public S getParent() {
        return j();
    }

    public final a0 j() {
        a0 a0Var = this.f3769d;
        if (a0Var != null) {
            return a0Var;
        }
        G5.i.i("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // U5.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0603x.d(this) + "[job@" + AbstractC0603x.d(j()) + ']';
    }
}
