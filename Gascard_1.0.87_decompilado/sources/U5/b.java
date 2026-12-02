package U5;

import B.AbstractC0025m0;
import O2.H7;
import O2.J7;
import P5.AbstractC0603x;
import P5.B;
import P5.C0594n;
import P5.C0596p;
import P5.C0598s;
import P5.K;
import P5.S;
import P5.j0;
import P5.k0;
import P5.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import s5.AbstractC1680h;
import t5.C1727f;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final U3.f f4491a = new U3.f("CLOSED", 2);

    /* renamed from: b, reason: collision with root package name */
    public static final U3.f f4492b = new U3.f("UNDEFINED", 2);

    /* renamed from: c, reason: collision with root package name */
    public static final U3.f f4493c = new U3.f("REUSABLE_CLAIMED", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final U3.f f4494d = new U3.f("NO_THREAD_ELEMENTS", 2);

    /* renamed from: e, reason: collision with root package name */
    public static final C0596p f4495e = new C0596p(4);

    /* renamed from: f, reason: collision with root package name */
    public static final C0596p f4496f = new C0596p(5);

    /* renamed from: g, reason: collision with root package name */
    public static final C0596p f4497g = new C0596p(6);

    public static final void a(int i6) {
        if (i6 >= 1) {
        } else {
            throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(s sVar, long j, Function2 function2) {
        while (true) {
            if (sVar.f4530c >= j && !sVar.c()) {
                return sVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f4498a;
            Object obj = atomicReferenceFieldUpdater.get(sVar);
            U3.f fVar = f4491a;
            if (obj == fVar) {
                return fVar;
            }
            s sVar2 = (s) ((c) obj);
            if (sVar2 == null) {
                sVar2 = (s) function2.invoke(Long.valueOf(sVar.f4530c + 1), sVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(sVar, null, sVar2)) {
                    if (atomicReferenceFieldUpdater.get(sVar) != null) {
                        break;
                    }
                }
                if (sVar.c()) {
                    sVar.d();
                }
            }
            sVar = sVar2;
        }
    }

    public static final s c(Object obj) {
        if (obj != f4491a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(Throwable th, v5.j jVar) {
        Throwable runtimeException;
        Iterator it = e.f4501a.iterator();
        while (it.hasNext()) {
            try {
                ((Q5.b) it.next()).N(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    H7.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            H7.a(th, new f(jVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean e(Object obj) {
        if (obj == f4491a) {
            return true;
        }
        return false;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(v5.j jVar, Object obj) {
        if (obj != f4494d) {
            if (obj instanceof w) {
                w wVar = (w) obj;
                j0[] j0VarArr = wVar.f4535b;
                int length = j0VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                j0 j0Var = j0VarArr[length];
                G5.i.c(null);
                Object obj2 = wVar.f4534a[length];
                throw null;
            }
            Object E6 = jVar.E(null, f4496f);
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>", E6);
            AbstractC0025m0.x(E6);
            throw null;
        }
    }

    public static final void h(Object obj, v5.e eVar) {
        Object c0594n;
        m0 m0Var;
        if (eVar instanceof g) {
            g gVar = (g) eVar;
            P5.r rVar = gVar.f4504Q;
            AbstractC1903c abstractC1903c = gVar.f4505X;
            Throwable a6 = AbstractC1680h.a(obj);
            if (a6 == null) {
                c0594n = obj;
            } else {
                c0594n = new C0594n(a6, false);
            }
            v5.j context = abstractC1903c.getContext();
            try {
                if (rVar.P(context)) {
                    gVar.f4506Y = c0594n;
                    gVar.f3750M = 1;
                    i(rVar, abstractC1903c.getContext(), gVar);
                    return;
                }
                K a7 = k0.a();
                if (a7.f3758M >= 4294967296L) {
                    gVar.f4506Y = c0594n;
                    gVar.f3750M = 1;
                    C1727f c1727f = a7.f3760X;
                    if (c1727f == null) {
                        c1727f = new C1727f();
                        a7.f3760X = c1727f;
                    }
                    c1727f.addLast(gVar);
                    return;
                }
                a7.T(true);
                try {
                    S s6 = (S) abstractC1903c.getContext().c(C0598s.f3816L);
                    if (s6 != null && !s6.a()) {
                        gVar.resumeWith(J7.a(s6.C()));
                    } else {
                        Object obj2 = gVar.f4507Z;
                        v5.j context2 = abstractC1903c.getContext();
                        Object m6 = m(context2, obj2);
                        if (m6 != f4494d) {
                            m0Var = AbstractC0603x.n(abstractC1903c, context2, m6);
                        } else {
                            m0Var = null;
                        }
                        try {
                            abstractC1903c.resumeWith(obj);
                        } finally {
                            if (m0Var == null || m0Var.Y()) {
                                g(context2, m6);
                            }
                        }
                    }
                    do {
                    } while (a7.V());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            } catch (Throwable th) {
                throw new B(th, rVar, context);
            }
        }
        eVar.resumeWith(obj);
    }

    public static final void i(P5.r rVar, v5.j jVar, Runnable runnable) {
        try {
            rVar.N(jVar, runnable);
        } catch (Throwable th) {
            throw new B(th, rVar, jVar);
        }
    }

    public static final long j(String str, long j, long j6, long j7) {
        String str2;
        int i6 = u.f4532a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long c6 = O5.o.c(str2);
        if (c6 != null) {
            long longValue = c6.longValue();
            if (j6 <= longValue && longValue <= j7) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j6 + ".." + j7 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
    }

    public static int k(String str, int i6, int i7) {
        int i8;
        if ((i7 & 8) != 0) {
            i8 = Integer.MAX_VALUE;
        } else {
            i8 = 2097150;
        }
        return (int) j(str, i6, 1, i8);
    }

    public static final Object l(v5.j jVar) {
        Object E6 = jVar.E(0, f4495e);
        G5.i.c(E6);
        return E6;
    }

    public static final Object m(v5.j jVar, Object obj) {
        if (obj == null) {
            obj = l(jVar);
        }
        if (obj == 0) {
            return f4494d;
        }
        if (obj instanceof Integer) {
            return jVar.E(new w(((Number) obj).intValue(), jVar), f4497g);
        }
        AbstractC0025m0.x(obj);
        throw null;
    }
}
