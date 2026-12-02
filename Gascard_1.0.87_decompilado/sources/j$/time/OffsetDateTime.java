package j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class OffsetDateTime implements j$.time.temporal.m, j$.time.temporal.n, Comparable<OffsetDateTime>, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10504c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a, reason: collision with root package name */
    public final LocalDateTime f10505a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f10506b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int b6;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f10506b.equals(offsetDateTime2.f10506b)) {
            b6 = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            b6 = j$.com.android.tools.r8.a.b(this.f10505a.w(this.f10506b), offsetDateTime2.f10505a.w(offsetDateTime2.f10506b));
            if (b6 == 0) {
                b6 = this.f10505a.f10503b.f10669d - offsetDateTime2.f10505a.f10503b.f10669d;
            }
        }
        return b6 == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : b6;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f10500c;
        ZoneOffset zoneOffset = ZoneOffset.f10511g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f10501d;
        ZoneOffset zoneOffset2 = ZoneOffset.f10510f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime s(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset d6 = zoneId.s().d(instant);
        return new OffsetDateTime(LocalDateTime.P(instant.getEpochSecond(), instant.getNano(), d6), d6);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f10505a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f10506b = zoneOffset;
    }

    public final OffsetDateTime F(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f10505a == localDateTime && this.f10506b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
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
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f10505a.l(qVar);
            }
            return ((j$.time.temporal.a) qVar).f10691b;
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = p.f10677a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 == 2) {
                return this.f10506b.f10512b;
            }
            return this.f10505a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = p.f10677a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return this.f10505a.w(this.f10506b);
            }
            if (i6 == 2) {
                return this.f10506b.f10512b;
            }
            return this.f10505a.i(qVar);
        }
        return qVar.P(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f10505a;
    }

    @Override // j$.time.temporal.m
    /* renamed from: k */
    public final j$.time.temporal.m m(g gVar) {
        LocalDateTime localDateTime = this.f10505a;
        return F(localDateTime.a0(gVar, localDateTime.f10503b), this.f10506b);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = p.f10677a[aVar.ordinal()];
            if (i6 == 1) {
                return s(Instant.A(j, this.f10505a.f10503b.f10669d), this.f10506b);
            }
            if (i6 == 2) {
                return F(this.f10505a, ZoneOffset.Y(aVar.f10691b.a(j, aVar)));
            }
            return F(this.f10505a.c(j, qVar), this.f10506b);
        }
        return (OffsetDateTime) qVar.V(this, j);
    }

    @Override // j$.time.temporal.m
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return F(this.f10505a.d(j, sVar), this.f10506b);
        }
        return (OffsetDateTime) sVar.s(this, j);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, sVar).d(1L, sVar) : d(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(h hVar) {
        if (hVar == j$.time.temporal.r.f10712d || hVar == j$.time.temporal.r.f10713e) {
            return this.f10506b;
        }
        if (hVar == j$.time.temporal.r.f10709a) {
            return null;
        }
        if (hVar == j$.time.temporal.r.f10714f) {
            return this.f10505a.f10502a;
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return this.f10505a.f10503b;
        }
        if (hVar == j$.time.temporal.r.f10710b) {
            return j$.time.chrono.s.f10562c;
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        return hVar.k(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m e(j$.time.temporal.m mVar) {
        return mVar.c(this.f10505a.f10502a.K(), j$.time.temporal.a.EPOCH_DAY).c(this.f10505a.f10503b.d0(), j$.time.temporal.a.NANO_OF_DAY).c(this.f10506b.f10512b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f10505a.equals(offsetDateTime.f10505a) && this.f10506b.equals(offsetDateTime.f10506b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10505a.hashCode() ^ this.f10506b.f10512b;
    }

    public final String toString() {
        return this.f10505a.toString() + this.f10506b.f10513c;
    }

    private Object writeReplace() {
        return new s((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
