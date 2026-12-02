package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class t implements j$.time.temporal.m, j$.time.temporal.o, Comparable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f12286b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* renamed from: a, reason: collision with root package name */
    public final int f12287a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f12287a - ((t) obj).f12287a;
    }

    static {
        j$.time.format.n nVar = new j$.time.format.n();
        nVar.h(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.u.EXCEEDS_PAD);
        nVar.l(Locale.getDefault(), j$.time.format.t.SMART, null);
    }

    public static t B(int i6) {
        j$.time.temporal.a.YEAR.r(i6);
        return new t(i6);
    }

    public t(int i6) {
        this.f12287a = i6;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA : qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.e(1L, this.f12287a <= 0 ? 1000000000L : 999999999L);
        }
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        return j(qVar).a(v(qVar), qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = s.f12284a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                int i7 = this.f12287a;
                if (i7 < 1) {
                    i7 = 1 - i7;
                }
                return i7;
            }
            if (i6 == 2) {
                return this.f12287a;
            }
            if (i6 == 3) {
                return this.f12287a < 1 ? 0 : 1;
            }
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.k(this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final t c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            aVar.r(j6);
            int i6 = s.f12284a[aVar.ordinal()];
            if (i6 == 1) {
                if (this.f12287a < 1) {
                    j6 = 1 - j6;
                }
                return B((int) j6);
            }
            if (i6 == 2) {
                return B((int) j6);
            }
            if (i6 == 3) {
                return v(j$.time.temporal.a.ERA) == j6 ? this : B(1 - this.f12287a);
            }
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return (t) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final t d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            int i6 = s.f12285b[((j$.time.temporal.b) sVar).ordinal()];
            if (i6 == 1) {
                return D(j6);
            }
            if (i6 == 2) {
                return D(j$.com.android.tools.r8.a.z(j6, 10));
            }
            if (i6 == 3) {
                return D(j$.com.android.tools.r8.a.z(j6, 100));
            }
            if (i6 == 4) {
                return D(j$.com.android.tools.r8.a.z(j6, 1000));
            }
            if (i6 == 5) {
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return c(j$.com.android.tools.r8.a.A(v(aVar), j6), aVar);
            }
            throw new RuntimeException("Unsupported unit: " + sVar);
        }
        return (t) sVar.h(this, j6);
    }

    public final t D(long j6) {
        if (j6 == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return B(aVar.f12290b.a(this.f12287a + j6, aVar));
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
            return j$.time.temporal.b.YEARS;
        }
        return j$.time.temporal.r.c(this, aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        if (!j$.com.android.tools.r8.a.y(mVar).equals(j$.time.chrono.t.f12181c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.c(this.f12287a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f12287a == ((t) obj).f12287a;
    }

    public final int hashCode() {
        return this.f12287a;
    }

    public final String toString() {
        return Integer.toString(this.f12287a);
    }

    private Object writeReplace() {
        return new r((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return (t) j$.com.android.tools.r8.a.a(gVar, this);
    }
}
