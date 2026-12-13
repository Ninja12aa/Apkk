package j$.time.chrono;

import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class C extends AbstractC0839d {
    private static final long serialVersionUID = 1300372329181994526L;

    /* renamed from: a, reason: collision with root package name */
    private final transient j$.time.h f13030a;

    C(j$.time.h hVar) {
        Objects.requireNonNull(hVar, "isoDate");
        this.f13030a = hVar;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final l h() {
        return A.f13028d;
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final int hashCode() {
        A.f13028d.getClass();
        return this.f13030a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final m v() {
        return Y() >= 1 ? D.ROC : D.BEFORE_ROC;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        if (!f(pVar)) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i9 = B.f13029a[aVar.ordinal()];
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            return this.f13030a.l(pVar);
        }
        if (i9 != 4) {
            return A.f13028d.W(aVar);
        }
        j$.time.temporal.t C8 = j$.time.temporal.a.YEAR.C();
        return j$.time.temporal.t.j(1L, Y() <= 0 ? (-C8.e()) + 1912 : C8.d() - 1911);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = B.f13029a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 4) {
                int Y3 = Y();
                if (Y3 < 1) {
                    Y3 = 1 - Y3;
                }
                return Y3;
            }
            j$.time.h hVar = this.f13030a;
            if (i9 == 5) {
                return ((Y() * 12) + hVar.d0()) - 1;
            }
            if (i9 == 6) {
                return Y();
            }
            if (i9 != 7) {
                return hVar.g(pVar);
            }
            return Y() < 1 ? 0 : 1;
        }
        return pVar.s(this);
    }

    private int Y() {
        return this.f13030a.f0() - 1911;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (g(aVar) == j9) {
                return this;
            }
            int[] iArr = B.f13029a;
            int i9 = iArr[aVar.ordinal()];
            j$.time.h hVar = this.f13030a;
            if (i9 != 4) {
                if (i9 == 5) {
                    A.f13028d.W(aVar).b(j9, aVar);
                    return d0(hVar.r0(j9 - (((Y() * 12) + hVar.d0()) - 1)));
                }
                if (i9 != 6) {
                }
            }
            int a2 = A.f13028d.W(aVar).a(j9, aVar);
            int i10 = iArr[aVar.ordinal()];
            if (i10 == 4) {
                return d0(hVar.y0(Y() >= 1 ? a2 + 1911 : 1912 - a2));
            }
            if (i10 == 6) {
                return d0(hVar.y0(a2 + 1911));
            }
            if (i10 == 7) {
                return d0(hVar.y0(1912 - Y()));
            }
            return d0(hVar.b(j9, pVar));
        }
        return (C) super.b(j9, pVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(j$.time.h hVar) {
        return (C) super.m(hVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b m(j$.time.temporal.l lVar) {
        return (C) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b O(j$.time.temporal.o oVar) {
        return (C) super.O(oVar);
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b V(long j9) {
        return d0(this.f13030a.t0(j9));
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b U(long j9) {
        return d0(this.f13030a.r0(j9));
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b K(long j9) {
        return d0(this.f13030a.q0(j9));
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b d(long j9, TemporalUnit temporalUnit) {
        return (C) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    public final Temporal d(long j9, TemporalUnit temporalUnit) {
        return (C) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b e(long j9, TemporalUnit temporalUnit) {
        return (C) super.e(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return (C) super.e(j9, temporalUnit);
    }

    private C d0(j$.time.h hVar) {
        return hVar.equals(this.f13030a) ? this : new C(hVar);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final long w() {
        return this.f13030a.w();
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C) {
            return this.f13030a.equals(((C) obj).f13030a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 7, this);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final InterfaceC0840e L(j$.time.l lVar) {
        return C0842g.C(this, lVar);
    }
}
