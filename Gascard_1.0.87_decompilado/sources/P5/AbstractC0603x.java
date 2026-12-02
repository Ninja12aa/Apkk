package P5;

import O2.H7;
import O2.J7;
import O2.M5;
import P2.AbstractC0468h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.functions.Function2;
import s5.AbstractC1680h;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1901a;
import x5.AbstractC1903c;
import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0603x {

    /* renamed from: a, reason: collision with root package name */
    public static final U3.f f3818a = new U3.f("RESUME_TOKEN", 2);

    /* renamed from: b, reason: collision with root package name */
    public static final U3.f f3819b = new U3.f("CLOSED_EMPTY", 2);

    /* renamed from: c, reason: collision with root package name */
    public static final U3.f f3820c = new U3.f("COMPLETING_ALREADY", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final U3.f f3821d = new U3.f("COMPLETING_WAITING_CHILDREN", 2);

    /* renamed from: e, reason: collision with root package name */
    public static final U3.f f3822e = new U3.f("COMPLETING_RETRY", 2);

    /* renamed from: f, reason: collision with root package name */
    public static final U3.f f3823f = new U3.f("TOO_LATE_TO_CANCEL", 2);

    /* renamed from: g, reason: collision with root package name */
    public static final U3.f f3824g = new U3.f("SEALED", 2);

    /* renamed from: h, reason: collision with root package name */
    public static final H f3825h = new H(false);

    /* renamed from: i, reason: collision with root package name */
    public static final H f3826i = new H(true);

    public static final U5.d a(v5.j jVar) {
        if (jVar.c(C0598s.f3816L) == null) {
            jVar = jVar.H(new U());
        }
        return new U5.d(jVar);
    }

    public static final void b(v5.j jVar) {
        S s6 = (S) jVar.c(C0598s.f3816L);
        if (s6 != null && !s6.a()) {
            throw s6.C();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    public static final v5.j c(v5.j jVar, v5.j jVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) jVar.E(bool, new C0596p(0))).booleanValue();
        boolean booleanValue2 = ((Boolean) jVar2.E(bool, new C0596p(0))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return jVar.H(jVar2);
        }
        ?? obj = new Object();
        obj.f11428H = jVar2;
        C0596p c0596p = new C0596p(1);
        v5.k kVar = v5.k.f13850H;
        v5.j jVar3 = (v5.j) jVar.E(kVar, c0596p);
        if (booleanValue2) {
            obj.f11428H = ((v5.j) obj.f11428H).E(kVar, new C0596p(2));
        }
        return jVar3.H((v5.j) obj.f11428H);
    }

    public static final String d(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0587g e(v5.e eVar) {
        C0587g c0587g;
        C0587g c0587g2;
        if (!(eVar instanceof U5.g)) {
            return new C0587g(1, eVar);
        }
        U5.g gVar = (U5.g) eVar;
        U3.f fVar = U5.b.f4493c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.g.f4503a0;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            c0587g = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, fVar);
                c0587g2 = null;
                break;
            }
            if (obj instanceof C0587g) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, fVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                        break;
                    }
                }
                c0587g2 = (C0587g) obj;
                break loop0;
            }
            if (obj != fVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0587g2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0587g.f3792Z;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0587g2);
            if ((obj2 instanceof C0593m) && ((C0593m) obj2).f3805d != null) {
                c0587g2.o();
            } else {
                C0587g.f3791Y.set(c0587g2, 536870911);
                atomicReferenceFieldUpdater2.set(c0587g2, C0582b.f3782a);
                c0587g = c0587g2;
            }
            if (c0587g != null) {
                return c0587g;
            }
        }
        return new C0587g(2, eVar);
    }

    public static final void f(Throwable th, v5.j jVar) {
        if (th instanceof B) {
            th = ((B) th).f3748H;
        }
        try {
            Q5.b bVar = (Q5.b) jVar.c(C0598s.f3815H);
            if (bVar != null) {
                bVar.N(th);
            } else {
                U5.b.d(th, jVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                H7.a(runtimeException, th);
                th = runtimeException;
            }
            U5.b.d(th, jVar);
        }
    }

    public static final F g(S s6, boolean z3, W w6) {
        if (s6 instanceof a0) {
            return ((a0) s6).D(z3, w6);
        }
        return s6.L(w6.k(), z3, new V(1, w6, W.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [P5.h0, P5.a] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static h0 h(InterfaceC0599t interfaceC0599t, Function2 function2) {
        ?? r12;
        EnumC0601v enumC0601v = EnumC0601v.DEFAULT;
        v5.j c6 = c(interfaceC0599t.e(), v5.k.f13850H, true);
        W5.f fVar = E.f3751a;
        if (c6 != fVar && c6.c(v5.f.f13849H) == null) {
            c6 = c6.H(fVar);
        }
        enumC0601v.getClass();
        if (enumC0601v == EnumC0601v.LAZY) {
            r12 = new b0(c6, function2);
        } else {
            r12 = new AbstractC0581a(c6, true);
        }
        r12.W(enumC0601v, r12, function2);
        return r12;
    }

    public static final Object i(Object obj) {
        if (obj instanceof C0594n) {
            return J7.a(((C0594n) obj).f3809a);
        }
        return obj;
    }

    public static final void j(C0587g c0587g, v5.e eVar, boolean z3) {
        Object g6;
        m0 m0Var;
        Object obj = C0587g.f3792Z.get(c0587g);
        Throwable e5 = c0587g.e(obj);
        if (e5 != null) {
            g6 = J7.a(e5);
        } else {
            g6 = c0587g.g(obj);
        }
        if (z3) {
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", eVar);
            U5.g gVar = (U5.g) eVar;
            AbstractC1903c abstractC1903c = gVar.f4505X;
            Object obj2 = gVar.f4507Z;
            v5.j context = abstractC1903c.getContext();
            Object m6 = U5.b.m(context, obj2);
            if (m6 != U5.b.f4494d) {
                m0Var = n(abstractC1903c, context, m6);
            } else {
                m0Var = null;
            }
            try {
                abstractC1903c.resumeWith(g6);
                if (m0Var != null && !m0Var.Y()) {
                    return;
                }
                U5.b.g(context, m6);
                return;
            } catch (Throwable th) {
                if (m0Var == null || m0Var.Y()) {
                    U5.b.g(context, m6);
                }
                throw th;
            }
        }
        eVar.resumeWith(g6);
    }

    public static Object k(Function2 function2) {
        long U6;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0594n c0594n;
        Thread currentThread = Thread.currentThread();
        K a6 = k0.a();
        v5.j c6 = c(v5.k.f13850H, a6, true);
        W5.f fVar = E.f3751a;
        if (c6 != fVar && c6.c(v5.f.f13849H) == null) {
            c6 = c6.H(fVar);
        }
        C0583c c0583c = new C0583c(c6, currentThread, a6);
        c0583c.W(EnumC0601v.DEFAULT, c0583c, function2);
        K k6 = c0583c.f3785X;
        if (k6 != null) {
            int i6 = K.f3757Y;
            k6.T(false);
        }
        while (true) {
            if (k6 != null) {
                try {
                    U6 = k6.U();
                } catch (Throwable th) {
                    if (k6 != null) {
                        int i7 = K.f3757Y;
                        k6.R(false);
                    }
                    throw th;
                }
            } else {
                U6 = Long.MAX_VALUE;
            }
            atomicReferenceFieldUpdater = a0.f3780H;
            if (!(atomicReferenceFieldUpdater.get(c0583c) instanceof O)) {
                break;
            }
            LockSupport.parkNanos(c0583c, U6);
            if (Thread.interrupted()) {
                c0583c.l(new InterruptedException());
            }
        }
        if (k6 != null) {
            int i8 = K.f3757Y;
            k6.R(false);
        }
        Object m6 = m(atomicReferenceFieldUpdater.get(c0583c));
        if (m6 instanceof C0594n) {
            c0594n = (C0594n) m6;
        } else {
            c0594n = null;
        }
        if (c0594n == null) {
            return m6;
        }
        throw c0594n.f3809a;
    }

    public static final String l(v5.e eVar) {
        Object a6;
        if (eVar instanceof U5.g) {
            return ((U5.g) eVar).toString();
        }
        try {
            a6 = eVar + '@' + d(eVar);
        } catch (Throwable th) {
            a6 = J7.a(th);
        }
        if (AbstractC1680h.a(a6) != null) {
            a6 = eVar.getClass().getName() + '@' + d(eVar);
        }
        return (String) a6;
    }

    public static final Object m(Object obj) {
        P p6;
        O o6;
        if (obj instanceof P) {
            p6 = (P) obj;
        } else {
            p6 = null;
        }
        if (p6 != null && (o6 = p6.f3763a) != null) {
            return o6;
        }
        return obj;
    }

    public static final m0 n(v5.e eVar, v5.j jVar, Object obj) {
        m0 m0Var = null;
        if ((eVar instanceof InterfaceC1904d) && jVar.c(n0.f3810H) != null) {
            InterfaceC1904d interfaceC1904d = (InterfaceC1904d) eVar;
            while (true) {
                if ((interfaceC1904d instanceof C) || (interfaceC1904d = interfaceC1904d.d()) == null) {
                    break;
                }
                if (interfaceC1904d instanceof m0) {
                    m0Var = (m0) interfaceC1904d;
                    break;
                }
            }
            if (m0Var != null) {
                m0Var.a0(jVar, obj);
            }
        }
        return m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object o(v5.j jVar, Function2 function2, AbstractC1903c abstractC1903c) {
        v5.j c6;
        Object m6;
        v5.j context = abstractC1903c.getContext();
        if (!((Boolean) jVar.E(Boolean.FALSE, new C0596p(0))).booleanValue()) {
            c6 = context.H(jVar);
        } else {
            c6 = c(context, jVar, false);
        }
        b(c6);
        if (c6 == context) {
            U5.r rVar = new U5.r(abstractC1903c, c6);
            m6 = M5.a(rVar, rVar, function2);
        } else {
            v5.f fVar = v5.f.f13849H;
            if (G5.i.a(c6.c(fVar), context.c(fVar))) {
                m0 m0Var = new m0(c6, abstractC1903c);
                v5.j jVar2 = m0Var.f3779M;
                Object m7 = U5.b.m(jVar2, null);
                try {
                    Object a6 = M5.a(m0Var, m0Var, function2);
                    U5.b.g(jVar2, m7);
                    m6 = a6;
                } catch (Throwable th) {
                    U5.b.g(jVar2, m7);
                    throw th;
                }
            } else {
                U5.r rVar2 = new U5.r(abstractC1903c, c6);
                try {
                    U5.b.h(C1686n.f12852a, AbstractC0468h.a(((AbstractC1901a) function2).e(rVar2, rVar2)));
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C.f3749X;
                    while (true) {
                        int i6 = atomicIntegerFieldUpdater.get(rVar2);
                        if (i6 != 0) {
                            if (i6 == 2) {
                                m6 = m(a0.f3780H.get(rVar2));
                                if (m6 instanceof C0594n) {
                                    throw ((C0594n) m6).f3809a;
                                }
                            } else {
                                throw new IllegalStateException("Already suspended");
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(rVar2, 0, 1)) {
                            m6 = EnumC1877a.COROUTINE_SUSPENDED;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof B) {
                        th = ((B) th).f3748H;
                    }
                    rVar2.resumeWith(J7.a(th));
                    throw th;
                }
            }
        }
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        return m6;
    }
}
