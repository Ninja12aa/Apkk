package R5;

import P5.AbstractC0581a;
import P5.AbstractC0603x;
import P5.C0594n;
import P5.T;
import P5.Z;
import P5.a0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends AbstractC0581a implements r, g {

    /* renamed from: Q, reason: collision with root package name */
    public final c f4041Q;

    public q(v5.j jVar, c cVar) {
        super(jVar, true);
        this.f4041Q = cVar;
    }

    @Override // P5.AbstractC0581a
    public final void U(Throwable th, boolean z3) {
        if (!this.f4041Q.f(th, false) && !z3) {
            AbstractC0603x.f(th, this.f3779M);
        }
    }

    @Override // P5.AbstractC0581a
    public final void V(Object obj) {
        this.f4041Q.f(null, false);
    }

    public final void X(p pVar) {
        c cVar = this.f4041Q;
        cVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f4008c0;
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, null, pVar)) {
            if (atomicReferenceFieldUpdater.get(cVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(cVar);
                    U3.f fVar = e.f4026q;
                    if (obj == fVar) {
                        U3.f fVar2 = e.f4027r;
                        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, fVar, fVar2)) {
                            if (atomicReferenceFieldUpdater.get(cVar) != fVar) {
                                break;
                            }
                        }
                        pVar.invoke(cVar.m());
                        return;
                    }
                    if (obj == e.f4027r) {
                        throw new IllegalStateException("Another handler was already registered and successfully invoked");
                    }
                    throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                }
            }
        }
    }

    @Override // P5.a0, P5.S
    public final void b(CancellationException cancellationException) {
        Object obj = a0.f3780H.get(this);
        if (!(obj instanceof C0594n)) {
            if (!(obj instanceof Z) || !((Z) obj).e()) {
                if (cancellationException == null) {
                    cancellationException = new T(p(), null, this);
                }
                m(cancellationException);
            }
        }
    }

    @Override // R5.t
    public final Object g(Object obj) {
        return this.f4041Q.g(obj);
    }

    @Override // R5.t
    public final Object h(Object obj, v5.e eVar) {
        return this.f4041Q.h(obj, eVar);
    }

    @Override // P5.a0
    public final void m(CancellationException cancellationException) {
        this.f4041Q.f(cancellationException, true);
        l(cancellationException);
    }
}
