package S7;

import Q7.C0234m;
import Q7.E;
import Q7.I0;
import V7.v;
import a.AbstractC0345a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class b implements I0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f6306a = e.f6333p;

    /* renamed from: b, reason: collision with root package name */
    public C0234m f6307b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f6308c;

    public b(c cVar) {
        this.f6308c = cVar;
    }

    @Override // Q7.I0
    public final void a(V7.t tVar, int i9) {
        C0234m c0234m = this.f6307b;
        if (c0234m != null) {
            c0234m.a(tVar, i9);
        }
    }

    public final Object b(T7.f fVar) {
        k kVar;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f6314t;
        c cVar = this.f6308c;
        k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar);
        while (true) {
            cVar.getClass();
            if (cVar.q(c.f6309b.get(cVar), true)) {
                this.f6306a = e.l;
                Throwable l = cVar.l();
                if (l == null) {
                    return Boolean.FALSE;
                }
                int i9 = V7.u.f7153a;
                throw l;
            }
            long andIncrement = c.f6310c.getAndIncrement(cVar);
            long j9 = e.f6321b;
            long j10 = andIncrement / j9;
            int i10 = (int) (andIncrement % j9);
            if (kVar2.f7152c != j10) {
                kVar = cVar.k(j10, kVar2);
                if (kVar == null) {
                    continue;
                }
            } else {
                kVar = kVar2;
            }
            Object z8 = cVar.z(kVar, i10, andIncrement, null);
            v vVar = e.m;
            if (z8 == vVar) {
                throw new IllegalStateException("unreachable");
            }
            v vVar2 = e.f6332o;
            if (z8 != vVar2) {
                if (z8 != e.f6331n) {
                    kVar.a();
                    this.f6306a = z8;
                    return Boolean.TRUE;
                }
                c cVar2 = this.f6308c;
                C0234m k2 = E.k(AbstractC0345a.m(fVar));
                try {
                    this.f6307b = k2;
                    Object z9 = cVar2.z(kVar, i10, andIncrement, this);
                    if (z9 == vVar) {
                        a(kVar, i10);
                    } else {
                        if (z9 == vVar2) {
                            if (andIncrement < cVar2.o()) {
                                kVar.a();
                            }
                            k kVar3 = (k) c.f6314t.get(cVar2);
                            while (true) {
                                if (cVar2.q(c.f6309b.get(cVar2), true)) {
                                    C0234m c0234m = this.f6307b;
                                    kotlin.jvm.internal.k.c(c0234m);
                                    this.f6307b = null;
                                    this.f6306a = e.l;
                                    Throwable l8 = cVar.l();
                                    if (l8 == null) {
                                        c0234m.resumeWith(Boolean.FALSE);
                                    } else {
                                        c0234m.resumeWith(p8.a.e(l8));
                                    }
                                } else {
                                    long andIncrement2 = c.f6310c.getAndIncrement(cVar2);
                                    long j11 = e.f6321b;
                                    long j12 = andIncrement2 / j11;
                                    int i11 = (int) (andIncrement2 % j11);
                                    if (kVar3.f7152c != j12) {
                                        k k8 = cVar2.k(j12, kVar3);
                                        if (k8 != null) {
                                            kVar3 = k8;
                                        }
                                    }
                                    Object z10 = cVar2.z(kVar3, i11, andIncrement2, this);
                                    if (z10 == e.m) {
                                        a(kVar3, i11);
                                        break;
                                    }
                                    if (z10 == e.f6332o) {
                                        if (andIncrement2 < cVar2.o()) {
                                            kVar3.a();
                                        }
                                    } else {
                                        if (z10 == e.f6331n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar3.a();
                                        this.f6306a = z10;
                                        this.f6307b = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        } else {
                            kVar.a();
                            this.f6306a = z9;
                            this.f6307b = null;
                            bool = Boolean.TRUE;
                        }
                        k2.y(bool, null);
                    }
                    Object q4 = k2.q();
                    A7.a aVar = A7.a.f168a;
                    return q4;
                } catch (Throwable th) {
                    k2.x();
                    throw th;
                }
            }
            if (andIncrement < cVar.o()) {
                kVar.a();
            }
            kVar2 = kVar;
        }
    }
}
