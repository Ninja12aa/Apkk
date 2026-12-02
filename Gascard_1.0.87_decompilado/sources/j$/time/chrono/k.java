package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class k implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* renamed from: a, reason: collision with root package name */
    public final transient C1199g f10543a;

    /* renamed from: b, reason: collision with root package name */
    public final transient ZoneOffset f10544b;

    /* renamed from: c, reason: collision with root package name */
    public final transient ZoneId f10545c;

    public static k A(ZoneId zoneId, ZoneOffset zoneOffset, C1199g c1199g) {
        Objects.requireNonNull(c1199g, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new k(zoneId, (ZoneOffset) zoneId, c1199g);
        }
        j$.time.zone.f s6 = zoneId.s();
        LocalDateTime A6 = LocalDateTime.A(c1199g);
        List f2 = s6.f(A6);
        if (f2.size() == 1) {
            zoneOffset = (ZoneOffset) f2.get(0);
        } else if (f2.size() != 0) {
            if (zoneOffset == null || !f2.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) f2.get(0);
            }
            c1199g = c1199g;
        } else {
            Object e5 = s6.e(A6);
            j$.time.zone.b bVar = e5 instanceof j$.time.zone.b ? (j$.time.zone.b) e5 : null;
            c1199g = c1199g.F(c1199g.f10534a, 0L, 0L, j$.time.d.A(bVar.f10737d.f10512b - bVar.f10736c.f10512b, 0).f10578a, 0L);
            zoneOffset = bVar.f10737d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new k(zoneId, zoneOffset, c1199g);
    }

    public static k F(l lVar, Instant instant, ZoneId zoneId) {
        ZoneOffset d6 = zoneId.s().d(instant);
        Objects.requireNonNull(d6, "offset");
        return new k(zoneId, d6, (C1199g) lVar.H(LocalDateTime.P(instant.getEpochSecond(), instant.getNano(), d6)));
    }

    public static k s(l lVar, j$.time.temporal.m mVar) {
        k kVar = (k) mVar;
        if (lVar.equals(kVar.f())) {
            return kVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + lVar.q() + ", actual: " + kVar.f().q());
    }

    public k(ZoneId zoneId, ZoneOffset zoneOffset, C1199g c1199g) {
        Objects.requireNonNull(c1199g, "dateTime");
        this.f10543a = c1199g;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f10544b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f10545c = zoneId;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset o() {
        return this.f10544b;
    }

    public final int hashCode() {
        return (this.f10543a.hashCode() ^ this.f10544b.f10512b) ^ Integer.rotateLeft(this.f10545c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f10543a.toString() + this.f10544b.f10513c;
        ZoneOffset zoneOffset = this.f10544b;
        ZoneId zoneId = this.f10545c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC1197e x() {
        return this.f10543a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId J() {
        return this.f10545c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime D(ZoneId zoneId) {
        return A(zoneId, this.f10544b, this.f10543a);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return true;
        }
        return qVar != null && qVar.s(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.m
    public final ChronoZonedDateTime c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i6 = AbstractC1202j.f10542a[aVar.ordinal()];
            if (i6 == 1) {
                return d(j - W(), (j$.time.temporal.s) j$.time.temporal.b.SECONDS);
            }
            if (i6 == 2) {
                ZoneOffset Y6 = ZoneOffset.Y(aVar.f10691b.a(j, aVar));
                return F(f(), Instant.A(this.f10543a.w(Y6), r5.f10535b.f10669d), this.f10545c);
            }
            return A(this.f10545c, this.f10544b, this.f10543a.c(j, qVar));
        }
        return s(f(), qVar.V(this, j));
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.m
    public final ChronoZonedDateTime d(long j, j$.time.temporal.s sVar) {
        if (sVar instanceof j$.time.temporal.b) {
            return m(this.f10543a.d(j, sVar));
        }
        return s(f(), sVar.s(this, j));
    }

    private Object writeReplace() {
        return new E((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
    }
}
