package c5;

import X2.AbstractC0316r4;
import X2.AbstractC0323t;
import X2.B2;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: c5.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0767v {

    /* renamed from: a, reason: collision with root package name */
    public static final H0.o f6640a = new H0.o("RESUME_TOKEN", 1);

    /* renamed from: b, reason: collision with root package name */
    public static final H0.o f6641b = new H0.o("REMOVED_TASK", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final H0.o f6642c = new H0.o("CLOSED_EMPTY", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final H0.o f6643d = new H0.o("COMPLETING_ALREADY", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final H0.o f6644e = new H0.o("COMPLETING_WAITING_CHILDREN", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final H0.o f6645f = new H0.o("COMPLETING_RETRY", 1);

    /* renamed from: g, reason: collision with root package name */
    public static final H0.o f6646g = new H0.o("TOO_LATE_TO_CANCEL", 1);

    /* renamed from: h, reason: collision with root package name */
    public static final H0.o f6647h = new H0.o("SEALED", 1);

    /* renamed from: i, reason: collision with root package name */
    public static final G f6648i = new G(false);
    public static final G j = new G(true);

    public static final h5.d a(I4.k kVar) {
        if (kVar.f(C0764s.f6636T) == null) {
            kVar = kVar.m(new W());
        }
        return new h5.d(kVar);
    }

    public static C0770y b(h5.d dVar, R4.p pVar) {
        I4.l lVar = I4.l.f2130S;
        EnumC0766u enumC0766u = EnumC0766u.f6637S;
        I4.k l6 = l(dVar, lVar);
        EnumC0766u enumC0766u2 = EnumC0766u.f6637S;
        C0770y c0770y = new C0770y(l6, true, 0);
        c0770y.V(enumC0766u, c0770y, pVar);
        return c0770y;
    }

    public static final Object c(long j6, K4.c cVar) {
        F4.p pVar = F4.p.f1660a;
        if (j6 > 0) {
            C0754h c0754h = new C0754h(1, B2.b(cVar));
            c0754h.r();
            if (j6 < Long.MAX_VALUE) {
                I4.i f6 = c0754h.f6613W.f(I4.g.f2129S);
                InterfaceC0771z interfaceC0771z = f6 instanceof InterfaceC0771z ? (InterfaceC0771z) f6 : null;
                if (interfaceC0771z == null) {
                    interfaceC0771z = AbstractC0769x.f6651a;
                }
                interfaceC0771z.d(j6, c0754h);
            }
            Object q2 = c0754h.q();
            if (q2 == J4.a.f2168S) {
                return q2;
            }
        }
        return pVar;
    }

    public static final void d(I4.k kVar) {
        U u3 = (U) kVar.f(C0764s.f6636T);
        if (u3 != null && !u3.a()) {
            throw u3.n();
        }
    }

    public static final I4.k e(I4.k kVar, I4.k kVar2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) kVar.q(bool, new I4.c(2))).booleanValue();
        boolean booleanValue2 = ((Boolean) kVar2.q(bool, new I4.c(2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return kVar.m(kVar2);
        }
        I4.l lVar = I4.l.f2130S;
        I4.k kVar3 = (I4.k) kVar.q(lVar, new I4.c(3));
        Object obj = kVar2;
        if (booleanValue2) {
            obj = kVar2.q(lVar, new I4.c(4));
        }
        return kVar3.m((I4.k) obj);
    }

    public static final r f(Executor executor) {
        j5.d dVar;
        D d4 = executor instanceof D ? (D) executor : null;
        return (d4 == null || (dVar = d4.f6562S) == null) ? new N(executor) : dVar;
    }

    public static final String g(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0754h h(I4.f fVar) {
        C0754h c0754h;
        C0754h c0754h2;
        if (!(fVar instanceof h5.g)) {
            return new C0754h(1, fVar);
        }
        h5.g gVar = (h5.g) fVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h5.g.f9923Z;
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            H0.o oVar = h5.b.f9913c;
            c0754h = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, oVar);
                c0754h2 = null;
                break;
            }
            if (obj instanceof C0754h) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, oVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                        break;
                    }
                }
                c0754h2 = (C0754h) obj;
                break loop0;
            }
            if (obj != oVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0754h2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0754h.f6610Y;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0754h2);
            if (!(obj2 instanceof C0761o) || ((C0761o) obj2).f6627d == null) {
                C0754h.f6609X.set(c0754h2, 536870911);
                atomicReferenceFieldUpdater2.set(c0754h2, C0748b.f6593a);
                c0754h = c0754h2;
            } else {
                c0754h2.n();
            }
            if (c0754h != null) {
                return c0754h;
            }
        }
        return new C0754h(2, fVar);
    }

    public static final void i(I4.k kVar, Throwable th) {
        if (th instanceof A) {
            th = ((A) th).f6559S;
        }
        try {
            d5.b bVar = (d5.b) kVar.f(C0764s.f6635S);
            if (bVar != null) {
                bVar.w(th);
            } else {
                h5.b.d(kVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                X2.r.a(runtimeException, th);
                th = runtimeException;
            }
            h5.b.d(kVar, th);
        }
    }

    public static final F j(U u3, boolean z2, Y y6) {
        return u3 instanceof c0 ? ((c0) u3).F(z2, y6) : u3.k(y6.j(), z2, new X(1, y6, Y.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static C0770y k(InterfaceC0765t interfaceC0765t, R4.p pVar) {
        I4.l lVar = I4.l.f2130S;
        EnumC0766u enumC0766u = EnumC0766u.f6637S;
        I4.k l6 = l(interfaceC0765t, lVar);
        EnumC0766u enumC0766u2 = EnumC0766u.f6637S;
        C0770y c0770y = new C0770y(l6, true, 1 == true ? 1 : 0);
        c0770y.V(enumC0766u, c0770y, pVar);
        return c0770y;
    }

    public static final I4.k l(InterfaceC0765t interfaceC0765t, I4.k kVar) {
        I4.k e6 = e(interfaceC0765t.d(), kVar, true);
        j5.e eVar = E.f6563a;
        return (e6 == eVar || e6.f(I4.g.f2129S) != null) ? e6 : e6.m(eVar);
    }

    public static final Object m(Object obj) {
        return obj instanceof C0762p ? AbstractC0323t.a(((C0762p) obj).f6631a) : obj;
    }

    public static final void n(C0754h c0754h, I4.f fVar, boolean z2) {
        Object obj = C0754h.f6610Y.get(c0754h);
        Throwable e6 = c0754h.e(obj);
        Object a3 = e6 != null ? AbstractC0323t.a(e6) : c0754h.f(obj);
        if (!z2) {
            fVar.resumeWith(a3);
            return;
        }
        kotlin.jvm.internal.l.d(fVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        h5.g gVar = (h5.g) fVar;
        K4.c cVar = gVar.f9925W;
        I4.k context = cVar.getContext();
        Object n4 = h5.b.n(context, gVar.f9927Y);
        n0 r6 = n4 != h5.b.f9914d ? r(cVar, context, n4) : null;
        try {
            cVar.resumeWith(a3);
            if (r6 == null || r6.X()) {
                h5.b.g(context, n4);
            }
        } catch (Throwable th) {
            if (r6 == null || r6.X()) {
                h5.b.g(context, n4);
            }
            throw th;
        }
    }

    public static Object o(R4.p pVar) {
        long C4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        I4.l lVar = I4.l.f2130S;
        Thread currentThread = Thread.currentThread();
        I4.g gVar = I4.g.f2129S;
        L a3 = k0.a();
        I4.k e6 = e(lVar, a3, true);
        j5.e eVar = E.f6563a;
        if (e6 != eVar && e6.f(gVar) == null) {
            e6 = e6.m(eVar);
        }
        C0749c c0749c = new C0749c(e6, currentThread, a3);
        c0749c.V(EnumC0766u.f6637S, c0749c, pVar);
        L l6 = c0749c.f6599W;
        if (l6 != null) {
            int i5 = L.f6573X;
            l6.B(false);
        }
        while (true) {
            if (l6 != null) {
                try {
                    C4 = l6.C();
                } catch (Throwable th) {
                    if (l6 != null) {
                        int i6 = L.f6573X;
                        l6.z(false);
                    }
                    throw th;
                }
            } else {
                C4 = Long.MAX_VALUE;
            }
            atomicReferenceFieldUpdater = c0.f6600S;
            if (!(atomicReferenceFieldUpdater.get(c0749c) instanceof P)) {
                break;
            }
            LockSupport.parkNanos(c0749c, C4);
            if (Thread.interrupted()) {
                c0749c.o(new InterruptedException());
            }
        }
        if (l6 != null) {
            int i7 = L.f6573X;
            l6.z(false);
        }
        Object q2 = q(atomicReferenceFieldUpdater.get(c0749c));
        C0762p c0762p = q2 instanceof C0762p ? (C0762p) q2 : null;
        if (c0762p == null) {
            return q2;
        }
        throw c0762p.f6631a;
    }

    public static final String p(I4.f fVar) {
        Object a3;
        if (fVar instanceof h5.g) {
            return ((h5.g) fVar).toString();
        }
        try {
            a3 = fVar + '@' + g(fVar);
        } catch (Throwable th) {
            a3 = AbstractC0323t.a(th);
        }
        if (F4.j.a(a3) != null) {
            a3 = fVar.getClass().getName() + '@' + g(fVar);
        }
        return (String) a3;
    }

    public static final Object q(Object obj) {
        P p6;
        Q q2 = obj instanceof Q ? (Q) obj : null;
        return (q2 == null || (p6 = q2.f6579a) == null) ? obj : p6;
    }

    public static final n0 r(I4.f fVar, I4.k kVar, Object obj) {
        n0 n0Var = null;
        if ((fVar instanceof K4.d) && kVar.f(o0.f6629S) != null) {
            K4.d dVar = (K4.d) fVar;
            while (true) {
                if ((dVar instanceof B) || (dVar = dVar.getCallerFrame()) == null) {
                    break;
                }
                if (dVar instanceof n0) {
                    n0Var = (n0) dVar;
                    break;
                }
            }
            if (n0Var != null) {
                n0Var.Z(kVar, obj);
            }
        }
        return n0Var;
    }

    public static final Object s(I4.k kVar, R4.p pVar, I4.f fVar) {
        Object q2;
        I4.k context = fVar.getContext();
        I4.k m6 = !((Boolean) kVar.q(Boolean.FALSE, new I4.c(2))).booleanValue() ? context.m(kVar) : e(context, kVar, false);
        d(m6);
        if (m6 == context) {
            h5.r rVar = new h5.r(fVar, m6);
            q2 = AbstractC0316r4.a(rVar, rVar, pVar);
        } else {
            I4.g gVar = I4.g.f2129S;
            if (kotlin.jvm.internal.l.a(m6.f(gVar), context.f(gVar))) {
                n0 n0Var = new n0(fVar, m6);
                I4.k kVar2 = n0Var.f6588U;
                Object n4 = h5.b.n(kVar2, null);
                try {
                    Object a3 = AbstractC0316r4.a(n0Var, n0Var, pVar);
                    h5.b.g(kVar2, n4);
                    q2 = a3;
                } catch (Throwable th) {
                    h5.b.g(kVar2, n4);
                    throw th;
                }
            } else {
                B b2 = new B(fVar, m6);
                try {
                    h5.b.h(B2.b(B2.a(pVar, b2, b2)), F4.p.f1660a);
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = B.f6560W;
                        int i5 = atomicIntegerFieldUpdater.get(b2);
                        if (i5 != 0) {
                            if (i5 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            q2 = q(c0.f6600S.get(b2));
                            if (q2 instanceof C0762p) {
                                throw ((C0762p) q2).f6631a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(b2, 0, 1)) {
                            q2 = J4.a.f2168S;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof A) {
                        th = ((A) th).f6559S;
                    }
                    b2.resumeWith(AbstractC0323t.a(th));
                    throw th;
                }
            }
        }
        J4.a aVar = J4.a.f2168S;
        return q2;
    }
}
