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
public final class OffsetDateTime implements Temporal, j$.time.temporal.l, Comparable<OffsetDateTime>, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a, reason: collision with root package name */
    private final LocalDateTime f13014a;

    /* renamed from: b, reason: collision with root package name */
    private final ZoneOffset f13015b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int c02;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        ZoneOffset zoneOffset = offsetDateTime2.f13015b;
        ZoneOffset zoneOffset2 = this.f13015b;
        if (zoneOffset2.equals(zoneOffset)) {
            c02 = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            LocalDateTime localDateTime = this.f13014a;
            long b02 = localDateTime.b0(zoneOffset2);
            ZoneOffset zoneOffset3 = offsetDateTime2.f13015b;
            LocalDateTime localDateTime2 = offsetDateTime2.f13014a;
            int compare = Long.compare(b02, localDateTime2.b0(zoneOffset3));
            c02 = compare == 0 ? localDateTime.o().c0() - localDateTime2.o().c0() : compare;
        }
        return c02 == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : c02;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f13010c;
        ZoneOffset zoneOffset = ZoneOffset.f13020g;
        localDateTime.getClass();
        s(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f13011d;
        ZoneOffset zoneOffset2 = ZoneOffset.f13019f;
        localDateTime2.getClass();
        s(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime s(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    public static OffsetDateTime C(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset d4 = zoneId.C().d(instant);
        return new OffsetDateTime(LocalDateTime.l0(instant.K(), instant.U(), d4), d4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [j$.time.OffsetDateTime] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        if (temporal instanceof OffsetDateTime) {
            temporal = (OffsetDateTime) temporal;
        } else {
            try {
                ZoneOffset d0 = ZoneOffset.d0(temporal);
                h hVar = (h) temporal.a(j$.time.temporal.q.b());
                l lVar = (l) temporal.a(j$.time.temporal.q.c());
                if (hVar != null && lVar != null) {
                    temporal = new OffsetDateTime(LocalDateTime.k0(hVar, lVar), d0);
                } else {
                    temporal = C(Instant.C(temporal), d0);
                }
            } catch (c e9) {
                throw new c("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e9);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            ZoneOffset zoneOffset = temporal.f13015b;
            ZoneOffset zoneOffset2 = this.f13015b;
            OffsetDateTime offsetDateTime = temporal;
            if (!zoneOffset2.equals(zoneOffset)) {
                offsetDateTime = new OffsetDateTime(temporal.f13014a.n0(zoneOffset2.e0() - zoneOffset.e0()), zoneOffset2);
            }
            return this.f13014a.n(offsetDateTime.f13014a, temporalUnit);
        }
        return temporalUnit.between(this, temporal);
    }

    private OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f13014a = localDateTime;
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        this.f13015b = zoneOffset;
    }

    private OffsetDateTime V(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f13014a == localDateTime && this.f13015b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).C();
            }
            return this.f13014a.l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = q.f13186a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i9 == 2) {
                return this.f13015b.e0();
            }
            return this.f13014a.i(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = q.f13186a[((j$.time.temporal.a) pVar).ordinal()];
            ZoneOffset zoneOffset = this.f13015b;
            LocalDateTime localDateTime = this.f13014a;
            if (i9 == 1) {
                return localDateTime.b0(zoneOffset);
            }
            if (i9 == 2) {
                return zoneOffset.e0();
            }
            return localDateTime.g(pVar);
        }
        return pVar.s(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f13014a;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j */
    public final Temporal m(h hVar) {
        return V(this.f13014a.r0(hVar), this.f13015b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i9 = q.f13186a[aVar.ordinal()];
            ZoneOffset zoneOffset = this.f13015b;
            LocalDateTime localDateTime = this.f13014a;
            if (i9 == 1) {
                return C(Instant.c0(j9, localDateTime.d0()), zoneOffset);
            }
            if (i9 == 2) {
                return V(localDateTime, ZoneOffset.h0(aVar.c0(j9)));
            }
            return V(localDateTime.b(j9, pVar), zoneOffset);
        }
        return (OffsetDateTime) pVar.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime d(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return V(this.f13014a.d(j9, temporalUnit), this.f13015b);
        }
        return (OffsetDateTime) temporalUnit.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.f()) {
            return this.f13015b;
        }
        if (rVar == j$.time.temporal.q.g()) {
            return null;
        }
        j$.time.temporal.r b9 = j$.time.temporal.q.b();
        LocalDateTime localDateTime = this.f13014a;
        if (rVar == b9) {
            return localDateTime.p0();
        }
        if (rVar == j$.time.temporal.q.c()) {
            return localDateTime.o();
        }
        if (rVar == j$.time.temporal.q.a()) {
            return j$.time.chrono.s.f13071d;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        LocalDateTime localDateTime = this.f13014a;
        return temporal.b(localDateTime.p0().w(), aVar).b(localDateTime.o().o0(), j$.time.temporal.a.NANO_OF_DAY).b(this.f13015b.e0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f13014a.equals(offsetDateTime.f13014a) && this.f13015b.equals(offsetDateTime.f13015b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13014a.hashCode() ^ this.f13015b.hashCode();
    }

    public final String toString() {
        return this.f13014a.toString() + this.f13015b.toString();
    }

    private Object writeReplace() {
        return new u((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f13014a.t0(objectOutput);
        this.f13015b.k0(objectOutput);
    }

    static OffsetDateTime U(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.f13010c;
        h hVar = h.f13164d;
        return new OffsetDateTime(LocalDateTime.k0(h.l0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.n0(objectInput)), ZoneOffset.j0(objectInput));
    }
}
