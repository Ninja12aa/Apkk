package X5;

import P5.C0586f;
import P5.C0587g;
import P5.InterfaceC0585e;
import U5.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5213b = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5214c = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5215d = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5216e = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5217f = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final C0586f f5218a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public g() {
        i iVar = new i(0L, null, 2);
        this.head$volatile = iVar;
        this.tail$volatile = iVar;
        this._availablePermits$volatile = 1;
        this.f5218a = new C0586f(2, this);
    }

    public final void a(b bVar) {
        Object b6;
        i iVar;
        C0587g c0587g = bVar.f5207H;
        c cVar = bVar.f5208L;
        while (true) {
            int andDecrement = f5217f.getAndDecrement(this);
            if (andDecrement <= 1) {
                C1686n c1686n = C1686n.f12852a;
                if (andDecrement > 0) {
                    c.f5209g.set(cVar, null);
                    c0587g.A(c1686n, c0587g.f3750M, new C0586f(0, new I.g(cVar, bVar)));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5215d;
                i iVar2 = (i) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f5216e.getAndIncrement(this);
                e eVar = e.f5211b0;
                long j = andIncrement / h.f5224f;
                while (true) {
                    b6 = U5.b.b(iVar2, j, eVar);
                    if (!U5.b.e(b6)) {
                        s c6 = U5.b.c(b6);
                        while (true) {
                            s sVar = (s) atomicReferenceFieldUpdater.get(this);
                            iVar = iVar2;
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
                                    iVar2 = iVar;
                                }
                            }
                            if (sVar.e()) {
                                sVar.d();
                            }
                        }
                    } else {
                        break;
                    }
                    iVar2 = iVar;
                }
                i iVar3 = (i) U5.b.c(b6);
                AtomicReferenceArray atomicReferenceArray = iVar3.f5225e;
                int i6 = (int) (andIncrement % h.f5224f);
                while (!atomicReferenceArray.compareAndSet(i6, null, bVar)) {
                    if (atomicReferenceArray.get(i6) != null) {
                        U3.f fVar = h.f5220b;
                        U3.f fVar2 = h.f5221c;
                        while (!atomicReferenceArray.compareAndSet(i6, fVar, fVar2)) {
                            if (atomicReferenceArray.get(i6) != fVar) {
                                break;
                            }
                        }
                        c.f5209g.set(cVar, null);
                        c0587g.A(c1686n, c0587g.f3750M, new C0586f(0, new I.g(cVar, bVar)));
                        return;
                    }
                }
                bVar.a(iVar3, i6);
                return;
            }
        }
    }

    public final void b() {
        boolean z3;
        int i6;
        Object b6;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5217f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z3 = true;
            if (andIncrement < 1) {
                if (andIncrement < 0) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5213b;
                    i iVar = (i) atomicReferenceFieldUpdater.get(this);
                    long andIncrement2 = f5214c.getAndIncrement(this);
                    long j = andIncrement2 / h.f5224f;
                    f fVar = f.f5212b0;
                    while (true) {
                        b6 = U5.b.b(iVar, j, fVar);
                        if (!U5.b.e(b6)) {
                            s c6 = U5.b.c(b6);
                            while (true) {
                                s sVar = (s) atomicReferenceFieldUpdater.get(this);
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
                    i iVar2 = (i) U5.b.c(b6);
                    AtomicReferenceArray atomicReferenceArray = iVar2.f5225e;
                    iVar2.a();
                    boolean z4 = false;
                    if (iVar2.f4530c <= j) {
                        int i7 = (int) (andIncrement2 % h.f5224f);
                        Object andSet = atomicReferenceArray.getAndSet(i7, h.f5220b);
                        if (andSet == null) {
                            int i8 = h.f5219a;
                            int i9 = 0;
                            while (true) {
                                if (i9 < i8) {
                                    if (atomicReferenceArray.get(i7) == h.f5221c) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                } else {
                                    U3.f fVar2 = h.f5220b;
                                    U3.f fVar3 = h.f5222d;
                                    while (true) {
                                        if (atomicReferenceArray.compareAndSet(i7, fVar2, fVar3)) {
                                            z4 = true;
                                            break;
                                        } else if (atomicReferenceArray.get(i7) != fVar2) {
                                            break;
                                        }
                                    }
                                    z3 = true ^ z4;
                                }
                            }
                        } else if (andSet != h.f5223e) {
                            if (andSet instanceof InterfaceC0585e) {
                                InterfaceC0585e interfaceC0585e = (InterfaceC0585e) andSet;
                                U3.f f2 = interfaceC0585e.f(C1686n.f12852a, this.f5218a);
                                if (f2 != null) {
                                    interfaceC0585e.i(f2);
                                }
                            } else {
                                throw new IllegalStateException(("unexpected: " + andSet).toString());
                            }
                        }
                    }
                    z3 = false;
                } else {
                    return;
                }
            } else {
                do {
                    i6 = atomicIntegerFieldUpdater.get(this);
                    if (i6 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
        } while (!z3);
    }
}
