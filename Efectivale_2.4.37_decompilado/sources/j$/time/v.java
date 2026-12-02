package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class v implements j$.time.temporal.m, j$.time.temporal.o, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12321c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* renamed from: a, reason: collision with root package name */
    public final int f12322a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12323b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        v vVar = (v) obj;
        int i6 = this.f12322a - vVar.f12322a;
        return i6 == 0 ? this.f12323b - vVar.f12323b : i6;
    }

    static {
        j$.time.format.n nVar = new j$.time.format.n();
        nVar.h(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.u.EXCEEDS_PAD);
        nVar.c('-');
        nVar.g(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        nVar.l(Locale.getDefault(), j$.time.format.t.SMART, null);
    }

    public v(int i6, int i7) {
        this.f12322a = i6;
        this.f12323b = i7;
    }

    public final v F(int i6, int i7) {
        return (this.f12322a == i6 && this.f12323b == i7) ? this : new v(i6, i7);
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.PROLEPTIC_MONTH || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.e(1L, this.f12322a <= 0 ? 1000000000L : 999999999L);
        }
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        return j(qVar).a(v(qVar), qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        int i6;
        if (qVar instanceof j$.time.temporal.a) {
            int i7 = u.f12319a[((j$.time.temporal.a) qVar).ordinal()];
            if (i7 == 1) {
                i6 = this.f12323b;
            } else {
                if (i7 == 2) {
                    return B();
                }
                if (i7 == 3) {
                    int i8 = this.f12322a;
                    if (i8 < 1) {
                        i8 = 1 - i8;
                    }
                    return i8;
                }
                if (i7 != 4) {
                    if (i7 == 5) {
                        return this.f12322a < 1 ? 0 : 1;
                    }
                    throw new RuntimeException(b.a("Unsupported field: ", qVar));
                }
                i6 = this.f12322a;
            }
            return i6;
        }
        return qVar.k(this);
    }

    public final long B() {
        return ((this.f12322a * 12) + this.f12323b) - 1;
    }

    @Override // j$.time.temporal.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final v c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.r(j6);
            int i6 = u.f12319a[aVar.ordinal()];
            if (i6 == 1) {
                int i7 = (int) j6;
                j$.time.temporal.a.MONTH_OF_YEAR.r(i7);
                return F(this.f12322a, i7);
            }
            if (i6 == 2) {
                return D(j6 - B());
            }
            if (i6 == 3) {
                if (this.f12322a < 1) {
                    j6 = 1 - j6;
                }
                int i8 = (int) j6;
                j$.time.temporal.a.YEAR.r(i8);
                return F(i8, this.f12323b);
            }
            if (i6 == 4) {
                int i9 = (int) j6;
                j$.time.temporal.a.YEAR.r(i9);
                return F(i9, this.f12323b);
            }
            if (i6 != 5) {
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
            if (v(j$.time.temporal.a.ERA) == j6) {
                return this;
            }
            int i10 = 1 - this.f12322a;
            j$.time.temporal.a.YEAR.r(i10);
            return F(i10, this.f12323b);
        }
        return (v) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final v d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            switch (u.f12320b[((j$.time.temporal.b) sVar).ordinal()]) {
                case 1:
                    return D(j6);
                case 2:
                    return E(j6);
                case 3:
                    return E(j$.com.android.tools.r8.a.z(j6, 10));
                case 4:
                    return E(j$.com.android.tools.r8.a.z(j6, 100));
                case 5:
                    return E(j$.com.android.tools.r8.a.z(j6, 1000));
                case 6:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return c(j$.com.android.tools.r8.a.A(v(aVar), j6), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + sVar);
            }
        }
        return (v) sVar.h(this, j6);
    }

    public final v E(long j6) {
        if (j6 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return F(aVar.f12290b.a(this.f12322a + j6, aVar), this.f12323b);
    }

    public final v D(long j6) {
        if (j6 == 0) {
            return this;
        }
        long j7 = (this.f12322a * 12) + (this.f12323b - 1) + j6;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j8 = 12;
        return F(aVar.f12290b.a(j$.com.android.tools.r8.a.E(j7, j8), aVar), ((int) j$.com.android.tools.r8.a.D(j7, j8)) + 1);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12309b) {
            return j$.time.chrono.t.f12181c;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.MONTHS;
        }
        return j$.time.temporal.r.c(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        if (!j$.com.android.tools.r8.a.y(mVar).equals(j$.time.chrono.t.f12181c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.c(B(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f12322a == vVar.f12322a && this.f12323b == vVar.f12323b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12322a ^ (this.f12323b << 27);
    }

    public final String toString() {
        int abs = Math.abs(this.f12322a);
        StringBuilder sb = new StringBuilder(9);
        if (abs < 1000) {
            int i6 = this.f12322a;
            if (i6 < 0) {
                sb.append(i6 - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i6 + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(this.f12322a);
        }
        sb.append(this.f12323b < 10 ? "-0" : "-");
        sb.append(this.f12323b);
        return sb.toString();
    }

    private Object writeReplace() {
        return new r((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return (v) j$.com.android.tools.r8.a.a(gVar, this);
    }
}
