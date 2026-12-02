package P5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.AbstractC1680h;
import t5.C1727f;
import w5.EnumC1877a;
import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0587g extends D implements InterfaceC0585e, InterfaceC1904d, o0 {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3791Y = AtomicIntegerFieldUpdater.newUpdater(C0587g.class, "_decisionAndIndex$volatile");

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3792Z = AtomicReferenceFieldUpdater.newUpdater(C0587g.class, Object.class, "_state$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3793a0 = AtomicReferenceFieldUpdater.newUpdater(C0587g.class, Object.class, "_parentHandle$volatile");

    /* renamed from: Q, reason: collision with root package name */
    public final v5.e f3794Q;

    /* renamed from: X, reason: collision with root package name */
    public final v5.j f3795X;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C0587g(int i6, v5.e eVar) {
        super(i6);
        this.f3794Q = eVar;
        this.f3795X = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0582b.f3782a;
    }

    public static Object B(f0 f0Var, Object obj, int i6, F5.n nVar) {
        G g6;
        if (obj instanceof C0594n) {
            return obj;
        }
        if (i6 != 1 && i6 != 2) {
            return obj;
        }
        if (nVar == null && !(f0Var instanceof G)) {
            return obj;
        }
        if (f0Var instanceof G) {
            g6 = (G) f0Var;
        } else {
            g6 = null;
        }
        return new C0593m(obj, g6, nVar, (Throwable) null, 16);
    }

    public static void w(f0 f0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + f0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i6, F5.n nVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792Z;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof f0) {
                Object B6 = B((f0) obj2, obj, i6, nVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B6)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!v()) {
                    o();
                }
                p(i6);
                return;
            }
            if (obj2 instanceof C0588h) {
                C0588h c0588h = (C0588h) obj2;
                if (C0588h.f3796c.compareAndSet(c0588h, 0, 1)) {
                    if (nVar != null) {
                        l(nVar, c0588h.f3809a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // P5.o0
    public final void a(U5.s sVar, int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        do {
            atomicIntegerFieldUpdater = f3791Y;
            i7 = atomicIntegerFieldUpdater.get(this);
            if ((i7 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, ((i7 >> 29) << 29) + i6));
        u(sVar);
    }

    @Override // P5.D
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792Z;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof f0)) {
                if (!(obj instanceof C0594n)) {
                    if (obj instanceof C0593m) {
                        C0593m c0593m = (C0593m) obj;
                        if (c0593m.f3806e == null) {
                            C0593m a6 = C0593m.a(c0593m, null, cancellationException, 15);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a6)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj) {
                                    cancellationException2 = cancellationException;
                                }
                            }
                            G g6 = c0593m.f3803b;
                            if (g6 != null) {
                                k(g6);
                            }
                            F5.n nVar = c0593m.f3804c;
                            if (nVar != null) {
                                l(nVar, cancellationException, c0593m.f3802a);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Must be called at most once");
                    }
                    cancellationException2 = cancellationException;
                    C0593m c0593m2 = new C0593m(obj, (G) null, (F5.n) null, cancellationException2, 14);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0593m2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    return;
                    cancellationException = cancellationException2;
                } else {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed");
            }
        }
    }

    @Override // P5.D
    public final v5.e c() {
        return this.f3794Q;
    }

    @Override // x5.InterfaceC1904d
    public final InterfaceC1904d d() {
        v5.e eVar = this.f3794Q;
        if (eVar instanceof InterfaceC1904d) {
            return (InterfaceC1904d) eVar;
        }
        return null;
    }

    @Override // P5.D
    public final Throwable e(Object obj) {
        Throwable e5 = super.e(obj);
        if (e5 != null) {
            return e5;
        }
        return null;
    }

    @Override // P5.InterfaceC0585e
    public final U3.f f(Object obj, F5.n nVar) {
        U3.f fVar = AbstractC0603x.f3818a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792Z;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof f0) {
                Object B6 = B((f0) obj2, obj, this.f3750M, nVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B6)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!v()) {
                    o();
                }
                return fVar;
            }
            return null;
        }
    }

    @Override // P5.D
    public final Object g(Object obj) {
        if (obj instanceof C0593m) {
            return ((C0593m) obj).f3802a;
        }
        return obj;
    }

    @Override // v5.e
    public final v5.j getContext() {
        return this.f3795X;
    }

    @Override // P5.InterfaceC0585e
    public final void i(Object obj) {
        p(this.f3750M);
    }

    @Override // P5.D
    public final Object j() {
        return f3792Z.get(this);
    }

    public final void k(G g6) {
        try {
            g6.f3752a.b();
        } catch (Throwable th) {
            AbstractC0603x.f(new RuntimeException("Exception in invokeOnCancellation handler for " + this, th), this.f3795X);
        }
    }

    public final void l(F5.n nVar, Throwable th, Object obj) {
        v5.j jVar = this.f3795X;
        try {
            nVar.a(th, obj, jVar);
        } catch (Throwable th2) {
            AbstractC0603x.f(new RuntimeException("Exception in resume onCancellation handler for " + this, th2), jVar);
        }
    }

    public final void m(U5.s sVar, Throwable th) {
        v5.j jVar = this.f3795X;
        int i6 = f3791Y.get(this) & 536870911;
        if (i6 != 536870911) {
            try {
                sVar.g(i6, jVar);
                return;
            } catch (Throwable th2) {
                AbstractC0603x.f(new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2), jVar);
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
    }

    public final void n(Throwable th) {
        boolean z3;
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792Z;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof f0)) {
                return;
            }
            if (!(obj instanceof G) && !(obj instanceof U5.s)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            C0594n c0594n = new C0594n(th2, z3);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0594n)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            f0 f0Var = (f0) obj;
            if (f0Var instanceof G) {
                k((G) obj);
            } else if (f0Var instanceof U5.s) {
                m((U5.s) obj, th);
            }
            if (!v()) {
                o();
            }
            p(this.f3750M);
            return;
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3793a0;
        F f2 = (F) atomicReferenceFieldUpdater.get(this);
        if (f2 == null) {
            return;
        }
        f2.b();
        atomicReferenceFieldUpdater.set(this, e0.f3788a);
    }

    public final void p(int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        boolean z3;
        boolean z4;
        do {
            atomicIntegerFieldUpdater = f3791Y;
            i7 = atomicIntegerFieldUpdater.get(this);
            int i8 = i7 >> 29;
            if (i8 != 0) {
                if (i8 == 1) {
                    boolean z6 = false;
                    if (i6 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v5.e eVar = this.f3794Q;
                    if (!z3 && (eVar instanceof U5.g)) {
                        if (i6 != 1 && i6 != 2) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = this.f3750M;
                        if (i9 == 1 || i9 == 2) {
                            z6 = true;
                        }
                        if (z4 == z6) {
                            U5.g gVar = (U5.g) eVar;
                            r rVar = gVar.f4504Q;
                            v5.j context = gVar.f4505X.getContext();
                            try {
                                if (rVar.P(context)) {
                                    U5.b.i(rVar, context, this);
                                    return;
                                }
                                K a6 = k0.a();
                                if (a6.f3758M >= 4294967296L) {
                                    C1727f c1727f = a6.f3760X;
                                    if (c1727f == null) {
                                        c1727f = new C1727f();
                                        a6.f3760X = c1727f;
                                    }
                                    c1727f.addLast(this);
                                    return;
                                }
                                a6.T(true);
                                try {
                                    AbstractC0603x.j(this, eVar, true);
                                    do {
                                    } while (a6.V());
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
                    }
                    AbstractC0603x.j(this, eVar, z3);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 1073741824 + (536870911 & i7)));
    }

    public Throwable q(a0 a0Var) {
        return a0Var.C();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        S s6;
        boolean v6 = v();
        do {
            atomicIntegerFieldUpdater = f3791Y;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 2) {
                    if (v6) {
                        y();
                    }
                    Object obj = f3792Z.get(this);
                    if (!(obj instanceof C0594n)) {
                        int i8 = this.f3750M;
                        if ((i8 == 1 || i8 == 2) && (s6 = (S) this.f3795X.c(C0598s.f3816L)) != null && !s6.a()) {
                            CancellationException C6 = s6.C();
                            b(C6);
                            throw C6;
                        }
                        return g(obj);
                    }
                    throw ((C0594n) obj).f3809a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 536870912 + (536870911 & i6)));
        if (((F) f3793a0.get(this)) == null) {
            t();
        }
        if (v6) {
            y();
        }
        return EnumC1877a.COROUTINE_SUSPENDED;
    }

    @Override // v5.e
    public final void resumeWith(Object obj) {
        Throwable a6 = AbstractC1680h.a(obj);
        if (a6 != null) {
            obj = new C0594n(a6, false);
        }
        A(obj, this.f3750M, null);
    }

    public final void s() {
        F t6 = t();
        if (t6 != null && !(f3792Z.get(this) instanceof f0)) {
            t6.b();
            f3793a0.set(this, e0.f3788a);
        }
    }

    public final F t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        S s6 = (S) this.f3795X.c(C0598s.f3816L);
        if (s6 == null) {
            return null;
        }
        F g6 = AbstractC0603x.g(s6, true, new C0589i(0, this));
        do {
            atomicReferenceFieldUpdater = f3793a0;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, g6)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return g6;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(x());
        sb.append('(');
        sb.append(AbstractC0603x.l(this.f3794Q));
        sb.append("){");
        Object obj = f3792Z.get(this);
        if (obj instanceof f0) {
            str = "Active";
        } else if (obj instanceof C0588h) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0603x.d(this));
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a0, code lost:
    
        w(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a3, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(f0 f0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792Z;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0582b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, f0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if ((obj instanceof G) || (obj instanceof U5.s)) {
                break;
            }
            if (obj instanceof C0594n) {
                C0594n c0594n = (C0594n) obj;
                if (C0594n.f3808b.compareAndSet(c0594n, 0, 1)) {
                    if (obj instanceof C0588h) {
                        Throwable th = c0594n.f3809a;
                        if (f0Var instanceof G) {
                            k((G) f0Var);
                            return;
                        } else {
                            m((U5.s) f0Var, th);
                            return;
                        }
                    }
                    return;
                }
                w(f0Var, obj);
                throw null;
            }
            if (obj instanceof C0593m) {
                C0593m c0593m = (C0593m) obj;
                if (c0593m.f3803b == null) {
                    if (!(f0Var instanceof U5.s)) {
                        G g6 = (G) f0Var;
                        if (c0593m.f3806e != null) {
                            k(g6);
                            return;
                        }
                        C0593m a6 = C0593m.a(c0593m, g6, null, 29);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a6)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        return;
                    }
                    return;
                }
                w(f0Var, obj);
                throw null;
            }
            if (!(f0Var instanceof U5.s)) {
                C0593m c0593m2 = new C0593m(obj, (G) f0Var, (F5.n) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0593m2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    public final boolean v() {
        if (this.f3750M == 2) {
            v5.e eVar = this.f3794Q;
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", eVar);
            if (U5.g.f4503a0.get((U5.g) eVar) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String x() {
        return "CancellableContinuation";
    }

    public final void y() {
        U5.g gVar;
        v5.e eVar = this.f3794Q;
        Throwable th = null;
        if (eVar instanceof U5.g) {
            gVar = (U5.g) eVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.g.f4503a0;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                U3.f fVar = U5.b.f4493c;
                if (obj != fVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, this)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != fVar) {
                        break;
                    }
                }
            }
            if (th != null) {
                o();
                n(th);
            }
        }
    }

    public final void z(Object obj, F5.n nVar) {
        A(obj, this.f3750M, nVar);
    }
}
