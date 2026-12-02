package P5;

import O2.AbstractC0273l8;
import O2.H7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class a0 implements S, g0 {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3780H = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_state$volatile");

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3781L = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public a0(boolean z3) {
        H h6;
        if (z3) {
            h6 = AbstractC0603x.f3826i;
        } else {
            h6 = AbstractC0603x.f3825h;
        }
        this._state$volatile = h6;
    }

    public static C0591k J(U5.k kVar) {
        while (kVar.i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.k.f4515b;
            U5.k f2 = kVar.f();
            if (f2 == null) {
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (U5.k) obj;
                    if (!kVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = f2;
            }
        }
        while (true) {
            kVar = kVar.h();
            if (!kVar.i()) {
                if (kVar instanceof C0591k) {
                    return (C0591k) kVar;
                }
                if (kVar instanceof c0) {
                    return null;
                }
            }
        }
    }

    public static String R(Object obj) {
        if (obj instanceof Z) {
            Z z3 = (Z) obj;
            if (z3.e()) {
                return "Cancelling";
            }
            if (Z.f3775b.get(z3) != 1) {
                return "Active";
            }
            return "Completing";
        }
        if (obj instanceof O) {
            if (((O) obj).a()) {
                return "Active";
            }
            return "New";
        }
        if (obj instanceof C0594n) {
            return "Cancelled";
        }
        return "Completed";
    }

    public final void B(S s6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3781L;
        e0 e0Var = e0.f3788a;
        if (s6 == null) {
            atomicReferenceFieldUpdater.set(this, e0Var);
            return;
        }
        s6.start();
        InterfaceC0590j q6 = s6.q(this);
        atomicReferenceFieldUpdater.set(this, q6);
        if (!(f3780H.get(this) instanceof O)) {
            q6.b();
            atomicReferenceFieldUpdater.set(this, e0Var);
        }
    }

    @Override // P5.S
    public final CancellationException C() {
        Object obj = f3780H.get(this);
        CancellationException cancellationException = null;
        if (obj instanceof Z) {
            Throwable c6 = ((Z) obj).c();
            if (c6 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c6 instanceof CancellationException) {
                    cancellationException = (CancellationException) c6;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = p();
                    }
                    return new T(concat, c6, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(obj instanceof O)) {
            if (obj instanceof C0594n) {
                Throwable th = ((C0594n) obj).f3809a;
                if (th instanceof CancellationException) {
                    cancellationException = (CancellationException) th;
                }
                if (cancellationException == null) {
                    return new T(p(), th, this);
                }
                return cancellationException;
            }
            return new T(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final F D(boolean z3, W w6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        e0 e0Var;
        boolean z4;
        Throwable th;
        C0594n c0594n;
        boolean e5;
        Z z6;
        Throwable th2;
        w6.f3769d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f3780H;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z7 = obj instanceof H;
            e0Var = e0.f3788a;
            z4 = true;
            th = null;
            if (z7) {
                H h6 = (H) obj;
                if (h6.f3753a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, w6)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                O(h6);
            } else if (obj instanceof O) {
                O o6 = (O) obj;
                c0 d6 = o6.d();
                if (d6 == null) {
                    P((W) obj);
                } else {
                    if (w6.k()) {
                        if (o6 instanceof Z) {
                            z6 = (Z) o6;
                        } else {
                            z6 = null;
                        }
                        if (z6 != null) {
                            th2 = z6.c();
                        } else {
                            th2 = null;
                        }
                        if (th2 == null) {
                            e5 = d6.e(w6, 5);
                        } else if (z3) {
                            w6.l(th2);
                            return e0Var;
                        }
                    } else {
                        e5 = d6.e(w6, 1);
                    }
                    if (e5) {
                        break;
                    }
                }
            } else {
                z4 = false;
                break;
            }
        }
        if (z4) {
            return w6;
        }
        if (z3) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C0594n) {
                c0594n = (C0594n) obj2;
            } else {
                c0594n = null;
            }
            if (c0594n != null) {
                th = c0594n.f3809a;
            }
            w6.l(th);
        }
        return e0Var;
    }

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public boolean F() {
        return this instanceof C0583c;
    }

    public final boolean G(Object obj) {
        Object S2;
        do {
            S2 = S(f3780H.get(this), obj);
            if (S2 == AbstractC0603x.f3820c) {
                return false;
            }
            if (S2 == AbstractC0603x.f3821d) {
                return true;
            }
        } while (S2 == AbstractC0603x.f3822e);
        j(S2);
        return true;
    }

    @Override // v5.j
    public final v5.j H(v5.j jVar) {
        G5.i.f("context", jVar);
        if (jVar == v5.k.f13850H) {
            return this;
        }
        return (v5.j) jVar.E(this, new C0596p(9));
    }

    public final Object I(Object obj) {
        Object S2;
        C0594n c0594n;
        do {
            S2 = S(f3780H.get(this), obj);
            if (S2 == AbstractC0603x.f3820c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0594n) {
                    c0594n = (C0594n) obj;
                } else {
                    c0594n = null;
                }
                if (c0594n != null) {
                    th = c0594n.f3809a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (S2 == AbstractC0603x.f3822e);
        return S2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable, P5.o] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void K(c0 c0Var, Throwable th) {
        c0Var.e(new U5.i(4), 4);
        Object obj = U5.k.f4514a.get(c0Var);
        G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj);
        U5.k kVar = (U5.k) obj;
        C0595o c0595o = 0;
        while (!kVar.equals(c0Var)) {
            if ((kVar instanceof W) && ((W) kVar).k()) {
                try {
                    ((W) kVar).l(th);
                } catch (Throwable th2) {
                    if (c0595o != 0) {
                        H7.a(c0595o, th2);
                    } else {
                        c0595o = new RuntimeException("Exception in completion handler " + kVar + " for " + this, th2);
                    }
                }
            }
            kVar = kVar.h();
            c0595o = c0595o;
        }
        if (c0595o != 0) {
            A(c0595o);
        }
        n(th);
    }

    @Override // P5.S
    public final F L(boolean z3, boolean z4, V v6) {
        W c0589i;
        if (z3) {
            c0589i = new Q(v6);
        } else {
            c0589i = new C0589i(1, v6);
        }
        return D(z4, c0589i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [P5.c0, U5.k] */
    public final void O(H h6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? kVar = new U5.k();
        N n6 = kVar;
        if (!h6.f3753a) {
            n6 = new N(kVar);
        }
        do {
            atomicReferenceFieldUpdater = f3780H;
            if (atomicReferenceFieldUpdater.compareAndSet(this, h6, n6)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == h6);
    }

    public final void P(W w6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        U5.k kVar = new U5.k();
        w6.getClass();
        U5.k.f4515b.set(kVar, w6);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = U5.k.f4514a;
        atomicReferenceFieldUpdater2.set(kVar, w6);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(w6) != w6) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(w6, w6, kVar)) {
                if (atomicReferenceFieldUpdater2.get(w6) != w6) {
                    break;
                }
            }
            kVar.g(w6);
        }
        U5.k h6 = w6.h();
        do {
            atomicReferenceFieldUpdater = f3780H;
            if (atomicReferenceFieldUpdater.compareAndSet(this, w6, h6)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == w6);
    }

    public final int Q(Object obj) {
        boolean z3 = obj instanceof H;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3780H;
        if (z3) {
            if (!((H) obj).f3753a) {
                H h6 = AbstractC0603x.f3826i;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, h6)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        return -1;
                    }
                }
                N();
                return 1;
            }
            return 0;
        }
        if (obj instanceof N) {
            c0 c0Var = ((N) obj).f3762a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            N();
            return 1;
        }
        return 0;
    }

    public final Object S(Object obj, Object obj2) {
        Object obj3;
        Z z3;
        boolean z4;
        C0594n c0594n;
        if (!(obj instanceof O)) {
            return AbstractC0603x.f3820c;
        }
        if (((obj instanceof H) || (obj instanceof W)) && !(obj instanceof C0591k) && !(obj2 instanceof C0594n)) {
            O o6 = (O) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3780H;
            if (obj2 instanceof O) {
                obj3 = new P((O) obj2);
            } else {
                obj3 = obj2;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, o6, obj3)) {
                if (atomicReferenceFieldUpdater.get(this) != o6) {
                    return AbstractC0603x.f3822e;
                }
            }
            M(obj2);
            s(o6, obj2);
            return obj2;
        }
        O o7 = (O) obj;
        c0 y2 = y(o7);
        if (y2 == null) {
            return AbstractC0603x.f3822e;
        }
        Throwable th = null;
        if (o7 instanceof Z) {
            z3 = (Z) o7;
        } else {
            z3 = null;
        }
        if (z3 == null) {
            z3 = new Z(y2, null);
        }
        synchronized (z3) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Z.f3775b;
            if (atomicIntegerFieldUpdater.get(z3) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                return AbstractC0603x.f3820c;
            }
            atomicIntegerFieldUpdater.set(z3, 1);
            if (z3 != o7) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3780H;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, o7, z3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != o7) {
                        return AbstractC0603x.f3822e;
                    }
                }
            }
            boolean e5 = z3.e();
            if (obj2 instanceof C0594n) {
                c0594n = (C0594n) obj2;
            } else {
                c0594n = null;
            }
            if (c0594n != null) {
                z3.b(c0594n.f3809a);
            }
            Throwable c6 = z3.c();
            if (!e5) {
                th = c6;
            }
            if (th != null) {
                K(y2, th);
            }
            C0591k J6 = J(y2);
            if (J6 != null && T(z3, J6, obj2)) {
                return AbstractC0603x.f3821d;
            }
            y2.e(new U5.i(2), 2);
            C0591k J7 = J(y2);
            if (J7 != null && T(z3, J7, obj2)) {
                return AbstractC0603x.f3821d;
            }
            return v(z3, obj2);
        }
    }

    public final boolean T(Z z3, C0591k c0591k, Object obj) {
        while (AbstractC0603x.g(c0591k.f3799e, false, new Y(this, z3, c0591k, obj)) == e0.f3788a) {
            c0591k = J(c0591k);
            if (c0591k == null) {
                return false;
            }
        }
        return true;
    }

    @Override // P5.S
    public boolean a() {
        Object obj = f3780H.get(this);
        if ((obj instanceof O) && ((O) obj).a()) {
            return true;
        }
        return false;
    }

    @Override // P5.S
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new T(p(), null, this);
        }
        m(cancellationException);
    }

    @Override // v5.j
    public final v5.h c(v5.i iVar) {
        return AbstractC0273l8.a(this, iVar);
    }

    @Override // v5.h
    public final v5.i getKey() {
        return C0598s.f3816L;
    }

    public void k(Object obj) {
        j(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        r0 = P5.AbstractC0603x.f3820c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 != P5.AbstractC0603x.f3821d) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0100, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = S(r0, new P5.C0594n(u(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r0 == P5.AbstractC0603x.f3822e) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r0 != P5.AbstractC0603x.f3820c) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        r4 = P5.a0.f3780H;
        r5 = r4.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if ((r5 instanceof P5.Z) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if ((r5 instanceof P5.O) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0099, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        r1 = u(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        r6 = (P5.O) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (x() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r6.a() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        r4 = S(r5, new P5.C0594n(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d3, code lost:
    
        if (r4 == P5.AbstractC0603x.f3820c) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (r4 == P5.AbstractC0603x.f3822e) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = P5.a0.f3780H.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r5).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a8, code lost:
    
        r7 = y(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if (r7 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        r8 = new P5.Z(r7, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (r4.compareAndSet(r9, r6, r8) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r0 instanceof P5.O) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c4, code lost:
    
        if (r4.get(r9) == r6) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ba, code lost:
    
        K(r7, r1);
        r10 = P5.AbstractC0603x.f3820c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0064, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f3, code lost:
    
        r10 = P5.AbstractC0603x.f3823f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x004e, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x005a, code lost:
    
        if (P5.Z.f3777d.get((P5.Z) r5) != P5.AbstractC0603x.f3824g) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x005c, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005f, code lost:
    
        if (r4 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0061, code lost:
    
        r10 = P5.AbstractC0603x.f3823f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0063, code lost:
    
        monitor-exit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0069, code lost:
    
        r4 = ((P5.Z) r5).e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if ((r0 instanceof P5.Z) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0070, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0072, code lost:
    
        r1 = u(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0076, code lost:
    
        ((P5.Z) r5).b(r1);
        r10 = ((P5.Z) r5).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0083, code lost:
    
        if (r4 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0085, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0086, code lost:
    
        monitor-exit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0087, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0089, code lost:
    
        K(((P5.Z) r5).f3778a, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0090, code lost:
    
        r10 = P5.AbstractC0603x.f3820c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x005e, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f9, code lost:
    
        if (r0 != P5.AbstractC0603x.f3820c) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00fe, code lost:
    
        if (r0 != P5.AbstractC0603x.f3821d) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0103, code lost:
    
        if (r0 != P5.AbstractC0603x.f3823f) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0105, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0106, code lost:
    
        j(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (P5.Z.f3775b.get((P5.Z) r0) != 1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0109, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Object obj) {
        Object obj2 = AbstractC0603x.f3820c;
    }

    public void m(CancellationException cancellationException) {
        l(cancellationException);
    }

    public final boolean n(Throwable th) {
        if (!F()) {
            boolean z3 = th instanceof CancellationException;
            InterfaceC0590j interfaceC0590j = (InterfaceC0590j) f3781L.get(this);
            if (interfaceC0590j != null && interfaceC0590j != e0.f3788a) {
                if (!interfaceC0590j.c(th) && !z3) {
                    return false;
                }
                return true;
            }
            return z3;
        }
        return true;
    }

    @Override // P5.S
    public final F o(Function1 function1) {
        return D(true, new C0589i(1, function1));
    }

    public String p() {
        return "Job was cancelled";
    }

    @Override // P5.S
    public final InterfaceC0590j q(a0 a0Var) {
        C0594n c0594n;
        C0594n c0594n2;
        C0591k c0591k = new C0591k(a0Var);
        c0591k.f3769d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3780H;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof H) {
                H h6 = (H) obj;
                if (h6.f3753a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0591k)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                O(h6);
            } else {
                boolean z3 = obj instanceof O;
                e0 e0Var = e0.f3788a;
                Throwable th = null;
                if (z3) {
                    c0 d6 = ((O) obj).d();
                    if (d6 == null) {
                        P((W) obj);
                    } else if (!d6.e(c0591k, 7)) {
                        boolean e5 = d6.e(c0591k, 3);
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof Z) {
                            th = ((Z) obj2).c();
                        } else {
                            if (obj2 instanceof C0594n) {
                                c0594n2 = (C0594n) obj2;
                            } else {
                                c0594n2 = null;
                            }
                            if (c0594n2 != null) {
                                th = c0594n2.f3809a;
                            }
                        }
                        c0591k.l(th);
                        if (e5) {
                            break loop0;
                        }
                        return e0Var;
                    }
                } else {
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof C0594n) {
                        c0594n = (C0594n) obj3;
                    } else {
                        c0594n = null;
                    }
                    if (c0594n != null) {
                        th = c0594n.f3809a;
                    }
                    c0591k.l(th);
                    return e0Var;
                }
            }
        }
        return c0591k;
    }

    public boolean r(Throwable th) {
        if (!(th instanceof CancellationException)) {
            if (l(th) && w()) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [P5.o, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, P5.o] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void s(O o6, Object obj) {
        C0594n c0594n;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3781L;
        InterfaceC0590j interfaceC0590j = (InterfaceC0590j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0590j != null) {
            interfaceC0590j.b();
            atomicReferenceFieldUpdater.set(this, e0.f3788a);
        }
        C0595o c0595o = 0;
        if (obj instanceof C0594n) {
            c0594n = (C0594n) obj;
        } else {
            c0594n = null;
        }
        if (c0594n != null) {
            th = c0594n.f3809a;
        } else {
            th = null;
        }
        if (o6 instanceof W) {
            try {
                ((W) o6).l(th);
                return;
            } catch (Throwable th2) {
                A(new RuntimeException("Exception in completion handler " + o6 + " for " + this, th2));
                return;
            }
        }
        c0 d6 = o6.d();
        if (d6 != null) {
            d6.e(new U5.i(1), 1);
            Object obj2 = U5.k.f4514a.get(d6);
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
            U5.k kVar = (U5.k) obj2;
            while (!kVar.equals(d6)) {
                if (kVar instanceof W) {
                    try {
                        ((W) kVar).l(th);
                    } catch (Throwable th3) {
                        if (c0595o != 0) {
                            H7.a(c0595o, th3);
                        } else {
                            c0595o = new RuntimeException("Exception in completion handler " + kVar + " for " + this, th3);
                        }
                    }
                }
                kVar = kVar.h();
                c0595o = c0595o;
            }
            if (c0595o != 0) {
                A(c0595o);
            }
        }
    }

    @Override // P5.S
    public final boolean start() {
        int Q6;
        do {
            Q6 = Q(f3780H.get(this));
            if (Q6 == 0) {
                return false;
            }
        } while (Q6 != 1);
        return true;
    }

    @Override // v5.j
    public final v5.j t(v5.i iVar) {
        return AbstractC0273l8.b(this, iVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + R(f3780H.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0603x.d(this));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable u(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        a0 a0Var = (a0) ((g0) obj);
        Object obj2 = f3780H.get(a0Var);
        CancellationException cancellationException2 = null;
        if (obj2 instanceof Z) {
            cancellationException = ((Z) obj2).c();
        } else if (obj2 instanceof C0594n) {
            cancellationException = ((C0594n) obj2).f3809a;
        } else if (!(obj2 instanceof O)) {
            cancellationException = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
        }
        if (cancellationException instanceof CancellationException) {
            cancellationException2 = cancellationException;
        }
        if (cancellationException2 == null) {
            return new T("Parent job is ".concat(R(obj2)), cancellationException, a0Var);
        }
        return cancellationException2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object v(Z z3, Object obj) {
        C0594n c0594n;
        Throwable th;
        Object obj2;
        Throwable th2 = null;
        if (obj instanceof C0594n) {
            c0594n = (C0594n) obj;
        } else {
            c0594n = null;
        }
        if (c0594n != null) {
            th = c0594n.f3809a;
        } else {
            th = null;
        }
        synchronized (z3) {
            z3.e();
            ArrayList<Throwable> f2 = z3.f(th);
            if (f2.isEmpty()) {
                if (z3.e()) {
                    th2 = new T(p(), null, this);
                }
            } else {
                Iterator it = f2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        th2 = next;
                        break;
                    }
                }
                th2 = th2;
                if (th2 == null) {
                    th2 = (Throwable) f2.get(0);
                }
            }
            if (th2 != null && f2.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f2.size()));
                for (Throwable th3 : f2) {
                    if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        H7.a(th2, th3);
                    }
                }
            }
        }
        if (th2 != null && th2 != th) {
            obj = new C0594n(th2, false);
        }
        if (th2 != null && (n(th2) || z(th2))) {
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally", obj);
            C0594n.f3808b.compareAndSet((C0594n) obj, 0, 1);
        }
        M(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3780H;
        if (obj instanceof O) {
            obj2 = new P((O) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, z3, obj2) && atomicReferenceFieldUpdater.get(this) == z3) {
        }
        s(z3, obj);
        return obj;
    }

    public boolean w() {
        return true;
    }

    public boolean x() {
        return this instanceof C0592l;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [P5.c0, U5.k] */
    public final c0 y(O o6) {
        c0 d6 = o6.d();
        if (d6 == null) {
            if (o6 instanceof H) {
                return new U5.k();
            }
            if (o6 instanceof W) {
                P((W) o6);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + o6).toString());
        }
        return d6;
    }

    public boolean z(Throwable th) {
        return false;
    }

    public void N() {
    }

    public void A(C0595o c0595o) {
        throw c0595o;
    }

    public void M(Object obj) {
    }

    public void j(Object obj) {
    }
}
