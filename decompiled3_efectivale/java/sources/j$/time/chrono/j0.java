package j$.time.chrono;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes2.dex */
public final class j0 extends d {
    private static final long serialVersionUID = -8722293800195731463L;

    /* renamed from: a, reason: collision with root package name */
    public final transient j$.time.g f12155a;

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final e x(j$.time.j jVar) {
        return new g(this, jVar);
    }

    public j0(j$.time.g gVar) {
        Objects.requireNonNull(gVar, "isoDate");
        this.f12155a = gVar;
    }

    @Override // j$.time.chrono.b
    public final m a() {
        return h0.f12152c;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        h0.f12152c.getClass();
        return this.f12155a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.d
    public final n C() {
        return I() >= 1 ? k0.BE : k0.BEFORE_BE;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        long j6;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.i(this);
        }
        if (j$.com.android.tools.r8.a.p(this, qVar)) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = i0.f12154a[aVar.ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                return this.f12155a.j(qVar);
            }
            if (i6 != 4) {
                return h0.f12152c.i(aVar);
            }
            j$.time.temporal.u uVar = j$.time.temporal.a.YEAR.f12287b;
            if (I() <= 0) {
                j6 = (-(uVar.f12312a + 543)) + 1;
            } else {
                j6 = 543 + uVar.f12315d;
            }
            return j$.time.temporal.u.e(1L, j6);
        }
        throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = i0.f12154a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 4) {
                int I = I();
                if (I < 1) {
                    I = 1 - I;
                }
                return I;
            }
            if (i6 == 5) {
                return ((I() * 12) + this.f12155a.f12251b) - 1;
            }
            if (i6 == 6) {
                return I();
            }
            if (i6 != 7) {
                return this.f12155a.v(qVar);
            }
            return I() < 1 ? 0 : 1;
        }
        return qVar.k(this);
    }

    public final int I() {
        return this.f12155a.f12250a + 543;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r2 != 7) goto L20;
     */
    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j0 c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (v(aVar) == j6) {
                return this;
            }
            int[] iArr = i0.f12154a;
            int i6 = iArr[aVar.ordinal()];
            if (i6 != 4) {
                if (i6 == 5) {
                    h0.f12152c.i(aVar).b(j6, aVar);
                    long I = I() * 12;
                    return K(this.f12155a.N(j6 - ((I + r10.f12251b) - 1)));
                }
                if (i6 != 6) {
                }
            }
            int a7 = h0.f12152c.i(aVar).a(j6, aVar);
            int i7 = iArr[aVar.ordinal()];
            if (i7 == 4) {
                j$.time.g gVar = this.f12155a;
                if (I() < 1) {
                    a7 = 1 - a7;
                }
                return K(gVar.T(a7 - 543));
            }
            if (i7 == 6) {
                return K(this.f12155a.T(a7 - 543));
            }
            if (i7 == 7) {
                return K(this.f12155a.T((-542) - I()));
            }
            return K(this.f12155a.c(j6, qVar));
        }
        return (j0) super.c(j6, qVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: H */
    public final b i(j$.time.temporal.o oVar) {
        return (j0) super.i(oVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return (j0) super.i(gVar);
    }

    @Override // j$.time.chrono.d
    public final b G(long j6) {
        return K(this.f12155a.O(j6));
    }

    @Override // j$.time.chrono.d
    public final b F(long j6) {
        return K(this.f12155a.N(j6));
    }

    @Override // j$.time.chrono.d
    public final b E(long j6) {
        return K(this.f12155a.M(j6));
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b d(long j6, j$.time.temporal.s sVar) {
        return (j0) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j6, j$.time.temporal.s sVar) {
        return (j0) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: D */
    public final b r(long j6, j$.time.temporal.s sVar) {
        return (j0) super.r(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return (j0) super.r(j6, bVar);
    }

    public final j0 K(j$.time.g gVar) {
        return gVar.equals(this.f12155a) ? this : new j0(gVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final long w() {
        return this.f12155a.w();
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            return this.f12155a.equals(((j0) obj).f12155a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 8, this);
    }
}
