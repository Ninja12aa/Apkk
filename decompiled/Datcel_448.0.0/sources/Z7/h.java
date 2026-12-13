package Z7;

import Q7.C0234m;
import Q7.InterfaceC0233l;
import S7.p;
import V7.t;
import V7.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8236b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8237c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8238d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f8239e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f8240f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final p f8241a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h() {
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = 1;
        this.f8241a = new p(this, 1);
    }

    public final void a(c cVar) {
        Object a2;
        C0234m c0234m;
        while (true) {
            int andDecrement = f8240f.getAndDecrement(this);
            if (andDecrement <= 1) {
                C1502k c1502k = C1502k.f17666a;
                C0234m c0234m2 = cVar.f8230a;
                d dVar = cVar.f8231b;
                if (andDecrement > 0) {
                    d.f8232g.set(dVar, null);
                    c0234m2.y(c1502k, new b(dVar, cVar, 0));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8238d;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f8239e.getAndIncrement(this);
                f fVar = f.f8234a;
                long j9 = andIncrement / i.f8247f;
                while (true) {
                    a2 = V7.a.a(jVar, j9, fVar);
                    if (!V7.a.d(a2)) {
                        t b9 = V7.a.b(a2);
                        while (true) {
                            t tVar = (t) atomicReferenceFieldUpdater.get(this);
                            c0234m = c0234m2;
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
                                    c0234m2 = c0234m;
                                }
                            }
                            if (tVar.f()) {
                                tVar.e();
                            }
                        }
                    } else {
                        c0234m = c0234m2;
                        break;
                    }
                    c0234m2 = c0234m;
                }
                j jVar2 = (j) V7.a.b(a2);
                int i9 = (int) (andIncrement % i.f8247f);
                AtomicReferenceArray atomicReferenceArray = jVar2.f8248e;
                while (!atomicReferenceArray.compareAndSet(i9, null, cVar)) {
                    if (atomicReferenceArray.get(i9) != null) {
                        v vVar = i.f8243b;
                        v vVar2 = i.f8244c;
                        while (!atomicReferenceArray.compareAndSet(i9, vVar, vVar2)) {
                            C0234m c0234m3 = c0234m;
                            if (atomicReferenceArray.get(i9) != vVar) {
                                break;
                            } else {
                                c0234m = c0234m3;
                            }
                        }
                        d.f8232g.set(dVar, null);
                        c0234m.y(c1502k, new b(dVar, cVar, 0));
                        return;
                    }
                }
                cVar.a(jVar2, i9);
                return;
            }
        }
    }

    public final void b() {
        boolean z8;
        int i9;
        Object a2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8240f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z8 = true;
            if (andIncrement >= 1) {
                do {
                    i9 = atomicIntegerFieldUpdater.get(this);
                    if (i9 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8236b;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f8237c.getAndIncrement(this);
            long j9 = andIncrement2 / i.f8247f;
            g gVar = g.f8235a;
            while (true) {
                a2 = V7.a.a(jVar, j9, gVar);
                if (!V7.a.d(a2)) {
                    t b9 = V7.a.b(a2);
                    while (true) {
                        t tVar = (t) atomicReferenceFieldUpdater.get(this);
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
            j jVar2 = (j) V7.a.b(a2);
            jVar2.a();
            boolean z9 = false;
            if (jVar2.f7152c <= j9) {
                int i10 = (int) (andIncrement2 % i.f8247f);
                v vVar = i.f8243b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f8248e;
                Object andSet = atomicReferenceArray.getAndSet(i10, vVar);
                if (andSet == null) {
                    int i11 = i.f8242a;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11) {
                            v vVar2 = i.f8243b;
                            v vVar3 = i.f8245d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i10, vVar2, vVar3)) {
                                    z9 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i10) != vVar2) {
                                    break;
                                }
                            }
                            z8 = true ^ z9;
                        } else if (atomicReferenceArray.get(i10) == i.f8244c) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                } else if (andSet != i.f8246e) {
                    if (!(andSet instanceof InterfaceC0233l)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0233l interfaceC0233l = (InterfaceC0233l) andSet;
                    v c3 = interfaceC0233l.c(C1502k.f17666a, this.f8241a);
                    if (c3 != null) {
                        interfaceC0233l.e(c3);
                    }
                }
            }
            z8 = false;
        } while (!z8);
    }
}
