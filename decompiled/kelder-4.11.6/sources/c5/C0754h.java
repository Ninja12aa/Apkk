package c5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: c5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0754h extends C implements InterfaceC0752f, K4.d, p0 {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6609X = AtomicIntegerFieldUpdater.newUpdater(C0754h.class, "_decisionAndIndex$volatile");

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6610Y = AtomicReferenceFieldUpdater.newUpdater(C0754h.class, Object.class, "_state$volatile");

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6611Z = AtomicReferenceFieldUpdater.newUpdater(C0754h.class, Object.class, "_parentHandle$volatile");

    /* renamed from: V, reason: collision with root package name */
    public final I4.f f6612V;

    /* renamed from: W, reason: collision with root package name */
    public final I4.k f6613W;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C0754h(int i5, I4.f fVar) {
        super(i5);
        this.f6612V = fVar;
        this.f6613W = fVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0748b.f6593a;
    }

    public static Object B(g0 g0Var, Object obj, int i5, R4.q qVar) {
        if (obj instanceof C0762p) {
            return obj;
        }
        if (i5 != 1 && i5 != 2) {
            return obj;
        }
        if (qVar != null || (g0Var instanceof C0751e)) {
            return new C0761o(obj, g0Var instanceof C0751e ? (C0751e) g0Var : null, qVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void v(g0 g0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + g0Var + ", already has " + obj).toString());
    }

    public final void A(r rVar) {
        F4.p pVar = F4.p.f1660a;
        I4.f fVar = this.f6612V;
        h5.g gVar = fVar instanceof h5.g ? (h5.g) fVar : null;
        z(pVar, (gVar != null ? gVar.f9924V : null) == rVar ? 4 : this.f6561U, null);
    }

    @Override // c5.p0
    public final void a(h5.s sVar, int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f6609X;
            i6 = atomicIntegerFieldUpdater.get(this);
            if ((i6 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, ((i6 >> 29) << 29) + i5));
        t(sVar);
    }

    @Override // c5.InterfaceC0752f
    public final H0.o b(Object obj, R4.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6610Y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z2 = obj2 instanceof g0;
            H0.o oVar = AbstractC0767v.f6640a;
            if (!z2) {
                boolean z6 = obj2 instanceof C0761o;
                return null;
            }
            Object B6 = B((g0) obj2, obj, this.f6561U, qVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B6)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!u()) {
                n();
            }
            return oVar;
        }
    }

    @Override // c5.C
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6610Y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof g0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0762p) {
                return;
            }
            if (!(obj instanceof C0761o)) {
                cancellationException2 = cancellationException;
                C0761o c0761o = new C0761o(obj, (C0751e) null, (R4.q) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0761o)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0761o c0761o2 = (C0761o) obj;
            if (c0761o2.f6628e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0761o a3 = C0761o.a(c0761o2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a3)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            C0751e c0751e = c0761o2.f6625b;
            if (c0751e != null) {
                j(c0751e, cancellationException);
            }
            R4.q qVar = c0761o2.f6626c;
            if (qVar != null) {
                k(qVar, cancellationException, c0761o2.f6624a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // c5.C
    public final I4.f d() {
        return this.f6612V;
    }

    @Override // c5.C
    public final Throwable e(Object obj) {
        Throwable e6 = super.e(obj);
        if (e6 != null) {
            return e6;
        }
        return null;
    }

    @Override // c5.C
    public final Object f(Object obj) {
        return obj instanceof C0761o ? ((C0761o) obj).f6624a : obj;
    }

    @Override // K4.d
    public final K4.d getCallerFrame() {
        I4.f fVar = this.f6612V;
        if (fVar instanceof K4.d) {
            return (K4.d) fVar;
        }
        return null;
    }

    @Override // I4.f
    public final I4.k getContext() {
        return this.f6613W;
    }

    @Override // c5.InterfaceC0752f
    public final void h(Object obj) {
        o(this.f6561U);
    }

    @Override // c5.C
    public final Object i() {
        return f6610Y.get(this);
    }

    public final void j(C0751e c0751e, Throwable th) {
        try {
            switch (c0751e.f6603a) {
                case 0:
                    ((ScheduledFuture) c0751e.f6604b).cancel(false);
                    break;
                case 1:
                    ((R4.l) c0751e.f6604b).invoke(th);
                    break;
                default:
                    ((F) c0751e.f6604b).dispose();
                    break;
            }
        } catch (Throwable th2) {
            AbstractC0767v.i(this.f6613W, new F4.f(5, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(R4.q qVar, Throwable th, Object obj) {
        I4.k kVar = this.f6613W;
        try {
            qVar.invoke(th, obj, kVar);
        } catch (Throwable th2) {
            AbstractC0767v.i(kVar, new F4.f(5, "Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(h5.s sVar, Throwable th) {
        I4.k kVar = this.f6613W;
        int i5 = f6609X.get(this) & 536870911;
        if (i5 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sVar.g(i5, kVar);
        } catch (Throwable th2) {
            AbstractC0767v.i(kVar, new F4.f(5, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6610Y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof g0)) {
                return false;
            }
            boolean z2 = (obj instanceof C0751e) || (obj instanceof h5.s);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            C0755i c0755i = new C0755i(th2, z2);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0755i)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            g0 g0Var = (g0) obj;
            if (g0Var instanceof C0751e) {
                j((C0751e) obj, th);
            } else if (g0Var instanceof h5.s) {
                l((h5.s) obj, th);
            }
            if (!u()) {
                n();
            }
            o(this.f6561U);
            return true;
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6611Z;
        F f6 = (F) atomicReferenceFieldUpdater.get(this);
        if (f6 == null) {
            return;
        }
        f6.dispose();
        atomicReferenceFieldUpdater.set(this, f0.f6606S);
    }

    public final void o(int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f6609X;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                I4.f fVar = this.f6612V;
                boolean z2 = i5 == 4;
                if (!z2 && (fVar instanceof h5.g)) {
                    boolean z6 = i5 == 1 || i5 == 2;
                    int i8 = this.f6561U;
                    if (z6 == (i8 == 1 || i8 == 2)) {
                        h5.g gVar = (h5.g) fVar;
                        r rVar = gVar.f9924V;
                        I4.k context = gVar.f9925W.getContext();
                        if (h5.b.j(rVar, context)) {
                            h5.b.i(rVar, context, this);
                            return;
                        }
                        L a3 = k0.a();
                        if (a3.f6574U >= 4294967296L) {
                            G4.i iVar = a3.f6576W;
                            if (iVar == null) {
                                iVar = new G4.i();
                                a3.f6576W = iVar;
                            }
                            iVar.addLast(this);
                            return;
                        }
                        a3.B(true);
                        try {
                            AbstractC0767v.n(this, fVar, true);
                            do {
                            } while (a3.D());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                AbstractC0767v.n(this, fVar, z2);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 1073741824 + (536870911 & i6)));
    }

    public Throwable p(c0 c0Var) {
        return c0Var.n();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        boolean u3 = u();
        do {
            atomicIntegerFieldUpdater = f6609X;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (u3) {
                    x();
                }
                Object obj = f6610Y.get(this);
                if (obj instanceof C0762p) {
                    throw ((C0762p) obj).f6631a;
                }
                int i7 = this.f6561U;
                if (i7 == 1 || i7 == 2) {
                    U u5 = (U) this.f6613W.f(C0764s.f6636T);
                    if (u5 != null && !u5.a()) {
                        CancellationException n4 = u5.n();
                        c(n4);
                        throw n4;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 536870912 + (536870911 & i5)));
        if (((F) f6611Z.get(this)) == null) {
            s();
        }
        if (u3) {
            x();
        }
        return J4.a.f2168S;
    }

    public final void r() {
        F s6 = s();
        if (s6 == null || (f6610Y.get(this) instanceof g0)) {
            return;
        }
        s6.dispose();
        f6611Z.set(this, f0.f6606S);
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        Throwable a3 = F4.j.a(obj);
        if (a3 != null) {
            obj = new C0762p(a3, false);
        }
        z(obj, this.f6561U, null);
    }

    public final F s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        U u3 = (U) this.f6613W.f(C0764s.f6636T);
        if (u3 == null) {
            return null;
        }
        F j = AbstractC0767v.j(u3, true, new C0756j(0, this));
        do {
            atomicReferenceFieldUpdater = f6611Z;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, j)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00aa, code lost:
    
        v(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ad, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(c5.g0 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = c5.C0754h.f6610Y
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof c5.C0748b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto La1
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof c5.C0751e
            r3 = 0
            if (r1 != 0) goto Laa
            boolean r1 = r2 instanceof h5.s
            if (r1 != 0) goto Laa
            boolean r1 = r2 instanceof c5.C0762p
            if (r1 == 0) goto L56
            r0 = r2
            c5.p r0 = (c5.C0762p) r0
            r0.getClass()
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = c5.C0762p.f6630b
            r5 = 0
            boolean r1 = r4.compareAndSet(r0, r5, r1)
            if (r1 == 0) goto L52
            boolean r1 = r2 instanceof c5.C0755i
            if (r1 == 0) goto La1
            if (r2 == 0) goto L3d
            goto L3e
        L3d:
            r0 = r3
        L3e:
            if (r0 == 0) goto L42
            java.lang.Throwable r3 = r0.f6631a
        L42:
            boolean r0 = r8 instanceof c5.C0751e
            if (r0 == 0) goto L4c
            c5.e r8 = (c5.C0751e) r8
            r7.j(r8, r3)
            return
        L4c:
            h5.s r8 = (h5.s) r8
            r7.l(r8, r3)
            return
        L52:
            v(r8, r2)
            throw r3
        L56:
            boolean r1 = r2 instanceof c5.C0761o
            if (r1 == 0) goto L8a
            r1 = r2
            c5.o r1 = (c5.C0761o) r1
            c5.e r4 = r1.f6625b
            if (r4 != 0) goto L86
            boolean r4 = r8 instanceof h5.s
            if (r4 == 0) goto L66
            goto La1
        L66:
            r4 = r8
            c5.e r4 = (c5.C0751e) r4
            java.lang.Throwable r5 = r1.f6628e
            if (r5 == 0) goto L71
            r7.j(r4, r5)
            return
        L71:
            r5 = 29
            c5.o r1 = c5.C0761o.a(r1, r4, r3, r5)
        L77:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L7e
            goto La1
        L7e:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L77
            goto L0
        L86:
            v(r8, r2)
            throw r3
        L8a:
            boolean r1 = r8 instanceof h5.s
            if (r1 == 0) goto L8f
            goto La1
        L8f:
            r3 = r8
            c5.e r3 = (c5.C0751e) r3
            c5.o r1 = new c5.o
            r4 = 0
            r5 = 0
            r6 = 28
            r1.<init>(r2, r3, r4, r5, r6)
        L9b:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto La2
        La1:
            return
        La2:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L9b
            goto L0
        Laa:
            v(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.C0754h.t(c5.g0):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(w());
        sb.append('(');
        sb.append(AbstractC0767v.p(this.f6612V));
        sb.append("){");
        Object obj = f6610Y.get(this);
        sb.append(obj instanceof g0 ? "Active" : obj instanceof C0755i ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC0767v.g(this));
        return sb.toString();
    }

    public final boolean u() {
        if (this.f6561U != 2) {
            return false;
        }
        I4.f fVar = this.f6612V;
        kotlin.jvm.internal.l.d(fVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return h5.g.f9923Z.get((h5.g) fVar) != null;
    }

    public String w() {
        return "CancellableContinuation";
    }

    public final void x() {
        I4.f fVar = this.f6612V;
        Throwable th = null;
        h5.g gVar = fVar instanceof h5.g ? (h5.g) fVar : null;
        if (gVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h5.g.f9923Z;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                H0.o oVar = h5.b.f9913c;
                if (obj == oVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, oVar, this)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != oVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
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
            }
            if (th == null) {
                return;
            }
            n();
            m(th);
        }
    }

    public final void y(Object obj, R4.q qVar) {
        z(obj, this.f6561U, qVar);
    }

    public final void z(Object obj, int i5, R4.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6610Y;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof g0) {
                Object B6 = B((g0) obj2, obj, i5, qVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, B6)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!u()) {
                    n();
                }
                o(i5);
                return;
            }
            if (obj2 instanceof C0755i) {
                C0755i c0755i = (C0755i) obj2;
                c0755i.getClass();
                if (C0755i.f6614c.compareAndSet(c0755i, 0, 1)) {
                    if (qVar != null) {
                        k(qVar, c0755i.f6631a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }
}
