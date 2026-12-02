package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class q extends AbstractC1196d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* renamed from: a, reason: collision with root package name */
    public final transient o f10557a;

    /* renamed from: b, reason: collision with root package name */
    public final transient int f10558b;

    /* renamed from: c, reason: collision with root package name */
    public final transient int f10559c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f10560d;

    @Override // j$.time.chrono.InterfaceC1194b
    public final InterfaceC1197e L(j$.time.k kVar) {
        return new C1199g(this, kVar);
    }

    public q(o oVar, int i6, int i7, int i8) {
        oVar.Z(i6, i7, i8);
        this.f10557a = oVar;
        this.f10558b = i6;
        this.f10559c = i7;
        this.f10560d = i8;
    }

    public q(o oVar, long j) {
        int i6 = (int) j;
        oVar.X();
        if (i6 < oVar.f10550e || i6 >= oVar.f10551f) {
            throw new RuntimeException("Hijrah date out of range");
        }
        int binarySearch = Arrays.binarySearch(oVar.f10549d, i6);
        binarySearch = binarySearch < 0 ? (-binarySearch) - 2 : binarySearch;
        int i7 = oVar.f10552g;
        int[] iArr = {(binarySearch + i7) / 12, ((i7 + binarySearch) % 12) + 1, (i6 - oVar.f10549d[binarySearch]) + 1};
        this.f10557a = oVar;
        this.f10558b = iArr[0];
        this.f10559c = iArr[1];
        this.f10560d = iArr[2];
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final l f() {
        return this.f10557a;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final m N() {
        return r.AH;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (h(qVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
                int i6 = p.f10556a[aVar.ordinal()];
                if (i6 == 1) {
                    return j$.time.temporal.u.f(1L, this.f10557a.a0(this.f10558b, this.f10559c));
                }
                if (i6 == 2) {
                    return j$.time.temporal.u.f(1L, this.f10557a.c0(this.f10558b, 12));
                }
                if (i6 == 3) {
                    return j$.time.temporal.u.f(1L, 5L);
                }
                return this.f10557a.y(aVar);
            }
            throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            switch (p.f10556a[((j$.time.temporal.a) qVar).ordinal()]) {
                case 1:
                    return this.f10560d;
                case 2:
                    return P();
                case 3:
                    return ((this.f10560d - 1) / 7) + 1;
                case 4:
                    return ((int) Math.floorMod(K() + 3, 7)) + 1;
                case 5:
                    return ((this.f10560d - 1) % 7) + 1;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return ((P() - 1) % 7) + 1;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return K();
                case 8:
                    return ((P() - 1) / 7) + 1;
                case 9:
                    return this.f10559c;
                case 10:
                    return ((this.f10558b * 12) + this.f10559c) - 1;
                case 11:
                    return this.f10558b;
                case 12:
                    return this.f10558b;
                case 13:
                    return this.f10558b <= 1 ? 0 : 1;
                default:
                    throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
            }
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final q c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            this.f10557a.y(aVar).b(j, aVar);
            int i6 = (int) j;
            switch (p.f10556a[aVar.ordinal()]) {
                case 1:
                    return Y(this.f10558b, this.f10559c, i6);
                case 2:
                    return A(Math.min(i6, this.f10557a.c0(this.f10558b, 12)) - P());
                case 3:
                    return A((j - i(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    return A(j - (((int) Math.floorMod(K() + 3, 7)) + 1));
                case 5:
                    return A(j - i(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return A(j - i(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new q(this.f10557a, j);
                case 8:
                    return A((j - i(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 9:
                    return Y(this.f10558b, i6, this.f10560d);
                case 10:
                    return F(j - (((this.f10558b * 12) + this.f10559c) - 1));
                case 11:
                    if (this.f10558b < 1) {
                        i6 = 1 - i6;
                    }
                    return Y(i6, this.f10559c, this.f10560d);
                case 12:
                    return Y(i6, this.f10559c, this.f10560d);
                case 13:
                    return Y(1 - this.f10558b, this.f10559c, this.f10560d);
                default:
                    throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
            }
        }
        return (q) super.c(j, qVar);
    }

    public final q Y(int i6, int i7, int i8) {
        int a02 = this.f10557a.a0(i6, i7);
        if (i8 > a02) {
            i8 = a02;
        }
        return new q(this.f10557a, i6, i7, i8);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(j$.time.g gVar) {
        return (q) super.m(gVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b m(j$.time.temporal.n nVar) {
        return (q) super.m(nVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b R(j$.time.temporal.p pVar) {
        return (q) super.R(pVar);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final long K() {
        return this.f10557a.Z(this.f10558b, this.f10559c, this.f10560d);
    }

    public final int P() {
        return this.f10557a.c0(this.f10558b, this.f10559c - 1) + this.f10560d;
    }

    @Override // j$.time.chrono.AbstractC1196d
    public final InterfaceC1194b I(long j) {
        if (j == 0) {
            return this;
        }
        int i6 = this.f10558b;
        int i7 = (int) j;
        int i8 = i6 + i7;
        if (((i7 ^ i8) & (i6 ^ i8)) >= 0) {
            return Y(i8, this.f10559c, this.f10560d);
        }
        throw new ArithmeticException("integer overflow");
    }

    @Override // j$.time.chrono.AbstractC1196d
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final q F(long j) {
        if (j == 0) {
            return this;
        }
        long j6 = (this.f10558b * 12) + (this.f10559c - 1) + j;
        o oVar = this.f10557a;
        long k6 = j$.com.android.tools.r8.a.k(j6, 12L);
        int i6 = oVar.f10552g;
        if (k6 >= i6 / 12 && k6 <= (((oVar.f10549d.length - 1) + i6) / 12) - 1) {
            return Y((int) k6, ((int) j$.com.android.tools.r8.a.l(j6, 12L)) + 1, this.f10560d);
        }
        throw new RuntimeException("Invalid Hijrah year: " + k6);
    }

    @Override // j$.time.chrono.AbstractC1196d
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final q A(long j) {
        return new q(this.f10557a, K() + j);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b d(long j, j$.time.temporal.s sVar) {
        return (q) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.temporal.m
    public final j$.time.temporal.m d(long j, j$.time.temporal.s sVar) {
        return (q) super.d(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final InterfaceC1194b a(long j, j$.time.temporal.s sVar) {
        return (q) super.a(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (q) super.a(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f10558b == qVar.f10558b && this.f10559c == qVar.f10559c && this.f10560d == qVar.f10560d && this.f10557a.equals(qVar.f10557a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC1196d, j$.time.chrono.InterfaceC1194b
    public final int hashCode() {
        int i6 = this.f10558b;
        int i7 = this.f10559c;
        int i8 = this.f10560d;
        this.f10557a.getClass();
        return (((i6 << 11) + (i7 << 6)) + i8) ^ ((i6 & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 6, this);
    }
}
