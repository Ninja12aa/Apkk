package k5;

import F4.p;
import H0.o;
import c5.C0753g;
import c5.C0754h;
import c5.InterfaceC0752f;
import h5.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10535b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f10536c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10537d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f10538e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10539f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final C0753g f10540a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h() {
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = 1;
        this.f10540a = new C0753g(1, this);
    }

    public final void a(c cVar) {
        Object b2;
        C0754h c0754h;
        while (true) {
            int andDecrement = f10539f.getAndDecrement(this);
            if (andDecrement <= 1) {
                p pVar = p.f1660a;
                C0754h c0754h2 = cVar.f10529S;
                d dVar = cVar.f10530T;
                if (andDecrement > 0) {
                    d.f10531g.set(dVar, null);
                    c0754h2.z(pVar, c0754h2.f6561U, new C0753g(0, new d5.c(2, dVar, cVar)));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10537d;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f10538e.getAndIncrement(this);
                f fVar = f.f10533S;
                long j = andIncrement / i.f10546f;
                while (true) {
                    b2 = h5.b.b(jVar, j, fVar);
                    if (!h5.b.e(b2)) {
                        s c6 = h5.b.c(b2);
                        while (true) {
                            s sVar = (s) atomicReferenceFieldUpdater.get(this);
                            c0754h = c0754h2;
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
                                    c0754h2 = c0754h;
                                }
                            }
                            if (sVar.e()) {
                                sVar.d();
                            }
                        }
                    } else {
                        c0754h = c0754h2;
                        break;
                    }
                    c0754h2 = c0754h;
                }
                j jVar2 = (j) h5.b.c(b2);
                int i5 = (int) (andIncrement % i.f10546f);
                AtomicReferenceArray atomicReferenceArray = jVar2.f10547e;
                while (!atomicReferenceArray.compareAndSet(i5, null, cVar)) {
                    if (atomicReferenceArray.get(i5) != null) {
                        o oVar = i.f10542b;
                        o oVar2 = i.f10543c;
                        while (!atomicReferenceArray.compareAndSet(i5, oVar, oVar2)) {
                            C0754h c0754h3 = c0754h;
                            if (atomicReferenceArray.get(i5) != oVar) {
                                break;
                            } else {
                                c0754h = c0754h3;
                            }
                        }
                        d.f10531g.set(dVar, null);
                        C0754h c0754h4 = c0754h;
                        c0754h4.z(pVar, c0754h4.f6561U, new C0753g(0, new d5.c(2, dVar, cVar)));
                        return;
                    }
                }
                cVar.a(jVar2, i5);
                return;
            }
        }
    }

    public final void b() {
        boolean z2;
        int i5;
        Object b2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10539f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z2 = true;
            if (andIncrement >= 1) {
                do {
                    i5 = atomicIntegerFieldUpdater.get(this);
                    if (i5 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10535b;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f10536c.getAndIncrement(this);
            long j = andIncrement2 / i.f10546f;
            g gVar = g.f10534S;
            while (true) {
                b2 = h5.b.b(jVar, j, gVar);
                if (!h5.b.e(b2)) {
                    s c6 = h5.b.c(b2);
                    while (true) {
                        s sVar = (s) atomicReferenceFieldUpdater.get(this);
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
            j jVar2 = (j) h5.b.c(b2);
            jVar2.a();
            boolean z6 = false;
            if (jVar2.f9951c <= j) {
                int i6 = (int) (andIncrement2 % i.f10546f);
                o oVar = i.f10542b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f10547e;
                Object andSet = atomicReferenceArray.getAndSet(i6, oVar);
                if (andSet == null) {
                    int i7 = i.f10541a;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i7) {
                            o oVar2 = i.f10542b;
                            o oVar3 = i.f10544d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i6, oVar2, oVar3)) {
                                    z6 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i6) != oVar2) {
                                    break;
                                }
                            }
                            z2 = true ^ z6;
                        } else if (atomicReferenceArray.get(i6) == i.f10543c) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                } else if (andSet != i.f10545e) {
                    if (!(andSet instanceof InterfaceC0752f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0752f interfaceC0752f = (InterfaceC0752f) andSet;
                    o b4 = interfaceC0752f.b(p.f1660a, this.f10540a);
                    if (b4 != null) {
                        interfaceC0752f.h(b4);
                    }
                }
            }
            z2 = false;
        } while (!z2);
    }
}
