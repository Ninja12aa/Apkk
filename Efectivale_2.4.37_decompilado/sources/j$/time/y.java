package j$.time;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class y implements j$.time.temporal.m, j$.time.chrono.j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a, reason: collision with root package name */
    public final LocalDateTime f12328a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset f12329b;

    /* renamed from: c, reason: collision with root package name */
    public final ZoneId f12330c;

    @Override // j$.time.chrono.j
    public final /* synthetic */ long A() {
        return j$.com.android.tools.r8.a.x(this);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return j$.com.android.tools.r8.a.k(this, (j$.time.chrono.j) obj);
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.m a() {
        return ((g) f()).a();
    }

    public static y B(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new y(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f B = zoneId.B();
        List f6 = B.f(localDateTime);
        if (f6.size() == 1) {
            zoneOffset = (ZoneOffset) f6.get(0);
        } else if (f6.size() != 0) {
            if (zoneOffset == null || !f6.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) Objects.requireNonNull((ZoneOffset) f6.get(0), "offset");
            }
        } else {
            Object e6 = B.e(localDateTime);
            j$.time.zone.b bVar = e6 instanceof j$.time.zone.b ? (j$.time.zone.b) e6 : null;
            localDateTime = localDateTime.H(d.h(bVar.f12337d.f12132b - bVar.f12336c.f12132b, 0).f12196a);
            zoneOffset = bVar.f12337d;
        }
        return new y(localDateTime, zoneId, zoneOffset);
    }

    public static y n(long j6, int i6, ZoneId zoneId) {
        ZoneOffset d6 = zoneId.B().d(Instant.C(j6, i6));
        return new y(LocalDateTime.F(j6, i6, d6), zoneId, d6);
    }

    public y(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f12328a = localDateTime;
        this.f12329b = zoneOffset;
        this.f12330c = zoneId;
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
            if (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).f12290b;
            }
            return this.f12328a.j(qVar);
        }
        return qVar.i(this);
    }

    @Override // j$.time.temporal.n
    public final int h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = x.f12327a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 == 2) {
                return this.f12329b.f12132b;
            }
            return this.f12328a.h(qVar);
        }
        return j$.com.android.tools.r8.a.m(this, qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = x.f12327a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return j$.com.android.tools.r8.a.x(this);
            }
            if (i6 == 2) {
                return this.f12329b.f12132b;
            }
            return this.f12328a.v(qVar);
        }
        return qVar.k(this);
    }

    @Override // j$.time.chrono.j
    public final ZoneOffset g() {
        return this.f12329b;
    }

    @Override // j$.time.chrono.j
    public final ZoneId u() {
        return this.f12330c;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.j q(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f12330c.equals(zoneId) ? this : B(this.f12328a, zoneId, this.f12329b);
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.e o() {
        return this.f12328a;
    }

    @Override // j$.time.chrono.j
    public final j$.time.chrono.b f() {
        return this.f12328a.f12122a;
    }

    @Override // j$.time.chrono.j
    public final j b() {
        return this.f12328a.f12123b;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m i(g gVar) {
        return B(LocalDateTime.E(gVar, this.f12328a.f12123b), this.f12330c, this.f12329b);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j6, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = x.f12327a[aVar.ordinal()];
            if (i6 == 1) {
                return n(j6, this.f12328a.f12123b.f12266d, this.f12330c);
            }
            if (i6 != 2) {
                return B(this.f12328a.c(j6, qVar), this.f12330c, this.f12329b);
            }
            ZoneOffset I = ZoneOffset.I(aVar.f12290b.a(j6, aVar));
            return (I.equals(this.f12329b) || !this.f12330c.B().f(this.f12328a).contains(I)) ? this : new y(this.f12328a, this.f12330c, I);
        }
        return (y) qVar.n(this, j6);
    }

    @Override // j$.time.temporal.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final y d(long j6, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            j$.time.temporal.b bVar = (j$.time.temporal.b) sVar;
            if (bVar.compareTo(j$.time.temporal.b.DAYS) >= 0 && bVar != j$.time.temporal.b.FOREVER) {
                return B(this.f12328a.d(j6, sVar), this.f12330c, this.f12329b);
            }
            LocalDateTime d6 = this.f12328a.d(j6, sVar);
            ZoneOffset zoneOffset = this.f12329b;
            ZoneId zoneId = this.f12330c;
            Objects.requireNonNull(d6, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.B().f(d6).contains(zoneOffset)) {
                return new y(d6, zoneId, zoneOffset);
            }
            d6.getClass();
            return n(j$.com.android.tools.r8.a.w(d6, zoneOffset), d6.f12123b.f12266d, zoneId);
        }
        return (y) sVar.h(this, j6);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m r(long j6, j$.time.temporal.b bVar) {
        return j6 == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1L, bVar) : d(-j6, bVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.f12313f) {
            return this.f12328a.f12122a;
        }
        return j$.com.android.tools.r8.a.u(this, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f12328a.equals(yVar.f12328a) && this.f12329b.equals(yVar.f12329b) && this.f12330c.equals(yVar.f12330c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f12328a.hashCode() ^ this.f12329b.f12132b) ^ Integer.rotateLeft(this.f12330c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f12328a.toString() + this.f12329b.f12133c;
        ZoneOffset zoneOffset = this.f12329b;
        ZoneId zoneId = this.f12330c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new r((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
