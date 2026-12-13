package j$.time.temporal;

/* loaded from: classes2.dex */
public interface Temporal extends TemporalAccessor {
    Temporal b(long j9, p pVar);

    Temporal d(long j9, TemporalUnit temporalUnit);

    long n(Temporal temporal, TemporalUnit temporalUnit);

    /* renamed from: j */
    default Temporal m(j$.time.h hVar) {
        return hVar.c(this);
    }

    default Temporal e(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? d(Long.MAX_VALUE, temporalUnit).d(1L, temporalUnit) : d(-j9, temporalUnit);
    }
}
