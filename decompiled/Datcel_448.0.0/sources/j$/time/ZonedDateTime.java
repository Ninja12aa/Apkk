package j$.time;

import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC0837b;
import j$.time.chrono.InterfaceC0840e;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes2.dex */
public final class ZonedDateTime implements Temporal, ChronoZonedDateTime<h>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a, reason: collision with root package name */
    private final LocalDateTime f13023a;

    /* renamed from: b, reason: collision with root package name */
    private final ZoneOffset f13024b;

    /* renamed from: c, reason: collision with root package name */
    private final ZoneId f13025c;

    @Override // j$.time.temporal.Temporal
    public final Temporal e(long j9, TemporalUnit temporalUnit) {
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, chronoUnit).d(1L, chronoUnit) : d(-j9, chronoUnit);
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        C0835a c0835a;
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            c0835a = C0835a.f13026b;
        } else {
            c0835a = new C0835a(zoneId);
        }
        Objects.requireNonNull(c0835a, "clock");
        return K(Instant.V(System.currentTimeMillis()), c0835a.a());
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return U(localDateTime, zoneId, null);
    }

    public static ZonedDateTime of(int i9, int i10, int i11, int i12, int i13, int i14, int i15, ZoneId zoneId) {
        return U(LocalDateTime.j0(i9, i10, i11, i12, i13, i14, i15), zoneId, null);
    }

    public static ZonedDateTime U(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f C8 = zoneId.C();
        List g2 = C8.g(localDateTime);
        if (g2.size() == 1) {
            zoneOffset = (ZoneOffset) g2.get(0);
        } else if (g2.size() == 0) {
            j$.time.zone.b f9 = C8.f(localDateTime);
            localDateTime = localDateTime.n0(f9.C().C());
            zoneOffset = f9.K();
        } else if (zoneOffset == null || !g2.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) g2.get(0);
            Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime K(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return s(instant.K(), instant.U(), zoneId);
    }

    private static ZonedDateTime s(long j9, int i9, ZoneId zoneId) {
        ZoneOffset d4 = zoneId.C().d(Instant.c0(j9, i9));
        return new ZonedDateTime(LocalDateTime.l0(j9, i9, d4), zoneId, d4);
    }

    public static ZonedDateTime C(Temporal temporal) {
        if (temporal instanceof ZonedDateTime) {
            return (ZonedDateTime) temporal;
        }
        try {
            ZoneId s5 = ZoneId.s(temporal);
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            if (!temporal.f(aVar)) {
                return of(LocalDateTime.k0(h.K(temporal), l.K(temporal)), s5);
            }
            return s(temporal.g(aVar), temporal.i(j$.time.temporal.a.NANO_OF_SECOND), s5);
        } catch (c e9) {
            throw new c("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e9);
        }
    }

    private ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f13023a = localDateTime;
        this.f13024b = zoneOffset;
        this.f13025c = zoneId;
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
            return this.f13023a.l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = A.f13004a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i9 == 2) {
                return this.f13024b.e0();
            }
            return this.f13023a.i(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = A.f13004a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 1) {
                return Q();
            }
            if (i9 == 2) {
                return this.f13024b.e0();
            }
            return this.f13023a.g(pVar);
        }
        return pVar.s(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset E() {
        return this.f13024b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId S() {
        return this.f13025c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime J(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f13025c.equals(zoneId) ? this : U(this.f13023a, zoneId, this.f13024b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime H(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.f13025c.equals(zoneId)) {
            return this;
        }
        ZoneOffset zoneOffset = this.f13024b;
        LocalDateTime localDateTime = this.f13023a;
        return s(localDateTime.b0(zoneOffset), localDateTime.d0(), zoneId);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC0840e B() {
        return this.f13023a;
    }

    public final LocalDateTime c0() {
        return this.f13023a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC0837b p() {
        return this.f13023a.p0();
    }

    public int getYear() {
        return this.f13023a.f0();
    }

    public int getMonthValue() {
        return this.f13023a.c0();
    }

    public int getDayOfMonth() {
        return this.f13023a.K();
    }

    public DayOfWeek getDayOfWeek() {
        return this.f13023a.U();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final l o() {
        return this.f13023a.o();
    }

    public int getHour() {
        return this.f13023a.V();
    }

    public int getMinute() {
        return this.f13023a.Y();
    }

    public int getSecond() {
        return this.f13023a.e0();
    }

    public int getNano() {
        return this.f13023a.d0();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime m(h hVar) {
        return U(LocalDateTime.k0(hVar, this.f13023a.o()), this.f13025c, this.f13024b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i9 = A.f13004a[aVar.ordinal()];
            ZoneId zoneId = this.f13025c;
            if (i9 == 1) {
                return s(j9, getNano(), zoneId);
            }
            ZoneOffset zoneOffset = this.f13024b;
            LocalDateTime localDateTime = this.f13023a;
            if (i9 != 2) {
                return U(localDateTime.b(j9, pVar), zoneId, zoneOffset);
            }
            ZoneOffset h02 = ZoneOffset.h0(aVar.c0(j9));
            return (h02.equals(zoneOffset) || !zoneId.C().g(localDateTime).contains(h02)) ? this : new ZonedDateTime(localDateTime, zoneId, h02);
        }
        return (ZonedDateTime) pVar.q(this, j9);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime d(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            boolean z8 = chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER;
            ZoneOffset zoneOffset = this.f13024b;
            ZoneId zoneId = this.f13025c;
            LocalDateTime localDateTime = this.f13023a;
            if (z8) {
                return U(localDateTime.d(j9, temporalUnit), zoneId, zoneOffset);
            }
            LocalDateTime d4 = localDateTime.d(j9, temporalUnit);
            Objects.requireNonNull(d4, "localDateTime");
            Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.C().g(d4).contains(zoneOffset)) {
                return new ZonedDateTime(d4, zoneId, zoneOffset);
            }
            return s(d4.b0(zoneOffset), d4.d0(), zoneId);
        }
        return (ZonedDateTime) temporalUnit.q(this, j9);
    }

    public ZonedDateTime plusDays(long j9) {
        return U(this.f13023a.plusDays(j9), this.f13025c, this.f13024b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* renamed from: k */
    public final ChronoZonedDateTime e(long j9, ChronoUnit chronoUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, chronoUnit).d(1L, chronoUnit) : d(-j9, chronoUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.b()) {
            return this.f13023a.p0();
        }
        return super.a(rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        ZonedDateTime C8 = C(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            C8.getClass();
            ZoneId zoneId = this.f13025c;
            Objects.requireNonNull(zoneId, "zone");
            if (!C8.f13025c.equals(zoneId)) {
                ZoneOffset zoneOffset = C8.f13024b;
                LocalDateTime localDateTime = C8.f13023a;
                C8 = s(localDateTime.b0(zoneOffset), localDateTime.d0(), zoneId);
            }
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            int compareTo = chronoUnit.compareTo(ChronoUnit.DAYS);
            LocalDateTime localDateTime2 = this.f13023a;
            LocalDateTime localDateTime3 = C8.f13023a;
            if (compareTo >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return localDateTime2.n(localDateTime3, temporalUnit);
            }
            return OffsetDateTime.s(localDateTime2, this.f13024b).n(OffsetDateTime.s(localDateTime3, C8.f13024b), temporalUnit);
        }
        return temporalUnit.between(this, C8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f13023a.equals(zonedDateTime.f13023a) && this.f13024b.equals(zonedDateTime.f13024b) && this.f13025c.equals(zonedDateTime.f13025c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f13023a.hashCode() ^ this.f13024b.hashCode()) ^ Integer.rotateLeft(this.f13025c.hashCode(), 3);
    }

    public final String toString() {
        String localDateTime = this.f13023a.toString();
        ZoneOffset zoneOffset = this.f13024b;
        String str = localDateTime + zoneOffset.toString();
        ZoneId zoneId = this.f13025c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new u((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void f0(DataOutput dataOutput) {
        this.f13023a.t0(dataOutput);
        this.f13024b.k0(dataOutput);
        this.f13025c.Y((ObjectOutput) dataOutput);
    }

    static ZonedDateTime Y(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.f13010c;
        h hVar = h.f13164d;
        LocalDateTime k02 = LocalDateTime.k0(h.l0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.n0(objectInput));
        ZoneOffset j02 = ZoneOffset.j0(objectInput);
        ZoneId zoneId = (ZoneId) u.a(objectInput);
        Objects.requireNonNull(zoneId, "zone");
        if ((zoneId instanceof ZoneOffset) && !j02.equals(zoneId)) {
            throw new IllegalArgumentException("ZoneId must match ZoneOffset");
        }
        return new ZonedDateTime(k02, zoneId, j02);
    }
}
