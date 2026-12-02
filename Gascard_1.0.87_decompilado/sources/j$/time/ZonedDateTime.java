package j$.time;

import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC1194b;
import j$.time.chrono.InterfaceC1197e;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ZonedDateTime implements j$.time.temporal.m, ChronoZonedDateTime<g>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a, reason: collision with root package name */
    public final LocalDateTime f10514a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f10515b;

    /* renamed from: c, reason: collision with root package name */
    public final ZoneId f10516c;

    public static ZonedDateTime now(ZoneId zoneId) {
        a aVar;
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            aVar = a.f10517b;
        } else {
            aVar = new a(zoneId);
        }
        Objects.requireNonNull(aVar, "clock");
        Instant ofEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneId2 = aVar.f10518a;
        Objects.requireNonNull(ofEpochMilli, "instant");
        Objects.requireNonNull(zoneId2, "zone");
        return s(ofEpochMilli.getEpochSecond(), ofEpochMilli.getNano(), zoneId2);
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return A(localDateTime, zoneId, null);
    }

    public static ZonedDateTime of(int i6, int i7, int i8, int i9, int i10, int i11, int i12, ZoneId zoneId) {
        LocalDateTime localDateTime = LocalDateTime.f10500c;
        return A(new LocalDateTime(g.b0(i6, i7, i8), k.P(i9, i10, i11, i12)), zoneId, null);
    }

    public static ZonedDateTime A(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f s6 = zoneId.s();
        List f2 = s6.f(localDateTime);
        if (f2.size() == 1) {
            zoneOffset = (ZoneOffset) f2.get(0);
        } else if (f2.size() != 0) {
            if (zoneOffset == null || !f2.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) f2.get(0);
                Objects.requireNonNull(zoneOffset, "offset");
            }
        } else {
            Object e5 = s6.e(localDateTime);
            j$.time.zone.b bVar = e5 instanceof j$.time.zone.b ? (j$.time.zone.b) e5 : null;
            localDateTime = localDateTime.X(d.A(bVar.f10737d.f10512b - bVar.f10736c.f10512b, 0).f10578a);
            zoneOffset = bVar.f10737d;
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime s(long j, int i6, ZoneId zoneId) {
        ZoneOffset d6 = zoneId.s().d(Instant.A(j, i6));
        return new ZonedDateTime(LocalDateTime.P(j, i6, d6), zoneId, d6);
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f10514a = localDateTime;
        this.f10515b = zoneOffset;
        this.f10516c = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).f10691b;
            }
            return this.f10514a.l(qVar);
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = y.f10730a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 == 2) {
                return this.f10515b.f10512b;
            }
            return this.f10514a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = y.f10730a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return W();
            }
            if (i6 == 2) {
                return this.f10515b.f10512b;
            }
            return this.f10514a.i(qVar);
        }
        return qVar.P(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset o() {
        return this.f10515b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId J() {
        return this.f10516c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime D(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f10516c.equals(zoneId) ? this : A(this.f10514a, zoneId, this.f10515b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC1197e x() {
        return this.f10514a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC1194b n() {
        return this.f10514a.f10502a;
    }

    public int getYear() {
        return this.f10514a.f10502a.f10655a;
    }

    public int getMonthValue() {
        return this.f10514a.f10502a.f10656b;
    }

    public int getDayOfMonth() {
        return this.f10514a.f10502a.f10657c;
    }

    public DayOfWeek getDayOfWeek() {
        return this.f10514a.f10502a.P();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final k j() {
        return this.f10514a.f10503b;
    }

    public int getHour() {
        return this.f10514a.f10503b.f10666a;
    }

    public int getMinute() {
        return this.f10514a.f10503b.f10667b;
    }

    public int getSecond() {
        return this.f10514a.f10503b.f10668c;
    }

    public int getNano() {
        return this.f10514a.f10503b.f10669d;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime m(g gVar) {
        return A(LocalDateTime.I(gVar, this.f10514a.f10503b), this.f10516c, this.f10515b);
    }

    @Override // j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = y.f10730a[aVar.ordinal()];
            if (i6 == 1) {
                return s(j, getNano(), this.f10516c);
            }
            if (i6 != 2) {
                return A(this.f10514a.c(j, qVar), this.f10516c, this.f10515b);
            }
            ZoneOffset Y6 = ZoneOffset.Y(aVar.f10691b.a(j, aVar));
            return (Y6.equals(this.f10515b) || !this.f10516c.s().f(this.f10514a).contains(Y6)) ? this : new ZonedDateTime(this.f10514a, this.f10516c, Y6);
        }
        return (ZonedDateTime) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            j$.time.temporal.b bVar = (j$.time.temporal.b) sVar;
            if (bVar.compareTo(j$.time.temporal.b.DAYS) >= 0 && bVar != j$.time.temporal.b.FOREVER) {
                return A(this.f10514a.d(j, sVar), this.f10516c, this.f10515b);
            }
            LocalDateTime d6 = this.f10514a.d(j, sVar);
            ZoneOffset zoneOffset = this.f10515b;
            ZoneId zoneId = this.f10516c;
            Objects.requireNonNull(d6, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.s().f(d6).contains(zoneOffset)) {
                return new ZonedDateTime(d6, zoneId, zoneOffset);
            }
            return s(d6.w(zoneOffset), d6.f10503b.f10669d, zoneId);
        }
        return (ZonedDateTime) sVar.s(this, j);
    }

    public ZonedDateTime plusDays(long j) {
        return A(this.f10514a.plusDays(j), this.f10516c, this.f10515b);
    }

    @Override // j$.time.temporal.m
    public final ChronoZonedDateTime a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10714f) {
            return this.f10514a.f10502a;
        }
        return super.b(hVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f10514a.equals(zonedDateTime.f10514a) && this.f10515b.equals(zonedDateTime.f10515b) && this.f10516c.equals(zonedDateTime.f10516c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f10514a.hashCode() ^ this.f10515b.f10512b) ^ Integer.rotateLeft(this.f10516c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f10514a.toString() + this.f10515b.f10513c;
        ZoneOffset zoneOffset = this.f10515b;
        ZoneId zoneId = this.f10516c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new s((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
