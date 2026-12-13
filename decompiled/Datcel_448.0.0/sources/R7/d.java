package R7;

import B2.v;
import I.RunnableC0054c;
import J5.B;
import Q7.I0;
import R2.r;
import S7.h;
import S7.i;
import S7.j;
import S7.p;
import c0.C0479Z;
import h.C0776a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import l0.AbstractActivityC0918A;
import x7.C1502k;

/* loaded from: classes.dex */
public final class d extends l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5848b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5849c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i9, Object obj, Object obj2) {
        super(1);
        this.f5847a = i9;
        this.f5848b = obj;
        this.f5849c = obj2;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        Object hVar;
        C1502k c1502k;
        C1502k c1502k2;
        switch (this.f5847a) {
            case 0:
                ((e) this.f5848b).f5850c.removeCallbacks((RunnableC0054c) this.f5849c);
                return C1502k.f17666a;
            case 1:
                C0776a result = (C0776a) obj;
                k.f(result, "result");
                int i9 = result.f12307a;
                if (i9 == -1) {
                    ((r) this.f5848b).Z().i(v.d(1), i9, result.f12308b);
                } else {
                    ((AbstractActivityC0918A) this.f5849c).finish();
                }
                return C1502k.f17666a;
            default:
                Throwable th = (Throwable) obj;
                ((p) this.f5848b).invoke(th);
                B b9 = (B) this.f5849c;
                ((S7.c) b9.f3832d).g(th, false);
                do {
                    S7.c cVar = (S7.c) b9.f3832d;
                    cVar.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = S7.c.f6310c;
                    long j9 = atomicLongFieldUpdater.get(cVar);
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = S7.c.f6309b;
                    long j10 = atomicLongFieldUpdater2.get(cVar);
                    boolean z8 = true;
                    if (cVar.q(j10, true)) {
                        hVar = new h(cVar.l());
                    } else {
                        long j11 = j10 & 1152921504606846975L;
                        i iVar = j.f6341a;
                        if (j9 >= j11) {
                            hVar = iVar;
                        } else {
                            Object obj2 = S7.e.f6330k;
                            S7.k kVar = (S7.k) S7.c.f6314t.get(cVar);
                            while (true) {
                                if (cVar.q(atomicLongFieldUpdater2.get(cVar), z8)) {
                                    hVar = new h(cVar.l());
                                } else {
                                    long andIncrement = atomicLongFieldUpdater.getAndIncrement(cVar);
                                    long j12 = S7.e.f6321b;
                                    i iVar2 = iVar;
                                    long j13 = andIncrement / j12;
                                    int i10 = (int) (andIncrement % j12);
                                    if (kVar.f7152c != j13) {
                                        S7.k k2 = cVar.k(j13, kVar);
                                        if (k2 == null) {
                                            continue;
                                            iVar = iVar2;
                                            z8 = true;
                                        } else {
                                            kVar = k2;
                                        }
                                    }
                                    Object z9 = cVar.z(kVar, i10, andIncrement, obj2);
                                    if (z9 == S7.e.m) {
                                        I0 i02 = obj2 instanceof I0 ? (I0) obj2 : null;
                                        if (i02 != null) {
                                            i02.a(kVar, i10);
                                        }
                                        cVar.B(andIncrement);
                                        kVar.i();
                                        hVar = iVar2;
                                    } else if (z9 == S7.e.f6332o) {
                                        if (andIncrement < cVar.o()) {
                                            kVar.a();
                                        }
                                        iVar = iVar2;
                                        z8 = true;
                                    } else {
                                        if (z9 == S7.e.f6331n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar.a();
                                        hVar = z9;
                                    }
                                }
                            }
                        }
                    }
                    c1502k = null;
                    if (hVar instanceof i) {
                        hVar = null;
                    }
                    c1502k2 = C1502k.f17666a;
                    if (hVar != null) {
                        ((C0479Z) hVar).f9593b.O(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        c1502k = c1502k2;
                    }
                } while (c1502k != null);
                return c1502k2;
        }
    }
}
