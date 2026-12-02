package j$.time.temporal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class h implements q {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f12294a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ h[] f12295b;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f12295b.clone();
    }

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final u j() {
                return u.f(90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final boolean h(n nVar) {
                if (!nVar.e(a.DAY_OF_YEAR) || !nVar.e(a.MONTH_OF_YEAR) || !nVar.e(a.YEAR)) {
                    return false;
                }
                h hVar2 = j.f12298a;
                return j$.com.android.tools.r8.a.y(nVar).equals(j$.time.chrono.t.f12181c);
            }

            @Override // j$.time.temporal.q
            public final u i(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                long v6 = nVar.v(h.QUARTER_OF_YEAR);
                if (v6 == 1) {
                    long v7 = nVar.v(a.YEAR);
                    j$.time.chrono.t.f12181c.getClass();
                    return j$.time.chrono.t.i(v7) ? u.e(1L, 91L) : u.e(1L, 90L);
                }
                if (v6 == 2) {
                    return u.e(1L, 91L);
                }
                if (v6 == 3 || v6 == 4) {
                    return u.e(1L, 92L);
                }
                return j();
            }

            @Override // j$.time.temporal.q
            public final long k(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                int h6 = nVar.h(a.DAY_OF_YEAR);
                int h7 = nVar.h(a.MONTH_OF_YEAR);
                long v6 = nVar.v(a.YEAR);
                int i6 = (h7 - 1) / 3;
                j$.time.chrono.t.f12181c.getClass();
                return h6 - h.f12294a[i6 + (j$.time.chrono.t.i(v6) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final m n(m mVar, long j6) {
                long k6 = k(mVar);
                j().b(j6, this);
                a aVar = a.DAY_OF_YEAR;
                return mVar.c((j6 - k6) + mVar.v(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final u j() {
                return u.e(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final boolean h(n nVar) {
                if (!nVar.e(a.MONTH_OF_YEAR)) {
                    return false;
                }
                h hVar3 = j.f12298a;
                return j$.com.android.tools.r8.a.y(nVar).equals(j$.time.chrono.t.f12181c);
            }

            @Override // j$.time.temporal.q
            public final long k(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return (nVar.v(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.q
            public final u i(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: QuarterOfYear");
                }
                return j();
            }

            @Override // j$.time.temporal.q
            public final m n(m mVar, long j6) {
                long k6 = k(mVar);
                j().b(j6, this);
                a aVar = a.MONTH_OF_YEAR;
                return mVar.c(((j6 - k6) * 3) + mVar.v(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final u j() {
                return u.f(52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final boolean h(n nVar) {
                if (!nVar.e(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar4 = j.f12298a;
                return j$.com.android.tools.r8.a.y(nVar).equals(j$.time.chrono.t.f12181c);
            }

            @Override // j$.time.temporal.q
            public final u i(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return u.e(1L, h.B(h.v(j$.time.g.D(nVar))));
            }

            @Override // j$.time.temporal.q
            public final long k(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
                }
                return h.r(j$.time.g.D(nVar));
            }

            @Override // j$.time.temporal.q
            public final m n(m mVar, long j6) {
                j().b(j6, this);
                return mVar.d(j$.com.android.tools.r8.a.F(j6, k(mVar)), b.WEEKS);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final u j() {
                return a.YEAR.f12290b;
            }

            @Override // j$.time.temporal.q
            public final boolean h(n nVar) {
                if (!nVar.e(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar5 = j.f12298a;
                return j$.com.android.tools.r8.a.y(nVar).equals(j$.time.chrono.t.f12181c);
            }

            @Override // j$.time.temporal.q
            public final long k(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return h.v(j$.time.g.D(nVar));
            }

            @Override // j$.time.temporal.q
            public final u i(n nVar) {
                if (!h(nVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                return j();
            }

            @Override // j$.time.temporal.q
            public final m n(m mVar, long j6) {
                if (!h(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                int a7 = a.YEAR.f12290b.a(j6, h.WEEK_BASED_YEAR);
                j$.time.g D = j$.time.g.D(mVar);
                int h6 = D.h(a.DAY_OF_WEEK);
                int r6 = h.r(D);
                if (r6 == 53 && h.B(a7) == 52) {
                    r6 = 52;
                }
                return mVar.i(j$.time.g.J(a7, 1, 4).M(((r6 - 1) * 7) + (h6 - r6.h(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        f12295b = new h[]{hVar, hVar2, hVar3, hVar4};
        f12294a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int B(int i6) {
        j$.time.g J = j$.time.g.J(i6, 1, 1);
        if (J.F() != j$.time.c.THURSDAY) {
            return (J.F() == j$.time.c.WEDNESDAY && J.H()) ? 53 : 52;
        }
        return 53;
    }

    public static int r(j$.time.g gVar) {
        int ordinal = gVar.F().ordinal();
        int G = gVar.G() - 1;
        int i6 = (3 - ordinal) + G;
        int i7 = i6 - ((i6 / 7) * 7);
        int i8 = i7 - 3;
        if (i8 < -3) {
            i8 = i7 + 4;
        }
        if (G < i8) {
            return (int) u.e(1L, B(v(gVar.S(180).O(-1L)))).f12318d;
        }
        int i9 = ((G - i8) / 7) + 1;
        if (i9 != 53 || i8 == -3 || (i8 == -2 && gVar.H())) {
            return i9;
        }
        return 1;
    }

    public static int v(j$.time.g gVar) {
        int i6 = gVar.f12253a;
        int G = gVar.G();
        if (G <= 3) {
            return G - gVar.F().ordinal() < -2 ? i6 - 1 : i6;
        }
        if (G >= 363) {
            return ((G - 363) - (gVar.H() ? 1 : 0)) - gVar.F().ordinal() >= 0 ? i6 + 1 : i6;
        }
        return i6;
    }
}
