package Q7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: Q7.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0234m extends L implements InterfaceC0233l, B7.d, I0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5579f = AtomicIntegerFieldUpdater.newUpdater(C0234m.class, "_decisionAndIndex$volatile");

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5580t = AtomicReferenceFieldUpdater.newUpdater(C0234m.class, Object.class, "_state$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5581u = AtomicReferenceFieldUpdater.newUpdater(C0234m.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1572f f5582d;

    /* renamed from: e, reason: collision with root package name */
    public final z7.k f5583e;

    public C0234m(int i9, InterfaceC1572f interfaceC1572f) {
        super(i9);
        this.f5582d = interfaceC1572f;
        this.f5583e = interfaceC1572f.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0215b.f5551a;
    }

    public static Object B(x0 x0Var, Object obj, int i9, I7.l lVar) {
        if (obj instanceof C0242v) {
            return obj;
        }
        if (i9 != 1 && i9 != 2) {
            return obj;
        }
        if (lVar != null || (x0Var instanceof InterfaceC0232k)) {
            return new C0241u(obj, x0Var instanceof InterfaceC0232k ? (InterfaceC0232k) x0Var : null, lVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void v(x0 x0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + x0Var + ", already has " + obj).toString());
    }

    public final void A(A a2) {
        C1502k c1502k = C1502k.f17666a;
        InterfaceC1572f interfaceC1572f = this.f5582d;
        V7.h hVar = interfaceC1572f instanceof V7.h ? (V7.h) interfaceC1572f : null;
        z((hVar != null ? hVar.f7126d : null) == a2 ? 4 : this.f5528c, null, c1502k);
    }

    public final V7.v C(Object obj, I7.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5580t;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z8 = obj2 instanceof x0;
            V7.v vVar = E.f5510a;
            if (!z8) {
                boolean z9 = obj2 instanceof C0241u;
                return null;
            }
            Object B8 = B((x0) obj2, obj, this.f5528c, lVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B8)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!u()) {
                n();
            }
            return vVar;
        }
    }

    @Override // Q7.I0
    public final void a(V7.t tVar, int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f5579f;
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + i9));
        t(tVar);
    }

    @Override // Q7.L
    public final void b(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5580t;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof x0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0242v) {
                return;
            }
            if (!(obj2 instanceof C0241u)) {
                cancellationException2 = cancellationException;
                C0241u c0241u = new C0241u(obj2, (InterfaceC0232k) null, (I7.l) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0241u)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C0241u c0241u2 = (C0241u) obj2;
            if (c0241u2.f5612e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0241u a2 = C0241u.a(c0241u2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    cancellationException2 = cancellationException;
                }
            }
            InterfaceC0232k interfaceC0232k = c0241u2.f5609b;
            if (interfaceC0232k != null) {
                j(interfaceC0232k, cancellationException);
            }
            I7.l lVar = c0241u2.f5610c;
            if (lVar != null) {
                k(lVar, cancellationException);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // Q7.InterfaceC0233l
    public final V7.v c(Object obj, I7.l lVar) {
        return C(obj, lVar);
    }

    @Override // Q7.L
    public final InterfaceC1572f d() {
        return this.f5582d;
    }

    @Override // Q7.InterfaceC0233l
    public final void e(Object obj) {
        o(this.f5528c);
    }

    @Override // Q7.L
    public final Throwable f(Object obj) {
        Throwable f9 = super.f(obj);
        if (f9 != null) {
            return f9;
        }
        return null;
    }

    @Override // Q7.L
    public final Object g(Object obj) {
        return obj instanceof C0241u ? ((C0241u) obj).f5608a : obj;
    }

    @Override // B7.d
    public final B7.d getCallerFrame() {
        InterfaceC1572f interfaceC1572f = this.f5582d;
        if (interfaceC1572f instanceof B7.d) {
            return (B7.d) interfaceC1572f;
        }
        return null;
    }

    @Override // z7.InterfaceC1572f
    public final z7.k getContext() {
        return this.f5583e;
    }

    @Override // Q7.L
    public final Object i() {
        return f5580t.get(this);
    }

    public final void j(InterfaceC0232k interfaceC0232k, Throwable th) {
        try {
            interfaceC0232k.b(th);
        } catch (Throwable th2) {
            E.l(new B6.b("Exception in invokeOnCancellation handler for " + this, th2), this.f5583e);
        }
    }

    public final void k(I7.l lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            E.l(new B6.b("Exception in resume onCancellation handler for " + this, th2), this.f5583e);
        }
    }

    public final void l(V7.t tVar, Throwable th) {
        z7.k kVar = this.f5583e;
        int i9 = f5579f.get(this) & 536870911;
        if (i9 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            tVar.h(i9, kVar);
        } catch (Throwable th2) {
            E.l(new B6.b("Exception in invokeOnCancellation handler for " + this, th2), kVar);
        }
    }

    public final boolean m(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5580t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof x0)) {
                return false;
            }
            C0235n c0235n = new C0235n(this, th, (obj instanceof InterfaceC0232k) || (obj instanceof V7.t));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0235n)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            x0 x0Var = (x0) obj;
            if (x0Var instanceof InterfaceC0232k) {
                j((InterfaceC0232k) obj, th);
            } else if (x0Var instanceof V7.t) {
                l((V7.t) obj, th);
            }
            if (!u()) {
                n();
            }
            o(this.f5528c);
            return true;
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5581u;
        O o8 = (O) atomicReferenceFieldUpdater.get(this);
        if (o8 == null) {
            return;
        }
        o8.a();
        atomicReferenceFieldUpdater.set(this, w0.f5617a);
    }

    public final void o(int i9) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f5579f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z8 = i9 == 4;
                InterfaceC1572f interfaceC1572f = this.f5582d;
                if (!z8 && (interfaceC1572f instanceof V7.h)) {
                    boolean z9 = i9 == 1 || i9 == 2;
                    int i12 = this.f5528c;
                    if (z9 == (i12 == 1 || i12 == 2)) {
                        A a2 = ((V7.h) interfaceC1572f).f7126d;
                        z7.k context = ((V7.h) interfaceC1572f).f7127e.getContext();
                        if (a2.d()) {
                            a2.c(context, this);
                            return;
                        }
                        X a4 = C0.a();
                        if (a4.f5545c >= 4294967296L) {
                            y7.e eVar = a4.f5547e;
                            if (eVar == null) {
                                eVar = new y7.e();
                                a4.f5547e = eVar;
                            }
                            eVar.addLast(this);
                            return;
                        }
                        a4.g(true);
                        try {
                            E.s(this, interfaceC1572f, true);
                            do {
                            } while (a4.i());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                E.s(this, interfaceC1572f, z8);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
    }

    public Throwable p(u0 u0Var) {
        return u0Var.getCancellationException();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        boolean u6 = u();
        do {
            atomicIntegerFieldUpdater = f5579f;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (u6) {
                    x();
                }
                Object obj = f5580t.get(this);
                if (obj instanceof C0242v) {
                    throw ((C0242v) obj).f5616a;
                }
                int i11 = this.f5528c;
                if (i11 == 1 || i11 == 2) {
                    InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) this.f5583e.get(B.f5504b);
                    if (interfaceC0226g0 != null && !interfaceC0226g0.isActive()) {
                        CancellationException cancellationException = interfaceC0226g0.getCancellationException();
                        b(obj, cancellationException);
                        throw cancellationException;
                    }
                }
                return g(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 536870912 + (536870911 & i9)));
        if (((O) f5581u.get(this)) == null) {
            s();
        }
        if (u6) {
            x();
        }
        return A7.a.f168a;
    }

    public final void r() {
        O s5 = s();
        if (s5 == null || (f5580t.get(this) instanceof x0)) {
            return;
        }
        s5.a();
        f5581u.set(this, w0.f5617a);
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        Throwable a2 = C1498g.a(obj);
        if (a2 != null) {
            obj = new C0242v(a2, false);
        }
        z(this.f5528c, null, obj);
    }

    public final O s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) this.f5583e.get(B.f5504b);
        if (interfaceC0226g0 == null) {
            return null;
        }
        O m = E.m(interfaceC0226g0, true, new C0236o(this), 2);
        do {
            atomicReferenceFieldUpdater = f5581u;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, m)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return m;
    }

    public final void t(x0 x0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5580t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0215b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, x0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof InterfaceC0232k ? true : obj instanceof V7.t) {
                v(x0Var, obj);
                throw null;
            }
            if (obj instanceof C0242v) {
                C0242v c0242v = (C0242v) obj;
                c0242v.getClass();
                if (!C0242v.f5615b.compareAndSet(c0242v, 0, 1)) {
                    v(x0Var, obj);
                    throw null;
                }
                if (obj instanceof C0235n) {
                    if (obj == null) {
                        c0242v = null;
                    }
                    Throwable th = c0242v != null ? c0242v.f5616a : null;
                    if (x0Var instanceof InterfaceC0232k) {
                        j((InterfaceC0232k) x0Var, th);
                        return;
                    } else {
                        l((V7.t) x0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0241u)) {
                if (x0Var instanceof V7.t) {
                    return;
                }
                C0241u c0241u = new C0241u(obj, (InterfaceC0232k) x0Var, (I7.l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0241u)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0241u c0241u2 = (C0241u) obj;
            if (c0241u2.f5609b != null) {
                v(x0Var, obj);
                throw null;
            }
            if (x0Var instanceof V7.t) {
                return;
            }
            InterfaceC0232k interfaceC0232k = (InterfaceC0232k) x0Var;
            Throwable th2 = c0241u2.f5612e;
            if (th2 != null) {
                j(interfaceC0232k, th2);
                return;
            }
            C0241u a2 = C0241u.a(c0241u2, interfaceC0232k, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(w());
        sb.append('(');
        sb.append(E.u(this.f5582d));
        sb.append("){");
        Object obj = f5580t.get(this);
        sb.append(obj instanceof x0 ? "Active" : obj instanceof C0235n ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(E.j(this));
        return sb.toString();
    }

    public final boolean u() {
        if (this.f5528c != 2) {
            return false;
        }
        InterfaceC1572f interfaceC1572f = this.f5582d;
        kotlin.jvm.internal.k.d(interfaceC1572f, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return V7.h.f7125u.get((V7.h) interfaceC1572f) != null;
    }

    public String w() {
        return "CancellableContinuation";
    }

    public final void x() {
        InterfaceC1572f interfaceC1572f = this.f5582d;
        Throwable th = null;
        V7.h hVar = interfaceC1572f instanceof V7.h ? (V7.h) interfaceC1572f : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.h.f7125u;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                V7.v vVar = V7.a.f7115d;
                if (obj == vVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, vVar, this)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != vVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            n();
            m(th);
        }
    }

    public final void y(Object obj, I7.l lVar) {
        z(this.f5528c, lVar, obj);
    }

    public final void z(int i9, I7.l lVar, Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5580t;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof x0) {
                Object B8 = B((x0) obj2, obj, i9, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B8)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!u()) {
                    n();
                }
                o(i9);
                return;
            }
            if (obj2 instanceof C0235n) {
                C0235n c0235n = (C0235n) obj2;
                c0235n.getClass();
                if (C0235n.f5585c.compareAndSet(c0235n, 0, 1)) {
                    if (lVar != null) {
                        k(lVar, c0235n.f5616a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }
}
