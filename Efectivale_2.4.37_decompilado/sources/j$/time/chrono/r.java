package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class r extends d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* renamed from: a, reason: collision with root package name */
    public final transient p f12176a;

    /* renamed from: b, reason: collision with root package name */
    public final transient int f12177b;

    /* renamed from: c, reason: collision with root package name */
    public final transient int f12178c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f12179d;

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final e x(j$.time.j jVar) {
        return new g(this, jVar);
    }

    public r(p pVar, int i6, int i7, int i8) {
        pVar.k(i6, i7, i8);
        this.f12176a = pVar;
        this.f12177b = i6;
        this.f12178c = i7;
        this.f12179d = i8;
    }

    public r(p pVar, long j6) {
        int i6 = (int) j6;
        pVar.i();
        if (i6 < pVar.f12168e || i6 >= pVar.f12169f) {
            throw new RuntimeException("Hijrah date out of range");
        }
        int binarySearch = Arrays.binarySearch(pVar.f12167d, i6);
        binarySearch = binarySearch < 0 ? (-binarySearch) - 2 : binarySearch;
        int i7 = pVar.f12170g;
        int[] iArr = {(binarySearch + i7) / 12, ((i7 + binarySearch) % 12) + 1, (i6 - pVar.f12167d[binarySearch]) + 1};
        this.f12176a = pVar;
        this.f12177b = iArr[0];
        this.f12178c = iArr[1];
        this.f12179d = iArr[2];
    }

    @Override // j$.time.chrono.b
    public final m a() {
        return this.f12176a;
    }

    @Override // j$.time.chrono.d
    public final n C() {
        return s.AH;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.i(this);
        }
        if (j$.com.android.tools.r8.a.p(this, qVar)) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = q.f12175a[aVar.ordinal()];
            if (i6 == 1) {
                return j$.time.temporal.u.e(1L, this.f12176a.n(this.f12177b, this.f12178c));
            }
            if (i6 == 2) {
                return j$.time.temporal.u.e(1L, this.f12176a.B(this.f12177b, 12));
            }
            if (i6 == 3) {
                return j$.time.temporal.u.e(1L, 5L);
            }
            return this.f12176a.v(aVar);
        }
        throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            switch (q.f12175a[((j$.time.temporal.a) qVar).ordinal()]) {
                case 1:
                    return this.f12179d;
                case 2:
                    return I();
                case 3:
                    return ((this.f12179d - 1) / 7) + 1;
                case 4:
                    return ((int) j$.com.android.tools.r8.a.D(w() + 3, 7)) + 1;
                case 5:
                    return ((this.f12179d - 1) % 7) + 1;
                case 6:
                    return ((I() - 1) % 7) + 1;
                case 7:
                    return w();
                case 8:
                    return ((I() - 1) / 7) + 1;
                case 9:
                    return this.f12178c;
                case 10:
                    return ((this.f12177b * 12) + this.f12178c) - 1;
                case 11:
                    return this.f12177b;
                case 12:
                    return this.f12177b;
                case 13:
                    return this.f12177b <= 1 ? 0 : 1;
                default:
                    throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
            }
        }
        return qVar.k(this);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final r c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            this.f12176a.v(aVar).b(j6, aVar);
            int i6 = (int) j6;
            switch (q.f12175a[aVar.ordinal()]) {
                case 1:
                    return L(this.f12177b, this.f12178c, i6);
                case 2:
                    return E(Math.min(i6, this.f12176a.B(this.f12177b, 12)) - I());
                case 3:
                    return E((j6 - v(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    return E(j6 - (((int) j$.com.android.tools.r8.a.D(w() + 3, 7)) + 1));
                case 5:
                    return E(j6 - v(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 6:
                    return E(j6 - v(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 7:
                    return new r(this.f12176a, j6);
                case 8:
                    return E((j6 - v(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 9:
                    return L(this.f12177b, i6, this.f12179d);
                case 10:
                    return F(j6 - (((this.f12177b * 12) + this.f12178c) - 1));
                case 11:
                    if (this.f12177b < 1) {
                        i6 = 1 - i6;
                    }
                    return L(i6, this.f12178c, this.f12179d);
                case 12:
                    return L(i6, this.f12178c, this.f12179d);
                case 13:
                    return L(1 - this.f12177b, this.f12178c, this.f12179d);
                default:
                    throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
            }
        }
        return (r) super.c(j6, qVar);
    }

    public final r L(int i6, int i7, int i8) {
        int n6 = this.f12176a.n(i6, i7);
        if (i8 > n6) {
            i8 = n6;
        }
        return new r(this.f12176a, i6, i7, i8);
    }

    @Override // j$.time.chrono.d
    /* renamed from: H */
    public final b i(j$.time.temporal.o oVar) {
        return (r) super.i(oVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m i(j$.time.g gVar) {
        return (r) super.i(gVar);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final long w() {
        return this.f12176a.k(this.f12177b, this.f12178c, this.f12179d);
    }

    public final int I() {
        return this.f12176a.B(this.f12177b, this.f12178c - 1) + this.f12179d;
    }

    @Override // j$.time.chrono.d
    public final b G(long j6) {
        if (j6 == 0) {
            return this;
        }
        long j7 = this.f12177b + ((int) j6);
        int i6 = (int) j7;
        if (j7 == i6) {
            return L(i6, this.f12178c, this.f12179d);
        }
        throw new ArithmeticException();
    }

    @Override // j$.time.chrono.d
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final r F(long j6) {
        if (j6 == 0) {
            return this;
        }
        long j7 = (this.f12177b * 12) + (this.f12178c - 1) + j6;
        p pVar = this.f12176a;
        long E = j$.com.android.tools.r8.a.E(j7, 12L);
        int i6 = pVar.f12170g;
        if (E >= i6 / 12 && E <= (((pVar.f12167d.length - 1) + i6) / 12) - 1) {
            return L((int) E, ((int) j$.com.android.tools.r8.a.D(j7, 12L)) + 1, this.f12179d);
        }
        throw new RuntimeException("Invalid Hijrah year: " + E);
    }

    @Override // j$.time.chrono.d
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final r E(long j6) {
        return new r(this.f12176a, w() + j6);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b d(long j6, j$.time.temporal.s sVar) {
        return (r) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j6, j$.time.temporal.s sVar) {
        return (r) super.d(j6, sVar);
    }

    @Override // j$.time.chrono.d
    /* renamed from: D */
    public final b r(long j6, j$.time.temporal.s sVar) {
        return (r) super.r(j6, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return (r) super.r(j6, bVar);
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f12177b == rVar.f12177b && this.f12178c == rVar.f12178c && this.f12179d == rVar.f12179d && this.f12176a.equals(rVar.f12176a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        int i6 = this.f12177b;
        int i7 = this.f12178c;
        int i8 = this.f12179d;
        this.f12176a.getClass();
        return (((i6 << 11) + (i7 << 6)) + i8) ^ ((i6 & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 6, this);
    }
}
