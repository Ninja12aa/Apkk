package j$.time.temporal;

/* loaded from: classes2.dex */
enum h implements TemporalUnit {
    WEEK_BASED_YEARS("WeekBasedYears", j$.time.e.U(31556952)),
    QUARTER_YEARS("QuarterYears", j$.time.e.U(7889238));


    /* renamed from: a, reason: collision with root package name */
    private final String f13204a;

    /* renamed from: b, reason: collision with root package name */
    private final j$.time.e f13205b;

    h(String str, j$.time.e eVar) {
        this.f13204a = str;
        this.f13205b = eVar;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final j$.time.e s() {
        return this.f13205b;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final Temporal q(Temporal temporal, long j9) {
        int i9 = b.f13200a[ordinal()];
        if (i9 == 1) {
            return temporal.b(Math.addExact(temporal.i(r0), j9), i.f13208c);
        }
        if (i9 == 2) {
            return temporal.d(j9 / 4, ChronoUnit.YEARS).d((j9 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // j$.time.temporal.TemporalUnit
    public final long between(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.n(temporal2, this);
        }
        int i9 = b.f13200a[ordinal()];
        if (i9 == 1) {
            p pVar = i.f13208c;
            return Math.subtractExact(temporal2.g(pVar), temporal.g(pVar));
        }
        if (i9 == 2) {
            return temporal.n(temporal2, ChronoUnit.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f13204a;
    }
}
