package R5;

import B.AbstractC0025m0;
import O2.J7;
import P2.AbstractC0468h;
import P5.AbstractC0603x;
import P5.C0587g;
import P5.InterfaceC0585e;
import P5.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.C1686n;
import t5.AbstractC1728g;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4000L = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4001M = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4002Q = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4003X = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4004Y = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4005Z = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4006a0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4007b0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4008c0 = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");

    /* renamed from: H, reason: collision with root package name */
    public final int f4009H;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i6) {
        long j;
        this.f4009H = i6;
        if (i6 >= 0) {
            k kVar = e.f4011a;
            if (i6 != 0) {
                if (i6 != Integer.MAX_VALUE) {
                    j = i6;
                } else {
                    j = Long.MAX_VALUE;
                }
            } else {
                j = 0;
            }
            this.bufferEnd$volatile = j;
            this.completedExpandBuffersAndPauseFlag$volatile = f4002Q.get(this);
            k kVar2 = new k(0L, null, this, 3);
            this.sendSegment$volatile = kVar2;
            this.receiveSegment$volatile = kVar2;
            if (u()) {
                kVar2 = e.f4011a;
                G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>", kVar2);
            }
            this.bufferEndSegment$volatile = kVar2;
            this._closeCause$volatile = e.f4028s;
            return;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Invalid channel capacity: ", i6, ", should be >=0").toString());
    }

    public static final k a(c cVar, long j, k kVar) {
        Object b6;
        c cVar2;
        k kVar2 = e.f4011a;
        d dVar = d.f4010b0;
        loop0: while (true) {
            b6 = U5.b.b(kVar, j, dVar);
            if (!U5.b.e(b6)) {
                U5.s c6 = U5.b.c(b6);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4004Y;
                    U5.s sVar = (U5.s) atomicReferenceFieldUpdater.get(cVar);
                    if (sVar.f4530c >= c6.f4530c) {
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
        boolean e5 = U5.b.e(b6);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4001M;
        if (e5) {
            cVar.s();
            if (kVar.f4530c * e.f4012b < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) U5.b.c(b6);
            long j6 = kVar3.f4530c;
            if (j6 > j) {
                long j7 = e.f4012b * j6;
                while (true) {
                    long j8 = f4000L.get(cVar);
                    long j9 = 1152921504606846975L & j8;
                    if (j9 >= j7) {
                        cVar2 = cVar;
                        break;
                    }
                    cVar2 = cVar;
                    if (f4000L.compareAndSet(cVar2, j8, (((int) (j8 >> 60)) << 60) + j9)) {
                        break;
                    }
                    cVar = cVar2;
                }
                if (j6 * e.f4012b < atomicLongFieldUpdater.get(cVar2)) {
                    kVar3.a();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public static final void c(c cVar, Object obj, C0587g c0587g) {
        c0587g.resumeWith(J7.a(cVar.o()));
    }

    public static final int d(c cVar, k kVar, int i6, Object obj, long j, Object obj2, boolean z3) {
        kVar.m(i6, obj);
        if (z3) {
            return cVar.B(kVar, i6, obj, j, obj2, z3);
        }
        Object k6 = kVar.k(i6);
        if (k6 == null) {
            if (cVar.e(j)) {
                if (kVar.j(null, i6, e.f4014d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(null, i6, obj2)) {
                    return 2;
                }
            }
        } else if (k6 instanceof o0) {
            kVar.m(i6, null);
            if (cVar.y(k6, obj)) {
                kVar.n(i6, e.f4019i);
                return 0;
            }
            U3.f fVar = e.f4020k;
            if (kVar.f4035f.getAndSet((i6 * 2) + 1, fVar) != fVar) {
                kVar.l(i6, true);
                return 5;
            }
            return 5;
        }
        return cVar.B(kVar, i6, obj, j, obj2, z3);
    }

    public static void q(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4003X;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0);
    }

    public static boolean z(Object obj) {
        if (obj instanceof InterfaceC0585e) {
            InterfaceC0585e interfaceC0585e = (InterfaceC0585e) obj;
            k kVar = e.f4011a;
            U3.f f2 = interfaceC0585e.f(C1686n.f12852a, null);
            if (f2 != null) {
                interfaceC0585e.i(f2);
                return true;
            }
            return false;
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final Object A(k kVar, int i6, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = kVar.f4035f;
        Object k6 = kVar.k(i6);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4000L;
        if (k6 == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f4023n;
                }
                if (kVar.j(k6, i6, obj)) {
                    k();
                    return e.f4022m;
                }
            }
        } else if (k6 == e.f4014d && kVar.j(k6, i6, e.f4019i)) {
            k();
            Object obj2 = atomicReferenceArray.get(i6 * 2);
            kVar.m(i6, null);
            return obj2;
        }
        while (true) {
            Object k7 = kVar.k(i6);
            if (k7 != null && k7 != e.f4015e) {
                if (k7 == e.f4014d) {
                    if (kVar.j(k7, i6, e.f4019i)) {
                        k();
                        Object obj3 = atomicReferenceArray.get(i6 * 2);
                        kVar.m(i6, null);
                        return obj3;
                    }
                } else {
                    U3.f fVar = e.j;
                    if (k7 == fVar) {
                        return e.f4024o;
                    }
                    if (k7 == e.f4018h) {
                        return e.f4024o;
                    }
                    if (k7 == e.f4021l) {
                        k();
                        return e.f4024o;
                    }
                    if (k7 != e.f4017g && kVar.j(k7, i6, e.f4016f)) {
                        boolean z3 = k7 instanceof u;
                        if (z3) {
                            k7 = ((u) k7).f4042a;
                        }
                        if (z(k7)) {
                            kVar.n(i6, e.f4019i);
                            k();
                            Object obj4 = atomicReferenceArray.get(i6 * 2);
                            kVar.m(i6, null);
                            return obj4;
                        }
                        kVar.n(i6, fVar);
                        kVar.h();
                        if (z3) {
                            k();
                        }
                        return e.f4024o;
                    }
                }
            } else if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (kVar.j(k7, i6, e.f4018h)) {
                    k();
                    return e.f4024o;
                }
            } else {
                if (obj == null) {
                    return e.f4023n;
                }
                if (kVar.j(k7, i6, obj)) {
                    k();
                    return e.f4022m;
                }
            }
        }
    }

    public final int B(k kVar, int i6, Object obj, long j, Object obj2, boolean z3) {
        while (true) {
            Object k6 = kVar.k(i6);
            if (k6 == null) {
                if (e(j) && !z3) {
                    if (kVar.j(null, i6, e.f4014d)) {
                        break;
                    }
                } else if (z3) {
                    if (kVar.j(null, i6, e.j)) {
                        kVar.h();
                        return 4;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (kVar.j(null, i6, obj2)) {
                        return 2;
                    }
                }
            } else if (k6 == e.f4015e) {
                if (kVar.j(k6, i6, e.f4014d)) {
                    break;
                }
            } else {
                U3.f fVar = e.f4020k;
                if (k6 == fVar) {
                    kVar.m(i6, null);
                    return 5;
                }
                if (k6 == e.f4018h) {
                    kVar.m(i6, null);
                    return 5;
                }
                if (k6 == e.f4021l) {
                    kVar.m(i6, null);
                    s();
                    return 4;
                }
                kVar.m(i6, null);
                if (k6 instanceof u) {
                    k6 = ((u) k6).f4042a;
                }
                if (y(k6, obj)) {
                    kVar.n(i6, e.f4019i);
                    return 0;
                }
                if (kVar.f4035f.getAndSet((i6 * 2) + 1, fVar) != fVar) {
                    kVar.l(i6, true);
                }
                return 5;
            }
        }
        return 1;
    }

    public final void C(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z3;
        c cVar = this;
        if (!cVar.u()) {
            while (true) {
                atomicLongFieldUpdater = f4002Q;
                if (atomicLongFieldUpdater.get(cVar) > j) {
                    break;
                } else {
                    cVar = this;
                }
            }
            int i6 = e.f4013c;
            int i7 = 0;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f4003X;
                if (i7 < i6) {
                    long j6 = atomicLongFieldUpdater.get(cVar);
                    if (j6 != (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) || j6 != atomicLongFieldUpdater.get(cVar)) {
                        i7++;
                    } else {
                        return;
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
                        if ((j9 & 4611686018427387904L) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j8 == j10 && j8 == atomicLongFieldUpdater.get(cVar)) {
                            break;
                        }
                        if (!z3) {
                            cVar = this;
                            atomicLongFieldUpdater2.compareAndSet(cVar, j9, 4611686018427387904L + j10);
                        } else {
                            cVar = this;
                        }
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
    }

    @Override // R5.s
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    public final boolean e(long j) {
        if (j >= f4002Q.get(this) && j >= f4001M.get(this) + this.f4009H) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r6.compareAndSet(r12, r5, r13) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r6.get(r12) == r5) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r14 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r5 = r3.get(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r3.compareAndSet(r4, r5, (3 << 60) + (r5 & 1152921504606846975L)) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r10 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        r13 = R5.c.f4008c0;
        r14 = r13.get(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r0 = R5.e.f4026q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        if (r13.compareAndSet(r12, r14, r0) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        if (r13.get(r12) == r14) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000a, code lost:
    
        if (r14 != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r14 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        G5.t.b(1, r14);
        ((kotlin.jvm.functions.Function1) r14).invoke(m());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
    
        r0 = R5.e.f4027r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        r5 = r3.get(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x004c, code lost:
    
        r5 = r3.get(r12);
        r13 = (int) (r5 >> 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0053, code lost:
    
        if (r13 == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0055, code lost:
    
        if (r13 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0058, code lost:
    
        r13 = r5 & 1152921504606846975L;
        r7 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0067, code lost:
    
        if (r3.compareAndSet(r4, r5, (r7 << 60) + r13) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (((int) (r5 >> 60)) != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x005e, code lost:
    
        r13 = r5 & 1152921504606846975L;
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x002f, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0024, code lost:
    
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r4 = R5.e.f4011a;
        r4 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r3.compareAndSet(r4, r5, (r5 & 1152921504606846975L) + (1 << 60)) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        r5 = R5.e.f4028s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r6 = R5.c.f4007b0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(Throwable th, boolean z3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4000L;
    }

    @Override // R5.t
    public Object g(Object obj) {
        boolean z3;
        o0 o0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4000L;
        long j = atomicLongFieldUpdater.get(this);
        boolean z4 = false;
        long j6 = 1152921504606846975L;
        if (r(j, false)) {
            z3 = false;
        } else {
            z3 = !e(j & 1152921504606846975L);
        }
        i iVar = j.f4033a;
        if (z3) {
            return iVar;
        }
        U3.p pVar = e.j;
        k kVar = (k) f4004Y.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j7 = andIncrement & j6;
            boolean r6 = r(andIncrement, z4);
            int i6 = e.f4012b;
            long j8 = i6;
            long j9 = j7 / j8;
            int i7 = (int) (j7 % j8);
            if (kVar.f4530c != j9) {
                k a6 = a(this, j9, kVar);
                if (a6 == null) {
                    if (r6) {
                        return new h(o());
                    }
                    z4 = false;
                    j6 = 1152921504606846975L;
                } else {
                    kVar = a6;
                }
            }
            int d6 = d(this, kVar, i7, obj, j7, pVar, r6);
            C1686n c1686n = C1686n.f12852a;
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 != 2) {
                        if (d6 != 3) {
                            if (d6 != 4) {
                                if (d6 == 5) {
                                    kVar.a();
                                }
                                z4 = false;
                                j6 = 1152921504606846975L;
                            } else {
                                if (j7 < f4001M.get(this)) {
                                    kVar.a();
                                }
                                return new h(o());
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    } else {
                        if (r6) {
                            kVar.h();
                            return new h(o());
                        }
                        if (pVar instanceof o0) {
                            o0Var = (o0) pVar;
                        } else {
                            o0Var = null;
                        }
                        if (o0Var != null) {
                            o0Var.a(kVar, i7 + i6);
                        }
                        kVar.h();
                        return iVar;
                    }
                } else {
                    return c1686n;
                }
            } else {
                kVar.a();
                return c1686n;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0189, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00c6, code lost:
    
        c(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173 A[RETURN] */
    @Override // R5.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(Object obj, v5.e eVar) {
        Object r6;
        EnumC1877a enumC1877a;
        Object obj2;
        c cVar;
        k kVar;
        int i6;
        int i7;
        boolean z3;
        c cVar2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4004Y;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4000L;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar2);
            long j = andIncrement & 1152921504606846975L;
            boolean r7 = cVar2.r(andIncrement, false);
            int i8 = e.f4012b;
            long j6 = i8;
            long j7 = j / j6;
            int i9 = (int) (j % j6);
            long j8 = kVar2.f4530c;
            C1686n c1686n = C1686n.f12852a;
            if (j8 != j7) {
                k a6 = a(cVar2, j7, kVar2);
                if (a6 == null) {
                    if (r7) {
                        Object w6 = w(obj, eVar);
                        if (w6 == EnumC1877a.COROUTINE_SUSPENDED) {
                            return w6;
                        }
                    }
                } else {
                    kVar2 = a6;
                }
            }
            int d6 = d(cVar2, kVar2, i9, obj, j, null, r7);
            if (d6 != 0) {
                if (d6 == 1) {
                    break;
                }
                if (d6 != 2) {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = f4001M;
                    if (d6 != 3) {
                        if (d6 != 4) {
                            if (d6 == 5) {
                                kVar2.a();
                            }
                        } else {
                            if (j < atomicLongFieldUpdater2.get(cVar2)) {
                                kVar2.a();
                            }
                            Object w7 = w(obj, eVar);
                            if (w7 == EnumC1877a.COROUTINE_SUSPENDED) {
                                return w7;
                            }
                        }
                    } else {
                        C0587g e5 = AbstractC0603x.e(AbstractC0468h.a(eVar));
                        Object obj3 = obj;
                        try {
                            int d7 = d(cVar2, kVar2, i9, obj3, j, e5, false);
                            try {
                                if (d7 != 0) {
                                    if (d7 != 1) {
                                        if (d7 != 2) {
                                            if (d7 != 4) {
                                                String str = "unexpected";
                                                if (d7 == 5) {
                                                    kVar2.a();
                                                    k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar2);
                                                    while (true) {
                                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(cVar2);
                                                        long j9 = andIncrement2 & 1152921504606846975L;
                                                        boolean r8 = cVar2.r(andIncrement2, false);
                                                        int i10 = e.f4012b;
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                                        long j10 = i10;
                                                        String str2 = str;
                                                        long j11 = j9 / j10;
                                                        int i11 = (int) (j9 % j10);
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater2;
                                                        if (kVar3.f4530c != j11) {
                                                            k a7 = a(cVar2, j11, kVar3);
                                                            if (a7 == null) {
                                                                if (r8) {
                                                                    break;
                                                                }
                                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                                str = str2;
                                                                atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                                            } else {
                                                                i6 = i10;
                                                                i7 = i11;
                                                                z3 = r8;
                                                                kVar = a7;
                                                            }
                                                        } else {
                                                            kVar = kVar3;
                                                            i6 = i10;
                                                            i7 = i11;
                                                            z3 = r8;
                                                        }
                                                        int d8 = d(cVar2, kVar, i7, obj3, j9, e5, z3);
                                                        Object obj4 = obj3;
                                                        cVar = cVar2;
                                                        k kVar4 = kVar;
                                                        int i12 = i7;
                                                        obj2 = obj4;
                                                        if (d8 != 0) {
                                                            if (d8 == 1) {
                                                                break;
                                                            }
                                                            if (d8 != 2) {
                                                                if (d8 != 3) {
                                                                    if (d8 != 4) {
                                                                        if (d8 == 5) {
                                                                            kVar4.a();
                                                                        }
                                                                        kVar3 = kVar4;
                                                                        cVar2 = cVar;
                                                                        atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                                        str = str2;
                                                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                                                        obj3 = obj2;
                                                                    } else if (j9 < atomicLongFieldUpdater4.get(cVar)) {
                                                                        kVar4.a();
                                                                    }
                                                                } else {
                                                                    throw new IllegalStateException(str2);
                                                                }
                                                            } else if (z3) {
                                                                kVar4.h();
                                                            } else {
                                                                e5.a(kVar4, i12 + i6);
                                                            }
                                                        } else {
                                                            kVar4.a();
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            } else {
                                                obj2 = obj3;
                                                cVar = cVar2;
                                                if (j < atomicLongFieldUpdater2.get(cVar)) {
                                                    kVar2.a();
                                                }
                                            }
                                            c(cVar, obj2, e5);
                                        } else {
                                            e5.a(kVar2, i9 + i8);
                                        }
                                    } else {
                                        e5.resumeWith(c1686n);
                                    }
                                    r6 = e5.r();
                                    enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                                    if (r6 != enumC1877a) {
                                        r6 = c1686n;
                                    }
                                    if (r6 != enumC1877a) {
                                        return r6;
                                    }
                                } else {
                                    kVar2.a();
                                }
                                e5.resumeWith(c1686n);
                                r6 = e5.r();
                                enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                                if (r6 != enumC1877a) {
                                }
                                if (r6 != enumC1877a) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                e5.y();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } else if (r7) {
                    kVar2.h();
                    Object w8 = w(obj, eVar);
                    if (w8 == EnumC1877a.COROUTINE_SUSPENDED) {
                        return w8;
                    }
                }
            } else {
                kVar2.a();
                return c1686n;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        r1 = (R5.k) ((U5.c) U5.c.f4499b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k i(long j) {
        Object obj;
        long j6;
        Object obj2 = f4006a0.get(this);
        k kVar = (k) f4004Y.get(this);
        if (kVar.f4530c > ((k) obj2).f4530c) {
            obj2 = kVar;
        }
        k kVar2 = (k) f4005Z.get(this);
        if (kVar2.f4530c > ((k) obj2).f4530c) {
            obj2 = kVar2;
        }
        U5.c cVar = (U5.c) obj2;
        loop0: while (true) {
            cVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.c.f4498a;
            Object obj3 = atomicReferenceFieldUpdater.get(cVar);
            U3.f fVar = U5.b.f4491a;
            obj = null;
            if (obj3 == fVar) {
                break;
            }
            U5.c cVar2 = (U5.c) obj3;
            if (cVar2 == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(cVar, null, fVar)) {
                    if (atomicReferenceFieldUpdater.get(cVar) != null) {
                        break;
                    }
                }
                break loop0;
            }
            cVar = cVar2;
        }
        k kVar3 = (k) cVar;
        if (t()) {
            k kVar4 = kVar3;
            loop2: do {
                int i6 = e.f4012b - 1;
                while (true) {
                    if (-1 >= i6) {
                        break;
                    }
                    j6 = (kVar4.f4530c * e.f4012b) + i6;
                    if (j6 < f4001M.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object k6 = kVar4.k(i6);
                        if (k6 != null && k6 != e.f4015e) {
                            if (k6 == e.f4014d) {
                                break loop2;
                            }
                        } else if (kVar4.j(k6, i6, e.f4021l)) {
                            kVar4.h();
                            break;
                        }
                    }
                    i6--;
                }
            } while (kVar4 != null);
            j6 = -1;
            if (j6 != -1) {
                j(j6);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((U5.c) U5.c.f4499b.get(kVar5))) {
            for (int i7 = e.f4012b - 1; -1 < i7; i7--) {
                if ((kVar5.f4530c * e.f4012b) + i7 < j) {
                    break loop5;
                }
                while (true) {
                    Object k7 = kVar5.k(i7);
                    if (k7 != null && k7 != e.f4015e) {
                        if (k7 instanceof u) {
                            if (kVar5.j(k7, i7, e.f4021l)) {
                                obj = U5.b.f(obj, ((u) k7).f4042a);
                                kVar5.l(i7, true);
                                break;
                            }
                        } else {
                            if (!(k7 instanceof o0)) {
                                break;
                            }
                            if (kVar5.j(k7, i7, e.f4021l)) {
                                obj = U5.b.f(obj, k7);
                                kVar5.l(i7, true);
                                break;
                            }
                        }
                    } else if (kVar5.j(k7, i7, e.f4021l)) {
                        kVar5.h();
                        break;
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                x((o0) obj, true);
                return kVar3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                x((o0) arrayList.get(size), true);
            }
        }
        return kVar3;
    }

    public final void j(long j) {
        k kVar = (k) f4005Z.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4001M;
            long j6 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.f4009H + j6, f4002Q.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j6, 1 + j6)) {
                long j7 = e.f4012b;
                long j8 = j6 / j7;
                int i6 = (int) (j6 % j7);
                if (kVar.f4530c != j8) {
                    k l4 = l(j8, kVar);
                    if (l4 != null) {
                        kVar = l4;
                    }
                }
                k kVar2 = kVar;
                if (A(kVar2, i6, j6, null) == e.f4024o) {
                    if (j6 < p()) {
                        kVar2.a();
                    }
                } else {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00bd, code lost:
    
        if ((r0.addAndGet(r15, r4 - r8) & 4611686018427387904L) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00c6, code lost:
    
        if ((r0.get(r15) & 4611686018427387904L) == 0) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        Object b6;
        if (u()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4006a0;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f4002Q.getAndIncrement(this);
            long j = andIncrement / e.f4012b;
            if (p() <= andIncrement) {
                if (kVar.f4530c < j && kVar.b() != null) {
                    v(j, kVar);
                }
                q(this);
                return;
            }
            if (kVar.f4530c != j) {
                d dVar = d.f4010b0;
                while (true) {
                    b6 = U5.b.b(kVar, j, dVar);
                    if (!U5.b.e(b6)) {
                        U5.s c6 = U5.b.c(b6);
                        while (true) {
                            U5.s sVar = (U5.s) atomicReferenceFieldUpdater.get(this);
                            if (sVar.f4530c >= c6.f4530c) {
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
                if (U5.b.e(b6)) {
                    s();
                    v(j, kVar);
                    q(this);
                } else {
                    k kVar3 = (k) U5.b.c(b6);
                    long j6 = kVar3.f4530c;
                    if (j6 > j) {
                        long j7 = j6 * e.f4012b;
                        if (f4002Q.compareAndSet(this, 1 + andIncrement, j7)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f4003X;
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
            int i6 = (int) (andIncrement % e.f4012b);
            Object k6 = kVar.k(i6);
            boolean z3 = k6 instanceof o0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f4001M;
            if (!z3 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(k6, i6, e.f4017g)) {
                while (true) {
                    Object k7 = kVar.k(i6);
                    if (k7 instanceof o0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(k7, i6, new u((o0) k7))) {
                                break loop0;
                            }
                        } else if (kVar.j(k7, i6, e.f4017g)) {
                            if (z(k7)) {
                                kVar.n(i6, e.f4014d);
                                break;
                            } else {
                                kVar.n(i6, e.j);
                                kVar.h();
                            }
                        }
                    } else if (k7 != e.j) {
                        if (k7 == null) {
                            if (kVar.j(k7, i6, e.f4015e)) {
                                break loop0;
                            }
                        } else {
                            if (k7 == e.f4014d || k7 == e.f4018h || k7 == e.f4019i || k7 == e.f4020k || k7 == e.f4021l) {
                                break loop0;
                            }
                            if (k7 != e.f4016f) {
                                throw new IllegalStateException(("Unexpected cell state: " + k7).toString());
                            }
                        }
                    } else {
                        break;
                    }
                }
            } else if (z(k6)) {
                kVar.n(i6, e.f4014d);
                break;
            } else {
                kVar.n(i6, e.j);
                kVar.h();
                q(this);
            }
        }
        q(this);
    }

    public final k l(long j, k kVar) {
        Object b6;
        long j6;
        k kVar2 = e.f4011a;
        d dVar = d.f4010b0;
        loop0: while (true) {
            b6 = U5.b.b(kVar, j, dVar);
            if (!U5.b.e(b6)) {
                U5.s c6 = U5.b.c(b6);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4005Z;
                    U5.s sVar = (U5.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f4530c >= c6.f4530c) {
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
        if (U5.b.e(b6)) {
            s();
            if (kVar.f4530c * e.f4012b < p()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) U5.b.c(b6);
            long j7 = kVar3.f4530c;
            if (!u() && j <= f4002Q.get(this) / e.f4012b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4006a0;
                    U5.s sVar2 = (U5.s) atomicReferenceFieldUpdater2.get(this);
                    if (sVar2.f4530c >= j7) {
                        break;
                    }
                    if (!kVar3.i()) {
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
            if (j7 > j) {
                long j8 = j7 * e.f4012b;
                do {
                    j6 = f4001M.get(this);
                    if (j6 >= j8) {
                        break;
                    }
                } while (!f4001M.compareAndSet(this, j6, j8));
                if (j7 * e.f4012b < p()) {
                    kVar3.a();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public final Throwable m() {
        return (Throwable) f4007b0.get(this);
    }

    public final Throwable n() {
        Throwable m6 = m();
        if (m6 == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return m6;
    }

    public final Throwable o() {
        Throwable m6 = m();
        if (m6 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return m6;
    }

    public final long p() {
        return f4000L.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (R5.k) ((U5.c) U5.c.f4499b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(long j, boolean z3) {
        o0 o0Var;
        int i6 = (int) (j >> 60);
        if (i6 != 0 && i6 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4001M;
            if (i6 != 2) {
                if (i6 == 3) {
                    k i7 = i(1152921504606846975L & j);
                    Object obj = null;
                    loop0: do {
                        int i8 = e.f4012b - 1;
                        while (true) {
                            if (-1 >= i8) {
                                break;
                            }
                            long j6 = (i7.f4530c * e.f4012b) + i8;
                            while (true) {
                                Object k6 = i7.k(i8);
                                if (k6 == e.f4019i) {
                                    break loop0;
                                }
                                if (k6 == e.f4014d) {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    if (i7.j(k6, i8, e.f4021l)) {
                                        i7.m(i8, null);
                                        i7.h();
                                        break;
                                    }
                                } else if (k6 != e.f4015e && k6 != null) {
                                    if (!(k6 instanceof o0) && !(k6 instanceof u)) {
                                        U3.f fVar = e.f4017g;
                                        if (k6 == fVar || k6 == e.f4016f) {
                                            break loop0;
                                        }
                                        if (k6 != fVar) {
                                            break;
                                        }
                                    } else {
                                        if (j6 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        if (k6 instanceof u) {
                                            o0Var = ((u) k6).f4042a;
                                        } else {
                                            o0Var = (o0) k6;
                                        }
                                        if (i7.j(k6, i8, e.f4021l)) {
                                            obj = U5.b.f(obj, o0Var);
                                            i7.m(i8, null);
                                            i7.h();
                                            break;
                                        }
                                    }
                                } else if (i7.j(k6, i8, e.f4021l)) {
                                    i7.h();
                                    break;
                                }
                            }
                            i8--;
                        }
                    } while (i7 != null);
                    if (obj != null) {
                        if (!(obj instanceof ArrayList)) {
                            x((o0) obj, false);
                        } else {
                            ArrayList arrayList = (ArrayList) obj;
                            for (int size = arrayList.size() - 1; -1 < size; size--) {
                                x((o0) arrayList.get(size), false);
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException(AbstractC0025m0.i(i6, "unexpected close status: ").toString());
                }
            } else {
                i(1152921504606846975L & j);
                if (z3) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4005Z;
                        k kVar = (k) atomicReferenceFieldUpdater.get(this);
                        long j7 = atomicLongFieldUpdater.get(this);
                        if (p() <= j7) {
                            break;
                        }
                        long j8 = e.f4012b;
                        long j9 = j7 / j8;
                        if (kVar.f4530c != j9 && (kVar = l(j9, kVar)) == null) {
                            if (((k) atomicReferenceFieldUpdater.get(this)).f4530c < j9) {
                                break;
                            }
                        } else {
                            kVar.a();
                            int i9 = (int) (j7 % j8);
                            while (true) {
                                Object k7 = kVar.k(i9);
                                if (k7 != null && k7 != e.f4015e) {
                                    if (k7 == e.f4014d) {
                                        break;
                                    }
                                    if (k7 != e.j) {
                                        if (k7 != e.f4021l) {
                                            if (k7 != e.f4019i) {
                                                if (k7 != e.f4018h) {
                                                    if (k7 == e.f4017g) {
                                                        break;
                                                    }
                                                    if (k7 != e.f4016f && j7 == atomicLongFieldUpdater.get(this)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (kVar.j(k7, i9, e.f4018h)) {
                                    k();
                                    break;
                                }
                            }
                            f4001M.compareAndSet(this, j7, j7 + 1);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(f4000L.get(this), false);
    }

    public boolean t() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0194, code lost:
    
        r16 = r7;
        r3 = (R5.k) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x019d, code lost:
    
        if (r3 != null) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        boolean z3;
        String str;
        StringBuilder sb = new StringBuilder();
        int i6 = (int) (f4000L.get(this) >> 60);
        if (i6 != 2) {
            if (i6 == 3) {
                sb.append("cancelled,");
            }
        } else {
            sb.append("closed,");
        }
        sb.append("capacity=" + this.f4009H + ',');
        sb.append("data=[");
        int i7 = 0;
        boolean z4 = true;
        List a6 = AbstractC1728g.a(new k[]{f4005Z.get(this), f4004Y.get(this), f4006a0.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : a6) {
            if (((k) obj) != e.f4011a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j = ((k) next).f4530c;
                do {
                    Object next2 = it.next();
                    long j6 = ((k) next2).f4530c;
                    if (j > j6) {
                        next = next2;
                        j = j6;
                    }
                } while (it.hasNext());
            }
            k kVar = (k) next;
            long j7 = f4001M.get(this);
            long p6 = p();
            loop2: while (true) {
                int i8 = e.f4012b;
                int i9 = i7;
                while (true) {
                    if (i9 >= i8) {
                        break;
                    }
                    long j8 = (kVar.f4530c * e.f4012b) + i9;
                    if (j8 >= p6 && j8 >= j7) {
                        break loop2;
                    }
                    Object k6 = kVar.k(i9);
                    boolean z6 = z4;
                    Object obj2 = kVar.f4035f.get(i9 * 2);
                    if (k6 instanceof InterfaceC0585e) {
                        if (j8 < j7 && j8 >= p6) {
                            str = "receive";
                        } else if (j8 < p6 && j8 >= j7) {
                            str = "send";
                        } else {
                            str = "cont";
                        }
                    } else if (k6 instanceof u) {
                        str = "EB(" + k6 + ')';
                    } else if (!G5.i.a(k6, e.f4016f) && !G5.i.a(k6, e.f4017g)) {
                        if (k6 != null && !k6.equals(e.f4015e) && !k6.equals(e.f4019i) && !k6.equals(e.f4018h) && !k6.equals(e.f4020k) && !k6.equals(e.j) && !k6.equals(e.f4021l)) {
                            str = k6.toString();
                        }
                        i9++;
                        z4 = z6;
                    } else {
                        str = "resuming_sender";
                    }
                    if (obj2 != null) {
                        sb.append("(" + str + ',' + obj2 + "),");
                    } else {
                        sb.append(str + ',');
                    }
                    i9++;
                    z4 = z6;
                }
                z4 = z3;
                i7 = 0;
            }
            if (O5.h.n(sb) == ',') {
                G5.i.e("deleteCharAt(...)", sb.deleteCharAt(sb.length() - 1));
            }
            sb.append("]");
            return sb.toString();
        }
        throw new NoSuchElementException();
    }

    public final boolean u() {
        long j = f4002Q.get(this);
        if (j != 0 && j != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(long j, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f4530c < j && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4006a0;
                    U5.s sVar = (U5.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f4530c < kVar.f4530c) {
                        if (!kVar.i()) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, kVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != sVar) {
                                if (kVar.e()) {
                                    kVar.d();
                                }
                            }
                        }
                        if (sVar.e()) {
                            sVar.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            kVar = kVar2;
        }
    }

    public final Object w(Object obj, v5.e eVar) {
        C0587g c0587g = new C0587g(1, AbstractC0468h.a(eVar));
        c0587g.s();
        c0587g.resumeWith(J7.a(o()));
        Object r6 = c0587g.r();
        if (r6 == EnumC1877a.COROUTINE_SUSPENDED) {
            return r6;
        }
        return C1686n.f12852a;
    }

    public final void x(o0 o0Var, boolean z3) {
        Throwable o6;
        if (o0Var instanceof InterfaceC0585e) {
            v5.e eVar = (v5.e) o0Var;
            if (z3) {
                o6 = n();
            } else {
                o6 = o();
            }
            eVar.resumeWith(J7.a(o6));
            return;
        }
        if (o0Var instanceof b) {
            b bVar = (b) o0Var;
            C0587g c0587g = bVar.f3998L;
            G5.i.c(c0587g);
            bVar.f3998L = null;
            bVar.f3997H = e.f4021l;
            Throwable m6 = bVar.f3999M.m();
            if (m6 == null) {
                c0587g.resumeWith(Boolean.FALSE);
                return;
            } else {
                c0587g.resumeWith(J7.a(m6));
                return;
            }
        }
        throw new IllegalStateException(("Unexpected waiter: " + o0Var).toString());
    }

    public final boolean y(Object obj, Object obj2) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            C0587g c0587g = bVar.f3998L;
            G5.i.c(c0587g);
            bVar.f3998L = null;
            bVar.f3997H = obj2;
            Boolean bool = Boolean.TRUE;
            k kVar = e.f4011a;
            U3.f f2 = c0587g.f(bool, null);
            if (f2 == null) {
                return false;
            }
            c0587g.i(f2);
            return true;
        }
        if (obj instanceof InterfaceC0585e) {
            InterfaceC0585e interfaceC0585e = (InterfaceC0585e) obj;
            k kVar2 = e.f4011a;
            U3.f f6 = interfaceC0585e.f(obj2, null);
            if (f6 == null) {
                return false;
            }
            interfaceC0585e.i(f6);
            return true;
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }
}
