package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class y extends d {

    /* renamed from: d, reason: collision with root package name */
    public static final j$.time.g f12186d = j$.time.g.J(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* renamed from: a, reason: collision with root package name */
    public final transient j$.time.g f12187a;

    /* renamed from: b, reason: collision with root package name */
    public final transient z f12188b;

    /* renamed from: c, reason: collision with root package name */
    public final transient int f12189c;

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final e x(j$.time.j jVar) {
        return new g(this, jVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        if (r6.w() < r0.w()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r6.B(r0) < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y(j$.time.g gVar) {
        boolean z6;
        j$.time.g gVar2 = f12186d;
        if (j$.time.b.b(gVar2)) {
            gVar.getClass();
        }
        if (z6) {
            throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
        }
        z m6 = z.m(gVar);
        this.f12188b = m6;
        this.f12189c = (gVar.f12253a - m6.f12193b.f12253a) + 1;
        this.f12187a = gVar;
    }

    @Override // j$.time.chrono.b
    public final m a() {
        return w.f12184c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        w.f12184c.getClass();
        return this.f12187a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.d
    public final n C() {
        return this.f12188b;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.h(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    @Override // j$.time.chrono.d, j$.time.temporal.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        int i6;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.i(this);
        }
        if (!e(qVar)) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i7 = x.f12185a[aVar.ordinal()];
        if (i7 == 1) {
            return j$.time.temporal.u.e(1L, this.f12187a.I());
        }
        if (i7 != 2) {
            if (i7 != 3) {
                return w.f12184c.i(aVar);
            }
            z zVar = this.f12188b;
            int i8 = zVar.f12193b.f12253a;
            return zVar.p() != null ? j$.time.temporal.u.e(1L, (r6.f12193b.f12253a - i8) + 1) : j$.time.temporal.u.e(1L, 999999999 - i8);
        }
        z p6 = this.f12188b.p();
        if (p6 != null) {
            j$.time.g gVar = p6.f12193b;
            if (gVar.f12253a == this.f12187a.f12253a) {
                i6 = gVar.G() - 1;
                if (this.f12189c == 1) {
                    i6 -= this.f12188b.f12193b.G() - 1;
                }
                return j$.time.temporal.u.e(1L, i6);
            }
        }
        i6 = this.f12187a.H() ? 366 : 365;
        if (this.f12189c == 1) {
        }
        return j$.time.temporal.u.e(1L, i6);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            switch (x.f12185a[((j$.time.temporal.a) qVar).ordinal()]) {
                case 2:
                    if (this.f12189c == 1) {
                        return (this.f12187a.G() - this.f12188b.f12193b.G()) + 1;
                    }
                    return this.f12187a.G();
                case 3:
                    return this.f12189c;
                case 4:
                case 5:
                case 6:
                case 7:
                    throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
                case 8:
                    return this.f12188b.f12192a;
                default:
                    return this.f12187a.v(qVar);
            }
        }
        return qVar.k(this);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final y c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (v(aVar) == j6) {
                return this;
            }
            int[] iArr = x.f12185a;
            int i6 = iArr[aVar.ordinal()];
            if (i6 == 3 || i6 == 8 || i6 == 9) {
                int a7 = w.f12184c.i(aVar).a(j6, aVar);
                int i7 = iArr[aVar.ordinal()];
                if (i7 == 3) {
                    return K(this.f12188b, a7);
                }
                if (i7 == 8) {
                    return K(z.s(a7), this.f12189c);
                }
                if (i7 == 9) {
                    return J(this.f12187a.T(a7));
                }
            }
            return J(this.f12187a.c(j6, qVar));
        }
        return (y) super.c(j6, qVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: H */
    public final b i(j$.time.temporal.o oVar) {
        return (y) super.i(oVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return (y) super.i(gVar);
    }

    public final y K(z zVar, int i6) {
        w.f12184c.getClass();
        if (zVar == null) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int i7 = zVar.f12193b.f12253a;
        int i8 = (i7 + i6) - 1;
        if (i6 != 1 && (i8 < -999999999 || i8 > 999999999 || i8 < i7 || zVar != z.m(j$.time.g.J(i8, 1, 1)))) {
            throw new RuntimeException("Invalid yearOfEra value");
        }
        return J(this.f12187a.T(i8));
    }

    @Override // j$.time.chrono.d
    public final b G(long j6) {
        return J(this.f12187a.O(j6));
    }

    @Override // j$.time.chrono.d
    public final b F(long j6) {
        return J(this.f12187a.N(j6));
    }

    @Override // j$.time.chrono.d
    public final b E(long j6) {
        return J(this.f12187a.M(j6));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b d(long j6, j$.time.temporal.s sVar) {
        return (y) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j6, j$.time.temporal.s sVar) {
        return (y) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: D */
    public final b r(long j6, j$.time.temporal.s sVar) {
        return (y) super.r(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return (y) super.r(j6, bVar);
    }

    public final y J(j$.time.g gVar) {
        return gVar.equals(this.f12187a) ? this : new y(gVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final long w() {
        return this.f12187a.w();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.f12187a.equals(((y) obj).f12187a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 4, this);
    }
}
