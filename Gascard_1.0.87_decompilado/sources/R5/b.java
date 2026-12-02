package R5;

import O2.J7;
import P2.AbstractC0468h;
import P5.AbstractC0603x;
import P5.C0587g;
import P5.o0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements o0 {

    /* renamed from: H, reason: collision with root package name */
    public Object f3997H = e.f4025p;

    /* renamed from: L, reason: collision with root package name */
    public C0587g f3998L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ c f3999M;

    public b(c cVar) {
        this.f3999M = cVar;
    }

    @Override // P5.o0
    public final void a(U5.s sVar, int i6) {
        C0587g c0587g = this.f3998L;
        if (c0587g != null) {
            c0587g.a(sVar, i6);
        }
    }

    public final Object b(S5.f fVar) {
        k kVar;
        k kVar2;
        Object obj = this.f3997H;
        boolean z3 = true;
        if (obj == e.f4025p || obj == e.f4021l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f4005Z;
            c cVar = this.f3999M;
            k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar);
            while (!cVar.r(c.f4000L.get(cVar), true)) {
                long andIncrement = c.f4001M.getAndIncrement(cVar);
                long j = e.f4012b;
                long j6 = andIncrement / j;
                int i6 = (int) (andIncrement % j);
                if (kVar3.f4530c != j6) {
                    k l4 = cVar.l(j6, kVar3);
                    if (l4 == null) {
                        continue;
                    } else {
                        kVar = l4;
                    }
                } else {
                    kVar = kVar3;
                }
                Object A6 = cVar.A(kVar, i6, andIncrement, null);
                U3.f fVar2 = e.f4022m;
                if (A6 != fVar2) {
                    U3.f fVar3 = e.f4024o;
                    if (A6 == fVar3) {
                        if (andIncrement < cVar.p()) {
                            kVar.a();
                        }
                        kVar3 = kVar;
                    } else if (A6 == e.f4023n) {
                        C0587g e5 = AbstractC0603x.e(AbstractC0468h.a(fVar));
                        try {
                            this.f3998L = e5;
                            try {
                                Object A7 = cVar.A(kVar, i6, andIncrement, this);
                                if (A7 == fVar2) {
                                    a(kVar, i6);
                                } else {
                                    if (A7 == fVar3) {
                                        if (andIncrement < cVar.p()) {
                                            kVar.a();
                                        }
                                        k kVar4 = (k) c.f4005Z.get(cVar);
                                        while (true) {
                                            if (cVar.r(c.f4000L.get(cVar), true)) {
                                                C0587g c0587g = this.f3998L;
                                                G5.i.c(c0587g);
                                                this.f3998L = null;
                                                this.f3997H = e.f4021l;
                                                Throwable m6 = cVar.m();
                                                if (m6 == null) {
                                                    c0587g.resumeWith(Boolean.FALSE);
                                                } else {
                                                    c0587g.resumeWith(J7.a(m6));
                                                }
                                            } else {
                                                long andIncrement2 = c.f4001M.getAndIncrement(cVar);
                                                long j7 = e.f4012b;
                                                long j8 = andIncrement2 / j7;
                                                int i7 = (int) (andIncrement2 % j7);
                                                if (kVar4.f4530c != j8) {
                                                    kVar2 = cVar.l(j8, kVar4);
                                                    if (kVar2 == null) {
                                                    }
                                                } else {
                                                    kVar2 = kVar4;
                                                }
                                                Object A8 = cVar.A(kVar2, i7, andIncrement2, this);
                                                if (A8 == e.f4022m) {
                                                    a(kVar2, i7);
                                                    break;
                                                }
                                                if (A8 == e.f4024o) {
                                                    if (andIncrement2 < cVar.p()) {
                                                        kVar2.a();
                                                    }
                                                    kVar4 = kVar2;
                                                } else if (A8 != e.f4023n) {
                                                    kVar2.a();
                                                    this.f3997H = A8;
                                                    this.f3998L = null;
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        kVar.a();
                                        this.f3997H = A7;
                                        this.f3998L = null;
                                    }
                                    e5.z(Boolean.TRUE, null);
                                }
                                Object r6 = e5.r();
                                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                                return r6;
                            } catch (Throwable th) {
                                th = th;
                                e5.y();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        kVar.a();
                        this.f3997H = A6;
                        return Boolean.valueOf(z3);
                    }
                } else {
                    throw new IllegalStateException("unreachable");
                }
            }
            this.f3997H = e.f4021l;
            Throwable m7 = cVar.m();
            if (m7 == null) {
                z3 = false;
            } else {
                int i8 = U5.t.f4531a;
                throw m7;
            }
        }
        return Boolean.valueOf(z3);
    }
}
