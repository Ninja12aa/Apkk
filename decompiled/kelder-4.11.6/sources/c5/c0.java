package c5;

import X2.AbstractC0362z2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class c0 implements U, h0 {

    /* renamed from: S, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6600S = AtomicReferenceFieldUpdater.newUpdater(c0.class, Object.class, "_state$volatile");

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6601T = AtomicReferenceFieldUpdater.newUpdater(c0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public c0(boolean z2) {
        this._state$volatile = z2 ? AbstractC0767v.j : AbstractC0767v.f6648i;
    }

    public static C0758l J(h5.k kVar) {
        while (kVar.h()) {
            h5.k e6 = kVar.e();
            if (e6 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h5.k.f9936T;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (h5.k) obj;
                    if (!kVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = e6;
            }
        }
        while (true) {
            kVar = kVar.g();
            if (!kVar.h()) {
                if (kVar instanceof C0758l) {
                    return (C0758l) kVar;
                }
                if (kVar instanceof d0) {
                    return null;
                }
            }
        }
    }

    public static String Q(Object obj) {
        if (!(obj instanceof b0)) {
            return obj instanceof P ? ((P) obj).a() ? "Active" : "New" : obj instanceof C0762p ? "Cancelled" : "Completed";
        }
        b0 b0Var = (b0) obj;
        return b0Var.e() ? "Cancelling" : b0.f6594T.get(b0Var) == 1 ? "Completing" : "Active";
    }

    public boolean A() {
        return this instanceof C0760n;
    }

    public final d0 B(P p6) {
        d0 c6 = p6.c();
        if (c6 != null) {
            return c6;
        }
        if (p6 instanceof G) {
            return new d0();
        }
        if (p6 instanceof Y) {
            O((Y) p6);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + p6).toString());
    }

    public boolean C(Throwable th) {
        return false;
    }

    public final void E(U u3) {
        f0 f0Var = f0.f6606S;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6601T;
        if (u3 == null) {
            atomicReferenceFieldUpdater.set(this, f0Var);
            return;
        }
        u3.start();
        InterfaceC0757k i5 = u3.i(this);
        atomicReferenceFieldUpdater.set(this, i5);
        if (f6600S.get(this) instanceof P) {
            return;
        }
        i5.dispose();
        atomicReferenceFieldUpdater.set(this, f0Var);
    }

    public final F F(boolean z2, Y y6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        f0 f0Var;
        boolean z6;
        boolean d4;
        y6.f6586V = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f6600S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z7 = obj instanceof G;
            f0Var = f0.f6606S;
            z6 = true;
            if (!z7) {
                if (!(obj instanceof P)) {
                    z6 = false;
                    break;
                }
                P p6 = (P) obj;
                d0 c6 = p6.c();
                if (c6 == null) {
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    O((Y) obj);
                } else {
                    if (y6.j()) {
                        b0 b0Var = p6 instanceof b0 ? (b0) p6 : null;
                        Throwable d6 = b0Var != null ? b0Var.d() : null;
                        if (d6 == null) {
                            d4 = c6.d(y6, 5);
                        } else if (z2) {
                            y6.k(d6);
                            return f0Var;
                        }
                    } else {
                        d4 = c6.d(y6, 1);
                    }
                    if (d4) {
                        break;
                    }
                }
            } else {
                G g2 = (G) obj;
                if (g2.f6564S) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, y6)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                N(g2);
            }
        }
        if (z6) {
            return y6;
        }
        if (z2) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0762p c0762p = obj2 instanceof C0762p ? (C0762p) obj2 : null;
            y6.k(c0762p != null ? c0762p.f6631a : null);
        }
        return f0Var;
    }

    public boolean G() {
        return this instanceof C0749c;
    }

    public final boolean H(Object obj) {
        Object R5;
        do {
            R5 = R(f6600S.get(this), obj);
            if (R5 == AbstractC0767v.f6643d) {
                return false;
            }
            if (R5 == AbstractC0767v.f6644e) {
                return true;
            }
        } while (R5 == AbstractC0767v.f6645f);
        j(R5);
        return true;
    }

    public final Object I(Object obj) {
        Object R5;
        do {
            R5 = R(f6600S.get(this), obj);
            if (R5 == AbstractC0767v.f6643d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0762p c0762p = obj instanceof C0762p ? (C0762p) obj : null;
                throw new IllegalStateException(str, c0762p != null ? c0762p.f6631a : null);
            }
        } while (R5 == AbstractC0767v.f6645f);
        return R5;
    }

    public final void K(d0 d0Var, Throwable th) {
        d0Var.d(new h5.i(4), 4);
        Object obj = h5.k.f9935S.get(d0Var);
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        F4.f fVar = null;
        for (h5.k kVar = (h5.k) obj; !kVar.equals(d0Var); kVar = kVar.g()) {
            if ((kVar instanceof Y) && ((Y) kVar).j()) {
                try {
                    ((Y) kVar).k(th);
                } catch (Throwable th2) {
                    if (fVar != null) {
                        X2.r.a(fVar, th2);
                    } else {
                        fVar = new F4.f(5, "Exception in completion handler " + kVar + " for " + this, th2);
                    }
                }
            }
        }
        if (fVar != null) {
            D(fVar);
        }
        s(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [c5.O] */
    public final void N(G g2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d0 d0Var = new d0();
        if (!g2.f6564S) {
            d0Var = new O(d0Var);
        }
        do {
            atomicReferenceFieldUpdater = f6600S;
            if (atomicReferenceFieldUpdater.compareAndSet(this, g2, d0Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == g2);
    }

    public final void O(Y y6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d0 d0Var = new d0();
        y6.getClass();
        h5.k.f9936T.set(d0Var, y6);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h5.k.f9935S;
        atomicReferenceFieldUpdater2.set(d0Var, y6);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(y6) == y6) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(y6, y6, d0Var)) {
                    if (atomicReferenceFieldUpdater2.get(y6) != y6) {
                        break;
                    }
                }
                d0Var.f(y6);
                break loop0;
            }
            break;
        }
        h5.k g2 = y6.g();
        do {
            atomicReferenceFieldUpdater = f6600S;
            if (atomicReferenceFieldUpdater.compareAndSet(this, y6, g2)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == y6);
    }

    public final int P(Object obj) {
        boolean z2 = obj instanceof G;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6600S;
        if (z2) {
            if (((G) obj).f6564S) {
                return 0;
            }
            G g2 = AbstractC0767v.j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof O)) {
            return 0;
        }
        d0 d0Var = ((O) obj).f6578S;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, d0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    public final Object R(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof P)) {
            return AbstractC0767v.f6643d;
        }
        if (((obj instanceof G) || (obj instanceof Y)) && !(obj instanceof C0758l) && !(obj2 instanceof C0762p)) {
            P p6 = (P) obj;
            Object q2 = obj2 instanceof P ? new Q((P) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f6600S;
                if (atomicReferenceFieldUpdater.compareAndSet(this, p6, q2)) {
                    L(obj2);
                    w(p6, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == p6);
            return AbstractC0767v.f6645f;
        }
        P p7 = (P) obj;
        d0 B6 = B(p7);
        if (B6 == null) {
            return AbstractC0767v.f6645f;
        }
        b0 b0Var = p7 instanceof b0 ? (b0) p7 : null;
        if (b0Var == null) {
            b0Var = new b0(B6, null);
        }
        synchronized (b0Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b0.f6594T;
                if (atomicIntegerFieldUpdater.get(b0Var) == 1) {
                    return AbstractC0767v.f6643d;
                }
                atomicIntegerFieldUpdater.set(b0Var, 1);
                if (b0Var != p7) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6600S;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, p7, b0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != p7) {
                            return AbstractC0767v.f6645f;
                        }
                    }
                }
                boolean e6 = b0Var.e();
                C0762p c0762p = obj2 instanceof C0762p ? (C0762p) obj2 : null;
                if (c0762p != null) {
                    b0Var.b(c0762p.f6631a);
                }
                Throwable d4 = e6 ? null : b0Var.d();
                if (d4 != null) {
                    K(B6, d4);
                }
                C0758l J5 = J(B6);
                if (J5 != null && S(b0Var, J5, obj2)) {
                    return AbstractC0767v.f6644e;
                }
                B6.d(new h5.i(2), 2);
                C0758l J6 = J(B6);
                return (J6 == null || !S(b0Var, J6, obj2)) ? y(b0Var, obj2) : AbstractC0767v.f6644e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean S(b0 b0Var, C0758l c0758l, Object obj) {
        while (AbstractC0767v.j(c0758l.f6618W, false, new a0(this, b0Var, c0758l, obj)) == f0.f6606S) {
            c0758l = J(c0758l);
            if (c0758l == null) {
                return false;
            }
        }
        return true;
    }

    @Override // c5.U
    public boolean a() {
        Object obj = f6600S.get(this);
        return (obj instanceof P) && ((P) obj).a();
    }

    @Override // c5.U
    public void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new V(t(), null, this);
        }
        r(cancellationException);
    }

    @Override // I4.k
    public final I4.i f(I4.j jVar) {
        return AbstractC0362z2.a(this, jVar);
    }

    @Override // I4.i
    public final I4.j getKey() {
        return C0764s.f6636T;
    }

    @Override // c5.U
    public final InterfaceC0757k i(c0 c0Var) {
        C0758l c0758l = new C0758l(c0Var);
        c0758l.f6586V = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6600S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof G) {
                G g2 = (G) obj;
                if (g2.f6564S) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0758l)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                N(g2);
            } else {
                boolean z2 = obj instanceof P;
                f0 f0Var = f0.f6606S;
                if (!z2) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0762p c0762p = obj2 instanceof C0762p ? (C0762p) obj2 : null;
                    c0758l.k(c0762p != null ? c0762p.f6631a : null);
                    return f0Var;
                }
                d0 c6 = ((P) obj).c();
                if (c6 == null) {
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    O((Y) obj);
                } else if (!c6.d(c0758l, 7)) {
                    boolean d4 = c6.d(c0758l, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof b0) {
                        r4 = ((b0) obj3).d();
                    } else {
                        C0762p c0762p2 = obj3 instanceof C0762p ? (C0762p) obj3 : null;
                        if (c0762p2 != null) {
                            r4 = c0762p2.f6631a;
                        }
                    }
                    c0758l.k(r4);
                    if (d4) {
                        break loop0;
                    }
                    return f0Var;
                }
            }
        }
        return c0758l;
    }

    @Override // c5.U
    public final boolean isCancelled() {
        Object obj = f6600S.get(this);
        if (obj instanceof C0762p) {
            return true;
        }
        return (obj instanceof b0) && ((b0) obj).e();
    }

    @Override // c5.U
    public final F k(boolean z2, boolean z6, X x6) {
        return F(z6, z2 ? new T(x6) : new C0756j(1, x6));
    }

    public void l(Object obj) {
        j(obj);
    }

    @Override // I4.k
    public final I4.k m(I4.k context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context == I4.l.f2130S ? this : (I4.k) context.q(this, new I4.c(1));
    }

    @Override // c5.U
    public final CancellationException n() {
        CancellationException cancellationException;
        Object obj = f6600S.get(this);
        if (!(obj instanceof b0)) {
            if (obj instanceof P) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0762p)) {
                return new V(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0762p) obj).f6631a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new V(t(), th, this) : cancellationException;
        }
        Throwable d4 = ((b0) obj).d();
        if (d4 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = d4 instanceof CancellationException ? (CancellationException) d4 : null;
        if (cancellationException == null) {
            if (concat == null) {
                concat = t();
            }
            cancellationException = new V(concat, d4, this);
        }
        return cancellationException;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r0 == c5.AbstractC0767v.f6644e) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x006a, code lost:
    
        r0 = r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.c0.o(java.lang.Object):boolean");
    }

    @Override // I4.k
    public final I4.k p(I4.j jVar) {
        return AbstractC0362z2.b(this, jVar);
    }

    @Override // I4.k
    public final Object q(Object obj, R4.p pVar) {
        return pVar.invoke(obj, this);
    }

    public void r(CancellationException cancellationException) {
        o(cancellationException);
    }

    public final boolean s(Throwable th) {
        if (G()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0757k interfaceC0757k = (InterfaceC0757k) f6601T.get(this);
        return (interfaceC0757k == null || interfaceC0757k == f0.f6606S) ? z2 : interfaceC0757k.b(th) || z2;
    }

    @Override // c5.U
    public final boolean start() {
        int P5;
        do {
            P5 = P(f6600S.get(this));
            if (P5 == 0) {
                return false;
            }
        } while (P5 != 1);
        return true;
    }

    public String t() {
        return "Job was cancelled";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + Q(f6600S.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0767v.g(this));
        return sb.toString();
    }

    @Override // c5.U
    public final F u(R4.l lVar) {
        return F(true, new C0756j(1, lVar));
    }

    public boolean v(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return o(th) && z();
    }

    public final void w(P p6, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6601T;
        InterfaceC0757k interfaceC0757k = (InterfaceC0757k) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0757k != null) {
            interfaceC0757k.dispose();
            atomicReferenceFieldUpdater.set(this, f0.f6606S);
        }
        F4.f fVar = null;
        C0762p c0762p = obj instanceof C0762p ? (C0762p) obj : null;
        Throwable th = c0762p != null ? c0762p.f6631a : null;
        if (p6 instanceof Y) {
            try {
                ((Y) p6).k(th);
                return;
            } catch (Throwable th2) {
                D(new F4.f(5, "Exception in completion handler " + p6 + " for " + this, th2));
                return;
            }
        }
        d0 c6 = p6.c();
        if (c6 != null) {
            c6.d(new h5.i(1), 1);
            Object obj2 = h5.k.f9935S.get(c6);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (h5.k kVar = (h5.k) obj2; !kVar.equals(c6); kVar = kVar.g()) {
                if (kVar instanceof Y) {
                    try {
                        ((Y) kVar).k(th);
                    } catch (Throwable th3) {
                        if (fVar != null) {
                            X2.r.a(fVar, th3);
                        } else {
                            fVar = new F4.f(5, "Exception in completion handler " + kVar + " for " + this, th3);
                        }
                    }
                }
            }
            if (fVar != null) {
                D(fVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable x(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        c0 c0Var = (c0) ((h0) obj);
        Object obj2 = f6600S.get(c0Var);
        if (obj2 instanceof b0) {
            cancellationException = ((b0) obj2).d();
        } else if (obj2 instanceof C0762p) {
            cancellationException = ((C0762p) obj2).f6631a;
        } else {
            if (obj2 instanceof P) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new V("Parent job is ".concat(Q(obj2)), cancellationException, c0Var) : cancellationException2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object y(b0 b0Var, Object obj) {
        Throwable th = null;
        C0762p c0762p = obj instanceof C0762p ? (C0762p) obj : null;
        Throwable th2 = c0762p != null ? c0762p.f6631a : null;
        synchronized (b0Var) {
            b0Var.e();
            ArrayList<Throwable> f6 = b0Var.f(th2);
            if (!f6.isEmpty()) {
                Iterator it = f6.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        th = next;
                        break;
                    }
                }
                th = th;
                if (th == null) {
                    th = (Throwable) f6.get(0);
                }
            } else if (b0Var.e()) {
                th = new V(t(), null, this);
            }
            if (th != null && f6.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f6.size()));
                for (Throwable th3 : f6) {
                    if (th3 != th && th3 != th && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        X2.r.a(th, th3);
                    }
                }
            }
        }
        if (th != null && th != th2) {
            obj = new C0762p(th, false);
        }
        if (th != null && (s(th) || C(th))) {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0762p.f6630b.compareAndSet((C0762p) obj, 0, 1);
        }
        L(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6600S;
        Object q2 = obj instanceof P ? new Q((P) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, b0Var, q2) && atomicReferenceFieldUpdater.get(this) == b0Var) {
        }
        w(b0Var, obj);
        return obj;
    }

    public boolean z() {
        return true;
    }

    public void M() {
    }

    public void D(F4.f fVar) {
        throw fVar;
    }

    public void L(Object obj) {
    }

    public void j(Object obj) {
    }
}
