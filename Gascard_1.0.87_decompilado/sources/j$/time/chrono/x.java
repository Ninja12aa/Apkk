package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class x extends AbstractC1196d {

    /* renamed from: d, reason: collision with root package name */
    public static final j$.time.g f10567d = j$.time.g.b0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* renamed from: a, reason: collision with root package name */
    public final transient j$.time.g f10568a;

    /* renamed from: b, reason: collision with root package name */
    public final transient y f10569b;

    /* renamed from: c, reason: collision with root package name */
    public final transient int f10570c;

    @Override // j$.time.chrono.InterfaceC1194b
    public final InterfaceC1197e L(j$.time.k kVar) {
        return new C1199g(this, kVar);
    }

    public x(j$.time.g gVar) {
        if (gVar.X(f10567d)) {
            throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
        }
        y p6 = y.p(gVar);
        this.f10569b = p6;
        this.f10570c = (gVar.f10655a - p6.f10574b.f10655a) + 1;
        this.f10568a = gVar;
    }

    public x(y yVar, int i6, j$.time.g gVar) {
        if (gVar.X(f10567d)) {
            throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.f10569b = yVar;
        this.f10570c = i6;
        this.f10568a = gVar;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final l f() {
        return v.f10565c;
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final int hashCode() {
        v.f10565c.getClass();
        return this.f10568a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final m N() {
        return this.f10569b;
    }

    @Override // j$.time.chrono.InterfaceC1194b, j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.s(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    @Override // j$.time.temporal.TemporalAccessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        int i6;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.A(this);
        }
        if (!h(qVar)) {
            throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i7 = w.f10566a[aVar.ordinal()];
        if (i7 == 1) {
            return j$.time.temporal.u.f(1L, this.f10568a.Z());
        }
        if (i7 != 2) {
            if (i7 != 3) {
                return v.f10565c.y(aVar);
            }
            y yVar = this.f10569b;
            int i8 = yVar.f10574b.f10655a;
            return yVar.q() != null ? j$.time.temporal.u.f(1L, (r6.f10574b.f10655a - i8) + 1) : j$.time.temporal.u.f(1L, 999999999 - i8);
        }
        y q6 = this.f10569b.q();
        if (q6 != null) {
            j$.time.g gVar = q6.f10574b;
            if (gVar.f10655a == this.f10568a.f10655a) {
                i6 = gVar.V() - 1;
                if (this.f10570c == 1) {
                    i6 -= this.f10569b.f10574b.V() - 1;
                }
                return j$.time.temporal.u.f(1L, i6);
            }
        }
        i6 = this.f10568a.Y() ? 366 : 365;
        if (this.f10570c == 1) {
        }
        return j$.time.temporal.u.f(1L, i6);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            switch (w.f10566a[((j$.time.temporal.a) qVar).ordinal()]) {
                case 2:
                    if (this.f10570c == 1) {
                        return (this.f10568a.V() - this.f10569b.f10574b.V()) + 1;
                    }
                    return this.f10568a.V();
                case 3:
                    return this.f10570c;
                case 4:
                case 5:
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
                case 8:
                    return this.f10569b.f10573a;
                default:
                    return this.f10568a.i(qVar);
            }
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final x c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (i(aVar) == j) {
                return this;
            }
            int[] iArr = w.f10566a;
            int i6 = iArr[aVar.ordinal()];
            if (i6 == 3 || i6 == 8 || i6 == 9) {
                v vVar = v.f10565c;
                int a6 = vVar.y(aVar).a(j, aVar);
                int i7 = iArr[aVar.ordinal()];
                if (i7 == 3) {
                    return X(this.f10568a.m0(vVar.C(this.f10569b, a6)));
                }
                if (i7 == 8) {
                    return X(this.f10568a.m0(vVar.C(y.r(a6), this.f10570c)));
                }
                if (i7 == 9) {
                    return X(this.f10568a.m0(a6));
                }
            }
            return X(this.f10568a.c(j, qVar));
        }
        return (x) super.c(j, qVar);
    }

    public final x Y(j$.time.h hVar) {
        return (x) super.m(hVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(j$.time.g gVar) {
        return (x) super.m(gVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b m(j$.time.temporal.n nVar) {
        return (x) super.m(nVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b R(j$.time.temporal.p pVar) {
        return (x) super.R(pVar);
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b I(long j) {
        return X(this.f10568a.i0(j));
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b F(long j) {
        return X(this.f10568a.g0(j));
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b A(long j) {
        return X(this.f10568a.f0(j));
    }

    public final x P(long j, j$.time.temporal.b bVar) {
        return (x) super.d(j, (j$.time.temporal.s) bVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b d(long j, j$.time.temporal.s sVar) {
        return (x) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j, j$.time.temporal.s sVar) {
        return (x) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b a(long j, j$.time.temporal.s sVar) {
        return (x) super.a(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (x) super.a(j, sVar);
    }

    public final x X(j$.time.g gVar) {
        return gVar.equals(this.f10568a) ? this : new x(gVar);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final long K() {
        return this.f10568a.K();
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return this.f10568a.equals(((x) obj).f10568a);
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
