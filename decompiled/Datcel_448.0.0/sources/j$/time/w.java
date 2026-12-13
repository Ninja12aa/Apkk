package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes2.dex */
public final class w implements Temporal, j$.time.temporal.l, Comparable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f13232b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* renamed from: a, reason: collision with root package name */
    private final int f13233a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f13233a - ((w) obj).f13233a;
    }

    static {
        j$.time.format.p pVar = new j$.time.format.p();
        pVar.l(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.z.EXCEEDS_PAD);
        pVar.t();
    }

    public static w s(int i9) {
        j$.time.temporal.a.YEAR.d0(i9);
        return new w(i9);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        w s5;
        if (temporal instanceof w) {
            s5 = (w) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.s.f13071d.equals(j$.time.chrono.l.F(temporal))) {
                    temporal = h.K(temporal);
                }
                s5 = s(temporal.i(j$.time.temporal.a.YEAR));
            } catch (c e9) {
                throw new c("Unable to obtain Year from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e9);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long j9 = s5.f13233a - this.f13233a;
            int i9 = v.f13231b[((ChronoUnit) temporalUnit).ordinal()];
            if (i9 == 1) {
                return j9;
            }
            if (i9 == 2) {
                return j9 / 10;
            }
            if (i9 == 3) {
                return j9 / 100;
            }
            if (i9 == 4) {
                return j9 / 1000;
            }
            if (i9 == 5) {
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return s5.g(aVar) - g(aVar);
            }
            throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
        return temporalUnit.between(this, s5);
    }

    private w(int i9) {
        this.f13233a = i9;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA : pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.t.j(1L, this.f13233a <= 0 ? 1000000000L : 999999999L);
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
        int i9 = v.f13230a[((j$.time.temporal.a) pVar).ordinal()];
        int i10 = this.f13233a;
        if (i9 == 1) {
            if (i10 < 1) {
                i10 = 1 - i10;
            }
            return i10;
        }
        if (i9 == 2) {
            return i10;
        }
        if (i9 == 3) {
            return i10 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return (w) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final w b(long j9, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (w) pVar.q(this, j9);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.d0(j9);
        int i9 = v.f13230a[aVar.ordinal()];
        int i10 = this.f13233a;
        if (i9 == 1) {
            if (i10 < 1) {
                j9 = 1 - j9;
            }
            return s((int) j9);
        }
        if (i9 == 2) {
            return s((int) j9);
        }
        if (i9 == 3) {
            return g(j$.time.temporal.a.ERA) == j9 ? this : s(1 - i10);
        }
        throw new j$.time.temporal.s(d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final w d(long j9, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (w) temporalUnit.q(this, j9);
        }
        int i9 = v.f13231b[((ChronoUnit) temporalUnit).ordinal()];
        if (i9 == 1) {
            return K(j9);
        }
        if (i9 == 2) {
            return K(Math.multiplyExact(j9, 10));
        }
        if (i9 == 3) {
            return K(Math.multiplyExact(j9, 100));
        }
        if (i9 == 4) {
            return K(Math.multiplyExact(j9, PipesIterator.DEFAULT_QUEUE_SIZE));
        }
        if (i9 == 5) {
            j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
            return b(Math.addExact(g(aVar), j9), aVar);
        }
        throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
    }

    public final w K(long j9) {
        return j9 == 0 ? this : s(j$.time.temporal.a.YEAR.c0(this.f13233a + j9));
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
            return ChronoUnit.YEARS;
        }
        return super.a(rVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        if (!j$.time.chrono.l.F(temporal).equals(j$.time.chrono.s.f13071d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return temporal.b(this.f13233a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            if (this.f13233a == ((w) obj).f13233a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13233a;
    }

    public final String toString() {
        return Integer.toString(this.f13233a);
    }

    private Object writeReplace() {
        return new u((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void V(DataOutput dataOutput) {
        dataOutput.writeInt(this.f13233a);
    }
}
