package Q7;

import a.AbstractC0345a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import x7.C1498g;
import x7.C1502k;
import z7.C1573g;
import z7.InterfaceC1572f;
import z7.InterfaceC1575i;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final V7.v f5510a = new V7.v("RESUME_TOKEN", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final V7.v f5511b = new V7.v("REMOVED_TASK", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final V7.v f5512c = new V7.v("CLOSED_EMPTY", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final V7.v f5513d = new V7.v("COMPLETING_ALREADY", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final V7.v f5514e = new V7.v("COMPLETING_WAITING_CHILDREN", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final V7.v f5515f = new V7.v("COMPLETING_RETRY", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final V7.v f5516g = new V7.v("TOO_LATE_TO_CANCEL", 0);

    /* renamed from: h, reason: collision with root package name */
    public static final V7.v f5517h = new V7.v("SEALED", 0);

    /* renamed from: i, reason: collision with root package name */
    public static final Q f5518i = new Q(false);

    /* renamed from: j, reason: collision with root package name */
    public static final Q f5519j = new Q(true);

    public static C0240t a() {
        C0240t c0240t = new C0240t(true);
        c0240t.z(null);
        return c0240t;
    }

    public static final V7.e b(z7.k kVar) {
        if (kVar.get(B.f5504b) == null) {
            kVar = kVar.plus(new j0());
        }
        return new V7.e(kVar);
    }

    public static I c(C c3, I7.p pVar) {
        z7.l lVar = z7.l.f18074a;
        D d4 = D.f5506a;
        z7.k q4 = q(c3, lVar);
        D d7 = D.f5506a;
        I i9 = new I(q4, true);
        i9.Q(d4, i9, pVar);
        return i9;
    }

    public static final Object d(H[] hArr, B7.i iVar) {
        if (hArr.length == 0) {
            return y7.o.f17859a;
        }
        C0221e c0221e = new C0221e(hArr);
        C0234m c0234m = new C0234m(1, AbstractC0345a.m(iVar));
        c0234m.r();
        int length = hArr.length;
        C0217c[] c0217cArr = new C0217c[length];
        for (int i9 = 0; i9 < length; i9++) {
            H h9 = hArr[i9];
            h9.start();
            C0217c c0217c = new C0217c(c0221e, c0234m);
            c0217c.f5554f = m(h9, false, c0217c, 3);
            c0217cArr[i9] = c0217c;
        }
        C0219d c0219d = new C0219d(c0217cArr);
        for (int i10 = 0; i10 < length; i10++) {
            C0217c c0217c2 = c0217cArr[i10];
            c0217c2.getClass();
            C0217c.f5552u.set(c0217c2, c0219d);
        }
        if (C0234m.f5580t.get(c0234m) instanceof x0) {
            c0234m.t(c0219d);
        } else {
            c0219d.a();
        }
        Object q4 = c0234m.q();
        A7.a aVar = A7.a.f168a;
        return q4;
    }

    public static final Object e(I7.p pVar, InterfaceC1572f interfaceC1572f) {
        V7.s sVar = new V7.s(interfaceC1572f, interfaceC1572f.getContext());
        Object D8 = u2.i.D(sVar, sVar, pVar);
        A7.a aVar = A7.a.f168a;
        return D8;
    }

    public static final Object f(long j9, B7.c cVar) {
        C1502k c1502k = C1502k.f17666a;
        if (j9 > 0) {
            C0234m c0234m = new C0234m(1, AbstractC0345a.m(cVar));
            c0234m.r();
            if (j9 < Long.MAX_VALUE) {
                i(c0234m.f5583e).a(j9, c0234m);
            }
            Object q4 = c0234m.q();
            if (q4 == A7.a.f168a) {
                return q4;
            }
        }
        return c1502k;
    }

    public static final void g(z7.k kVar) {
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) kVar.get(B.f5504b);
        if (interfaceC0226g0 != null && !interfaceC0226g0.isActive()) {
            throw interfaceC0226g0.getCancellationException();
        }
    }

    public static final z7.k h(z7.k kVar, z7.k kVar2, boolean z8) {
        Boolean bool = Boolean.FALSE;
        C0244x c0244x = C0244x.f5619c;
        boolean booleanValue = ((Boolean) kVar.fold(bool, c0244x)).booleanValue();
        boolean booleanValue2 = ((Boolean) kVar2.fold(bool, c0244x)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return kVar.plus(kVar2);
        }
        z7.l lVar = z7.l.f18074a;
        z7.k kVar3 = (z7.k) kVar.fold(lVar, new C0244x(2, 2));
        Object obj = kVar2;
        if (booleanValue2) {
            obj = kVar2.fold(lVar, C0244x.f5618b);
        }
        return kVar3.plus((z7.k) obj);
    }

    public static final J i(z7.k kVar) {
        InterfaceC1575i interfaceC1575i = kVar.get(C1573g.f18073a);
        J j9 = interfaceC1575i instanceof J ? (J) interfaceC1575i : null;
        return j9 == null ? G.f5524a : j9;
    }

    public static final String j(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0234m k(InterfaceC1572f interfaceC1572f) {
        C0234m c0234m;
        C0234m c0234m2;
        if (!(interfaceC1572f instanceof V7.h)) {
            return new C0234m(1, interfaceC1572f);
        }
        V7.h hVar = (V7.h) interfaceC1572f;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.h.f7125u;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            V7.v vVar = V7.a.f7115d;
            c0234m = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, vVar);
                c0234m2 = null;
                break;
            }
            if (obj instanceof C0234m) {
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                        break;
                    }
                }
                c0234m2 = (C0234m) obj;
                break loop0;
            }
            if (obj != vVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0234m2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0234m.f5580t;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0234m2);
            if (!(obj2 instanceof C0241u) || ((C0241u) obj2).f5611d == null) {
                C0234m.f5579f.set(c0234m2, 536870911);
                atomicReferenceFieldUpdater2.set(c0234m2, C0215b.f5551a);
                c0234m = c0234m2;
            } else {
                c0234m2.n();
            }
            if (c0234m != null) {
                return c0234m;
            }
        }
        return new C0234m(2, interfaceC1572f);
    }

    public static final void l(Throwable th, z7.k kVar) {
        try {
            R7.b bVar = (R7.b) kVar.get(B.f5503a);
            if (bVar != null) {
                bVar.c(th);
            } else {
                V7.a.c(th, kVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                android.support.v4.media.session.b.a(runtimeException, th);
                th = runtimeException;
            }
            V7.a.c(th, kVar);
        }
    }

    public static O m(InterfaceC0226g0 interfaceC0226g0, boolean z8, l0 l0Var, int i9) {
        if ((i9 & 1) != 0) {
            z8 = false;
        }
        boolean z9 = (i9 & 2) != 0;
        return interfaceC0226g0 instanceof u0 ? ((u0) interfaceC0226g0).A(z8, z9, l0Var) : interfaceC0226g0.invokeOnCompletion(z8, z9, new k0(1, l0Var, InterfaceC0222e0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object n(List list, B7.c cVar) {
        C0225g c0225g;
        int i9;
        Iterator it;
        if (cVar instanceof C0225g) {
            c0225g = (C0225g) cVar;
            int i10 = c0225g.f5570c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0225g.f5570c = i10 - Integer.MIN_VALUE;
                Object obj = c0225g.f5569b;
                A7.a aVar = A7.a.f168a;
                i9 = c0225g.f5570c;
                if (i9 != 0) {
                    p8.a.B(obj);
                    it = list.iterator();
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = c0225g.f5568a;
                    p8.a.B(obj);
                }
                while (it.hasNext()) {
                    InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) it.next();
                    c0225g.f5568a = it;
                    c0225g.f5570c = 1;
                    if (interfaceC0226g0.join(c0225g) == aVar) {
                        return aVar;
                    }
                }
                return C1502k.f17666a;
            }
        }
        c0225g = new C0225g(cVar);
        Object obj2 = c0225g.f5569b;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0225g.f5570c;
        if (i9 != 0) {
        }
        while (it.hasNext()) {
        }
        return C1502k.f17666a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:10:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object o(InterfaceC0226g0[] interfaceC0226g0Arr, B7.c cVar) {
        C0223f c0223f;
        int i9;
        int i10;
        InterfaceC0226g0[] interfaceC0226g0Arr2;
        int length;
        if (cVar instanceof C0223f) {
            c0223f = (C0223f) cVar;
            int i11 = c0223f.f5565e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0223f.f5565e = i11 - Integer.MIN_VALUE;
                Object obj = c0223f.f5564d;
                A7.a aVar = A7.a.f168a;
                i9 = c0223f.f5565e;
                if (i9 != 0) {
                    p8.a.B(obj);
                    i10 = 0;
                    interfaceC0226g0Arr2 = interfaceC0226g0Arr;
                    length = interfaceC0226g0Arr.length;
                    if (i10 < length) {
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    length = c0223f.f5563c;
                    i10 = c0223f.f5562b;
                    InterfaceC0226g0[] interfaceC0226g0Arr3 = (InterfaceC0226g0[]) c0223f.f5561a;
                    p8.a.B(obj);
                    interfaceC0226g0Arr2 = interfaceC0226g0Arr3;
                    i10++;
                    if (i10 < length) {
                        InterfaceC0226g0 interfaceC0226g0 = interfaceC0226g0Arr2[i10];
                        c0223f.f5561a = interfaceC0226g0Arr2;
                        c0223f.f5562b = i10;
                        c0223f.f5563c = length;
                        c0223f.f5565e = 1;
                        if (interfaceC0226g0.join(c0223f) == aVar) {
                            return aVar;
                        }
                        i10++;
                        if (i10 < length) {
                            return C1502k.f17666a;
                        }
                    }
                }
            }
        }
        c0223f = new C0223f(cVar);
        Object obj2 = c0223f.f5564d;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0223f.f5565e;
        if (i9 != 0) {
        }
    }

    public static z0 p(C c3, I7.p pVar) {
        z7.l lVar = z7.l.f18074a;
        D d4 = D.f5506a;
        z7.k q4 = q(c3, lVar);
        D d7 = D.f5506a;
        z0 z0Var = new z0(q4, true);
        z0Var.Q(d4, z0Var, pVar);
        return z0Var;
    }

    public static final z7.k q(C c3, z7.k kVar) {
        z7.k h9 = h(c3.a(), kVar, true);
        X7.e eVar = M.f5529a;
        return (h9 == eVar || h9.get(C1573g.f18073a) != null) ? h9 : h9.plus(eVar);
    }

    public static final Object r(Object obj) {
        return obj instanceof C0242v ? p8.a.e(((C0242v) obj).f5616a) : obj;
    }

    public static final void s(C0234m c0234m, InterfaceC1572f interfaceC1572f, boolean z8) {
        Object obj = C0234m.f5580t.get(c0234m);
        Throwable f9 = c0234m.f(obj);
        Object e9 = f9 != null ? p8.a.e(f9) : c0234m.g(obj);
        if (!z8) {
            interfaceC1572f.resumeWith(e9);
            return;
        }
        kotlin.jvm.internal.k.d(interfaceC1572f, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        V7.h hVar = (V7.h) interfaceC1572f;
        B7.c cVar = hVar.f7127e;
        z7.k context = cVar.getContext();
        Object l = V7.a.l(context, hVar.f7129t);
        G0 w9 = l != V7.a.f7117f ? w(cVar, context, l) : null;
        try {
            cVar.resumeWith(e9);
            if (w9 == null || w9.R()) {
                V7.a.f(context, l);
            }
        } catch (Throwable th) {
            if (w9 == null || w9.R()) {
                V7.a.f(context, l);
            }
            throw th;
        }
    }

    public static Object t(I7.p pVar) {
        z7.k kVar;
        Thread currentThread = Thread.currentThread();
        C1573g c1573g = C1573g.f18073a;
        X a2 = C0.a();
        boolean booleanValue = ((Boolean) a2.fold(Boolean.FALSE, C0244x.f5619c)).booleanValue();
        if (booleanValue) {
            z7.l lVar = z7.l.f18074a;
            kVar = (z7.k) (booleanValue ? a2.fold(lVar, C0244x.f5618b) : a2);
            lVar.plus(kVar);
        } else {
            kVar = a2;
        }
        X7.e eVar = M.f5529a;
        if (kVar != eVar && kVar.get(c1573g) == null) {
            kVar = kVar.plus(eVar);
        }
        C0227h c0227h = new C0227h(kVar, currentThread, a2);
        c0227h.Q(D.f5506a, c0227h, pVar);
        X x8 = c0227h.f5572e;
        if (x8 != null) {
            int i9 = X.f5544f;
            x8.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h9 = x8 != null ? x8.h() : Long.MAX_VALUE;
                if (!(c0227h.w() instanceof InterfaceC0216b0)) {
                    if (x8 != null) {
                        int i10 = X.f5544f;
                        x8.e(false);
                    }
                    Object v9 = v(c0227h.w());
                    C0242v c0242v = v9 instanceof C0242v ? (C0242v) v9 : null;
                    if (c0242v == null) {
                        return v9;
                    }
                    throw c0242v.f5616a;
                }
                LockSupport.parkNanos(c0227h, h9);
            } catch (Throwable th) {
                if (x8 != null) {
                    int i11 = X.f5544f;
                    x8.e(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0227h.j(interruptedException);
        throw interruptedException;
    }

    public static final String u(InterfaceC1572f interfaceC1572f) {
        Object e9;
        if (interfaceC1572f instanceof V7.h) {
            return interfaceC1572f.toString();
        }
        try {
            e9 = interfaceC1572f + '@' + j(interfaceC1572f);
        } catch (Throwable th) {
            e9 = p8.a.e(th);
        }
        if (C1498g.a(e9) != null) {
            e9 = interfaceC1572f.getClass().getName() + '@' + j(interfaceC1572f);
        }
        return (String) e9;
    }

    public static final Object v(Object obj) {
        InterfaceC0216b0 interfaceC0216b0;
        C0218c0 c0218c0 = obj instanceof C0218c0 ? (C0218c0) obj : null;
        return (c0218c0 == null || (interfaceC0216b0 = c0218c0.f5556a) == null) ? obj : interfaceC0216b0;
    }

    public static final G0 w(InterfaceC1572f interfaceC1572f, z7.k kVar, Object obj) {
        G0 g02 = null;
        if ((interfaceC1572f instanceof B7.d) && kVar.get(H0.f5526a) != null) {
            B7.d dVar = (B7.d) interfaceC1572f;
            while (true) {
                if ((dVar instanceof K) || (dVar = dVar.getCallerFrame()) == null) {
                    break;
                }
                if (dVar instanceof G0) {
                    g02 = (G0) dVar;
                    break;
                }
            }
            if (g02 != null) {
                g02.S(kVar, obj);
            }
        }
        return g02;
    }

    public static final Object x(z7.k kVar, I7.p pVar, InterfaceC1572f interfaceC1572f) {
        Object v9;
        z7.k context = interfaceC1572f.getContext();
        z7.k plus = !((Boolean) kVar.fold(Boolean.FALSE, C0244x.f5619c)).booleanValue() ? context.plus(kVar) : h(context, kVar, false);
        g(plus);
        if (plus == context) {
            V7.s sVar = new V7.s(interfaceC1572f, plus);
            v9 = u2.i.D(sVar, sVar, pVar);
        } else {
            C1573g c1573g = C1573g.f18073a;
            if (kotlin.jvm.internal.k.a(plus.get(c1573g), context.get(c1573g))) {
                G0 g02 = new G0(interfaceC1572f, plus);
                z7.k kVar2 = g02.f5549c;
                Object l = V7.a.l(kVar2, null);
                try {
                    Object D8 = u2.i.D(g02, g02, pVar);
                    V7.a.f(kVar2, l);
                    v9 = D8;
                } catch (Throwable th) {
                    V7.a.f(kVar2, l);
                    throw th;
                }
            } else {
                K k2 = new K(interfaceC1572f, plus);
                t2.c.D(pVar, k2, k2);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = K.f5527e;
                    int i9 = atomicIntegerFieldUpdater.get(k2);
                    if (i9 != 0) {
                        if (i9 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        v9 = v(k2.w());
                        if (v9 instanceof C0242v) {
                            throw ((C0242v) v9).f5616a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(k2, 0, 1)) {
                        v9 = A7.a.f168a;
                        break;
                    }
                }
            }
        }
        A7.a aVar = A7.a.f168a;
        return v9;
    }

    public static final Object y(long j9, I7.p pVar, B7.c cVar) {
        Object c0242v;
        Object D8;
        if (j9 <= 0) {
            throw new D0("Timed out immediately", null);
        }
        E0 e02 = new E0(j9, cVar);
        m(e02, false, new P(i(e02.f7150d.getContext()).b(e02.f5520e, e02, e02.f5549c), 0), 3);
        try {
            kotlin.jvm.internal.v.b(2, pVar);
            c0242v = pVar.invoke(e02, e02);
        } catch (Throwable th) {
            c0242v = new C0242v(th, false);
        }
        Object obj = A7.a.f168a;
        if (c0242v == obj || (D8 = e02.D(c0242v)) == f5514e) {
            return obj;
        }
        if (D8 instanceof C0242v) {
            Throwable th2 = ((C0242v) D8).f5616a;
            if (!(th2 instanceof D0)) {
                throw th2;
            }
            if (((D0) th2).f5509a != e02) {
                throw th2;
            }
            if (c0242v instanceof C0242v) {
                throw ((C0242v) c0242v).f5616a;
            }
        } else {
            c0242v = v(D8);
        }
        return c0242v;
    }
}
