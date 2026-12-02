package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.format.w;
import j$.time.format.x;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class h implements q {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f10695a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ h[] f10696b;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f10696b.clone();
    }

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final u I() {
                return u.g(90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(a.DAY_OF_YEAR) || !temporalAccessor.h(a.MONTH_OF_YEAR) || !temporalAccessor.h(a.YEAR)) {
                    return false;
                }
                h hVar2 = j.f10699a;
                return j$.time.chrono.l.r(temporalAccessor).equals(j$.time.chrono.s.f10562c);
            }

            @Override // j$.time.temporal.q
            public final u A(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                long i6 = temporalAccessor.i(h.QUARTER_OF_YEAR);
                if (i6 == 1) {
                    long i7 = temporalAccessor.i(a.YEAR);
                    j$.time.chrono.s.f10562c.getClass();
                    return j$.time.chrono.s.X(i7) ? u.f(1L, 91L) : u.f(1L, 90L);
                }
                if (i6 == 2) {
                    return u.f(1L, 91L);
                }
                if (i6 == 3 || i6 == 4) {
                    return u.f(1L, 92L);
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                int g6 = temporalAccessor.g(a.DAY_OF_YEAR);
                int g7 = temporalAccessor.g(a.MONTH_OF_YEAR);
                long i6 = temporalAccessor.i(a.YEAR);
                int i7 = (g7 - 1) / 3;
                j$.time.chrono.s.f10562c.getClass();
                return g6 - h.f10695a[i7 + (j$.time.chrono.s.X(i6) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final m V(m mVar, long j) {
                long P6 = P(mVar);
                I().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return mVar.c((j - P6) + mVar.i(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor F(Map map, w wVar, x xVar) {
                long j;
                j$.time.g gVar;
                a aVar = a.YEAR;
                Long l4 = (Long) map.get(aVar);
                q qVar = h.QUARTER_OF_YEAR;
                Long l6 = (Long) map.get(qVar);
                if (l4 == null || l6 == null) {
                    return null;
                }
                int a6 = aVar.f10691b.a(l4.longValue(), aVar);
                long longValue = ((Long) map.get(h.DAY_OF_QUARTER)).longValue();
                h hVar2 = j.f10699a;
                if (j$.time.chrono.l.r(wVar).equals(j$.time.chrono.s.f10562c)) {
                    if (xVar == x.LENIENT) {
                        gVar = j$.time.g.b0(a6, 1, 1).g0(Math.multiplyExact(j$.com.android.tools.r8.a.q(l6.longValue(), 1L), 3));
                        j = j$.com.android.tools.r8.a.q(longValue, 1L);
                    } else {
                        j$.time.g b02 = j$.time.g.b0(a6, ((qVar.I().a(l6.longValue(), qVar) - 1) * 3) + 1, 1);
                        if (longValue < 1 || longValue > 90) {
                            if (xVar == x.STRICT) {
                                A(b02).b(longValue, this);
                            } else {
                                I().b(longValue, this);
                            }
                        }
                        j = longValue - 1;
                        gVar = b02;
                    }
                    map.remove(this);
                    map.remove(aVar);
                    map.remove(qVar);
                    return gVar.f0(j);
                }
                throw new RuntimeException("Resolve requires IsoChronology");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final u I() {
                return u.f(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(a.MONTH_OF_YEAR)) {
                    return false;
                }
                h hVar3 = j.f10699a;
                return j$.time.chrono.l.r(temporalAccessor).equals(j$.time.chrono.s.f10562c);
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.i(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.q
            public final u A(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final m V(m mVar, long j) {
                long P6 = P(mVar);
                I().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return mVar.c(((j - P6) * 3) + mVar.i(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final u I() {
                return u.g(52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar4 = j.f10699a;
                return j$.time.chrono.l.r(temporalAccessor).equals(j$.time.chrono.s.f10562c);
            }

            @Override // j$.time.temporal.q
            public final u A(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return h.a0(j$.time.g.F(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return h.X(j$.time.g.F(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final m V(m mVar, long j) {
                I().b(j, this);
                return mVar.d(j$.com.android.tools.r8.a.q(j, P(mVar)), b.WEEKS);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor F(Map map, w wVar, x xVar) {
                j$.time.g c6;
                long j;
                long j6;
                q qVar = h.WEEK_BASED_YEAR;
                Long l4 = (Long) map.get(qVar);
                a aVar = a.DAY_OF_WEEK;
                Long l6 = (Long) map.get(aVar);
                if (l4 == null || l6 == null) {
                    return null;
                }
                int a6 = qVar.I().a(l4.longValue(), qVar);
                long longValue = ((Long) map.get(h.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                h hVar4 = j.f10699a;
                if (j$.time.chrono.l.r(wVar).equals(j$.time.chrono.s.f10562c)) {
                    j$.time.g b02 = j$.time.g.b0(a6, 1, 4);
                    if (xVar == x.LENIENT) {
                        long longValue2 = l6.longValue();
                        if (longValue2 > 7) {
                            long j7 = longValue2 - 1;
                            j = 1;
                            b02 = b02.h0(j7 / 7);
                            j6 = j7 % 7;
                        } else {
                            j = 1;
                            if (longValue2 < 1) {
                                b02 = b02.h0(j$.com.android.tools.r8.a.q(longValue2, 7L) / 7);
                                j6 = (longValue2 + 6) % 7;
                            }
                            c6 = b02.h0(j$.com.android.tools.r8.a.q(longValue, j)).c(longValue2, aVar);
                        }
                        longValue2 = j6 + j;
                        c6 = b02.h0(j$.com.android.tools.r8.a.q(longValue, j)).c(longValue2, aVar);
                    } else {
                        int a7 = aVar.f10691b.a(l6.longValue(), aVar);
                        if (longValue < 1 || longValue > 52) {
                            if (xVar == x.STRICT) {
                                h.a0(b02).b(longValue, this);
                            } else {
                                I().b(longValue, this);
                            }
                        }
                        c6 = b02.h0(longValue - 1).c(a7, aVar);
                    }
                    map.remove(this);
                    map.remove(qVar);
                    map.remove(aVar);
                    return c6;
                }
                throw new RuntimeException("Resolve requires IsoChronology");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final u I() {
                return a.YEAR.f10691b;
            }

            @Override // j$.time.temporal.q
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar5 = j.f10699a;
                return j$.time.chrono.l.r(temporalAccessor).equals(j$.time.chrono.s.f10562c);
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return h.Y(j$.time.g.F(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final u A(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final m V(m mVar, long j) {
                if (!s(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                int a6 = a.YEAR.f10691b.a(j, h.WEEK_BASED_YEAR);
                j$.time.g F6 = j$.time.g.F(mVar);
                int g6 = F6.g(a.DAY_OF_WEEK);
                int X6 = h.X(F6);
                if (X6 == 53 && h.Z(a6) == 52) {
                    X6 = 52;
                }
                return mVar.m(j$.time.g.b0(a6, 1, 4).f0(((X6 - 1) * 7) + (g6 - r6.g(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        f10696b = new h[]{hVar, hVar2, hVar3, hVar4};
        f10695a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static u a0(j$.time.g gVar) {
        return u.f(1L, Z(Y(gVar)));
    }

    public static int Z(int i6) {
        j$.time.g b02 = j$.time.g.b0(i6, 1, 1);
        if (b02.P() != DayOfWeek.THURSDAY) {
            return (b02.P() == DayOfWeek.WEDNESDAY && b02.Y()) ? 53 : 52;
        }
        return 53;
    }

    public static int X(j$.time.g gVar) {
        int ordinal = gVar.P().ordinal();
        int V5 = gVar.V() - 1;
        int i6 = (3 - ordinal) + V5;
        int i7 = i6 - ((i6 / 7) * 7);
        int i8 = i7 - 3;
        if (i8 < -3) {
            i8 = i7 + 4;
        }
        if (V5 >= i8) {
            int i9 = ((V5 - i8) / 7) + 1;
            if (i9 != 53 || i8 == -3 || (i8 == -2 && gVar.Y())) {
                return i9;
            }
            return 1;
        }
        if (gVar.V() != 180) {
            gVar = j$.time.g.d0(gVar.f10655a, 180);
        }
        return (int) a0(gVar.i0(-1L)).f10719d;
    }

    public static int Y(j$.time.g gVar) {
        int i6 = gVar.f10655a;
        int V5 = gVar.V();
        if (V5 <= 3) {
            return V5 - gVar.P().ordinal() < -2 ? i6 - 1 : i6;
        }
        if (V5 >= 363) {
            return ((V5 - 363) - (gVar.Y() ? 1 : 0)) - gVar.P().ordinal() >= 0 ? i6 + 1 : i6;
        }
        return i6;
    }
}
