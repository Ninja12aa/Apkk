package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes2.dex */
public final class y implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f13236c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* renamed from: a, reason: collision with root package name */
    private final int f13237a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13238b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y yVar = (y) obj;
        int i9 = this.f13237a - yVar.f13237a;
        return i9 == 0 ? this.f13238b - yVar.f13238b : i9;
    }

    static {
        j$.time.format.p pVar = new j$.time.format.p();
        pVar.l(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.z.EXCEEDS_PAD);
        pVar.e('-');
        pVar.k(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        pVar.t();
    }

    public static y C(int i9, int i10) {
        j$.time.temporal.a.YEAR.d0(i9);
        j$.time.temporal.a.MONTH_OF_YEAR.d0(i10);
        return new y(i9, i10);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        y C8;
        if (temporal instanceof y) {
            C8 = (y) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.s.f13071d.equals(j$.time.chrono.l.F(temporal))) {
                    temporal = h.K(temporal);
                }
                C8 = C(temporal.i(j$.time.temporal.a.YEAR), temporal.i(j$.time.temporal.a.MONTH_OF_YEAR));
            } catch (c e9) {
                throw new c("Unable to obtain YearMonth from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e9);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long s5 = C8.s() - s();
            switch (x.f13235b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return s5;
                case 2:
                    return s5 / 12;
                case 3:
                    return s5 / 120;
                case 4:
                    return s5 / 1200;
                case 5:
                    return s5 / 12000;
                case 6:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return C8.g(aVar) - g(aVar);
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, C8);
    }

    private y(int i9, int i10) {
        this.f13237a = i9;
        this.f13238b = i10;
    }

    private y Y(int i9, int i10) {
        return (this.f13237a == i9 && this.f13238b == i10) ? this : new y(i9, i10);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.MONTH_OF_YEAR || pVar == j$.time.temporal.a.PROLEPTIC_MONTH || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA : pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.t.j(1L, this.f13237a <= 0 ? 1000000000L : 999999999L);
        }
        return super.l(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        return l(pVar).a(g(pVar), pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i9 = x.f13234a[((j$.time.temporal.a) pVar).ordinal()];
        if (i9 == 1) {
            return this.f13238b;
        }
        if (i9 == 2) {
            return s();
        }
        int i10 = this.f13237a;
        if (i9 == 3) {
            if (i10 < 1) {
                i10 = 1 - i10;
            }
            return i10;
        }
        if (i9 == 4) {
            return i10;
        }
        if (i9 == 5) {
            return i10 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
    }

    private long s() {
        return ((this.f13237a * 12) + this.f13238b) - 1;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return (y) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final y b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (y) pVar.q(this, j9);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.d0(j9);
        int i9 = x.f13234a[aVar.ordinal()];
        int i10 = this.f13237a;
        if (i9 == 1) {
            int i11 = (int) j9;
            j$.time.temporal.a.MONTH_OF_YEAR.d0(i11);
            return Y(i10, i11);
        }
        if (i9 == 2) {
            return U(j9 - s());
        }
        int i12 = this.f13238b;
        if (i9 == 3) {
            if (i10 < 1) {
                j9 = 1 - j9;
            }
            int i13 = (int) j9;
            j$.time.temporal.a.YEAR.d0(i13);
            return Y(i13, i12);
        }
        if (i9 == 4) {
            int i14 = (int) j9;
            j$.time.temporal.a.YEAR.d0(i14);
            return Y(i14, i12);
        }
        if (i9 != 5) {
            throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
        }
        if (g(j$.time.temporal.a.ERA) == j9) {
            return this;
        }
        int i15 = 1 - i10;
        j$.time.temporal.a.YEAR.d0(i15);
        return Y(i15, i12);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final y d(long j9, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (y) temporalUnit.q(this, j9);
        }
        switch (x.f13235b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return U(j9);
            case 2:
                return V(j9);
            case 3:
                return V(Math.multiplyExact(j9, 10));
            case 4:
                return V(Math.multiplyExact(j9, 100));
            case 5:
                return V(Math.multiplyExact(j9, PipesIterator.DEFAULT_QUEUE_SIZE));
            case 6:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return b(Math.addExact(g(aVar), j9), aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    public final y V(long j9) {
        return j9 == 0 ? this : Y(j$.time.temporal.a.YEAR.c0(this.f13237a + j9), this.f13238b);
    }

    public final y U(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = (this.f13237a * 12) + (this.f13238b - 1) + j9;
        long j11 = 12;
        return Y(j$.time.temporal.a.YEAR.c0(Math.floorDiv(j10, j11)), ((int) Math.floorMod(j10, j11)) + 1);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.a()) {
            return j$.time.chrono.s.f13071d;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.MONTHS;
        }
        return super.a(rVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        if (!j$.time.chrono.l.F(temporal).equals(j$.time.chrono.s.f13071d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return temporal.b(s(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f13237a == yVar.f13237a && this.f13238b == yVar.f13238b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f13238b << 27) ^ this.f13237a;
    }

    public final String toString() {
        int i9 = this.f13237a;
        int abs = Math.abs(i9);
        StringBuilder sb = new StringBuilder(9);
        if (abs >= 1000) {
            sb.append(i9);
        } else if (i9 < 0) {
            sb.append(i9 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i9 + PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
            sb.deleteCharAt(0);
        }
        int i10 = this.f13238b;
        sb.append(i10 < 10 ? "-0" : "-");
        sb.append(i10);
        return sb.toString();
    }

    private Object writeReplace() {
        return new u((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void d0(DataOutput dataOutput) {
        dataOutput.writeInt(this.f13237a);
        dataOutput.writeByte(this.f13238b);
    }
}
