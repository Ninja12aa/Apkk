package R5;

import B.AbstractC0025m0;
import P5.o0;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends c {

    /* renamed from: d0, reason: collision with root package name */
    public final a f4036d0;

    public n(int i6, a aVar) {
        super(i6);
        this.f4036d0 = aVar;
        if (aVar != a.SUSPEND) {
            if (i6 >= 1) {
            } else {
                throw new IllegalArgumentException(AbstractC0025m0.k("Buffered channel capacity must be at least 1, but ", i6, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + G5.q.a(c.class).b() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(Object obj, boolean z3) {
        o0 o0Var;
        a aVar = this.f4036d0;
        a aVar2 = a.DROP_LATEST;
        C1686n c1686n = C1686n.f12852a;
        if (aVar == aVar2) {
            Object g6 = super.g(obj);
            if ((g6 instanceof i) && !(g6 instanceof h)) {
                return c1686n;
            }
            return g6;
        }
        U3.p pVar = e.f4014d;
        k kVar = (k) c.f4004Y.get(this);
        while (true) {
            long andIncrement = c.f4000L.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r6 = r(andIncrement, false);
            int i6 = e.f4012b;
            long j6 = i6;
            long j7 = j / j6;
            int i7 = (int) (j % j6);
            if (kVar.f4530c != j7) {
                k a6 = c.a(this, j7, kVar);
                if (a6 == null) {
                    if (r6) {
                        return new h(o());
                    }
                } else {
                    kVar = a6;
                }
            }
            int d6 = c.d(this, kVar, i7, obj, j, pVar, r6);
            if (d6 != 0) {
                if (d6 == 1) {
                    break;
                }
                if (d6 != 2) {
                    if (d6 != 3) {
                        if (d6 != 4) {
                            if (d6 == 5) {
                                kVar.a();
                            }
                        } else {
                            if (j < c.f4001M.get(this)) {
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
                    j((kVar.f4530c * j6) + i7);
                }
            } else {
                kVar.a();
                return c1686n;
            }
        }
    }

    @Override // R5.c, R5.t
    public final Object g(Object obj) {
        return D(obj, false);
    }

    @Override // R5.c, R5.t
    public final Object h(Object obj, v5.e eVar) {
        if (!(D(obj, true) instanceof h)) {
            return C1686n.f12852a;
        }
        throw o();
    }

    @Override // R5.c
    public final boolean t() {
        if (this.f4036d0 == a.DROP_OLDEST) {
            return true;
        }
        return false;
    }
}
