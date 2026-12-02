package j$.time;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import j$.time.chrono.InterfaceC1194b;
import j$.time.chrono.InterfaceC1197e;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class g implements j$.time.temporal.m, j$.time.temporal.n, InterfaceC1194b, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f10653d = b0(-999999999, 1, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final g f10654e = b0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* renamed from: a, reason: collision with root package name */
    public final int f10655a;

    /* renamed from: b, reason: collision with root package name */
    public final short f10656b;

    /* renamed from: c, reason: collision with root package name */
    public final short f10657c;

    static {
        b0(1970, 1, 1);
    }

    public static g b0(int i6, int i7, int i8) {
        j$.time.temporal.a.YEAR.X(i6);
        j$.time.temporal.a.MONTH_OF_YEAR.X(i7);
        j$.time.temporal.a.DAY_OF_MONTH.X(i8);
        return A(i6, i7, i8);
    }

    public static g d0(int i6, int i7) {
        long j = i6;
        j$.time.temporal.a.YEAR.X(j);
        j$.time.temporal.a.DAY_OF_YEAR.X(i7);
        j$.time.chrono.s.f10562c.getClass();
        boolean X6 = j$.time.chrono.s.X(j);
        if (i7 == 366 && !X6) {
            throw new RuntimeException("Invalid date 'DayOfYear 366' as '" + i6 + "' is not a leap year");
        }
        m I4 = m.I(((i7 - 1) / 31) + 1);
        if (i7 > (I4.A(X6) + I4.s(X6)) - 1) {
            I4 = m.f10671a[((((int) 1) + 12) + I4.ordinal()) % 12];
        }
        return new g(i6, I4.getValue(), (i7 - I4.s(X6)) + 1);
    }

    public static g c0(long j) {
        long j6;
        j$.time.temporal.a.EPOCH_DAY.X(j);
        long j7 = 719468 + j;
        if (j7 < 0) {
            long j8 = ((j + 719469) / 146097) - 1;
            j6 = j8 * 400;
            j7 += (-j8) * 146097;
        } else {
            j6 = 0;
        }
        long j9 = ((j7 * 400) + 591) / 146097;
        long j10 = j7 - ((j9 / 400) + (((j9 / 4) + (j9 * 365)) - (j9 / 100)));
        if (j10 < 0) {
            j9--;
            j10 = j7 - ((j9 / 400) + (((j9 / 4) + (365 * j9)) - (j9 / 100)));
        }
        int i6 = (int) j10;
        int i7 = ((i6 * 5) + 2) / 153;
        int i8 = ((i7 + 2) % 12) + 1;
        int i9 = (i6 - (((i7 * 306) + 5) / 10)) + 1;
        long j11 = j9 + j6 + (i7 / 10);
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new g(aVar.f10691b.a(j11, aVar), i8, i9);
    }

    public static g F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        g gVar = (g) temporalAccessor.b(j$.time.temporal.r.f10714f);
        if (gVar != null) {
            return gVar;
        }
        throw new RuntimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static g A(int i6, int i7, int i8) {
        int i9 = 28;
        if (i8 > 28) {
            if (i7 != 2) {
                i9 = (i7 == 4 || i7 == 6 || i7 == 9 || i7 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.s.f10562c.getClass();
                if (j$.time.chrono.s.X(i6)) {
                    i9 = 29;
                }
            }
            if (i8 > i9) {
                if (i8 == 29) {
                    throw new RuntimeException("Invalid date 'February 29' as '" + i6 + "' is not a leap year");
                }
                throw new RuntimeException("Invalid date '" + m.I(i7).name() + " " + i8 + "'");
            }
        }
        return new g(i6, i7, i8);
    }

    public static g j0(int i6, int i7, int i8) {
        if (i7 == 2) {
            j$.time.chrono.s.f10562c.getClass();
            i8 = Math.min(i8, j$.time.chrono.s.X((long) i6) ? 29 : 28);
        } else if (i7 == 4 || i7 == 6 || i7 == 9 || i7 == 11) {
            i8 = Math.min(i8, 30);
        }
        return new g(i6, i7, i8);
    }

    public g(int i6, int i7, int i8) {
        this.f10655a = i6;
        this.f10656b = (short) i7;
        this.f10657c = (short) i8;
    }

    public static g a0(a aVar) {
        Instant ofEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId = aVar.f10518a;
        Objects.requireNonNull(ofEpochMilli, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return c0(Math.floorDiv(ofEpochMilli.getEpochSecond() + zoneId.s().d(ofEpochMilli).f10512b, 86400));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (aVar.isDateBased()) {
                int i6 = f.f10582a[aVar.ordinal()];
                if (i6 == 1) {
                    return j$.time.temporal.u.f(1L, Z());
                }
                if (i6 == 2) {
                    return j$.time.temporal.u.f(1L, Y() ? 366 : 365);
                }
                if (i6 == 3) {
                    return j$.time.temporal.u.f(1L, (m.I(this.f10656b) != m.FEBRUARY || Y()) ? 5L : 4L);
                }
                if (i6 != 4) {
                    return aVar.f10691b;
                }
                return this.f10655a <= 0 ? j$.time.temporal.u.f(1L, 1000000000L) : j$.time.temporal.u.f(1L, 999999999L);
            }
            throw new RuntimeException(c.a("Unsupported field: ", qVar));
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return I(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.EPOCH_DAY) {
                return K();
            }
            if (qVar != j$.time.temporal.a.PROLEPTIC_MONTH) {
                return I(qVar);
            }
            return ((this.f10655a * 12) + this.f10656b) - 1;
        }
        return qVar.P(this);
    }

    public final int I(j$.time.temporal.q qVar) {
        switch (f.f10582a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f10657c;
            case 2:
                return V();
            case 3:
                return ((this.f10657c - 1) / 7) + 1;
            case 4:
                int i6 = this.f10655a;
                return i6 >= 1 ? i6 : 1 - i6;
            case 5:
                return P().getValue();
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((this.f10657c - 1) % 7) + 1;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((V() - 1) % 7) + 1;
            case 8:
                throw new RuntimeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((V() - 1) / 7) + 1;
            case 10:
                return this.f10656b;
            case 11:
                throw new RuntimeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f10655a;
            case 13:
                return this.f10655a >= 1 ? 1 : 0;
            default:
                throw new RuntimeException(c.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final j$.time.chrono.l f() {
        return j$.time.chrono.s.f10562c;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final j$.time.chrono.m N() {
        return this.f10655a >= 1 ? j$.time.chrono.t.CE : j$.time.chrono.t.BCE;
    }

    public final int V() {
        return (m.I(this.f10656b).s(Y()) + this.f10657c) - 1;
    }

    public final DayOfWeek P() {
        return DayOfWeek.s(((int) Math.floorMod(K() + 3, 7)) + 1);
    }

    public final boolean Y() {
        j$.time.chrono.s sVar = j$.time.chrono.s.f10562c;
        long j = this.f10655a;
        sVar.getClass();
        return j$.time.chrono.s.X(j);
    }

    public final int Z() {
        short s6 = this.f10656b;
        return s6 != 2 ? (s6 == 4 || s6 == 6 || s6 == 9 || s6 == 11) ? 30 : 31 : Y() ? 29 : 28;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    /* renamed from: l0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final g m(j$.time.temporal.n nVar) {
        if (nVar instanceof g) {
            return (g) nVar;
        }
        return (g) nVar.e(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final g c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.X(j);
            switch (f.f10582a[aVar.ordinal()]) {
                case 1:
                    int i6 = (int) j;
                    if (this.f10657c != i6) {
                        return b0(this.f10655a, this.f10656b, i6);
                    }
                    return this;
                case 2:
                    int i7 = (int) j;
                    if (V() != i7) {
                        return d0(this.f10655a, i7);
                    }
                    return this;
                case 3:
                    return h0(j - i(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
                case 4:
                    if (this.f10655a < 1) {
                        j = 1 - j;
                    }
                    return m0((int) j);
                case 5:
                    return f0(j - P().getValue());
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return f0(j - i(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return f0(j - i(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return c0(j);
                case 9:
                    return h0(j - i(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
                case 10:
                    int i8 = (int) j;
                    if (this.f10656b != i8) {
                        j$.time.temporal.a.MONTH_OF_YEAR.X(i8);
                        return j0(this.f10655a, i8, this.f10657c);
                    }
                    return this;
                case 11:
                    return g0(j - (((this.f10655a * 12) + this.f10656b) - 1));
                case 12:
                    return m0((int) j);
                case 13:
                    if (i(j$.time.temporal.a.ERA) != j) {
                        return m0(1 - this.f10655a);
                    }
                    return this;
                default:
                    throw new RuntimeException(c.a("Unsupported field: ", qVar));
            }
        }
        return (g) qVar.V(this, j);
    }

    public final g m0(int i6) {
        if (this.f10655a == i6) {
            return this;
        }
        j$.time.temporal.a.YEAR.X(i6);
        return j0(i6, this.f10656b, this.f10657c);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final InterfaceC1194b R(j$.time.temporal.p pVar) {
        if (pVar != null) {
            r rVar = (r) pVar;
            return g0((rVar.f10682a * 12) + rVar.f10683b).f0(rVar.f10684c);
        }
        Objects.requireNonNull(pVar, "amountToAdd");
        return (g) ((r) pVar).s(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final g d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (f.f10583b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return f0(j);
                case 2:
                    return h0(j);
                case 3:
                    return g0(j);
                case 4:
                    return i0(j);
                case 5:
                    return i0(Math.multiplyExact(j, 10));
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    return i0(Math.multiplyExact(j, 100));
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    return i0(Math.multiplyExact(j, 1000));
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return c(j$.com.android.tools.r8.a.a(i(aVar), j), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (g) sVar.s(this, j);
    }

    public final g i0(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return j0(aVar.f10691b.a(this.f10655a + j, aVar), this.f10656b, this.f10657c);
    }

    public final g g0(long j) {
        if (j == 0) {
            return this;
        }
        long j6 = (this.f10655a * 12) + (this.f10656b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j7 = 12;
        return j0(aVar.f10691b.a(Math.floorDiv(j6, j7), aVar), ((int) Math.floorMod(j6, j7)) + 1, this.f10657c);
    }

    public final g h0(long j) {
        return f0(Math.multiplyExact(j, 7));
    }

    public final g f0(long j) {
        if (j == 0) {
            return this;
        }
        long j6 = this.f10657c + j;
        if (j6 > 0) {
            if (j6 <= 28) {
                return new g(this.f10655a, this.f10656b, (int) j6);
            }
            if (j6 <= 59) {
                long Z5 = Z();
                if (j6 <= Z5) {
                    return new g(this.f10655a, this.f10656b, (int) j6);
                }
                short s6 = this.f10656b;
                if (s6 < 12) {
                    return new g(this.f10655a, s6 + 1, (int) (j6 - Z5));
                }
                j$.time.temporal.a.YEAR.X(this.f10655a + 1);
                return new g(this.f10655a + 1, 1, (int) (j6 - Z5));
            }
        }
        return c0(j$.com.android.tools.r8.a.a(K(), j));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        return hVar == j$.time.temporal.r.f10714f ? this : super.b(hVar);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final InterfaceC1197e L(k kVar) {
        return LocalDateTime.I(this, kVar);
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final long K() {
        long j = this.f10655a;
        long j6 = this.f10656b;
        long j7 = 365 * j;
        long j8 = (((367 * j6) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j7 : j7 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (this.f10657c - 1);
        if (j6 > 2) {
            j8 = !Y() ? j8 - 2 : j8 - 1;
        }
        return j8 - 719528;
    }

    @Override // j$.time.chrono.InterfaceC1194b, java.lang.Comparable
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC1194b interfaceC1194b) {
        if (interfaceC1194b instanceof g) {
            return s((g) interfaceC1194b);
        }
        return super.compareTo(interfaceC1194b);
    }

    public final int s(g gVar) {
        int i6 = this.f10655a - gVar.f10655a;
        if (i6 != 0) {
            return i6;
        }
        int i7 = this.f10656b - gVar.f10656b;
        return i7 == 0 ? this.f10657c - gVar.f10657c : i7;
    }

    public final boolean X(InterfaceC1194b interfaceC1194b) {
        return interfaceC1194b instanceof g ? s((g) interfaceC1194b) < 0 : K() < interfaceC1194b.K();
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && s((g) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final int hashCode() {
        int i6 = this.f10655a;
        return (((i6 << 11) + (this.f10656b << 6)) + this.f10657c) ^ (i6 & (-2048));
    }

    @Override // j$.time.chrono.InterfaceC1194b
    public final String toString() {
        int i6 = this.f10655a;
        short s6 = this.f10656b;
        short s7 = this.f10657c;
        int abs = Math.abs(i6);
        StringBuilder sb = new StringBuilder(10);
        if (abs >= 1000) {
            if (i6 > 9999) {
                sb.append('+');
            }
            sb.append(i6);
        } else if (i6 < 0) {
            sb.append(i6 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i6 + ModuleDescriptor.MODULE_VERSION);
            sb.deleteCharAt(0);
        }
        sb.append(s6 < 10 ? "-0" : "-");
        sb.append((int) s6);
        sb.append(s7 < 10 ? "-0" : "-");
        sb.append((int) s7);
        return sb.toString();
    }

    private Object writeReplace() {
        return new s((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
