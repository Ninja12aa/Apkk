package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class x extends AbstractC0839d {

    /* renamed from: d, reason: collision with root package name */
    static final j$.time.h f13076d = j$.time.h.l0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* renamed from: a, reason: collision with root package name */
    private final transient j$.time.h f13077a;

    /* renamed from: b, reason: collision with root package name */
    private transient y f13078b;

    /* renamed from: c, reason: collision with root package name */
    private transient int f13079c;

    x(j$.time.h hVar) {
        if (hVar.g0(f13076d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        y r9 = y.r(hVar);
        this.f13078b = r9;
        this.f13079c = (hVar.f0() - r9.t().f0()) + 1;
        this.f13077a = hVar;
    }

    x(y yVar, int i9, j$.time.h hVar) {
        if (hVar.g0(f13076d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        this.f13078b = yVar;
        this.f13079c = i9;
        this.f13077a = hVar;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final l h() {
        return v.f13074d;
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final int hashCode() {
        v.f13074d.getClass();
        return this.f13077a.hashCode() ^ (-688086063);
    }

    public final y Y() {
        return this.f13078b;
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final m v() {
        return this.f13078b;
    }

    @Override // j$.time.chrono.InterfaceC0837b, j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).V();
        }
        return pVar != null && pVar.Y(this);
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
        int i9 = w.f13075a[aVar.ordinal()];
        j$.time.h hVar = this.f13077a;
        if (i9 == 1) {
            return j$.time.temporal.t.j(1L, hVar.i0());
        }
        y yVar = this.f13078b;
        if (i9 != 2) {
            if (i9 != 3) {
                return v.f13074d.W(aVar);
            }
            int f02 = yVar.t().f0();
            return yVar.u() != null ? j$.time.temporal.t.j(1L, (r0.t().f0() - f02) + 1) : j$.time.temporal.t.j(1L, 999999999 - f02);
        }
        y u6 = yVar.u();
        int c02 = (u6 == null || u6.t().f0() != hVar.f0()) ? hVar.h0() ? 366 : 365 : u6.t().c0() - 1;
        if (this.f13079c == 1) {
            c02 -= yVar.t().c0() - 1;
        }
        return j$.time.temporal.t.j(1L, c02);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i9 = w.f13075a[((j$.time.temporal.a) pVar).ordinal()];
        int i10 = this.f13079c;
        y yVar = this.f13078b;
        j$.time.h hVar = this.f13077a;
        switch (i9) {
            case 2:
                return i10 == 1 ? (hVar.c0() - yVar.t().c0()) + 1 : hVar.c0();
            case 3:
                return i10;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
            case 8:
                return yVar.q();
            default:
                return hVar.g(pVar);
        }
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final x b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (g(aVar) == j9) {
                return this;
            }
            int[] iArr = w.f13075a;
            int i9 = iArr[aVar.ordinal()];
            j$.time.h hVar = this.f13077a;
            if (i9 == 3 || i9 == 8 || i9 == 9) {
                v vVar = v.f13074d;
                int a2 = vVar.W(aVar).a(j9, aVar);
                int i10 = iArr[aVar.ordinal()];
                if (i10 == 3) {
                    return e0(hVar.y0(vVar.x(this.f13078b, a2)));
                }
                if (i10 == 8) {
                    return e0(hVar.y0(vVar.x(y.x(a2), this.f13079c)));
                }
                if (i10 == 9) {
                    return e0(hVar.y0(a2));
                }
            }
            return e0(hVar.b(j9, pVar));
        }
        return (x) super.b(j9, pVar);
    }

    public final x f0(j$.time.temporal.n nVar) {
        return (x) super.m(nVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(j$.time.h hVar) {
        return (x) super.m(hVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b m(j$.time.temporal.l lVar) {
        return (x) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final InterfaceC0837b O(j$.time.temporal.o oVar) {
        return (x) super.O(oVar);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final InterfaceC0840e L(j$.time.l lVar) {
        return C0842g.C(this, lVar);
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b V(long j9) {
        return e0(this.f13077a.t0(j9));
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b U(long j9) {
        return e0(this.f13077a.r0(j9));
    }

    @Override // j$.time.chrono.AbstractC0839d
    final InterfaceC0837b K(long j9) {
        return e0(this.f13077a.q0(j9));
    }

    public final x c0(long j9, ChronoUnit chronoUnit) {
        return (x) super.d(j9, (TemporalUnit) chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b d(long j9, TemporalUnit temporalUnit) {
        return (x) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.temporal.Temporal
    public final Temporal d(long j9, TemporalUnit temporalUnit) {
        return (x) super.d(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final InterfaceC0837b e(long j9, TemporalUnit temporalUnit) {
        return (x) super.e(j9, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b, j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return (x) super.e(j9, temporalUnit);
    }

    private x e0(j$.time.h hVar) {
        return hVar.equals(this.f13077a) ? this : new x(hVar);
    }

    @Override // j$.time.chrono.InterfaceC0837b
    public final long w() {
        return this.f13077a.w();
    }

    @Override // j$.time.chrono.AbstractC0839d, j$.time.chrono.InterfaceC0837b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return this.f13077a.equals(((x) obj).f13077a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 4, this);
    }
}
