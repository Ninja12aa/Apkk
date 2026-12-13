package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC0837b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends InterfaceC0837b> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    InterfaceC0840e B();

    ZoneOffset E();

    ChronoZonedDateTime H(ZoneId zoneId);

    ChronoZonedDateTime J(ZoneId zoneId);

    ZoneId S();

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime b(long j9, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime d(long j9, TemporalUnit temporalUnit);

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).C();
            }
            return B().l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int i(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = AbstractC0844i.f13051a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i9 == 2) {
                return E().e0();
            }
            return B().i(pVar);
        }
        return super.i(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i9 = AbstractC0844i.f13051a[((j$.time.temporal.a) pVar).ordinal()];
            if (i9 == 1) {
                return Q();
            }
            if (i9 == 2) {
                return E().e0();
            }
            return B().g(pVar);
        }
        return pVar.s(this);
    }

    default InterfaceC0837b p() {
        return B().p();
    }

    default j$.time.l o() {
        return B().o();
    }

    default l h() {
        return p().h();
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime m(j$.time.temporal.l lVar) {
        return k.s(h(), lVar.c(this));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    default ChronoZonedDateTime e(long j9, ChronoUnit chronoUnit) {
        return k.s(h(), super.e(j9, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.g()) {
            return S();
        }
        if (rVar == j$.time.temporal.q.d()) {
            return E();
        }
        if (rVar == j$.time.temporal.q.c()) {
            return o();
        }
        if (rVar == j$.time.temporal.q.a()) {
            return h();
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.j(this);
    }

    default Instant toInstant() {
        return Instant.c0(Q(), o().c0());
    }

    default long Q() {
        return ((p().w() * 86400) + o().p0()) - E().e0();
    }

    @Override // java.lang.Comparable
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int compare = Long.compare(Q(), chronoZonedDateTime.Q());
        return (compare == 0 && (compare = o().c0() - chronoZonedDateTime.o().c0()) == 0 && (compare = B().compareTo(chronoZonedDateTime.B())) == 0 && (compare = S().t().compareTo(chronoZonedDateTime.S().t())) == 0) ? ((AbstractC0836a) h()).t().compareTo(chronoZonedDateTime.h().t()) : compare;
    }

    default boolean isBefore(ChronoZonedDateTime<?> chronoZonedDateTime) {
        long Q8 = Q();
        long Q9 = chronoZonedDateTime.Q();
        if (Q8 >= Q9) {
            return Q8 == Q9 && o().c0() < chronoZonedDateTime.o().c0();
        }
        return true;
    }
}
