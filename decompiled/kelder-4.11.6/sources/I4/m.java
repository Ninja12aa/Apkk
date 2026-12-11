package I4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class m implements f, K4.d {

    /* renamed from: T, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2131T = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "result");

    /* renamed from: S, reason: collision with root package name */
    public final f f2132S;
    private volatile Object result;

    public m(f fVar) {
        J4.a aVar = J4.a.f2169T;
        this.f2132S = fVar;
        this.result = aVar;
    }

    public final Object a() {
        Object obj = this.result;
        J4.a aVar = J4.a.f2169T;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2131T;
            J4.a aVar2 = J4.a.f2168S;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return J4.a.f2168S;
        }
        if (obj == J4.a.f2170U) {
            return J4.a.f2168S;
        }
        if (obj instanceof F4.i) {
            throw ((F4.i) obj).f1648S;
        }
        return obj;
    }

    @Override // K4.d
    public final K4.d getCallerFrame() {
        f fVar = this.f2132S;
        if (fVar instanceof K4.d) {
            return (K4.d) fVar;
        }
        return null;
    }

    @Override // I4.f
    public final k getContext() {
        return this.f2132S.getContext();
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            J4.a aVar = J4.a.f2169T;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2131T;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                return;
            }
            J4.a aVar2 = J4.a.f2168S;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2131T;
            J4.a aVar3 = J4.a.f2170U;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                    break;
                }
            }
            this.f2132S.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f2132S;
    }
}
