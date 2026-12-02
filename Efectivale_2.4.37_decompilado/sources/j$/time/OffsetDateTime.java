package j$.time;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class OffsetDateTime implements j$.time.temporal.m, j$.time.temporal.o, Comparable<OffsetDateTime>, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12124c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a, reason: collision with root package name */
    public final LocalDateTime f12125a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f12126b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int compare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f12126b.equals(offsetDateTime2.f12126b)) {
            compare = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            LocalDateTime localDateTime = this.f12125a;
            ZoneOffset zoneOffset = this.f12126b;
            localDateTime.getClass();
            long w6 = j$.com.android.tools.r8.a.w(localDateTime, zoneOffset);
            LocalDateTime localDateTime2 = offsetDateTime2.f12125a;
            ZoneOffset zoneOffset2 = offsetDateTime2.f12126b;
            localDateTime2.getClass();
            compare = Long.compare(w6, j$.com.android.tools.r8.a.w(localDateTime2, zoneOffset2));
            if (compare == 0) {
                compare = this.f12125a.f12123b.f12266d - offsetDateTime2.f12125a.f12123b.f12266d;
            }
        }
        return compare == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : compare;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f12120c;
        ZoneOffset zoneOffset = ZoneOffset.f12131g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f12121d;
        ZoneOffset zoneOffset2 = ZoneOffset.f12130f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime B(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset d6 = zoneId.B().d(instant);
        return new OffsetDateTime(LocalDateTime.F(instant.f12118a, instant.f12119b, d6), d6);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        this.f12125a = (LocalDateTime) Objects.requireNonNull(localDateTime, "dateTime");
        this.f12126b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    public final OffsetDateTime D(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f12125a == localDateTime && this.f12126b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.h(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f12125a.j(qVar);
            }
            return ((j$.time.temporal.a) qVar).f12290b;
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = o.f12274a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 == 2) {
                return this.f12126b.f12132b;
            }
            return this.f12125a.h(qVar);
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = o.f12274a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    return this.f12126b.f12132b;
                }
                return this.f12125a.v(qVar);
            }
            LocalDateTime localDateTime = this.f12125a;
            ZoneOffset zoneOffset = this.f12126b;
            localDateTime.getClass();
            return j$.com.android.tools.r8.a.w(localDateTime, zoneOffset);
        }
        return qVar.k(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f12125a;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        LocalDateTime localDateTime = this.f12125a;
        return D(localDateTime.K(gVar, localDateTime.f12123b), this.f12126b);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = o.f12274a[aVar.ordinal()];
            if (i6 == 1) {
                return B(Instant.C(j6, this.f12125a.f12123b.f12266d), this.f12126b);
            }
            if (i6 == 2) {
                return D(this.f12125a, ZoneOffset.I(aVar.f12290b.a(j6, aVar)));
            }
            return D(this.f12125a.c(j6, qVar), this.f12126b);
        }
        return (OffsetDateTime) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return D(this.f12125a.d(j6, sVar), this.f12126b);
        }
        return (OffsetDateTime) sVar.h(this, j6);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12311d || aVar == j$.time.temporal.r.f12312e) {
            return this.f12126b;
        }
        if (aVar == j$.time.temporal.r.f12308a) {
            return null;
        }
        if (aVar == j$.time.temporal.r.f12313f) {
            return this.f12125a.f12122a;
        }
        if (aVar == j$.time.temporal.r.f12314g) {
            return this.f12125a.f12123b;
        }
        if (aVar == j$.time.temporal.r.f12309b) {
            return j$.time.chrono.t.f12181c;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m n(j$.time.temporal.m mVar) {
        return mVar.c(this.f12125a.f12122a.w(), j$.time.temporal.a.EPOCH_DAY).c(this.f12125a.f12123b.M(), j$.time.temporal.a.NANO_OF_DAY).c(this.f12126b.f12132b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f12125a.equals(offsetDateTime.f12125a) && this.f12126b.equals(offsetDateTime.f12126b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12125a.hashCode() ^ this.f12126b.f12132b;
    }

    public final String toString() {
        return this.f12125a.toString() + this.f12126b.f12133c;
    }

    private Object writeReplace() {
        return new r((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
