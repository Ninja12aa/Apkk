package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes2.dex */
public final class s implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    private static final long serialVersionUID = 7264499704384272492L;

    /* renamed from: a, reason: collision with root package name */
    private final l f13188a;

    /* renamed from: b, reason: collision with root package name */
    private final ZoneOffset f13189b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s sVar = (s) obj;
        boolean equals = this.f13189b.equals(sVar.f13189b);
        l lVar = this.f13188a;
        l lVar2 = sVar.f13188a;
        if (equals) {
            return lVar.compareTo(lVar2);
        }
        int compare = Long.compare(U(), sVar.U());
        return compare == 0 ? lVar.compareTo(lVar2) : compare;
    }

    static {
        l lVar = l.f13172e;
        ZoneOffset zoneOffset = ZoneOffset.f13020g;
        lVar.getClass();
        s(lVar, zoneOffset);
        l lVar2 = l.f13173f;
        ZoneOffset zoneOffset2 = ZoneOffset.f13019f;
        lVar2.getClass();
        s(lVar2, zoneOffset2);
    }

    public static s s(l lVar, ZoneOffset zoneOffset) {
        return new s(lVar, zoneOffset);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        s sVar;
        if (temporal instanceof s) {
            sVar = (s) temporal;
        } else {
            try {
                sVar = new s(l.K(temporal), ZoneOffset.d0(temporal));
            } catch (c e9) {
                throw new c("Unable to obtain OffsetTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e9);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long U8 = sVar.U() - U();
            switch (r.f13187a[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return U8;
                case 2:
                    return U8 / 1000;
                case 3:
                    return U8 / 1000000;
                case 4:
                    return U8 / 1000000000;
                case 5:
                    return U8 / 60000000000L;
                case 6:
                    return U8 / 3600000000000L;
                case 7:
                    return U8 / 43200000000000L;
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, sVar);
    }

    private s(l lVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(lVar, "time");
        this.f13188a = lVar;
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        this.f13189b = zoneOffset;
    }

    private s V(l lVar, ZoneOffset zoneOffset) {
        return (this.f13188a == lVar && this.f13189b.equals(zoneOffset)) ? this : new s(lVar, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) pVar).e0() || pVar == j$.time.temporal.a.OFFSET_SECONDS : pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).C();
            }
            return this.f13188a.l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f13189b.e0();
            }
            return this.f13188a.g(pVar);
        }
        return pVar.s(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return (s) hVar.c(this);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
            l lVar = this.f13188a;
            if (pVar == aVar) {
                return V(lVar, ZoneOffset.h0(((j$.time.temporal.a) pVar).c0(j9)));
            }
            return V(lVar.b(j9, pVar), this.f13189b);
        }
        return (s) pVar.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final s d(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return V(this.f13188a.d(j9, temporalUnit), this.f13189b);
        }
        return (s) temporalUnit.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.f()) {
            return this.f13189b;
        }
        if (((rVar == j$.time.temporal.q.g()) || (rVar == j$.time.temporal.q.a())) || rVar == j$.time.temporal.q.b()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.c()) {
            return this.f13188a;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        return temporal.b(this.f13188a.o0(), j$.time.temporal.a.NANO_OF_DAY).b(this.f13189b.e0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    private long U() {
        return this.f13188a.o0() - (this.f13189b.e0() * 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f13188a.equals(sVar.f13188a) && this.f13189b.equals(sVar.f13189b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13188a.hashCode() ^ this.f13189b.hashCode();
    }

    public final String toString() {
        return this.f13188a.toString() + this.f13189b.toString();
    }

    private Object writeReplace() {
        return new u((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f13188a.s0(objectOutput);
        this.f13189b.k0(objectOutput);
    }

    static s K(ObjectInput objectInput) {
        return new s(l.n0(objectInput), ZoneOffset.j0(objectInput));
    }
}
