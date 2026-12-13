package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC0837b extends Temporal, j$.time.temporal.l, Comparable {
    InterfaceC0837b O(j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    InterfaceC0837b b(long j9, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    InterfaceC0837b d(long j9, TemporalUnit temporalUnit);

    boolean equals(Object obj);

    l h();

    int hashCode();

    InterfaceC0837b m(j$.time.temporal.l lVar);

    @Override // j$.time.temporal.Temporal
    long n(Temporal temporal, TemporalUnit temporalUnit);

    String toString();

    default m v() {
        return h().P(i(j$.time.temporal.a.ERA));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).V();
        }
        return pVar != null && pVar.Y(this);
    }

    @Override // j$.time.temporal.Temporal
    default InterfaceC0837b e(long j9, TemporalUnit temporalUnit) {
        return AbstractC0839d.s(h(), super.e(j9, temporalUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.c()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.a()) {
            return h();
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.DAYS;
        }
        return rVar.j(this);
    }

    @Override // j$.time.temporal.l
    default Temporal c(Temporal temporal) {
        return temporal.b(w(), j$.time.temporal.a.EPOCH_DAY);
    }

    default InterfaceC0840e L(j$.time.l lVar) {
        return C0842g.C(this, lVar);
    }

    default long w() {
        return g(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    default int compareTo(InterfaceC0837b interfaceC0837b) {
        int compare = Long.compare(w(), interfaceC0837b.w());
        if (compare != 0) {
            return compare;
        }
        return ((AbstractC0836a) h()).t().compareTo(interfaceC0837b.h().t());
    }
}
