package j$.time;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class g implements j$.time.temporal.m, j$.time.temporal.o, j$.time.chrono.b, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f12251d = J(-999999999, 1, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final g f12252e = J(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* renamed from: a, reason: collision with root package name */
    public final int f12253a;

    /* renamed from: b, reason: collision with root package name */
    public final short f12254b;

    /* renamed from: c, reason: collision with root package name */
    public final short f12255c;

    static {
        J(1970, 1, 1);
    }

    public static g J(int i6, int i7, int i8) {
        j$.time.temporal.a.YEAR.r(i6);
        j$.time.temporal.a.MONTH_OF_YEAR.r(i7);
        j$.time.temporal.a.DAY_OF_MONTH.r(i8);
        return C(i6, i7, i8);
    }

    public static g K(long j6) {
        long j7;
        j$.time.temporal.a.EPOCH_DAY.r(j6);
        long j8 = 719468 + j6;
        if (j8 < 0) {
            long j9 = ((j6 + 719469) / 146097) - 1;
            j7 = j9 * 400;
            j8 += (-j9) * 146097;
        } else {
            j7 = 0;
        }
        long j10 = ((j8 * 400) + 591) / 146097;
        long j11 = j8 - ((j10 / 400) + (((j10 / 4) + (j10 * 365)) - (j10 / 100)));
        if (j11 < 0) {
            j10--;
            j11 = j8 - ((j10 / 400) + (((j10 / 4) + (365 * j10)) - (j10 / 100)));
        }
        int i6 = (int) j11;
        int i7 = ((i6 * 5) + 2) / 153;
        int i8 = ((i7 + 2) % 12) + 1;
        int i9 = (i6 - (((i7 * 306) + 5) / 10)) + 1;
        long j12 = j10 + j7 + (i7 / 10);
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new g(aVar.f12290b.a(j12, aVar), i8, i9);
    }

    public static g D(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        g gVar = (g) nVar.k(j$.time.temporal.r.f12313f);
        if (gVar != null) {
            return gVar;
        }
        throw new RuntimeException("Unable to obtain LocalDate from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName());
    }

    public static g C(int i6, int i7, int i8) {
        int i9 = 28;
        if (i8 > 28) {
            if (i7 != 2) {
                i9 = (i7 == 4 || i7 == 6 || i7 == 9 || i7 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.t.f12181c.getClass();
                if (j$.time.chrono.t.i(i6)) {
                    i9 = 29;
                }
            }
            if (i8 > i9) {
                if (i8 == 29) {
                    throw new RuntimeException("Invalid date 'February 29' as '" + i6 + "' is not a leap year");
                }
                throw new RuntimeException("Invalid date '" + l.E(i7).name() + " " + i8 + "'");
            }
        }
        return new g(i6, i7, i8);
    }

    public static g P(int i6, int i7, int i8) {
        if (i7 == 2) {
            j$.time.chrono.t.f12181c.getClass();
            i8 = Math.min(i8, j$.time.chrono.t.i((long) i6) ? 29 : 28);
        } else if (i7 == 4 || i7 == 6 || i7 == 9 || i7 == 11) {
            i8 = Math.min(i8, 30);
        }
        return new g(i6, i7, i8);
    }

    public g(int i6, int i7, int i8) {
        this.f12253a = i6;
        this.f12254b = (short) i7;
        this.f12255c = (short) i8;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return j$.com.android.tools.r8.a.p(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (aVar.isDateBased()) {
                int i6 = f.f12200a[aVar.ordinal()];
                if (i6 == 1) {
                    return j$.time.temporal.u.e(1L, I());
                }
                if (i6 == 2) {
                    return j$.time.temporal.u.e(1L, H() ? 366 : 365);
                }
                if (i6 == 3) {
                    return j$.time.temporal.u.e(1L, (l.E(this.f12254b) != l.FEBRUARY || H()) ? 5L : 4L);
                }
                if (i6 != 4) {
                    return aVar.f12290b;
                }
                return this.f12253a <= 0 ? j$.time.temporal.u.e(1L, 1000000000L) : j$.time.temporal.u.e(1L, 999999999L);
            }
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return E(qVar);
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.EPOCH_DAY) {
                return w();
            }
            if (qVar != j$.time.temporal.a.PROLEPTIC_MONTH) {
                return E(qVar);
            }
            return ((this.f12253a * 12) + this.f12254b) - 1;
        }
        return qVar.k(this);
    }

    public final int E(j$.time.temporal.q qVar) {
        switch (f.f12200a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f12255c;
            case 2:
                return G();
            case 3:
                return ((this.f12255c - 1) / 7) + 1;
            case 4:
                int i6 = this.f12253a;
                return i6 >= 1 ? i6 : 1 - i6;
            case 5:
                return F().getValue();
            case 6:
                return ((this.f12255c - 1) % 7) + 1;
            case 7:
                return ((G() - 1) % 7) + 1;
            case 8:
                throw new RuntimeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((G() - 1) / 7) + 1;
            case 10:
                return this.f12254b;
            case 11:
                throw new RuntimeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f12253a;
            case 13:
                return this.f12253a >= 1 ? 1 : 0;
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.m a() {
        return j$.time.chrono.t.f12181c;
    }

    public final int G() {
        return (l.E(this.f12254b).B(H()) + this.f12255c) - 1;
    }

    public final c F() {
        return c.B(((int) j$.com.android.tools.r8.a.D(w() + 3, 7)) + 1);
    }

    public final boolean H() {
        j$.time.chrono.t tVar = j$.time.chrono.t.f12181c;
        long j6 = this.f12253a;
        tVar.getClass();
        return j$.time.chrono.t.i(j6);
    }

    public final int I() {
        short s6 = this.f12254b;
        return s6 != 2 ? (s6 == 4 || s6 == 6 || s6 == 9 || s6 == 11) ? 30 : 31 : H() ? 29 : 28;
    }

    @Override // j$.time.temporal.m
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final g i(j$.time.temporal.o oVar) {
        if (oVar instanceof g) {
            return (g) oVar;
        }
        return (g) oVar.n(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final g c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.r(j6);
            switch (f.f12200a[aVar.ordinal()]) {
                case 1:
                    int i6 = (int) j6;
                    if (this.f12255c != i6) {
                        return J(this.f12253a, this.f12254b, i6);
                    }
                    return this;
                case 2:
                    return S((int) j6);
                case 3:
                    return M(j$.com.android.tools.r8.a.z(j6 - v(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH), 7));
                case 4:
                    if (this.f12253a < 1) {
                        j6 = 1 - j6;
                    }
                    return T((int) j6);
                case 5:
                    return M(j6 - F().getValue());
                case 6:
                    return M(j6 - v(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 7:
                    return M(j6 - v(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return K(j6);
                case 9:
                    return M(j$.com.android.tools.r8.a.z(j6 - v(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR), 7));
                case 10:
                    int i7 = (int) j6;
                    if (this.f12254b != i7) {
                        j$.time.temporal.a.MONTH_OF_YEAR.r(i7);
                        return P(this.f12253a, i7, this.f12255c);
                    }
                    return this;
                case 11:
                    return N(j6 - (((this.f12253a * 12) + this.f12254b) - 1));
                case 12:
                    return T((int) j6);
                case 13:
                    if (v(j$.time.temporal.a.ERA) != j6) {
                        return T(1 - this.f12253a);
                    }
                    return this;
                default:
                    throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
        }
        return (g) qVar.n(this, j6);
    }

    public final g T(int i6) {
        if (this.f12253a == i6) {
            return this;
        }
        j$.time.temporal.a.YEAR.r(i6);
        return P(i6, this.f12254b, this.f12255c);
    }

    public final g S(int i6) {
        if (G() == i6) {
            return this;
        }
        int i7 = this.f12253a;
        long j6 = i7;
        j$.time.temporal.a.YEAR.r(j6);
        j$.time.temporal.a.DAY_OF_YEAR.r(i6);
        j$.time.chrono.t.f12181c.getClass();
        boolean i8 = j$.time.chrono.t.i(j6);
        if (i6 == 366 && !i8) {
            throw new RuntimeException("Invalid date 'DayOfYear 366' as '" + i7 + "' is not a leap year");
        }
        l E = l.E(((i6 - 1) / 31) + 1);
        if (i6 > (E.C(i8) + E.B(i8)) - 1) {
            E = l.f12268a[((((int) 1) + 12) + E.ordinal()) % 12];
        }
        return new g(i7, E.getValue(), (i6 - E.B(i8)) + 1);
    }

    @Override // j$.time.temporal.m
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final g d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (f.f12201b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return M(j6);
                case 2:
                    return M(j$.com.android.tools.r8.a.z(j6, 7));
                case 3:
                    return N(j6);
                case 4:
                    return O(j6);
                case 5:
                    return O(j$.com.android.tools.r8.a.z(j6, 10));
                case 6:
                    return O(j$.com.android.tools.r8.a.z(j6, 100));
                case 7:
                    return O(j$.com.android.tools.r8.a.z(j6, 1000));
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return c(j$.com.android.tools.r8.a.A(v(aVar), j6), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (g) sVar.h(this, j6);
    }

    public final g O(long j6) {
        if (j6 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return P(aVar.f12290b.a(this.f12253a + j6, aVar), this.f12254b, this.f12255c);
    }

    public final g N(long j6) {
        if (j6 == 0) {
            return this;
        }
        long j7 = (this.f12253a * 12) + (this.f12254b - 1) + j6;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j8 = 12;
        return P(aVar.f12290b.a(j$.com.android.tools.r8.a.E(j7, j8), aVar), ((int) j$.com.android.tools.r8.a.D(j7, j8)) + 1, this.f12255c);
    }

    public final g M(long j6) {
        if (j6 == 0) {
            return this;
        }
        long j7 = this.f12255c + j6;
        if (j7 > 0) {
            if (j7 <= 28) {
                return new g(this.f12253a, this.f12254b, (int) j7);
            }
            if (j7 <= 59) {
                long I = I();
                if (j7 <= I) {
                    return new g(this.f12253a, this.f12254b, (int) j7);
                }
                short s6 = this.f12254b;
                if (s6 < 12) {
                    return new g(this.f12253a, s6 + 1, (int) (j7 - I));
                }
                j$.time.temporal.a.YEAR.r(this.f12253a + 1);
                return new g(this.f12253a + 1, 1, (int) (j7 - I));
            }
        }
        return K(j$.com.android.tools.r8.a.A(w(), j6));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        return aVar == j$.time.temporal.r.f12313f ? this : j$.com.android.tools.r8.a.s(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return j$.com.android.tools.r8.a.a(this, mVar);
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.e x(j jVar) {
        return LocalDateTime.E(this, jVar);
    }

    @Override // j$.time.chrono.b
    public final long w() {
        long j6 = this.f12253a;
        long j7 = this.f12254b;
        long j8 = 365 * j6;
        long j9 = (((367 * j7) - 362) / 12) + (j6 >= 0 ? ((j6 + 399) / 400) + (((3 + j6) / 4) - ((99 + j6) / 100)) + j8 : j8 - ((j6 / (-400)) + ((j6 / (-4)) - (j6 / (-100))))) + (this.f12255c - 1);
        if (j7 > 2) {
            j9 = !H() ? j9 - 2 : j9 - 1;
        }
        return j9 - 719528;
    }

    @Override // java.lang.Comparable
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.b bVar) {
        if (bVar instanceof g) {
            return B((g) bVar);
        }
        return j$.com.android.tools.r8.a.i(this, bVar);
    }

    public final int B(g gVar) {
        int i6 = this.f12253a - gVar.f12253a;
        if (i6 != 0) {
            return i6;
        }
        int i7 = this.f12254b - gVar.f12254b;
        return i7 == 0 ? this.f12255c - gVar.f12255c : i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && B((g) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public final int hashCode() {
        int i6 = this.f12253a;
        return (((i6 << 11) + (this.f12254b << 6)) + this.f12255c) ^ (i6 & (-2048));
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        int i6 = this.f12253a;
        short s6 = this.f12254b;
        short s7 = this.f12255c;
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
            sb.append(i6 + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s6 < 10 ? "-0" : "-");
        sb.append((int) s6);
        sb.append(s7 < 10 ? "-0" : "-");
        sb.append((int) s7);
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
