package j$.time.chrono;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class d0 extends d {
    private static final long serialVersionUID = 1300372329181994526L;

    /* renamed from: a, reason: collision with root package name */
    public final transient j$.time.g f12142a;

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final e x(j$.time.j jVar) {
        return new g(this, jVar);
    }

    public d0(j$.time.g gVar) {
        Objects.requireNonNull(gVar, "isoDate");
        this.f12142a = gVar;
    }

    @Override // j$.time.chrono.b
    public final m a() {
        return b0.f12139c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        b0.f12139c.getClass();
        return this.f12142a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.d
    public final n C() {
        return I() >= 1 ? e0.ROC : e0.BEFORE_ROC;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        long j6;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.i(this);
        }
        if (j$.com.android.tools.r8.a.p(this, qVar)) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = c0.f12141a[aVar.ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                return this.f12142a.j(qVar);
            }
            if (i6 != 4) {
                return b0.f12139c.i(aVar);
            }
            j$.time.temporal.u uVar = j$.time.temporal.a.YEAR.f12290b;
            if (I() <= 0) {
                j6 = (-uVar.f12315a) + 1912;
            } else {
                j6 = uVar.f12318d - 1911;
            }
            return j$.time.temporal.u.e(1L, j6);
        }
        throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = c0.f12141a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 4) {
                int I = I();
                if (I < 1) {
                    I = 1 - I;
                }
                return I;
            }
            if (i6 == 5) {
                return ((I() * 12) + this.f12142a.f12254b) - 1;
            }
            if (i6 == 6) {
                return I();
            }
            if (i6 != 7) {
                return this.f12142a.v(qVar);
            }
            return I() < 1 ? 0 : 1;
        }
        return qVar.k(this);
    }

    public final int I() {
        return this.f12142a.f12253a - 1911;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d0 c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (v(aVar) == j6) {
                return this;
            }
            int[] iArr = c0.f12141a;
            int i6 = iArr[aVar.ordinal()];
            if (i6 != 4) {
                if (i6 == 5) {
                    b0.f12139c.i(aVar).b(j6, aVar);
                    long I = I() * 12;
                    return K(this.f12142a.N(j6 - ((I + r10.f12254b) - 1)));
                }
                if (i6 != 6) {
                }
            }
            int a7 = b0.f12139c.i(aVar).a(j6, aVar);
            int i7 = iArr[aVar.ordinal()];
            if (i7 == 4) {
                return K(this.f12142a.T(I() >= 1 ? a7 + 1911 : 1912 - a7));
            }
            if (i7 == 6) {
                return K(this.f12142a.T(a7 + 1911));
            }
            if (i7 == 7) {
                return K(this.f12142a.T(1912 - I()));
            }
            return K(this.f12142a.c(j6, qVar));
        }
        return (d0) super.c(j6, qVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: H */
    public final b i(j$.time.temporal.o oVar) {
        return (d0) super.i(oVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return (d0) super.i(gVar);
    }

    @Override // j$.time.chrono.d
    public final b G(long j6) {
        return K(this.f12142a.O(j6));
    }

    @Override // j$.time.chrono.d
    public final b F(long j6) {
        return K(this.f12142a.N(j6));
    }

    @Override // j$.time.chrono.d
    public final b E(long j6) {
        return K(this.f12142a.M(j6));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b d(long j6, j$.time.temporal.s sVar) {
        return (d0) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j6, j$.time.temporal.s sVar) {
        return (d0) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: D */
    public final b r(long j6, j$.time.temporal.s sVar) {
        return (d0) super.r(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return (d0) super.r(j6, bVar);
    }

    public final d0 K(j$.time.g gVar) {
        return gVar.equals(this.f12142a) ? this : new d0(gVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final long w() {
        return this.f12142a.w();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            return this.f12142a.equals(((d0) obj).f12142a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 7, this);
    }
}
