package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC1194b;

/* loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends InterfaceC1194b> extends j$.time.temporal.m, Comparable<ChronoZonedDateTime<?>> {
    ChronoZonedDateTime D(ZoneId zoneId);

    ZoneId J();

    @Override // j$.time.temporal.m
    ChronoZonedDateTime c(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    ChronoZonedDateTime d(long j, j$.time.temporal.s sVar);

    ZoneOffset o();

    InterfaceC1197e x();

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.u l(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar != j$.time.temporal.a.INSTANT_SECONDS && qVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return x().l(qVar);
            }
            return ((j$.time.temporal.a) qVar).f10691b;
        }
        return qVar.A(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = AbstractC1201i.f10541a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 != 2) {
                return x().g(qVar);
            }
            return o().f10512b;
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = AbstractC1201i.f10541a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                return W();
            }
            if (i6 != 2) {
                return x().i(qVar);
            }
            return o().f10512b;
        }
        return qVar.P(this);
    }

    default InterfaceC1194b n() {
        return x().n();
    }

    default j$.time.k j() {
        return x().j();
    }

    default l f() {
        return n().f();
    }

    @Override // j$.time.temporal.m
    default ChronoZonedDateTime m(j$.time.temporal.n nVar) {
        return k.s(f(), nVar.e(this));
    }

    @Override // j$.time.temporal.m
    default ChronoZonedDateTime a(long j, j$.time.temporal.s sVar) {
        return k.s(f(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object b(j$.time.h hVar) {
        if (hVar == j$.time.temporal.r.f10713e || hVar == j$.time.temporal.r.f10709a) {
            return J();
        }
        if (hVar == j$.time.temporal.r.f10712d) {
            return o();
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return j();
        }
        if (hVar == j$.time.temporal.r.f10710b) {
            return f();
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return j$.time.temporal.b.NANOS;
        }
        return hVar.k(this);
    }

    default Instant toInstant() {
        return Instant.A(W(), j().f10669d);
    }

    default long W() {
        return ((n().K() * 86400) + j().e0()) - o().f10512b;
    }

    @Override // java.lang.Comparable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int b6 = j$.com.android.tools.r8.a.b(W(), chronoZonedDateTime.W());
        return (b6 == 0 && (b6 = j().f10669d - chronoZonedDateTime.j().f10669d) == 0 && (b6 = x().compareTo(chronoZonedDateTime.x())) == 0 && (b6 = J().q().compareTo(chronoZonedDateTime.J().q())) == 0) ? ((AbstractC1193a) f()).q().compareTo(chronoZonedDateTime.f().q()) : b6;
    }

    default boolean isBefore(ChronoZonedDateTime<?> chronoZonedDateTime) {
        long W6 = W();
        long W7 = chronoZonedDateTime.W();
        if (W6 >= W7) {
            return W6 == W7 && j().f10669d < chronoZonedDateTime.j().f10669d;
        }
        return true;
    }
}
