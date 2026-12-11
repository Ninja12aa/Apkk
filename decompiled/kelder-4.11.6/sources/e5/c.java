package e5;

import X2.AbstractC0323t;
import X2.B2;
import c5.C0754h;
import c5.InterfaceC0752f;
import c5.p0;
import com.google.android.gms.internal.measurement.H7;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8754T = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8755U = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8756V = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8757W = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8758X = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8759Y = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8760Z = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8761a0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8762b0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");

    /* renamed from: S, reason: collision with root package name */
    public final int f8763S;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i5) {
        this.f8763S = i5;
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC1781v.c(i5, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        k kVar = e.f8765a;
        this.bufferEnd$volatile = i5 != 0 ? i5 != Integer.MAX_VALUE ? i5 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f8756V.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (u()) {
            kVar2 = e.f8765a;
            kotlin.jvm.internal.l.d(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this._closeCause$volatile = e.f8782s;
    }

    public static final k a(c cVar, long j, k kVar) {
        Object b2;
        c cVar2;
        cVar.getClass();
        k kVar2 = e.f8765a;
        d dVar = d.f8764S;
        loop0: while (true) {
            b2 = h5.b.b(kVar, j, dVar);
            if (!h5.b.e(b2)) {
                h5.s c6 = h5.b.c(b2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8758X;
                    h5.s sVar = (h5.s) atomicReferenceFieldUpdater.get(cVar);
                    if (sVar.f9951c >= c6.f9951c) {
                        break loop0;
                    }
                    if (!c6.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, sVar, c6)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != sVar) {
                            if (c6.e()) {
                                c6.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean e6 = h5.b.e(b2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8755U;
        if (e6) {
            cVar.s();
            if (kVar.f9951c * e.f8766b < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) h5.b.c(b2);
            long j6 = kVar3.f9951c;
            if (j6 <= j) {
                return kVar3;
            }
            long j7 = e.f8766b * j6;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f8754T;
                long j8 = atomicLongFieldUpdater2.get(cVar);
                long j9 = 1152921504606846975L & j8;
                if (j9 >= j7) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (atomicLongFieldUpdater2.compareAndSet(cVar2, j8, j9 + (((int) (j8 >> 60)) << 60))) {
                    break;
                }
                cVar = cVar2;
            }
            if (j6 * e.f8766b < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.a();
            }
        }
        return null;
    }

    public static final void b(c cVar, Object obj, C0754h c0754h) {
        cVar.getClass();
        c0754h.resumeWith(AbstractC0323t.a(cVar.o()));
    }

    public static final int d(c cVar, k kVar, int i5, Object obj, long j, Object obj2, boolean z2) {
        cVar.getClass();
        kVar.m(i5, obj);
        if (z2) {
            return cVar.B(kVar, i5, obj, j, obj2, z2);
        }
        Object k6 = kVar.k(i5);
        if (k6 == null) {
            if (cVar.f(j)) {
                if (kVar.j(i5, null, e.f8768d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i5, null, obj2)) {
                    return 2;
                }
            }
        } else if (k6 instanceof p0) {
            kVar.m(i5, null);
            if (cVar.y(k6, obj)) {
                kVar.n(i5, e.f8773i);
                return 0;
            }
            H0.o oVar = e.f8774k;
            if (kVar.f8790f.getAndSet((i5 * 2) + 1, oVar) == oVar) {
                return 5;
            }
            kVar.l(i5, true);
            return 5;
        }
        return cVar.B(kVar, i5, obj, j, obj2, z2);
    }

    public static void q(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8757W;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean z(Object obj) {
        if (obj instanceof InterfaceC0752f) {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((InterfaceC0752f) obj, F4.p.f1660a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final Object A(k kVar, int i5, long j, Object obj) {
        Object k6 = kVar.k(i5);
        AtomicReferenceArray atomicReferenceArray = kVar.f8790f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8754T;
        if (k6 == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f8777n;
                }
                if (kVar.j(i5, k6, obj)) {
                    k();
                    return e.f8776m;
                }
            }
        } else if (k6 == e.f8768d && kVar.j(i5, k6, e.f8773i)) {
            k();
            Object obj2 = atomicReferenceArray.get(i5 * 2);
            kVar.m(i5, null);
            return obj2;
        }
        while (true) {
            Object k7 = kVar.k(i5);
            if (k7 == null || k7 == e.f8769e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(i5, k7, e.f8772h)) {
                        k();
                        return e.f8778o;
                    }
                } else {
                    if (obj == null) {
                        return e.f8777n;
                    }
                    if (kVar.j(i5, k7, obj)) {
                        k();
                        return e.f8776m;
                    }
                }
            } else if (k7 != e.f8768d) {
                H0.o oVar = e.j;
                if (k7 == oVar) {
                    return e.f8778o;
                }
                if (k7 == e.f8772h) {
                    return e.f8778o;
                }
                if (k7 == e.f8775l) {
                    k();
                    return e.f8778o;
                }
                if (k7 != e.f8771g && kVar.j(i5, k7, e.f8770f)) {
                    boolean z2 = k7 instanceof u;
                    if (z2) {
                        k7 = ((u) k7).f8801a;
                    }
                    if (z(k7)) {
                        kVar.n(i5, e.f8773i);
                        k();
                        Object obj3 = atomicReferenceArray.get(i5 * 2);
                        kVar.m(i5, null);
                        return obj3;
                    }
                    kVar.n(i5, oVar);
                    kVar.h();
                    if (z2) {
                        k();
                    }
                    return e.f8778o;
                }
            } else if (kVar.j(i5, k7, e.f8773i)) {
                k();
                Object obj4 = atomicReferenceArray.get(i5 * 2);
                kVar.m(i5, null);
                return obj4;
            }
        }
    }

    public final int B(k kVar, int i5, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object k6 = kVar.k(i5);
            if (k6 == null) {
                if (!f(j) || z2) {
                    if (z2) {
                        if (kVar.j(i5, null, e.j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(i5, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(i5, null, e.f8768d)) {
                    break;
                }
            } else {
                if (k6 != e.f8769e) {
                    H0.o oVar = e.f8774k;
                    if (k6 == oVar) {
                        kVar.m(i5, null);
                        return 5;
                    }
                    if (k6 == e.f8772h) {
                        kVar.m(i5, null);
                        return 5;
                    }
                    if (k6 == e.f8775l) {
                        kVar.m(i5, null);
                        s();
                        return 4;
                    }
                    kVar.m(i5, null);
                    if (k6 instanceof u) {
                        k6 = ((u) k6).f8801a;
                    }
                    if (y(k6, obj)) {
                        kVar.n(i5, e.f8773i);
                        return 0;
                    }
                    if (kVar.f8790f.getAndSet((i5 * 2) + 1, oVar) != oVar) {
                        kVar.l(i5, true);
                    }
                    return 5;
                }
                if (kVar.j(i5, k6, e.f8768d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void C(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c cVar = this;
        if (cVar.u()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f8756V;
            if (atomicLongFieldUpdater.get(cVar) > j) {
                break;
            } else {
                cVar = this;
            }
        }
        int i5 = e.f8767c;
        int i6 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f8757W;
            if (i6 < i5) {
                long j6 = atomicLongFieldUpdater.get(cVar);
                if (j6 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j6 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i6++;
                }
            } else {
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j7, (j7 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater.get(cVar);
                    long j9 = atomicLongFieldUpdater2.get(cVar);
                    long j10 = j9 & 4611686018427387903L;
                    boolean z2 = (j9 & 4611686018427387904L) != 0;
                    if (j8 == j10 && j8 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (!z2) {
                        atomicLongFieldUpdater2.compareAndSet(this, j9, 4611686018427387904L + j10);
                    }
                    cVar = this;
                }
                while (true) {
                    long j11 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j11, j11 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
            }
        }
    }

    @Override // e5.s
    public final void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0189, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00c6, code lost:
    
        b(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173 A[RETURN] */
    @Override // e5.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(I4.f r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.e(I4.f, java.lang.Object):java.lang.Object");
    }

    public final boolean f(long j) {
        return j < f8756V.get(this) || j < f8755U.get(this) + ((long) this.f8763S);
    }

    @Override // e5.t
    public Object g(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8754T;
        boolean z2 = false;
        long j = 1152921504606846975L;
        boolean z6 = r(atomicLongFieldUpdater.get(this), false) ? false : !f(r1 & 1152921504606846975L);
        i iVar = j.f8787b;
        if (z6) {
            return iVar;
        }
        H0.n nVar = e.j;
        k kVar = (k) f8758X.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j6 = andIncrement & j;
            boolean r6 = r(andIncrement, z2);
            int i5 = e.f8766b;
            long j7 = i5;
            long j8 = j6 / j7;
            int i6 = (int) (j6 % j7);
            if (kVar.f9951c != j8) {
                k a3 = a(this, j8, kVar);
                if (a3 != null) {
                    kVar = a3;
                } else {
                    if (r6) {
                        return new h(o());
                    }
                    z2 = false;
                    j = 1152921504606846975L;
                }
            }
            int d4 = d(this, kVar, i6, obj, j6, nVar, r6);
            F4.p pVar = F4.p.f1660a;
            if (d4 == 0) {
                kVar.a();
                return pVar;
            }
            if (d4 == 1) {
                return pVar;
            }
            if (d4 == 2) {
                if (r6) {
                    kVar.h();
                    return new h(o());
                }
                p0 p0Var = nVar instanceof p0 ? (p0) nVar : null;
                if (p0Var != null) {
                    p0Var.a(kVar, i6 + i5);
                }
                kVar.h();
                return iVar;
            }
            if (d4 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (d4 == 4) {
                if (j6 < f8755U.get(this)) {
                    kVar.a();
                }
                return new h(o());
            }
            if (d4 == 5) {
                kVar.a();
            }
            z2 = false;
            j = 1152921504606846975L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[LOOP:2: B:17:0x003c->B:39:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[LOOP:3: B:22:0x006e->B:30:?, LOOP_LABEL: LOOP:3: B:22:0x006e->B:30:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[LOOP:5: B:40:0x004c->B:48:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(java.lang.Throwable r13, boolean r14) {
        /*
            r12 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = e5.c.f8754T
            r9 = 1
            if (r14 == 0) goto L24
        Lc:
            long r5 = r3.get(r12)
            long r7 = r5 >> r0
            int r4 = (int) r7
            if (r4 != 0) goto L24
            long r7 = r5 & r1
            e5.k r4 = e5.e.f8765a
            long r10 = (long) r9
            long r10 = r10 << r0
            long r7 = r7 + r10
            r4 = r12
            boolean r5 = r3.compareAndSet(r4, r5, r7)
            if (r5 == 0) goto Lc
            goto L25
        L24:
            r4 = r12
        L25:
            H0.o r5 = e5.e.f8782s
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = e5.c.f8761a0
            boolean r7 = r6.compareAndSet(r12, r5, r13)
            if (r7 == 0) goto L31
            r10 = r9
            goto L39
        L31:
            java.lang.Object r6 = r6.get(r12)
            if (r6 == r5) goto L27
            r13 = 0
            r10 = r13
        L39:
            r11 = 3
            if (r14 == 0) goto L4c
        L3c:
            long r5 = r3.get(r12)
            long r13 = r5 & r1
            long r7 = (long) r11
            long r7 = r7 << r0
            long r7 = r7 + r13
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L3c
            goto L69
        L4c:
            long r5 = r3.get(r12)
            long r13 = r5 >> r0
            int r13 = (int) r13
            if (r13 == 0) goto L5e
            if (r13 == r9) goto L58
            goto L69
        L58:
            long r13 = r5 & r1
            long r7 = (long) r11
        L5b:
            long r7 = r7 << r0
            long r7 = r7 + r13
            goto L63
        L5e:
            long r13 = r5 & r1
            r7 = 2
            long r7 = (long) r7
            goto L5b
        L63:
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L4c
        L69:
            r12.s()
            if (r10 == 0) goto L98
        L6e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = e5.c.f8762b0
            java.lang.Object r14 = r13.get(r12)
            if (r14 != 0) goto L79
            H0.o r0 = e5.e.f8780q
            goto L7b
        L79:
            H0.o r0 = e5.e.f8781r
        L7b:
            boolean r1 = r13.compareAndSet(r12, r14, r0)
            if (r1 == 0) goto L91
            if (r14 != 0) goto L84
            goto L98
        L84:
            kotlin.jvm.internal.y.b(r9, r14)
            R4.l r14 = (R4.l) r14
            java.lang.Throwable r13 = r12.m()
            r14.invoke(r13)
            return r10
        L91:
            java.lang.Object r1 = r13.get(r12)
            if (r1 == r14) goto L7b
            goto L6e
        L98:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.h(java.lang.Throwable, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (e5.k) ((h5.c) h5.c.f9919b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final e5.k i(long r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.i(long):e5.k");
    }

    public final void j(long j) {
        k kVar = (k) f8759Y.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f8755U;
            long j6 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.f8763S + j6, f8756V.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j6, 1 + j6)) {
                long j7 = e.f8766b;
                long j8 = j6 / j7;
                int i5 = (int) (j6 % j7);
                if (kVar.f9951c != j8) {
                    k l6 = l(j8, kVar);
                    if (l6 != null) {
                        kVar = l6;
                    }
                }
                k kVar2 = kVar;
                if (A(kVar2, i5, j6, null) != e.f8778o) {
                    kVar2.a();
                } else if (j6 < p()) {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    public final void k() {
        Object b2;
        if (u()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8760Z;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f8756V.getAndIncrement(this);
            long j = andIncrement / e.f8766b;
            if (p() <= andIncrement) {
                if (kVar.f9951c < j && kVar.b() != null) {
                    v(j, kVar);
                }
                q(this);
                return;
            }
            if (kVar.f9951c != j) {
                d dVar = d.f8764S;
                while (true) {
                    b2 = h5.b.b(kVar, j, dVar);
                    if (!h5.b.e(b2)) {
                        h5.s c6 = h5.b.c(b2);
                        while (true) {
                            h5.s sVar = (h5.s) atomicReferenceFieldUpdater.get(this);
                            if (sVar.f9951c >= c6.f9951c) {
                                break;
                            }
                            if (!c6.i()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c6)) {
                                if (atomicReferenceFieldUpdater.get(this) != sVar) {
                                    if (c6.e()) {
                                        c6.d();
                                    }
                                }
                            }
                            if (sVar.e()) {
                                sVar.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (h5.b.e(b2)) {
                    s();
                    v(j, kVar);
                    q(this);
                } else {
                    k kVar3 = (k) h5.b.c(b2);
                    long j6 = kVar3.f9951c;
                    if (j6 > j) {
                        long j7 = j6 * e.f8766b;
                        if (f8756V.compareAndSet(this, 1 + andIncrement, j7)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f8757W;
                            if ((atomicLongFieldUpdater.addAndGet(this, j7 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            q(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i5 = (int) (andIncrement % e.f8766b);
            Object k6 = kVar.k(i5);
            boolean z2 = k6 instanceof p0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f8755U;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(i5, k6, e.f8771g)) {
                while (true) {
                    Object k7 = kVar.k(i5);
                    if (!(k7 instanceof p0)) {
                        if (k7 != e.j) {
                            if (k7 != null) {
                                if (k7 == e.f8768d || k7 == e.f8772h || k7 == e.f8773i || k7 == e.f8774k || k7 == e.f8775l) {
                                    break loop0;
                                }
                                if (k7 != e.f8770f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + k7).toString());
                                }
                            } else if (kVar.j(i5, k7, e.f8769e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (kVar.j(i5, k7, new u((p0) k7))) {
                            break loop0;
                        }
                    } else if (kVar.j(i5, k7, e.f8771g)) {
                        if (z(k7)) {
                            kVar.n(i5, e.f8768d);
                            break;
                        } else {
                            kVar.n(i5, e.j);
                            kVar.h();
                        }
                    }
                }
            } else if (z(k6)) {
                kVar.n(i5, e.f8768d);
                break;
            } else {
                kVar.n(i5, e.j);
                kVar.h();
                q(this);
            }
        }
        q(this);
    }

    public final k l(long j, k kVar) {
        Object b2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        k kVar2 = e.f8765a;
        d dVar = d.f8764S;
        loop0: while (true) {
            b2 = h5.b.b(kVar, j, dVar);
            if (!h5.b.e(b2)) {
                h5.s c6 = h5.b.c(b2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8759Y;
                    h5.s sVar = (h5.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f9951c >= c6.f9951c) {
                        break loop0;
                    }
                    if (!c6.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, c6)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (c6.e()) {
                                c6.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            } else {
                break;
            }
        }
        if (h5.b.e(b2)) {
            s();
            if (kVar.f9951c * e.f8766b < p()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) h5.b.c(b2);
            boolean u3 = u();
            long j7 = kVar3.f9951c;
            if (!u3 && j <= f8756V.get(this) / e.f8766b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8760Z;
                    h5.s sVar2 = (h5.s) atomicReferenceFieldUpdater2.get(this);
                    if (sVar2.f9951c >= j7 || !kVar3.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, kVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != sVar2) {
                            if (kVar3.e()) {
                                kVar3.d();
                            }
                        }
                    }
                    if (sVar2.e()) {
                        sVar2.d();
                    }
                }
            }
            if (j7 <= j) {
                return kVar3;
            }
            long j8 = j7 * e.f8766b;
            do {
                atomicLongFieldUpdater = f8755U;
                j6 = atomicLongFieldUpdater.get(this);
                if (j6 >= j8) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, j8));
            if (j7 * e.f8766b < p()) {
                kVar3.a();
            }
        }
        return null;
    }

    public final Throwable m() {
        return (Throwable) f8761a0.get(this);
    }

    public final Throwable n() {
        Throwable m6 = m();
        return m6 == null ? new m("Channel was closed") : m6;
    }

    public final Throwable o() {
        Throwable m6 = m();
        return m6 == null ? new H7("Channel was closed") : m6;
    }

    public final long p() {
        return f8754T.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (e5.k) ((h5.c) h5.c.f9919b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(long r15, boolean r17) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(f8754T.get(this), false);
    }

    public boolean t() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0194, code lost:
    
        r16 = r7;
        r3 = (e5.k) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x019d, code lost:
    
        if (r3 != null) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.toString():java.lang.String");
    }

    public final boolean u() {
        long j = f8756V.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(long r5, e5.k r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f9951c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            h5.c r0 = r7.b()
            e5.k r0 = (e5.k) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            h5.c r5 = r7.b()
            e5.k r5 = (e5.k) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = e5.c.f8760Z
            java.lang.Object r6 = r5.get(r4)
            h5.s r6 = (h5.s) r6
            long r0 = r6.f9951c
            long r2 = r7.f9951c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.c.v(long, e5.k):void");
    }

    public final Object w(I4.f fVar, Object obj) {
        C0754h c0754h = new C0754h(1, B2.b(fVar));
        c0754h.r();
        c0754h.resumeWith(AbstractC0323t.a(o()));
        Object q2 = c0754h.q();
        return q2 == J4.a.f2168S ? q2 : F4.p.f1660a;
    }

    public final void x(p0 p0Var, boolean z2) {
        if (p0Var instanceof InterfaceC0752f) {
            ((I4.f) p0Var).resumeWith(AbstractC0323t.a(z2 ? n() : o()));
            return;
        }
        if (!(p0Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + p0Var).toString());
        }
        b bVar = (b) p0Var;
        C0754h c0754h = bVar.f8752T;
        kotlin.jvm.internal.l.c(c0754h);
        bVar.f8752T = null;
        bVar.f8751S = e.f8775l;
        Throwable m6 = bVar.f8753U.m();
        if (m6 == null) {
            c0754h.resumeWith(Boolean.FALSE);
        } else {
            c0754h.resumeWith(AbstractC0323t.a(m6));
        }
    }

    public final boolean y(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (obj instanceof InterfaceC0752f) {
                kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return e.a((InterfaceC0752f) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        C0754h c0754h = bVar.f8752T;
        kotlin.jvm.internal.l.c(c0754h);
        bVar.f8752T = null;
        bVar.f8751S = obj2;
        Boolean bool = Boolean.TRUE;
        bVar.f8753U.getClass();
        return e.a(c0754h, bool, null);
    }
}
