package j$.time.chrono;

import j$.time.DayOfWeek;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1193a implements l {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f10530a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f10531b = new ConcurrentHashMap();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return q().compareTo(((l) obj).q());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    public static l A(l lVar, String str) {
        String u6;
        l lVar2 = (l) f10530a.putIfAbsent(str, lVar);
        if (lVar2 == null && (u6 = lVar.u()) != null) {
            f10531b.putIfAbsent(u6, lVar);
        }
        return lVar2;
    }

    @Override // j$.time.chrono.l
    public InterfaceC1194b S(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return p(((Long) map.remove(aVar)).longValue());
        }
        I(map, xVar);
        InterfaceC1194b V5 = V(map, xVar);
        if (V5 != null) {
            return V5;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return P(map, xVar);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int a6 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (xVar == j$.time.format.x.LENIENT) {
                        long q6 = j$.com.android.tools.r8.a.q(((Long) map.remove(aVar3)).longValue(), 1L);
                        return Q(a6, 1, 1).d(q6, (j$.time.temporal.s) j$.time.temporal.b.MONTHS).d(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar4)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.WEEKS).d(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar5)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
                    }
                    int a7 = y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int a8 = y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    InterfaceC1194b d6 = Q(a6, a7, 1).d((y(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((a8 - 1) * 7), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
                    if (xVar != j$.time.format.x.STRICT || d6.g(aVar3) == a7) {
                        return d6;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int a9 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (xVar == j$.time.format.x.LENIENT) {
                        return F(Q(a9, 1, 1), j$.com.android.tools.r8.a.q(((Long) map.remove(aVar3)).longValue(), 1L), j$.com.android.tools.r8.a.q(((Long) map.remove(aVar4)).longValue(), 1L), j$.com.android.tools.r8.a.q(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int a10 = y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC1194b m6 = Q(a9, a10, 1).d((y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (j$.time.temporal.s) j$.time.temporal.b.DAYS).m(new j$.time.temporal.o(DayOfWeek.s(y(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).getValue(), 0));
                    if (xVar != j$.time.format.x.STRICT || m6.g(aVar3) == a10) {
                        return m6;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int a11 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (xVar != j$.time.format.x.LENIENT) {
                return v(a11, y(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return v(a11, 1).d(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar7)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int a12 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (xVar == j$.time.format.x.LENIENT) {
                return v(a12, 1).d(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar8)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.WEEKS).d(j$.com.android.tools.r8.a.q(((Long) map.remove(aVar9)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
            }
            int a13 = y(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
            InterfaceC1194b d7 = v(a12, 1).d((y(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((a13 - 1) * 7), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
            if (xVar != j$.time.format.x.STRICT || d7.g(aVar2) == a12) {
                return d7;
            }
            throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int a14 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (xVar == j$.time.format.x.LENIENT) {
            return F(v(a14, 1), 0L, j$.com.android.tools.r8.a.q(((Long) map.remove(aVar8)).longValue(), 1L), j$.com.android.tools.r8.a.q(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC1194b m7 = v(a14, 1).d((y(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (j$.time.temporal.s) j$.time.temporal.b.DAYS).m(new j$.time.temporal.o(DayOfWeek.s(y(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).getValue(), 0));
        if (xVar != j$.time.format.x.STRICT || m7.g(aVar2) == a14) {
            return m7;
        }
        throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
    }

    public void I(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l4 = (Long) map.remove(aVar);
        if (l4 != null) {
            if (xVar != j$.time.format.x.LENIENT) {
                aVar.X(l4.longValue());
            }
            InterfaceC1194b c6 = M().c(1L, (j$.time.temporal.q) j$.time.temporal.a.DAY_OF_MONTH).c(l4.longValue(), (j$.time.temporal.q) aVar);
            s(map, j$.time.temporal.a.MONTH_OF_YEAR, c6.g(r0));
            s(map, j$.time.temporal.a.YEAR, c6.g(r0));
        }
    }

    public InterfaceC1194b V(Map map, j$.time.format.x xVar) {
        int i6;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l4 = (Long) map.remove(aVar);
        if (l4 != null) {
            Long l6 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (xVar != j$.time.format.x.LENIENT) {
                i6 = y(aVar).a(l4.longValue(), aVar);
            } else {
                long longValue = l4.longValue();
                int i7 = (int) longValue;
                if (i7 != longValue) {
                    throw new ArithmeticException("integer overflow");
                }
                i6 = i7;
            }
            if (l6 != null) {
                s(map, j$.time.temporal.a.YEAR, C(B(y(r2).a(l6.longValue(), r2)), i6));
                return null;
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar2)) {
                s(map, aVar2, C(v(y(aVar2).a(((Long) map.get(aVar2)).longValue(), aVar2), 1).N(), i6));
                return null;
            }
            if (xVar == j$.time.format.x.STRICT) {
                map.put(aVar, l4);
                return null;
            }
            if (z().isEmpty()) {
                s(map, aVar2, i6);
                return null;
            }
            s(map, aVar2, C((m) r11.get(r11.size() - 1), i6));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        y(aVar3).b(((Long) map.get(aVar3)).longValue(), aVar3);
        return null;
    }

    public InterfaceC1194b P(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int a6 = y(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (xVar == j$.time.format.x.LENIENT) {
            long q6 = j$.com.android.tools.r8.a.q(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return Q(a6, 1, 1).d(q6, (j$.time.temporal.s) j$.time.temporal.b.MONTHS).d(j$.com.android.tools.r8.a.q(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.s) j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int a7 = y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int a8 = y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (xVar == j$.time.format.x.SMART) {
            try {
                return Q(a6, a7, a8);
            } catch (j$.time.b unused) {
                return Q(a6, a7, 1).m(new j$.time.h(2));
            }
        }
        return Q(a6, a7, a8);
    }

    public static InterfaceC1194b F(InterfaceC1194b interfaceC1194b, long j, long j6, long j7) {
        long j8;
        InterfaceC1194b d6 = interfaceC1194b.d(j, (j$.time.temporal.s) j$.time.temporal.b.MONTHS);
        j$.time.temporal.b bVar = j$.time.temporal.b.WEEKS;
        InterfaceC1194b d7 = d6.d(j6, (j$.time.temporal.s) bVar);
        if (j7 > 7) {
            long j9 = j7 - 1;
            d7 = d7.d(j9 / 7, (j$.time.temporal.s) bVar);
            j8 = j9 % 7;
        } else {
            if (j7 < 1) {
                d7 = d7.d(j$.com.android.tools.r8.a.q(j7, 7L) / 7, (j$.time.temporal.s) bVar);
                j8 = (j7 + 6) % 7;
            }
            return d7.m(new j$.time.temporal.o(DayOfWeek.s((int) j7).getValue(), 0));
        }
        j7 = j8 + 1;
        return d7.m(new j$.time.temporal.o(DayOfWeek.s((int) j7).getValue(), 0));
    }

    public static void s(Map map, j$.time.temporal.a aVar, long j) {
        Long l4 = (Long) map.get(aVar);
        if (l4 != null && l4.longValue() != j) {
            throw new RuntimeException("Conflict found: " + aVar + " " + l4 + " differs from " + aVar + " " + j);
        }
        map.put(aVar, Long.valueOf(j));
    }

    @Override // j$.time.chrono.l
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC1193a) && q().compareTo(((AbstractC1193a) obj).q()) == 0;
    }

    @Override // j$.time.chrono.l
    public final int hashCode() {
        return getClass().hashCode() ^ q().hashCode();
    }

    @Override // j$.time.chrono.l
    public final String toString() {
        return q();
    }
}
