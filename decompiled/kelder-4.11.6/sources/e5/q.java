package e5;

import c5.AbstractC0747a;
import c5.AbstractC0767v;
import c5.V;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class q extends AbstractC0747a implements r, g {

    /* renamed from: V, reason: collision with root package name */
    public final c f8800V;

    public q(I4.k kVar, c cVar) {
        super(kVar, true);
        this.f8800V = cVar;
    }

    @Override // c5.AbstractC0747a
    public final void T(Throwable th, boolean z2) {
        if (this.f8800V.h(th, false) || z2) {
            return;
        }
        AbstractC0767v.i(this.f6588U, th);
    }

    @Override // c5.AbstractC0747a
    public final void U(Object obj) {
        this.f8800V.h(null, false);
    }

    public final void W(p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c cVar = this.f8800V;
        cVar.getClass();
        do {
            atomicReferenceFieldUpdater = c.f8762b0;
            if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, pVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(cVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(cVar);
            H0.o oVar = e.f8780q;
            if (obj != oVar) {
                if (obj == e.f8781r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            H0.o oVar2 = e.f8781r;
            while (!atomicReferenceFieldUpdater.compareAndSet(cVar, oVar, oVar2)) {
                if (atomicReferenceFieldUpdater.get(cVar) != oVar) {
                    break;
                }
            }
            pVar.invoke(cVar.m());
            return;
        }
    }

    @Override // c5.c0, c5.U
    public final void c(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new V(t(), null, this);
        }
        r(cancellationException);
    }

    @Override // e5.t
    public final Object e(I4.f fVar, Object obj) {
        return this.f8800V.e(fVar, obj);
    }

    @Override // e5.t
    public final Object g(Object obj) {
        return this.f8800V.g(obj);
    }

    @Override // c5.c0
    public final void r(CancellationException cancellationException) {
        this.f8800V.h(cancellationException, true);
        o(cancellationException);
    }
}
