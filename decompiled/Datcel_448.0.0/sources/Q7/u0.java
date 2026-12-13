package Q7;

import a.AbstractC0345a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;
import z7.InterfaceC1572f;
import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public class u0 implements InterfaceC0226g0, r, y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5613a = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_state$volatile");

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5614b = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public u0(boolean z8) {
        this._state$volatile = z8 ? E.f5519j : E.f5518i;
    }

    public static C0238q F(V7.k kVar) {
        while (kVar.i()) {
            V7.k e9 = kVar.e();
            if (e9 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.k.f7137b;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (V7.k) obj;
                    if (!kVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = e9;
            }
        }
        while (true) {
            kVar = kVar.h();
            if (!kVar.i()) {
                if (kVar instanceof C0238q) {
                    return (C0238q) kVar;
                }
                if (kVar instanceof v0) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof o0)) {
            return obj instanceof InterfaceC0216b0 ? ((InterfaceC0216b0) obj).isActive() ? "Active" : "New" : obj instanceof C0242v ? "Cancelled" : "Completed";
        }
        o0 o0Var = (o0) obj;
        return o0Var.c() ? "Cancelling" : o0Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(u0 u0Var, Throwable th) {
        u0Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new C0228h0(u0Var.m(), th, u0Var) : cancellationException;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final O A(boolean z8, boolean z9, InterfaceC0222e0 interfaceC0222e0) {
        l0 l0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th;
        if (z8) {
            l0Var = interfaceC0222e0 instanceof AbstractC0230i0 ? (AbstractC0230i0) interfaceC0222e0 : null;
            if (l0Var == null) {
                l0Var = new C0224f0(interfaceC0222e0);
            }
        } else {
            l0Var = interfaceC0222e0 instanceof l0 ? (l0) interfaceC0222e0 : null;
            if (l0Var == null) {
                l0Var = new P(interfaceC0222e0, 1);
            }
        }
        l0Var.f5578d = this;
        loop0: while (true) {
            Object w9 = w();
            if (w9 instanceof Q) {
                Q q4 = (Q) w9;
                if (q4.f5534a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f5613a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, w9, l0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != w9) {
                            break;
                        }
                    }
                    break loop0;
                }
                v0 v0Var = new v0();
                InterfaceC0216b0 c0214a0 = q4.f5534a ? v0Var : new C0214a0(v0Var);
                do {
                    atomicReferenceFieldUpdater = f5613a;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, q4, c0214a0)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == q4);
            } else {
                if (!(w9 instanceof InterfaceC0216b0)) {
                    if (z9) {
                        C0242v c0242v = w9 instanceof C0242v ? (C0242v) w9 : null;
                        interfaceC0222e0.b(c0242v != null ? c0242v.f5616a : null);
                    }
                    return w0.f5617a;
                }
                v0 d4 = ((InterfaceC0216b0) w9).d();
                if (d4 == null) {
                    kotlin.jvm.internal.k.d(w9, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    J((l0) w9);
                } else {
                    O o8 = w0.f5617a;
                    if (z8 && (w9 instanceof o0)) {
                        synchronized (w9) {
                            try {
                                th = ((o0) w9).b();
                                if (th != null) {
                                    if ((interfaceC0222e0 instanceof C0238q) && !((o0) w9).e()) {
                                    }
                                }
                                if (f((InterfaceC0216b0) w9, d4, l0Var)) {
                                    if (th == null) {
                                        return l0Var;
                                    }
                                    o8 = l0Var;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z9) {
                            interfaceC0222e0.b(th);
                        }
                        return o8;
                    }
                    if (f((InterfaceC0216b0) w9, d4, l0Var)) {
                        break;
                    }
                }
            }
        }
    }

    public boolean B() {
        return this instanceof C0227h;
    }

    public final boolean C(Object obj) {
        Object N8;
        do {
            N8 = N(w(), obj);
            if (N8 == E.f5513d) {
                return false;
            }
            if (N8 == E.f5514e) {
                return true;
            }
        } while (N8 == E.f5515f);
        g(N8);
        return true;
    }

    public final Object D(Object obj) {
        Object N8;
        do {
            N8 = N(w(), obj);
            if (N8 == E.f5513d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0242v c0242v = obj instanceof C0242v ? (C0242v) obj : null;
                throw new IllegalStateException(str, c0242v != null ? c0242v.f5616a : null);
            }
        } while (N8 == E.f5515f);
        return N8;
    }

    public String E() {
        return getClass().getSimpleName();
    }

    public final void G(v0 v0Var, Throwable th) {
        Object g2 = v0Var.g();
        kotlin.jvm.internal.k.d(g2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        B6.b bVar = null;
        for (V7.k kVar = (V7.k) g2; !kVar.equals(v0Var); kVar = kVar.h()) {
            if (kVar instanceof AbstractC0230i0) {
                l0 l0Var = (l0) kVar;
                try {
                    l0Var.b(th);
                } catch (Throwable th2) {
                    if (bVar != null) {
                        android.support.v4.media.session.b.a(bVar, th2);
                    } else {
                        bVar = new B6.b("Exception in completion handler " + l0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (bVar != null) {
            y(bVar);
        }
        l(th);
    }

    public final void J(l0 l0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        v0 v0Var = new v0();
        l0Var.getClass();
        V7.k.f7137b.set(v0Var, l0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = V7.k.f7136a;
        atomicReferenceFieldUpdater2.set(v0Var, l0Var);
        loop0: while (true) {
            if (l0Var.g() == l0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(l0Var, l0Var, v0Var)) {
                    if (atomicReferenceFieldUpdater2.get(l0Var) != l0Var) {
                        break;
                    }
                }
                v0Var.f(l0Var);
                break loop0;
            }
            break;
        }
        V7.k h9 = l0Var.h();
        do {
            atomicReferenceFieldUpdater = f5613a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, l0Var, h9)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == l0Var);
    }

    public final int K(Object obj) {
        boolean z8 = obj instanceof Q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5613a;
        if (z8) {
            if (((Q) obj).f5534a) {
                return 0;
            }
            Q q4 = E.f5519j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q4)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof C0214a0)) {
            return 0;
        }
        v0 v0Var = ((C0214a0) obj).f5550a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, v0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    public final Object N(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC0216b0)) {
            return E.f5513d;
        }
        if (((obj instanceof Q) || (obj instanceof l0)) && !(obj instanceof C0238q) && !(obj2 instanceof C0242v)) {
            InterfaceC0216b0 interfaceC0216b0 = (InterfaceC0216b0) obj;
            Object c0218c0 = obj2 instanceof InterfaceC0216b0 ? new C0218c0((InterfaceC0216b0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f5613a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0216b0, c0218c0)) {
                    H(obj2);
                    o(interfaceC0216b0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0216b0);
            return E.f5515f;
        }
        InterfaceC0216b0 interfaceC0216b02 = (InterfaceC0216b0) obj;
        v0 v9 = v(interfaceC0216b02);
        if (v9 == null) {
            return E.f5515f;
        }
        C0238q c0238q = null;
        o0 o0Var = interfaceC0216b02 instanceof o0 ? (o0) interfaceC0216b02 : null;
        if (o0Var == null) {
            o0Var = new o0(v9, null);
        }
        synchronized (o0Var) {
            try {
                if (o0Var.e()) {
                    return E.f5513d;
                }
                o0.f5591b.set(o0Var, 1);
                if (o0Var != interfaceC0216b02) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f5613a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC0216b02, o0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC0216b02) {
                            return E.f5515f;
                        }
                    }
                }
                boolean c3 = o0Var.c();
                C0242v c0242v = obj2 instanceof C0242v ? (C0242v) obj2 : null;
                if (c0242v != null) {
                    o0Var.a(c0242v.f5616a);
                }
                Throwable b9 = o0Var.b();
                if (c3) {
                    b9 = null;
                }
                if (b9 != null) {
                    G(v9, b9);
                }
                C0238q c0238q2 = interfaceC0216b02 instanceof C0238q ? (C0238q) interfaceC0216b02 : null;
                if (c0238q2 == null) {
                    v0 d4 = interfaceC0216b02.d();
                    if (d4 != null) {
                        c0238q = F(d4);
                    }
                } else {
                    c0238q = c0238q2;
                }
                if (c0238q != null) {
                    while (E.m(c0238q.f5599e, false, new n0(this, o0Var, c0238q, obj2), 1) == w0.f5617a) {
                        c0238q = F(c0238q);
                        if (c0238q == null) {
                        }
                    }
                    return E.f5514e;
                }
                return q(o0Var, obj2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q7.InterfaceC0226g0
    public final InterfaceC0237p attachChild(r rVar) {
        O m = E.m(this, true, new C0238q(rVar), 2);
        kotlin.jvm.internal.k.d(m, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (InterfaceC0237p) m;
    }

    @Override // Q7.InterfaceC0226g0
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C0228h0(m(), null, this);
        }
        k(cancellationException);
    }

    public final boolean f(InterfaceC0216b0 interfaceC0216b0, v0 v0Var, l0 l0Var) {
        char c3;
        p0 p0Var = new p0(l0Var, this, interfaceC0216b0);
        do {
            V7.k e9 = v0Var.e();
            if (e9 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.k.f7137b;
                Object obj = atomicReferenceFieldUpdater.get(v0Var);
                while (true) {
                    e9 = (V7.k) obj;
                    if (!e9.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(e9);
                }
            }
            V7.k.f7137b.set(l0Var, e9);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = V7.k.f7136a;
            atomicReferenceFieldUpdater2.set(l0Var, v0Var);
            p0Var.f5596c = v0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(e9, v0Var, p0Var)) {
                    c3 = p0Var.a(e9) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(e9) != v0Var) {
                    c3 = 0;
                    break;
                }
            }
            if (c3 == 1) {
                return true;
            }
        } while (c3 != 2);
        return false;
    }

    @Override // z7.k
    public final Object fold(Object obj, I7.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        return E2.e.n(this, interfaceC1576j);
    }

    @Override // Q7.InterfaceC0226g0
    public final CancellationException getCancellationException() {
        Object w9 = w();
        if (!(w9 instanceof o0)) {
            if (!(w9 instanceof InterfaceC0216b0)) {
                return w9 instanceof C0242v ? M(this, ((C0242v) w9).f5616a) : new C0228h0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        Throwable b9 = ((o0) w9).b();
        if (b9 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = b9 instanceof CancellationException ? (CancellationException) b9 : null;
        if (cancellationException == null) {
            if (concat == null) {
                concat = m();
            }
            cancellationException = new C0228h0(concat, b9, this);
        }
        return cancellationException;
    }

    @Override // Q7.InterfaceC0226g0
    public final O7.e getChildren() {
        return new O7.h(new q0(this, null), 0);
    }

    public Object getCompleted() {
        return r();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object w9 = w();
        if (w9 instanceof InterfaceC0216b0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        C0242v c0242v = w9 instanceof C0242v ? (C0242v) w9 : null;
        if (c0242v != null) {
            return c0242v.f5616a;
        }
        return null;
    }

    @Override // z7.InterfaceC1575i
    public final InterfaceC1576j getKey() {
        return B.f5504b;
    }

    @Override // Q7.InterfaceC0226g0
    public final InterfaceC0226g0 getParent() {
        InterfaceC0237p interfaceC0237p = (InterfaceC0237p) f5614b.get(this);
        if (interfaceC0237p != null) {
            return interfaceC0237p.getParent();
        }
        return null;
    }

    public void h(Object obj) {
        g(obj);
    }

    public final Object i(InterfaceC1572f interfaceC1572f) {
        Object w9;
        int i9 = 2;
        do {
            w9 = w();
            if (!(w9 instanceof InterfaceC0216b0)) {
                if (w9 instanceof C0242v) {
                    throw ((C0242v) w9).f5616a;
                }
                return E.v(w9);
            }
        } while (K(w9) < 0);
        m0 m0Var = new m0(this, AbstractC0345a.m(interfaceC1572f));
        m0Var.r();
        m0Var.t(new C0231j(E.m(this, false, new P(m0Var, i9), 3), i9));
        Object q4 = m0Var.q();
        A7.a aVar = A7.a.f168a;
        return q4;
    }

    @Override // Q7.InterfaceC0226g0
    public final O invokeOnCompletion(I7.l lVar) {
        return A(false, true, new C0220d0(lVar));
    }

    @Override // Q7.InterfaceC0226g0
    public boolean isActive() {
        Object w9 = w();
        return (w9 instanceof InterfaceC0216b0) && ((InterfaceC0216b0) w9).isActive();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 == Q7.E.f5514e) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(Object obj) {
        V7.v vVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = E.f5513d;
        if (u()) {
            do {
                Object w9 = w();
                if (!(w9 instanceof InterfaceC0216b0) || ((w9 instanceof o0) && ((o0) w9).e())) {
                    obj2 = E.f5513d;
                    break;
                }
                obj2 = N(w9, new C0242v(p(obj), false));
            } while (obj2 == E.f5515f);
        }
        if (obj2 == E.f5513d) {
            Throwable th = null;
            loop1: while (true) {
                Object w10 = w();
                if (!(w10 instanceof o0)) {
                    if (!(w10 instanceof InterfaceC0216b0)) {
                        vVar = E.f5516g;
                        break;
                    }
                    if (th == null) {
                        th = p(obj);
                    }
                    InterfaceC0216b0 interfaceC0216b0 = (InterfaceC0216b0) w10;
                    if (interfaceC0216b0.isActive()) {
                        v0 v9 = v(interfaceC0216b0);
                        if (v9 == null) {
                            continue;
                        } else {
                            o0 o0Var = new o0(v9, th);
                            do {
                                atomicReferenceFieldUpdater = f5613a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0216b0, o0Var)) {
                                    G(v9, th);
                                    vVar = E.f5513d;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0216b0);
                        }
                    } else {
                        Object N8 = N(w10, new C0242v(th, false));
                        if (N8 == E.f5513d) {
                            throw new IllegalStateException(("Cannot happen in " + w10).toString());
                        }
                        if (N8 != E.f5515f) {
                            obj2 = N8;
                            break;
                        }
                    }
                } else {
                    synchronized (w10) {
                        try {
                            o0 o0Var2 = (o0) w10;
                            o0Var2.getClass();
                            if (o0.f5593d.get(o0Var2) == E.f5517h) {
                                vVar = E.f5516g;
                            } else {
                                boolean c3 = ((o0) w10).c();
                                if (th == null) {
                                    th = p(obj);
                                }
                                ((o0) w10).a(th);
                                Throwable b9 = c3 ? null : ((o0) w10).b();
                                if (b9 != null) {
                                    G(((o0) w10).f5594a, b9);
                                }
                                vVar = E.f5513d;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            obj2 = vVar;
        }
        if (obj2 != E.f5513d && obj2 != E.f5514e) {
            if (obj2 == E.f5516g) {
                return false;
            }
            g(obj2);
            return true;
        }
        return true;
    }

    @Override // Q7.InterfaceC0226g0
    public final Object join(InterfaceC1572f interfaceC1572f) {
        boolean z8;
        while (true) {
            Object w9 = w();
            if (!(w9 instanceof InterfaceC0216b0)) {
                z8 = false;
                break;
            }
            if (K(w9) >= 0) {
                z8 = true;
                break;
            }
        }
        C1502k c1502k = C1502k.f17666a;
        if (!z8) {
            E.g(interfaceC1572f.getContext());
            return c1502k;
        }
        C0234m c0234m = new C0234m(1, AbstractC0345a.m(interfaceC1572f));
        c0234m.r();
        c0234m.t(new C0231j(E.m(this, false, new P(c0234m, 3), 3), 2));
        Object q4 = c0234m.q();
        A7.a aVar = A7.a.f168a;
        if (q4 != aVar) {
            q4 = c1502k;
        }
        return q4 == aVar ? q4 : c1502k;
    }

    public void k(CancellationException cancellationException) {
        j(cancellationException);
    }

    public final boolean l(Throwable th) {
        if (B()) {
            return true;
        }
        boolean z8 = th instanceof CancellationException;
        InterfaceC0237p interfaceC0237p = (InterfaceC0237p) f5614b.get(this);
        return (interfaceC0237p == null || interfaceC0237p == w0.f5617a) ? z8 : interfaceC0237p.c(th) || z8;
    }

    public String m() {
        return "Job was cancelled";
    }

    @Override // z7.k
    public final z7.k minusKey(InterfaceC1576j interfaceC1576j) {
        return E2.e.w(this, interfaceC1576j);
    }

    public boolean n(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return j(th) && t();
    }

    public final void o(InterfaceC0216b0 interfaceC0216b0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5614b;
        InterfaceC0237p interfaceC0237p = (InterfaceC0237p) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0237p != null) {
            interfaceC0237p.a();
            atomicReferenceFieldUpdater.set(this, w0.f5617a);
        }
        B6.b bVar = null;
        C0242v c0242v = obj instanceof C0242v ? (C0242v) obj : null;
        Throwable th = c0242v != null ? c0242v.f5616a : null;
        if (interfaceC0216b0 instanceof l0) {
            try {
                ((l0) interfaceC0216b0).b(th);
                return;
            } catch (Throwable th2) {
                y(new B6.b("Exception in completion handler " + interfaceC0216b0 + " for " + this, th2));
                return;
            }
        }
        v0 d4 = interfaceC0216b0.d();
        if (d4 != null) {
            Object g2 = d4.g();
            kotlin.jvm.internal.k.d(g2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (V7.k kVar = (V7.k) g2; !kVar.equals(d4); kVar = kVar.h()) {
                if (kVar instanceof l0) {
                    l0 l0Var = (l0) kVar;
                    try {
                        l0Var.b(th);
                    } catch (Throwable th3) {
                        if (bVar != null) {
                            android.support.v4.media.session.b.a(bVar, th3);
                        } else {
                            bVar = new B6.b("Exception in completion handler " + l0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (bVar != null) {
                y(bVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable p(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        u0 u0Var = (u0) ((y0) obj);
        Object w9 = u0Var.w();
        if (w9 instanceof o0) {
            cancellationException = ((o0) w9).b();
        } else if (w9 instanceof C0242v) {
            cancellationException = ((C0242v) w9).f5616a;
        } else {
            if (w9 instanceof InterfaceC0216b0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + w9).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new C0228h0("Parent job is ".concat(L(w9)), cancellationException, u0Var) : cancellationException2;
    }

    @Override // z7.k
    public final z7.k plus(z7.k kVar) {
        return E2.e.C(this, kVar);
    }

    public final Object q(o0 o0Var, Object obj) {
        Throwable s5;
        C0242v c0242v = obj instanceof C0242v ? (C0242v) obj : null;
        Throwable th = c0242v != null ? c0242v.f5616a : null;
        synchronized (o0Var) {
            o0Var.c();
            ArrayList<Throwable> f9 = o0Var.f(th);
            s5 = s(o0Var, f9);
            if (s5 != null && f9.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f9.size()));
                for (Throwable th2 : f9) {
                    if (th2 != s5 && th2 != s5 && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        android.support.v4.media.session.b.a(s5, th2);
                    }
                }
            }
        }
        if (s5 != null && s5 != th) {
            obj = new C0242v(s5, false);
        }
        if (s5 != null && (l(s5) || x(s5))) {
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0242v.f5615b.compareAndSet((C0242v) obj, 0, 1);
        }
        H(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5613a;
        Object c0218c0 = obj instanceof InterfaceC0216b0 ? new C0218c0((InterfaceC0216b0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, o0Var, c0218c0) && atomicReferenceFieldUpdater.get(this) == o0Var) {
        }
        o(o0Var, obj);
        return obj;
    }

    public final Object r() {
        Object w9 = w();
        if (w9 instanceof InterfaceC0216b0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (w9 instanceof C0242v) {
            throw ((C0242v) w9).f5616a;
        }
        return E.v(w9);
    }

    public final Throwable s(o0 o0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (o0Var.c()) {
                return new C0228h0(m(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof D0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof D0)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // Q7.InterfaceC0226g0
    public final boolean start() {
        int K8;
        do {
            K8 = K(w());
            if (K8 == 0) {
                return false;
            }
        } while (K8 != 1);
        return true;
    }

    public boolean t() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(E() + '{' + L(w()) + '}');
        sb.append('@');
        sb.append(E.j(this));
        return sb.toString();
    }

    public boolean u() {
        return this instanceof C0240t;
    }

    public final v0 v(InterfaceC0216b0 interfaceC0216b0) {
        v0 d4 = interfaceC0216b0.d();
        if (d4 != null) {
            return d4;
        }
        if (interfaceC0216b0 instanceof Q) {
            return new v0();
        }
        if (interfaceC0216b0 instanceof l0) {
            J((l0) interfaceC0216b0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0216b0).toString());
    }

    public final Object w() {
        while (true) {
            Object obj = f5613a.get(this);
            if (!(obj instanceof V7.p)) {
                return obj;
            }
            ((V7.p) obj).a(this);
        }
    }

    public boolean x(Throwable th) {
        return false;
    }

    public final void z(InterfaceC0226g0 interfaceC0226g0) {
        w0 w0Var = w0.f5617a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5614b;
        if (interfaceC0226g0 == null) {
            atomicReferenceFieldUpdater.set(this, w0Var);
            return;
        }
        interfaceC0226g0.start();
        InterfaceC0237p attachChild = interfaceC0226g0.attachChild(this);
        atomicReferenceFieldUpdater.set(this, attachChild);
        if (w() instanceof InterfaceC0216b0) {
            return;
        }
        attachChild.a();
        atomicReferenceFieldUpdater.set(this, w0Var);
    }

    @Override // Q7.InterfaceC0226g0
    public final O invokeOnCompletion(boolean z8, boolean z9, I7.l lVar) {
        return A(z8, z9, new C0220d0(lVar));
    }

    public void I() {
    }

    public void H(Object obj) {
    }

    public void g(Object obj) {
    }

    public void y(B6.b bVar) {
        throw bVar;
    }
}
