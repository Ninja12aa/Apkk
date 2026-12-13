package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public interface l extends Comparable {
    InterfaceC0837b A(int i9, int i10);

    List D();

    InterfaceC0837b G(int i9, int i10, int i11);

    InterfaceC0837b N();

    m P(int i9);

    InterfaceC0837b R(Map map, j$.time.format.y yVar);

    String T();

    j$.time.temporal.t W(j$.time.temporal.a aVar);

    boolean equals(Object obj);

    int hashCode();

    InterfaceC0837b r(long j9);

    String t();

    String toString();

    InterfaceC0837b u(TemporalAccessor temporalAccessor);

    int x(m mVar, int i9);

    ChronoZonedDateTime y(Instant instant, ZoneId zoneId);

    static l F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.a(j$.time.temporal.q.a());
        s sVar = s.f13071d;
        if (lVar != null) {
            return lVar;
        }
        Objects.requireNonNull(sVar, "defaultObj");
        return sVar;
    }

    default InterfaceC0840e a0(Temporal temporal) {
        try {
            return u(temporal).L(j$.time.l.K(temporal));
        } catch (j$.time.c e9) {
            throw new j$.time.c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporal.getClass(), e9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [j$.time.chrono.ChronoZonedDateTime] */
    default ChronoZonedDateTime M(Temporal temporal) {
        try {
            ZoneId s5 = ZoneId.s(temporal);
            try {
                temporal = y(Instant.C(temporal), s5);
                return temporal;
            } catch (j$.time.c unused) {
                return k.C(s5, null, C0842g.s(this, a0(temporal)));
            }
        } catch (j$.time.c e9) {
            throw new j$.time.c("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporal.getClass(), e9);
        }
    }
}
