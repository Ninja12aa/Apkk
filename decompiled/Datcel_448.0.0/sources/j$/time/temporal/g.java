package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.format.y;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
abstract class g implements p {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f13201a;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ g[] f13202b;

    @Override // j$.time.temporal.p
    public final boolean V() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f13202b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.p
            public final t C() {
                return t.k(90L, 92L);
            }

            @Override // j$.time.temporal.p
            public final boolean Y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(a.DAY_OF_YEAR) || !temporalAccessor.f(a.MONTH_OF_YEAR) || !temporalAccessor.f(a.YEAR)) {
                    return false;
                }
                p pVar = i.f13206a;
                return j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d);
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                long g2 = temporalAccessor.g(g.QUARTER_OF_YEAR);
                if (g2 == 1) {
                    long g9 = temporalAccessor.g(a.YEAR);
                    j$.time.chrono.s.f13071d.getClass();
                    return j$.time.chrono.s.c0(g9) ? t.j(1L, 91L) : t.j(1L, 90L);
                }
                if (g2 == 2) {
                    return t.j(1L, 91L);
                }
                if (g2 == 3 || g2 == 4) {
                    return t.j(1L, 92L);
                }
                return C();
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                int[] iArr;
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                int i9 = temporalAccessor.i(a.DAY_OF_YEAR);
                int i10 = temporalAccessor.i(a.MONTH_OF_YEAR);
                long g2 = temporalAccessor.g(a.YEAR);
                iArr = g.f13201a;
                int i11 = (i10 - 1) / 3;
                j$.time.chrono.s.f13071d.getClass();
                return i9 - iArr[i11 + (j$.time.chrono.s.c0(g2) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j9) {
                long s5 = s(temporal);
                C().b(j9, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.b((j9 - s5) + temporal.g(aVar), aVar);
            }

            @Override // j$.time.temporal.p
            public final TemporalAccessor U(HashMap hashMap, TemporalAccessor temporalAccessor, y yVar) {
                long j9;
                j$.time.h hVar;
                a aVar = a.YEAR;
                Long l = (Long) hashMap.get(aVar);
                p pVar = g.QUARTER_OF_YEAR;
                Long l8 = (Long) hashMap.get(pVar);
                if (l == null || l8 == null) {
                    return null;
                }
                int c02 = aVar.c0(l.longValue());
                long longValue = ((Long) hashMap.get(g.DAY_OF_QUARTER)).longValue();
                p pVar2 = i.f13206a;
                if (!j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d)) {
                    throw new j$.time.c("Resolve requires IsoChronology");
                }
                if (yVar == y.LENIENT) {
                    hVar = j$.time.h.l0(c02, 1, 1).r0(Math.multiplyExact(Math.subtractExact(l8.longValue(), 1L), 3));
                    j9 = Math.subtractExact(longValue, 1L);
                } else {
                    j$.time.h l02 = j$.time.h.l0(c02, ((pVar.C().a(l8.longValue(), pVar) - 1) * 3) + 1, 1);
                    if (longValue < 1 || longValue > 90) {
                        if (yVar == y.STRICT) {
                            K(l02).b(longValue, this);
                        } else {
                            C().b(longValue, this);
                        }
                    }
                    j9 = longValue - 1;
                    hVar = l02;
                }
                hashMap.remove(this);
                hashMap.remove(aVar);
                hashMap.remove(pVar);
                return hVar.q0(j9);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final t C() {
                return t.j(1L, 4L);
            }

            @Override // j$.time.temporal.p
            public final boolean Y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(a.MONTH_OF_YEAR)) {
                    return false;
                }
                p pVar = i.f13206a;
                return j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d);
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.g(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return C();
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j9) {
                long s5 = s(temporal);
                C().b(j9, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.b(((j9 - s5) * 3) + temporal.g(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final t C() {
                return t.k(52L, 53L);
            }

            @Override // j$.time.temporal.p
            public final boolean Y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(a.EPOCH_DAY)) {
                    return false;
                }
                p pVar = i.f13206a;
                return j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d);
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.g0(j$.time.h.K(temporalAccessor));
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.d0(j$.time.h.K(temporalAccessor));
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j9) {
                C().b(j9, this);
                return temporal.d(Math.subtractExact(j9, s(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.p
            public final TemporalAccessor U(HashMap hashMap, TemporalAccessor temporalAccessor, y yVar) {
                j$.time.h b9;
                long j9;
                long j10;
                p pVar = g.WEEK_BASED_YEAR;
                Long l = (Long) hashMap.get(pVar);
                a aVar = a.DAY_OF_WEEK;
                Long l8 = (Long) hashMap.get(aVar);
                if (l == null || l8 == null) {
                    return null;
                }
                int a2 = pVar.C().a(l.longValue(), pVar);
                long longValue = ((Long) hashMap.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                p pVar2 = i.f13206a;
                if (j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d)) {
                    j$.time.h l02 = j$.time.h.l0(a2, 1, 4);
                    if (yVar == y.LENIENT) {
                        long longValue2 = l8.longValue();
                        if (longValue2 > 7) {
                            long j11 = longValue2 - 1;
                            j9 = 1;
                            l02 = l02.s0(j11 / 7);
                            j10 = j11 % 7;
                        } else {
                            j9 = 1;
                            if (longValue2 < 1) {
                                l02 = l02.s0(Math.subtractExact(longValue2, 7L) / 7);
                                j10 = (longValue2 + 6) % 7;
                            }
                            b9 = l02.s0(Math.subtractExact(longValue, j9)).b(longValue2, aVar);
                        }
                        longValue2 = j10 + j9;
                        b9 = l02.s0(Math.subtractExact(longValue, j9)).b(longValue2, aVar);
                    } else {
                        int c02 = aVar.c0(l8.longValue());
                        if (longValue < 1 || longValue > 52) {
                            if (yVar == y.STRICT) {
                                g.g0(l02).b(longValue, this);
                            } else {
                                C().b(longValue, this);
                            }
                        }
                        b9 = l02.s0(longValue - 1).b(c02, aVar);
                    }
                    hashMap.remove(this);
                    hashMap.remove(pVar);
                    hashMap.remove(aVar);
                    return b9;
                }
                throw new j$.time.c("Resolve requires IsoChronology");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final t C() {
                return a.YEAR.C();
            }

            @Override // j$.time.temporal.p
            public final boolean Y(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(a.EPOCH_DAY)) {
                    return false;
                }
                p pVar = i.f13206a;
                return j$.time.chrono.l.F(temporalAccessor).equals(j$.time.chrono.s.f13071d);
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                int h02;
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                h02 = g.h0(j$.time.h.K(temporalAccessor));
                return h02;
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                return C();
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j9) {
                int i02;
                if (!Y(temporal)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                int a2 = a.YEAR.C().a(j9, g.WEEK_BASED_YEAR);
                j$.time.h K8 = j$.time.h.K(temporal);
                int i9 = K8.i(a.DAY_OF_WEEK);
                int d0 = g.d0(K8);
                if (d0 == 53) {
                    i02 = g.i0(a2);
                    if (i02 == 52) {
                        d0 = 52;
                    }
                }
                return temporal.m(j$.time.h.l0(a2, 1, 4).q0(((d0 - 1) * 7) + (i9 - r6.i(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        f13202b = new g[]{gVar, gVar2, gVar3, gVar4};
        f13201a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    static t g0(j$.time.h hVar) {
        return t.j(1L, i0(h0(hVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i0(int i9) {
        j$.time.h l02 = j$.time.h.l0(i9, 1, 1);
        if (l02.Y() != DayOfWeek.THURSDAY) {
            return (l02.Y() == DayOfWeek.WEDNESDAY && l02.h0()) ? 53 : 52;
        }
        return 53;
    }

    static int d0(j$.time.h hVar) {
        int ordinal = hVar.Y().ordinal();
        int c02 = hVar.c0() - 1;
        int i9 = (3 - ordinal) + c02;
        int i10 = i9 - ((i9 / 7) * 7);
        int i11 = i10 - 3;
        if (i11 < -3) {
            i11 = i10 + 4;
        }
        if (c02 < i11) {
            return (int) t.j(1L, i0(h0(hVar.x0(180).t0(-1L)))).d();
        }
        int i12 = ((c02 - i11) / 7) + 1;
        if (i12 != 53 || i11 == -3 || (i11 == -2 && hVar.h0())) {
            return i12;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h0(j$.time.h hVar) {
        int f02 = hVar.f0();
        int c02 = hVar.c0();
        if (c02 <= 3) {
            return c02 - hVar.Y().ordinal() < -2 ? f02 - 1 : f02;
        }
        if (c02 >= 363) {
            return ((c02 - 363) - (hVar.h0() ? 1 : 0)) - hVar.Y().ordinal() >= 0 ? f02 + 1 : f02;
        }
        return f02;
    }
}
