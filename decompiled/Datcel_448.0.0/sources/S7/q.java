package S7;

import Q7.AbstractC0213a;
import Q7.C0228h0;
import Q7.C0242v;
import Q7.E;
import Q7.o0;
import Q7.u0;
import V7.v;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class q extends AbstractC0213a implements r, g {

    /* renamed from: d, reason: collision with root package name */
    public final c f6350d;

    public q(z7.k kVar, c cVar) {
        super(kVar, true);
        this.f6350d = cVar;
    }

    @Override // Q7.AbstractC0213a
    public final void O(Throwable th, boolean z8) {
        if (this.f6350d.g(th, false) || z8) {
            return;
        }
        E.l(th, this.f5549c);
    }

    @Override // Q7.AbstractC0213a
    public final void P(Object obj) {
        this.f6350d.g(null, false);
    }

    public final void R(p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c cVar = this.f6350d;
        cVar.getClass();
        do {
            atomicReferenceFieldUpdater = c.f6317w;
            if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, pVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(cVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(cVar);
            v vVar = e.f6334q;
            if (obj != vVar) {
                if (obj == e.f6335r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            v vVar2 = e.f6335r;
            while (!atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVar2)) {
                if (atomicReferenceFieldUpdater.get(cVar) != vVar) {
                    break;
                }
            }
            pVar.invoke(cVar.l());
            return;
        }
    }

    @Override // S7.t
    public final Object b(Object obj, InterfaceC1572f interfaceC1572f) {
        return this.f6350d.b(obj, interfaceC1572f);
    }

    @Override // Q7.u0, Q7.InterfaceC0226g0
    public final void cancel(CancellationException cancellationException) {
        Object w9 = w();
        if (w9 instanceof C0242v) {
            return;
        }
        if ((w9 instanceof o0) && ((o0) w9).c()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C0228h0(m(), null, this);
        }
        k(cancellationException);
    }

    @Override // S7.t
    public final Object d(Object obj) {
        return this.f6350d.d(obj);
    }

    @Override // Q7.u0
    public final void k(CancellationException cancellationException) {
        CancellationException M8 = u0.M(this, cancellationException);
        this.f6350d.g(M8, true);
        j(M8);
    }
}
