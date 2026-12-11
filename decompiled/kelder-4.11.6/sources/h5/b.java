package h5;

import X2.AbstractC0323t;
import c5.A;
import c5.AbstractC0767v;
import c5.C0762p;
import c5.C0764s;
import c5.L;
import c5.U;
import c5.j0;
import c5.k0;
import c5.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final H0.o f9911a = new H0.o("CLOSED", 1);

    /* renamed from: b, reason: collision with root package name */
    public static final H0.o f9912b = new H0.o("UNDEFINED", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final H0.o f9913c = new H0.o("REUSABLE_CLAIMED", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final H0.o f9914d = new H0.o("NO_THREAD_ELEMENTS", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final I4.c f9915e = new I4.c(6);

    /* renamed from: f, reason: collision with root package name */
    public static final I4.c f9916f = new I4.c(7);

    /* renamed from: g, reason: collision with root package name */
    public static final I4.c f9917g = new I4.c(8);

    public static final void a(int i5) {
        if (i5 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(s sVar, long j, R4.p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (sVar.f9951c >= j && !sVar.c()) {
                return sVar;
            }
            Object obj = c.f9918a.get(sVar);
            H0.o oVar = f9911a;
            if (obj == oVar) {
                return oVar;
            }
            s sVar2 = (s) ((c) obj);
            if (sVar2 == null) {
                sVar2 = (s) pVar.invoke(Long.valueOf(sVar.f9951c + 1), sVar);
                do {
                    atomicReferenceFieldUpdater = c.f9918a;
                    if (atomicReferenceFieldUpdater.compareAndSet(sVar, null, sVar2)) {
                        if (sVar.c()) {
                            sVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(sVar) == null);
            }
            sVar = sVar2;
        }
    }

    public static final s c(Object obj) {
        if (obj != f9911a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(I4.k kVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = e.f9921a.iterator();
        while (it.hasNext()) {
            try {
                ((d5.b) it.next()).w(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    X2.r.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            X2.r.a(th, new f(kVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f9911a;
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

    public static final void g(I4.k kVar, Object obj) {
        if (obj == f9914d) {
            return;
        }
        if (!(obj instanceof w)) {
            Object q2 = kVar.q(null, f9916f);
            kotlin.jvm.internal.l.d(q2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            android.support.v4.media.session.a.s(q2);
            throw null;
        }
        w wVar = (w) obj;
        j0[] j0VarArr = wVar.f9957b;
        int length = j0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        j0 j0Var = j0VarArr[length];
        kotlin.jvm.internal.l.c(null);
        Object obj2 = wVar.f9956a[length];
        throw null;
    }

    public static final void h(I4.f fVar, Object obj) {
        if (!(fVar instanceof g)) {
            fVar.resumeWith(obj);
            return;
        }
        g gVar = (g) fVar;
        Throwable a3 = F4.j.a(obj);
        Object c0762p = a3 == null ? obj : new C0762p(a3, false);
        c5.r rVar = gVar.f9924V;
        K4.c cVar = gVar.f9925W;
        if (j(rVar, cVar.getContext())) {
            gVar.f9926X = c0762p;
            gVar.f6561U = 1;
            i(rVar, cVar.getContext(), gVar);
            return;
        }
        L a6 = k0.a();
        if (a6.f6574U >= 4294967296L) {
            gVar.f9926X = c0762p;
            gVar.f6561U = 1;
            G4.i iVar = a6.f6576W;
            if (iVar == null) {
                iVar = new G4.i();
                a6.f6576W = iVar;
            }
            iVar.addLast(gVar);
            return;
        }
        a6.B(true);
        try {
            U u3 = (U) cVar.getContext().f(C0764s.f6636T);
            if (u3 == null || u3.a()) {
                Object obj2 = gVar.f9927Y;
                I4.k context = cVar.getContext();
                Object n4 = n(context, obj2);
                n0 r6 = n4 != f9914d ? AbstractC0767v.r(cVar, context, n4) : null;
                try {
                    cVar.resumeWith(obj);
                } finally {
                    if (r6 == null || r6.X()) {
                        g(context, n4);
                    }
                }
            } else {
                gVar.resumeWith(AbstractC0323t.a(u3.n()));
            }
            while (a6.D()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final void i(c5.r rVar, I4.k kVar, Runnable runnable) {
        try {
            rVar.w(kVar, runnable);
        } catch (Throwable th) {
            throw new A(th, rVar, kVar);
        }
    }

    public static final boolean j(c5.r rVar, I4.k kVar) {
        try {
            return rVar.x(kVar);
        } catch (Throwable th) {
            throw new A(th, rVar, kVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long k(java.lang.String r23, long r24, long r26, long r28) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.b.k(java.lang.String, long, long, long):long");
    }

    public static int l(int i5, String str, int i6) {
        return (int) k(str, i5, 1, (i6 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object m(I4.k kVar) {
        Object q2 = kVar.q(0, f9915e);
        kotlin.jvm.internal.l.c(q2);
        return q2;
    }

    public static final Object n(I4.k kVar, Object obj) {
        if (obj == null) {
            obj = m(kVar);
        }
        if (obj == 0) {
            return f9914d;
        }
        if (obj instanceof Integer) {
            return kVar.q(new w(((Number) obj).intValue(), kVar), f9917g);
        }
        android.support.v4.media.session.a.s(obj);
        throw null;
    }
}
