package S7;

import Q7.C0234m;
import Q7.E;
import Q7.I0;
import Q7.InterfaceC0233l;
import V7.v;
import a.AbstractC0345a;
import g0.InterfaceC0741n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6309b = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6310c = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6311d = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6312e = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6313f = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6314t = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6315u = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6316v = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6317w = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f6318a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i9) {
        this.f6318a = i9;
        if (i9 < 0) {
            throw new IllegalArgumentException(U4.e.g("Invalid channel capacity: ", i9, ", should be >=0").toString());
        }
        k kVar = e.f6320a;
        this.bufferEnd$volatile = i9 != 0 ? i9 != Integer.MAX_VALUE ? i9 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f6311d.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (t()) {
            kVar2 = e.f6320a;
            kotlin.jvm.internal.k.d(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this._closeCause$volatile = e.f6336s;
    }

    public static final k a(c cVar, long j9, k kVar) {
        Object a2;
        c cVar2;
        cVar.getClass();
        k kVar2 = e.f6320a;
        d dVar = d.f6319a;
        loop0: while (true) {
            a2 = V7.a.a(kVar, j9, dVar);
            if (!V7.a.d(a2)) {
                V7.t b9 = V7.a.b(a2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6313f;
                    V7.t tVar = (V7.t) atomicReferenceFieldUpdater.get(cVar);
                    if (tVar.f7152c >= b9.f7152c) {
                        break loop0;
                    }
                    if (!b9.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, tVar, b9)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != tVar) {
                            if (b9.f()) {
                                b9.e();
                            }
                        }
                    }
                    if (tVar.f()) {
                        tVar.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean d4 = V7.a.d(a2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6310c;
        if (d4) {
            cVar.r();
            if (kVar.f7152c * e.f6321b < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) V7.a.b(a2);
            long j10 = kVar3.f7152c;
            if (j10 <= j9) {
                return kVar3;
            }
            long j11 = e.f6321b * j10;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6309b;
                long j12 = atomicLongFieldUpdater2.get(cVar);
                long j13 = 1152921504606846975L & j12;
                if (j13 >= j11) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (atomicLongFieldUpdater2.compareAndSet(cVar2, j12, j13 + (((int) (j12 >> 60)) << 60))) {
                    break;
                }
                cVar = cVar2;
            }
            if (j10 * e.f6321b < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.a();
            }
        }
        return null;
    }

    public static final void c(c cVar, Object obj, C0234m c0234m) {
        cVar.getClass();
        c0234m.resumeWith(p8.a.e(cVar.n()));
    }

    public static final int e(c cVar, k kVar, int i9, Object obj, long j9, Object obj2, boolean z8) {
        cVar.getClass();
        kVar.n(i9, obj);
        if (z8) {
            return cVar.A(kVar, i9, obj, j9, obj2, z8);
        }
        Object l = kVar.l(i9);
        if (l == null) {
            if (cVar.f(j9)) {
                if (kVar.k(i9, null, e.f6323d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.k(i9, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof I0) {
            kVar.n(i9, null);
            if (cVar.x(l, obj)) {
                kVar.o(i9, e.f6328i);
                return 0;
            }
            v vVar = e.f6330k;
            if (kVar.f6343f.getAndSet((i9 * 2) + 1, vVar) == vVar) {
                return 5;
            }
            kVar.m(i9, true);
            return 5;
        }
        return cVar.A(kVar, i9, obj, j9, obj2, z8);
    }

    public static void p(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6312e;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean y(Object obj) {
        if (!(obj instanceof InterfaceC0233l)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC0233l interfaceC0233l = (InterfaceC0233l) obj;
        k kVar = e.f6320a;
        v c3 = interfaceC0233l.c(C1502k.f17666a, null);
        if (c3 == null) {
            return false;
        }
        interfaceC0233l.e(c3);
        return true;
    }

    public final int A(k kVar, int i9, Object obj, long j9, Object obj2, boolean z8) {
        while (true) {
            Object l = kVar.l(i9);
            if (l == null) {
                if (!f(j9) || z8) {
                    if (z8) {
                        if (kVar.k(i9, null, e.f6329j)) {
                            kVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.k(i9, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.k(i9, null, e.f6323d)) {
                    break;
                }
            } else {
                if (l != e.f6324e) {
                    v vVar = e.f6330k;
                    if (l == vVar) {
                        kVar.n(i9, null);
                        return 5;
                    }
                    if (l == e.f6327h) {
                        kVar.n(i9, null);
                        return 5;
                    }
                    if (l == e.l) {
                        kVar.n(i9, null);
                        r();
                        return 4;
                    }
                    kVar.n(i9, null);
                    if (l instanceof u) {
                        l = ((u) l).f6351a;
                    }
                    if (x(l, obj)) {
                        kVar.o(i9, e.f6328i);
                        return 0;
                    }
                    if (kVar.f6343f.getAndSet((i9 * 2) + 1, vVar) != vVar) {
                        kVar.m(i9, true);
                    }
                    return 5;
                }
                if (kVar.k(i9, l, e.f6323d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void B(long j9) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c cVar = this;
        if (cVar.t()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f6311d;
            if (atomicLongFieldUpdater.get(cVar) > j9) {
                break;
            } else {
                cVar = this;
            }
        }
        int i9 = e.f6322c;
        int i10 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6312e;
            if (i10 < i9) {
                long j10 = atomicLongFieldUpdater.get(cVar);
                if (j10 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j10 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i10++;
                }
            } else {
                while (true) {
                    long j11 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j11, (j11 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j12 = atomicLongFieldUpdater.get(cVar);
                    long j13 = atomicLongFieldUpdater2.get(cVar);
                    long j14 = j13 & 4611686018427387903L;
                    boolean z8 = (j13 & 4611686018427387904L) != 0;
                    if (j12 == j14 && j12 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (!z8) {
                        atomicLongFieldUpdater2.compareAndSet(this, j13, 4611686018427387904L + j14);
                    }
                    cVar = this;
                }
                while (true) {
                    long j15 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j15, j15 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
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
    @Override // S7.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(Object obj, InterfaceC1572f interfaceC1572f) {
        Object q4;
        A7.a aVar;
        Object obj2;
        c cVar;
        int i9;
        int i10;
        boolean z8;
        k kVar;
        c cVar2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6313f;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6309b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar2);
            long j9 = andIncrement & 1152921504606846975L;
            boolean q5 = cVar2.q(andIncrement, false);
            int i11 = e.f6321b;
            long j10 = i11;
            long j11 = j9 / j10;
            int i12 = (int) (j9 % j10);
            long j12 = kVar2.f7152c;
            C1502k c1502k = C1502k.f17666a;
            if (j12 != j11) {
                k a2 = a(cVar2, j11, kVar2);
                if (a2 != null) {
                    kVar2 = a2;
                } else if (q5) {
                    Object v9 = v(obj, interfaceC1572f);
                    if (v9 == A7.a.f168a) {
                        return v9;
                    }
                }
            }
            int e9 = e(cVar2, kVar2, i12, obj, j9, null, q5);
            if (e9 == 0) {
                kVar2.a();
                return c1502k;
            }
            if (e9 == 1) {
                break;
            }
            if (e9 != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6310c;
                if (e9 == 3) {
                    C0234m k2 = E.k(AbstractC0345a.m(interfaceC1572f));
                    Object obj3 = obj;
                    try {
                        int e10 = e(cVar2, kVar2, i12, obj3, j9, k2, false);
                        try {
                            if (e10 != 0) {
                                if (e10 == 1) {
                                    k2.resumeWith(c1502k);
                                } else if (e10 != 2) {
                                    if (e10 != 4) {
                                        String str = "unexpected";
                                        if (e10 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar2.a();
                                        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(cVar2);
                                            long j13 = andIncrement2 & 1152921504606846975L;
                                            boolean q9 = cVar2.q(andIncrement2, false);
                                            int i13 = e.f6321b;
                                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                            long j14 = i13;
                                            String str2 = str;
                                            long j15 = j13 / j14;
                                            int i14 = (int) (j13 % j14);
                                            AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater2;
                                            if (kVar3.f7152c != j15) {
                                                k a4 = a(cVar2, j15, kVar3);
                                                if (a4 != null) {
                                                    z8 = q9;
                                                    kVar = a4;
                                                    i9 = i13;
                                                    i10 = i14;
                                                } else {
                                                    if (q9) {
                                                        break;
                                                    }
                                                    atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                    str = str2;
                                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                                }
                                            } else {
                                                i9 = i13;
                                                i10 = i14;
                                                z8 = q9;
                                                kVar = kVar3;
                                            }
                                            int e11 = e(cVar2, kVar, i10, obj3, j13, k2, z8);
                                            Object obj4 = obj3;
                                            cVar = cVar2;
                                            k kVar4 = kVar;
                                            int i15 = i10;
                                            obj2 = obj4;
                                            if (e11 == 0) {
                                                kVar4.a();
                                                break;
                                            }
                                            if (e11 == 1) {
                                                break;
                                            }
                                            if (e11 != 2) {
                                                if (e11 == 3) {
                                                    throw new IllegalStateException(str2);
                                                }
                                                if (e11 != 4) {
                                                    if (e11 == 5) {
                                                        kVar4.a();
                                                    }
                                                    kVar3 = kVar4;
                                                    cVar2 = cVar;
                                                    atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                    str = str2;
                                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                                    obj3 = obj2;
                                                } else if (j13 < atomicLongFieldUpdater4.get(cVar)) {
                                                    kVar4.a();
                                                }
                                            } else if (z8) {
                                                kVar4.i();
                                            } else {
                                                k2.a(kVar4, i15 + i9);
                                            }
                                        }
                                    } else {
                                        obj2 = obj3;
                                        cVar = cVar2;
                                        if (j9 < atomicLongFieldUpdater2.get(cVar)) {
                                            kVar2.a();
                                        }
                                    }
                                    c(cVar, obj2, k2);
                                } else {
                                    k2.a(kVar2, i12 + i11);
                                }
                                q4 = k2.q();
                                aVar = A7.a.f168a;
                                if (q4 != aVar) {
                                    q4 = c1502k;
                                }
                                if (q4 != aVar) {
                                    return q4;
                                }
                            } else {
                                kVar2.a();
                            }
                            k2.resumeWith(c1502k);
                            q4 = k2.q();
                            aVar = A7.a.f168a;
                            if (q4 != aVar) {
                            }
                            if (q4 != aVar) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            k2.x();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else if (e9 == 4) {
                    if (j9 < atomicLongFieldUpdater2.get(cVar2)) {
                        kVar2.a();
                    }
                    Object v10 = v(obj, interfaceC1572f);
                    if (v10 == A7.a.f168a) {
                        return v10;
                    }
                } else if (e9 == 5) {
                    kVar2.a();
                }
            } else if (q5) {
                kVar2.i();
                Object v11 = v(obj, interfaceC1572f);
                if (v11 == A7.a.f168a) {
                    return v11;
                }
            }
        }
    }

    @Override // S7.s
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(cancellationException, true);
    }

    @Override // S7.t
    public Object d(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6309b;
        boolean z8 = false;
        long j9 = 1152921504606846975L;
        boolean z9 = q(atomicLongFieldUpdater.get(this), false) ? false : !f(r1 & 1152921504606846975L);
        i iVar = j.f6341a;
        if (z9) {
            return iVar;
        }
        InterfaceC0741n interfaceC0741n = e.f6329j;
        k kVar = (k) f6313f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & j9;
            boolean q4 = q(andIncrement, z8);
            int i9 = e.f6321b;
            long j11 = i9;
            long j12 = j10 / j11;
            int i10 = (int) (j10 % j11);
            if (kVar.f7152c != j12) {
                k a2 = a(this, j12, kVar);
                if (a2 != null) {
                    kVar = a2;
                } else {
                    if (q4) {
                        return new h(n());
                    }
                    z8 = false;
                    j9 = 1152921504606846975L;
                }
            }
            int e9 = e(this, kVar, i10, obj, j10, interfaceC0741n, q4);
            C1502k c1502k = C1502k.f17666a;
            if (e9 == 0) {
                kVar.a();
                return c1502k;
            }
            if (e9 == 1) {
                return c1502k;
            }
            if (e9 == 2) {
                if (q4) {
                    kVar.i();
                    return new h(n());
                }
                I0 i02 = interfaceC0741n instanceof I0 ? (I0) interfaceC0741n : null;
                if (i02 != null) {
                    i02.a(kVar, i10 + i9);
                }
                kVar.i();
                return iVar;
            }
            if (e9 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (e9 == 4) {
                if (j10 < f6310c.get(this)) {
                    kVar.a();
                }
                return new h(n());
            }
            if (e9 == 5) {
                kVar.a();
            }
            z8 = false;
            j9 = 1152921504606846975L;
        }
    }

    public final boolean f(long j9) {
        return j9 < f6311d.get(this) || j9 < f6310c.get(this) + ((long) this.f6318a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[LOOP:2: B:17:0x003c->B:39:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[LOOP:3: B:22:0x006e->B:30:?, LOOP_LABEL: LOOP:3: B:22:0x006e->B:30:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[LOOP:5: B:40:0x004c->B:48:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Throwable th, boolean z8) {
        c cVar;
        v vVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z9;
        long j9;
        long j10;
        long j11;
        Object obj;
        long j12;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6309b;
        if (z8) {
            do {
                j13 = atomicLongFieldUpdater.get(this);
                if (((int) (j13 >> 60)) == 0) {
                    k kVar = e.f6320a;
                    cVar = this;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j13, (j13 & 1152921504606846975L) + (1 << 60)));
            vVar = e.f6336s;
            while (true) {
                atomicReferenceFieldUpdater = f6316v;
                if (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, th)) {
                    z9 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != vVar) {
                    z9 = false;
                    break;
                }
            }
            if (z8) {
                do {
                    j9 = atomicLongFieldUpdater.get(this);
                    int i9 = (int) (j9 >> 60);
                    if (i9 == 0) {
                        j10 = j9 & 1152921504606846975L;
                        j11 = 2;
                    } else {
                        if (i9 != 1) {
                            break;
                        }
                        j10 = j9 & 1152921504606846975L;
                        j11 = 3;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(cVar, j9, (j11 << 60) + j10));
            } else {
                do {
                    j12 = atomicLongFieldUpdater.get(this);
                } while (!atomicLongFieldUpdater.compareAndSet(cVar, j12, (3 << 60) + (j12 & 1152921504606846975L)));
            }
            r();
            if (z9) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6317w;
                    obj = atomicReferenceFieldUpdater2.get(this);
                    v vVar2 = obj == null ? e.f6334q : e.f6335r;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, vVar2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != obj) {
                            break;
                        }
                    }
                }
                if (obj != null) {
                    kotlin.jvm.internal.v.b(1, obj);
                    ((I7.l) obj).invoke(l());
                    return z9;
                }
            }
            return z9;
        }
        cVar = this;
        vVar = e.f6336s;
        while (true) {
            atomicReferenceFieldUpdater = f6316v;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, th)) {
            }
        }
        if (z8) {
        }
        r();
        if (z9) {
        }
        return z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (S7.k) ((V7.d) V7.d.f7121b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k h(long j9) {
        Object obj;
        long j10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = f6315u.get(this);
        k kVar = (k) f6313f.get(this);
        if (kVar.f7152c > ((k) obj2).f7152c) {
            obj2 = kVar;
        }
        k kVar2 = (k) f6314t.get(this);
        if (kVar2.f7152c > ((k) obj2).f7152c) {
            obj2 = kVar2;
        }
        V7.d dVar = (V7.d) obj2;
        loop0: while (true) {
            dVar.getClass();
            Object obj3 = V7.d.f7120a.get(dVar);
            v vVar = V7.a.f7113b;
            obj = null;
            if (obj3 == vVar) {
                break;
            }
            V7.d dVar2 = (V7.d) obj3;
            if (dVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = V7.d.f7120a;
                    if (atomicReferenceFieldUpdater.compareAndSet(dVar, null, vVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(dVar) == null);
            } else {
                dVar = dVar2;
            }
        }
        k kVar3 = (k) dVar;
        if (s()) {
            k kVar4 = kVar3;
            loop2: do {
                int i9 = e.f6321b - 1;
                while (true) {
                    if (-1 >= i9) {
                        break;
                    }
                    j10 = (kVar4.f7152c * e.f6321b) + i9;
                    if (j10 < f6310c.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object l = kVar4.l(i9);
                        if (l != null && l != e.f6324e) {
                            if (l == e.f6323d) {
                                break loop2;
                            }
                        } else {
                            if (kVar4.k(i9, l, e.l)) {
                                kVar4.i();
                                break;
                            }
                        }
                    }
                    i9--;
                }
            } while (kVar4 != null);
            j10 = -1;
            if (j10 != -1) {
                i(j10);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((V7.d) V7.d.f7121b.get(kVar5))) {
            for (int i10 = e.f6321b - 1; -1 < i10; i10--) {
                if ((kVar5.f7152c * e.f6321b) + i10 < j9) {
                    break loop5;
                }
                while (true) {
                    Object l8 = kVar5.l(i10);
                    if (l8 != null && l8 != e.f6324e) {
                        if (!(l8 instanceof u)) {
                            if (!(l8 instanceof I0)) {
                                break;
                            }
                            if (kVar5.k(i10, l8, e.l)) {
                                obj = V7.a.e(obj, l8);
                                kVar5.m(i10, true);
                                break;
                            }
                        } else {
                            if (kVar5.k(i10, l8, e.l)) {
                                obj = V7.a.e(obj, ((u) l8).f6351a);
                                kVar5.m(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.k(i10, l8, e.l)) {
                            kVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                w((I0) obj, true);
                return kVar3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                w((I0) arrayList.get(size), true);
            }
        }
        return kVar3;
    }

    public final void i(long j9) {
        k kVar = (k) f6314t.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6310c;
            long j10 = atomicLongFieldUpdater.get(this);
            if (j9 < Math.max(this.f6318a + j10, f6311d.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j10, 1 + j10)) {
                long j11 = e.f6321b;
                long j12 = j10 / j11;
                int i9 = (int) (j10 % j11);
                if (kVar.f7152c != j12) {
                    k k2 = k(j12, kVar);
                    if (k2 != null) {
                        kVar = k2;
                    }
                }
                k kVar2 = kVar;
                if (z(kVar2, i9, j10, null) != e.f6332o) {
                    kVar2.a();
                } else if (j10 < o()) {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    public final void j() {
        Object a2;
        if (t()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6315u;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f6311d.getAndIncrement(this);
            long j9 = andIncrement / e.f6321b;
            if (o() <= andIncrement) {
                if (kVar.f7152c < j9 && kVar.c() != null) {
                    u(j9, kVar);
                }
                p(this);
                return;
            }
            if (kVar.f7152c != j9) {
                d dVar = d.f6319a;
                while (true) {
                    a2 = V7.a.a(kVar, j9, dVar);
                    if (!V7.a.d(a2)) {
                        V7.t b9 = V7.a.b(a2);
                        while (true) {
                            V7.t tVar = (V7.t) atomicReferenceFieldUpdater.get(this);
                            if (tVar.f7152c >= b9.f7152c) {
                                break;
                            }
                            if (!b9.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, tVar, b9)) {
                                if (atomicReferenceFieldUpdater.get(this) != tVar) {
                                    if (b9.f()) {
                                        b9.e();
                                    }
                                }
                            }
                            if (tVar.f()) {
                                tVar.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (V7.a.d(a2)) {
                    r();
                    u(j9, kVar);
                    p(this);
                } else {
                    k kVar3 = (k) V7.a.b(a2);
                    long j10 = kVar3.f7152c;
                    if (j10 > j9) {
                        long j11 = j10 * e.f6321b;
                        if (f6311d.compareAndSet(this, 1 + andIncrement, j11)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f6312e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j11 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            p(this);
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
            int i9 = (int) (andIncrement % e.f6321b);
            Object l = kVar.l(i9);
            boolean z8 = l instanceof I0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6310c;
            if (!z8 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.k(i9, l, e.f6326g)) {
                while (true) {
                    Object l8 = kVar.l(i9);
                    if (!(l8 instanceof I0)) {
                        if (l8 != e.f6329j) {
                            if (l8 != null) {
                                if (l8 == e.f6323d || l8 == e.f6327h || l8 == e.f6328i || l8 == e.f6330k || l8 == e.l) {
                                    break loop0;
                                }
                                if (l8 != e.f6325f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + l8).toString());
                                }
                            } else if (kVar.k(i9, l8, e.f6324e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (kVar.k(i9, l8, new u((I0) l8))) {
                            break loop0;
                        }
                    } else if (kVar.k(i9, l8, e.f6326g)) {
                        if (y(l8)) {
                            kVar.o(i9, e.f6323d);
                            break;
                        } else {
                            kVar.o(i9, e.f6329j);
                            kVar.i();
                        }
                    }
                }
            } else if (y(l)) {
                kVar.o(i9, e.f6323d);
                break;
            } else {
                kVar.o(i9, e.f6329j);
                kVar.i();
                p(this);
            }
        }
        p(this);
    }

    public final k k(long j9, k kVar) {
        Object a2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        k kVar2 = e.f6320a;
        d dVar = d.f6319a;
        loop0: while (true) {
            a2 = V7.a.a(kVar, j9, dVar);
            if (!V7.a.d(a2)) {
                V7.t b9 = V7.a.b(a2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6314t;
                    V7.t tVar = (V7.t) atomicReferenceFieldUpdater.get(this);
                    if (tVar.f7152c >= b9.f7152c) {
                        break loop0;
                    }
                    if (!b9.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, tVar, b9)) {
                        if (atomicReferenceFieldUpdater.get(this) != tVar) {
                            if (b9.f()) {
                                b9.e();
                            }
                        }
                    }
                    if (tVar.f()) {
                        tVar.e();
                    }
                }
            } else {
                break;
            }
        }
        if (V7.a.d(a2)) {
            r();
            if (kVar.f7152c * e.f6321b < o()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) V7.a.b(a2);
            boolean t5 = t();
            long j11 = kVar3.f7152c;
            if (!t5 && j9 <= f6311d.get(this) / e.f6321b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6315u;
                    V7.t tVar2 = (V7.t) atomicReferenceFieldUpdater2.get(this);
                    if (tVar2.f7152c >= j11 || !kVar3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, tVar2, kVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != tVar2) {
                            if (kVar3.f()) {
                                kVar3.e();
                            }
                        }
                    }
                    if (tVar2.f()) {
                        tVar2.e();
                    }
                }
            }
            if (j11 <= j9) {
                return kVar3;
            }
            long j12 = j11 * e.f6321b;
            do {
                atomicLongFieldUpdater = f6310c;
                j10 = atomicLongFieldUpdater.get(this);
                if (j10 >= j12) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j12));
            if (j11 * e.f6321b < o()) {
                kVar3.a();
            }
        }
        return null;
    }

    public final Throwable l() {
        return (Throwable) f6316v.get(this);
    }

    public final Throwable m() {
        Throwable l = l();
        return l == null ? new l("Channel was closed") : l;
    }

    public final Throwable n() {
        Throwable l = l();
        return l == null ? new m("Channel was closed") : l;
    }

    public final long o() {
        return f6309b.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (S7.k) ((V7.d) V7.d.f7121b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(long j9, boolean z8) {
        int i9 = (int) (j9 >> 60);
        if (i9 != 0 && i9 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6310c;
            if (i9 == 2) {
                h(1152921504606846975L & j9);
                if (z8) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6314t;
                        k kVar = (k) atomicReferenceFieldUpdater.get(this);
                        long j10 = atomicLongFieldUpdater.get(this);
                        if (o() <= j10) {
                            break;
                        }
                        long j11 = e.f6321b;
                        long j12 = j10 / j11;
                        if (kVar.f7152c != j12 && (kVar = k(j12, kVar)) == null) {
                            if (((k) atomicReferenceFieldUpdater.get(this)).f7152c < j12) {
                                break;
                            }
                        } else {
                            kVar.a();
                            int i10 = (int) (j10 % j11);
                            while (true) {
                                Object l = kVar.l(i10);
                                if (l == null || l == e.f6324e) {
                                    if (kVar.k(i10, l, e.f6327h)) {
                                        j();
                                        break;
                                    }
                                } else {
                                    if (l == e.f6323d) {
                                        break;
                                    }
                                    if (l != e.f6329j) {
                                        if (l != e.l) {
                                            if (l != e.f6328i) {
                                                if (l != e.f6327h) {
                                                    if (l == e.f6326g) {
                                                        break;
                                                    }
                                                    if (l != e.f6325f && j10 == atomicLongFieldUpdater.get(this)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            f6310c.compareAndSet(this, j10, j10 + 1);
                        }
                    }
                }
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException(h.e.i(i9, "unexpected close status: ").toString());
                }
                k h9 = h(1152921504606846975L & j9);
                Object obj = null;
                loop0: do {
                    int i11 = e.f6321b - 1;
                    while (true) {
                        if (-1 >= i11) {
                            break;
                        }
                        long j13 = (h9.f7152c * e.f6321b) + i11;
                        while (true) {
                            Object l8 = h9.l(i11);
                            if (l8 == e.f6328i) {
                                break loop0;
                            }
                            if (l8 == e.f6323d) {
                                if (j13 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (h9.k(i11, l8, e.l)) {
                                    h9.n(i11, null);
                                    h9.i();
                                    break;
                                }
                            } else if (l8 != e.f6324e && l8 != null) {
                                if (!(l8 instanceof I0) && !(l8 instanceof u)) {
                                    v vVar = e.f6326g;
                                    if (l8 == vVar || l8 == e.f6325f) {
                                        break loop0;
                                    }
                                    if (l8 != vVar) {
                                        break;
                                    }
                                } else {
                                    if (j13 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    I0 i02 = l8 instanceof u ? ((u) l8).f6351a : (I0) l8;
                                    if (h9.k(i11, l8, e.l)) {
                                        obj = V7.a.e(obj, i02);
                                        h9.n(i11, null);
                                        h9.i();
                                        break;
                                    }
                                }
                            } else if (h9.k(i11, l8, e.l)) {
                                h9.i();
                                break;
                            }
                        }
                        i11--;
                    }
                } while (h9 != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            w((I0) arrayList.get(size), false);
                        }
                    } else {
                        w((I0) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean r() {
        return q(f6309b.get(this), false);
    }

    public boolean s() {
        return false;
    }

    public final boolean t() {
        long j9 = f6311d.get(this);
        return j9 == 0 || j9 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01aa, code lost:
    
        r16 = r7;
        r3 = (S7.k) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b3, code lost:
    
        if (r3 != null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        boolean z8;
        String obj;
        StringBuilder sb = new StringBuilder();
        int i9 = (int) (f6309b.get(this) >> 60);
        if (i9 == 2) {
            sb.append("closed,");
        } else if (i9 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f6318a + ',');
        sb.append("data=[");
        int i10 = 0;
        boolean z9 = true;
        List K8 = y7.h.K(f6314t.get(this), f6313f.get(this), f6315u.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : K8) {
            if (((k) obj2) != e.f6320a) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j9 = ((k) next).f7152c;
            do {
                Object next2 = it.next();
                long j10 = ((k) next2).f7152c;
                if (j9 > j10) {
                    next = next2;
                    j9 = j10;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j11 = f6310c.get(this);
        long o8 = o();
        loop2: while (true) {
            int i11 = e.f6321b;
            int i12 = i10;
            while (true) {
                if (i12 >= i11) {
                    break;
                }
                long j12 = (kVar.f7152c * e.f6321b) + i12;
                if (j12 >= o8 && j12 >= j11) {
                    break loop2;
                }
                Object l = kVar.l(i12);
                boolean z10 = z9;
                Object obj3 = kVar.f6343f.get(i12 * 2);
                if (l instanceof InterfaceC0233l) {
                    obj = (j12 >= j11 || j12 < o8) ? (j12 >= o8 || j12 < j11) ? "cont" : "send" : "receive";
                } else if (l instanceof u) {
                    obj = "EB(" + l + ')';
                } else if (kotlin.jvm.internal.k.a(l, e.f6325f) ? z10 : kotlin.jvm.internal.k.a(l, e.f6326g)) {
                    obj = "resuming_sender";
                } else if (l == null ? z10 : l.equals(e.f6324e) ? z10 : kotlin.jvm.internal.k.a(l, e.f6328i) ? z10 : kotlin.jvm.internal.k.a(l, e.f6327h) ? z10 : kotlin.jvm.internal.k.a(l, e.f6330k) ? z10 : kotlin.jvm.internal.k.a(l, e.f6329j) ? z10 : kotlin.jvm.internal.k.a(l, e.l)) {
                    i12++;
                    z9 = z10;
                } else {
                    obj = l.toString();
                }
                if (obj3 != null) {
                    sb.append("(" + obj + ',' + obj3 + "),");
                } else {
                    sb.append(obj + ',');
                }
                i12++;
                z9 = z10;
            }
            z9 = z8;
            i10 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(P7.h.G(sb)) == ',') {
            kotlin.jvm.internal.k.e(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(long j9, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f7152c < j9 && (kVar3 = (k) kVar.c()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.d() || (kVar2 = (k) kVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6315u;
                    V7.t tVar = (V7.t) atomicReferenceFieldUpdater.get(this);
                    if (tVar.f7152c >= kVar.f7152c) {
                        return;
                    }
                    if (!kVar.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, tVar, kVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != tVar) {
                            if (kVar.f()) {
                                kVar.e();
                            }
                        }
                    }
                    if (tVar.f()) {
                        tVar.e();
                        return;
                    }
                    return;
                }
            }
            kVar = kVar2;
        }
    }

    public final Object v(Object obj, InterfaceC1572f interfaceC1572f) {
        C0234m c0234m = new C0234m(1, AbstractC0345a.m(interfaceC1572f));
        c0234m.r();
        c0234m.resumeWith(p8.a.e(n()));
        Object q4 = c0234m.q();
        return q4 == A7.a.f168a ? q4 : C1502k.f17666a;
    }

    public final void w(I0 i02, boolean z8) {
        if (i02 instanceof InterfaceC0233l) {
            ((InterfaceC1572f) i02).resumeWith(p8.a.e(z8 ? m() : n()));
            return;
        }
        if (!(i02 instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + i02).toString());
        }
        b bVar = (b) i02;
        C0234m c0234m = bVar.f6307b;
        kotlin.jvm.internal.k.c(c0234m);
        bVar.f6307b = null;
        bVar.f6306a = e.l;
        Throwable l = bVar.f6308c.l();
        if (l == null) {
            c0234m.resumeWith(Boolean.FALSE);
        } else {
            c0234m.resumeWith(p8.a.e(l));
        }
    }

    public final boolean x(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof InterfaceC0233l)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0233l interfaceC0233l = (InterfaceC0233l) obj;
            k kVar = e.f6320a;
            v c3 = interfaceC0233l.c(obj2, null);
            if (c3 == null) {
                return false;
            }
            interfaceC0233l.e(c3);
            return true;
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        b bVar = (b) obj;
        C0234m c0234m = bVar.f6307b;
        kotlin.jvm.internal.k.c(c0234m);
        bVar.f6307b = null;
        bVar.f6306a = obj2;
        Boolean bool = Boolean.TRUE;
        bVar.f6308c.getClass();
        k kVar2 = e.f6320a;
        v c9 = c0234m.c(bool, null);
        if (c9 == null) {
            return false;
        }
        c0234m.e(c9);
        return true;
    }

    public final Object z(k kVar, int i9, long j9, Object obj) {
        Object l = kVar.l(i9);
        AtomicReferenceArray atomicReferenceArray = kVar.f6343f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6309b;
        if (l == null) {
            if (j9 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f6331n;
                }
                if (kVar.k(i9, l, obj)) {
                    j();
                    return e.m;
                }
            }
        } else if (l == e.f6323d && kVar.k(i9, l, e.f6328i)) {
            j();
            Object obj2 = atomicReferenceArray.get(i9 * 2);
            kVar.n(i9, null);
            return obj2;
        }
        while (true) {
            Object l8 = kVar.l(i9);
            if (l8 == null || l8 == e.f6324e) {
                if (j9 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.k(i9, l8, e.f6327h)) {
                        j();
                        return e.f6332o;
                    }
                } else {
                    if (obj == null) {
                        return e.f6331n;
                    }
                    if (kVar.k(i9, l8, obj)) {
                        j();
                        return e.m;
                    }
                }
            } else if (l8 != e.f6323d) {
                v vVar = e.f6329j;
                if (l8 == vVar) {
                    return e.f6332o;
                }
                if (l8 == e.f6327h) {
                    return e.f6332o;
                }
                if (l8 == e.l) {
                    j();
                    return e.f6332o;
                }
                if (l8 != e.f6326g && kVar.k(i9, l8, e.f6325f)) {
                    boolean z8 = l8 instanceof u;
                    if (z8) {
                        l8 = ((u) l8).f6351a;
                    }
                    if (y(l8)) {
                        kVar.o(i9, e.f6328i);
                        j();
                        Object obj3 = atomicReferenceArray.get(i9 * 2);
                        kVar.n(i9, null);
                        return obj3;
                    }
                    kVar.o(i9, vVar);
                    kVar.i();
                    if (z8) {
                        j();
                    }
                    return e.f6332o;
                }
            } else if (kVar.k(i9, l8, e.f6328i)) {
                j();
                Object obj4 = atomicReferenceArray.get(i9 * 2);
                kVar.n(i9, null);
                return obj4;
            }
        }
    }
}
