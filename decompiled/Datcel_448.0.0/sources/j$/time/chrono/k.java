package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes2.dex */
final class k implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* renamed from: a, reason: collision with root package name */
    private final transient C0842g f13053a;

    /* renamed from: b, reason: collision with root package name */
    private final transient ZoneOffset f13054b;

    /* renamed from: c, reason: collision with root package name */
    private final transient ZoneId f13055c;

    static ChronoZonedDateTime C(ZoneId zoneId, ZoneOffset zoneOffset, C0842g c0842g) {
        Objects.requireNonNull(c0842g, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new k(zoneId, (ZoneOffset) zoneId, c0842g);
        }
        j$.time.zone.f C8 = zoneId.C();
        LocalDateTime C9 = LocalDateTime.C(c0842g);
        List g2 = C8.g(C9);
        if (g2.size() == 1) {
            zoneOffset = (ZoneOffset) g2.get(0);
        } else if (g2.size() == 0) {
            j$.time.zone.b f9 = C8.f(C9);
            c0842g = c0842g.U(f9.C().C());
            zoneOffset = f9.K();
        } else if (zoneOffset == null || !g2.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) g2.get(0);
        }
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        return new k(zoneId, zoneOffset, c0842g);
    }

    static k K(l lVar, Instant instant, ZoneId zoneId) {
        ZoneOffset d4 = zoneId.C().d(instant);
        Objects.requireNonNull(d4, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        return new k(zoneId, d4, (C0842g) lVar.a0(LocalDateTime.l0(instant.K(), instant.U(), d4)));
    }

    static k s(l lVar, Temporal temporal) {
        k kVar = (k) temporal;
        if (lVar.equals(kVar.h())) {
            return kVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + lVar.t() + ", actual: " + kVar.h().t());
    }

    private k(ZoneId zoneId, ZoneOffset zoneOffset, C0842g c0842g) {
        Objects.requireNonNull(c0842g, "dateTime");
        this.f13053a = c0842g;
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        this.f13054b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f13055c = zoneId;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset E() {
        return this.f13054b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final InterfaceC0840e B() {
        return this.f13053a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId S() {
        return this.f13055c;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime J(ZoneId zoneId) {
        return C(zoneId, this.f13054b, this.f13053a);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime H(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.f13055c.equals(zoneId)) {
            return this;
        }
        return K(h(), Instant.c0(this.f13053a.b0(this.f13054b), r0.o().c0()), zoneId);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return true;
        }
        return pVar != null && pVar.Y(this);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime b(long j9, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            int i9 = AbstractC0845j.f13052a[aVar.ordinal()];
            if (i9 == 1) {
                return d(j9 - Q(), (TemporalUnit) ChronoUnit.SECONDS);
            }
            ZoneId zoneId = this.f13055c;
            C0842g c0842g = this.f13053a;
            if (i9 != 2) {
                return C(zoneId, this.f13054b, c0842g.b(j9, pVar));
            }
            return K(h(), Instant.c0(c0842g.b0(ZoneOffset.h0(aVar.c0(j9))), c0842g.o().c0()), zoneId);
        }
        return s(h(), pVar.q(this, j9));
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime d(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return m(this.f13053a.d(j9, temporalUnit));
        }
        return s(h(), temporalUnit.q(this, j9));
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoZonedDateTime M8 = h().M(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            return this.f13053a.n(M8.H(this.f13054b).B(), temporalUnit);
        }
        Objects.requireNonNull(temporalUnit, "unit");
        return temporalUnit.between(this, M8);
    }

    private Object writeReplace() {
        return new E((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.f13053a);
        objectOutput.writeObject(this.f13054b);
        objectOutput.writeObject(this.f13055c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
    }

    public final int hashCode() {
        return (this.f13053a.hashCode() ^ this.f13054b.hashCode()) ^ Integer.rotateLeft(this.f13055c.hashCode(), 3);
    }

    public final String toString() {
        String c0842g = this.f13053a.toString();
        ZoneOffset zoneOffset = this.f13054b;
        String str = c0842g + zoneOffset.toString();
        ZoneId zoneId = this.f13055c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }
}
