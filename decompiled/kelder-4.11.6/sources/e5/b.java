package e5;

import X2.AbstractC0323t;
import X2.B2;
import c5.AbstractC0767v;
import c5.C0754h;
import c5.p0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class b implements p0 {

    /* renamed from: S, reason: collision with root package name */
    public Object f8751S = e.f8779p;

    /* renamed from: T, reason: collision with root package name */
    public C0754h f8752T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ c f8753U;

    public b(c cVar) {
        this.f8753U = cVar;
    }

    @Override // c5.p0
    public final void a(h5.s sVar, int i5) {
        C0754h c0754h = this.f8752T;
        if (c0754h != null) {
            c0754h.a(sVar, i5);
        }
    }

    public final Object b(f5.g gVar) {
        k kVar;
        Boolean bool;
        Object obj = this.f8751S;
        boolean z2 = true;
        if (obj == e.f8779p || obj == e.f8775l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f8759Y;
            c cVar = this.f8753U;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar);
            while (true) {
                cVar.getClass();
                if (cVar.r(c.f8754T.get(cVar), true)) {
                    this.f8751S = e.f8775l;
                    Throwable m6 = cVar.m();
                    if (m6 != null) {
                        int i5 = h5.t.f9952a;
                        throw m6;
                    }
                    z2 = false;
                } else {
                    long andIncrement = c.f8755U.getAndIncrement(cVar);
                    long j = e.f8766b;
                    long j6 = andIncrement / j;
                    int i6 = (int) (andIncrement % j);
                    if (kVar2.f9951c != j6) {
                        kVar = cVar.l(j6, kVar2);
                        if (kVar == null) {
                            continue;
                        }
                    } else {
                        kVar = kVar2;
                    }
                    Object A6 = cVar.A(kVar, i6, andIncrement, null);
                    H0.o oVar = e.f8776m;
                    if (A6 == oVar) {
                        throw new IllegalStateException("unreachable");
                    }
                    H0.o oVar2 = e.f8778o;
                    if (A6 == oVar2) {
                        if (andIncrement < cVar.p()) {
                            kVar.a();
                        }
                        kVar2 = kVar;
                    } else {
                        if (A6 == e.f8777n) {
                            c cVar2 = this.f8753U;
                            C0754h h6 = AbstractC0767v.h(B2.b(gVar));
                            try {
                                this.f8752T = h6;
                                Object A7 = cVar2.A(kVar, i6, andIncrement, this);
                                if (A7 == oVar) {
                                    a(kVar, i6);
                                } else {
                                    if (A7 == oVar2) {
                                        if (andIncrement < cVar2.p()) {
                                            kVar.a();
                                        }
                                        k kVar3 = (k) c.f8759Y.get(cVar2);
                                        while (true) {
                                            if (cVar2.r(c.f8754T.get(cVar2), true)) {
                                                C0754h c0754h = this.f8752T;
                                                kotlin.jvm.internal.l.c(c0754h);
                                                this.f8752T = null;
                                                this.f8751S = e.f8775l;
                                                Throwable m7 = cVar.m();
                                                if (m7 == null) {
                                                    c0754h.resumeWith(Boolean.FALSE);
                                                } else {
                                                    c0754h.resumeWith(AbstractC0323t.a(m7));
                                                }
                                            } else {
                                                long andIncrement2 = c.f8755U.getAndIncrement(cVar2);
                                                long j7 = e.f8766b;
                                                long j8 = andIncrement2 / j7;
                                                int i7 = (int) (andIncrement2 % j7);
                                                if (kVar3.f9951c != j8) {
                                                    k l6 = cVar2.l(j8, kVar3);
                                                    if (l6 != null) {
                                                        kVar3 = l6;
                                                    }
                                                }
                                                Object A8 = cVar2.A(kVar3, i7, andIncrement2, this);
                                                if (A8 == e.f8776m) {
                                                    a(kVar3, i7);
                                                    break;
                                                }
                                                if (A8 == e.f8778o) {
                                                    if (andIncrement2 < cVar2.p()) {
                                                        kVar3.a();
                                                    }
                                                } else {
                                                    if (A8 == e.f8777n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    kVar3.a();
                                                    this.f8751S = A8;
                                                    this.f8752T = null;
                                                    bool = Boolean.TRUE;
                                                }
                                            }
                                        }
                                    } else {
                                        kVar.a();
                                        this.f8751S = A7;
                                        this.f8752T = null;
                                        bool = Boolean.TRUE;
                                    }
                                    h6.y(bool, null);
                                }
                                Object q2 = h6.q();
                                J4.a aVar = J4.a.f2168S;
                                return q2;
                            } catch (Throwable th) {
                                h6.x();
                                throw th;
                            }
                        }
                        kVar.a();
                        this.f8751S = A6;
                    }
                }
            }
        }
        return Boolean.valueOf(z2);
    }
}
