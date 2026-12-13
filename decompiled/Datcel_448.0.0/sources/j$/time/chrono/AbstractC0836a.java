package j$.time.chrono;

import j$.time.DayOfWeek;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tika.utils.StringUtils;

/* renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0836a implements l {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f13039a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f13040b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f13041c = 0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return t().compareTo(((l) obj).t());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    static l C(AbstractC0836a abstractC0836a, String str) {
        String T2;
        l lVar = (l) f13039a.putIfAbsent(str, abstractC0836a);
        if (lVar == null && (T2 = abstractC0836a.T()) != null) {
            f13040b.putIfAbsent(T2, abstractC0836a);
        }
        return lVar;
    }

    static l s(String str) {
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap = f13039a;
            l lVar = (l) concurrentHashMap.get(str);
            if (lVar == null) {
                lVar = (l) f13040b.get(str);
            }
            if (lVar != null) {
                return lVar;
            }
            if (concurrentHashMap.get("ISO") != null) {
                Iterator it = ServiceLoader.load(l.class).iterator();
                while (it.hasNext()) {
                    l lVar2 = (l) it.next();
                    if (str.equals(lVar2.t()) || str.equals(lVar2.T())) {
                        return lVar2;
                    }
                }
                throw new j$.time.c("Unknown chronology: ".concat(str));
            }
            o oVar = o.m;
            C(oVar, oVar.t());
            v vVar = v.f13074d;
            C(vVar, vVar.t());
            A a2 = A.f13028d;
            C(a2, a2.t());
            G g2 = G.f13035d;
            C(g2, g2.t());
            try {
                for (AbstractC0836a abstractC0836a : Arrays.asList(new AbstractC0836a[0])) {
                    if (!abstractC0836a.t().equals("ISO")) {
                        C(abstractC0836a, abstractC0836a.t());
                    }
                }
                s sVar = s.f13071d;
                C(sVar, sVar.t());
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    protected AbstractC0836a() {
    }

    @Override // j$.time.chrono.l
    public InterfaceC0837b R(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return r(((Long) map.remove(aVar)).longValue());
        }
        U(map, yVar);
        InterfaceC0837b Y3 = Y(map, yVar);
        if (Y3 != null) {
            return Y3;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return V(map, yVar);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int a2 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (yVar == j$.time.format.y.LENIENT) {
                        long subtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                        return G(a2, 1, 1).d(subtractExact, (TemporalUnit) ChronoUnit.MONTHS).d(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).d(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    int a4 = W(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int a6 = W(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    InterfaceC0837b d4 = G(a2, a4, 1).d((W(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((a6 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (yVar != j$.time.format.y.STRICT || d4.i(aVar3) == a4) {
                        return d4;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int a9 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (yVar == j$.time.format.y.LENIENT) {
                        return K(G(a9, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int a10 = W(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC0837b m = G(a9, a10, 1).d((W(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(DayOfWeek.s(W(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).q(), 0));
                    if (yVar != j$.time.format.y.STRICT || m.i(aVar3) == a10) {
                        return m;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int a11 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (yVar != j$.time.format.y.LENIENT) {
                return A(a11, W(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return A(a11, 1).d(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int a12 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (yVar == j$.time.format.y.LENIENT) {
                return A(a12, 1).d(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).d(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
            }
            int a13 = W(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
            InterfaceC0837b d7 = A(a12, 1).d((W(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((a13 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
            if (yVar != j$.time.format.y.STRICT || d7.i(aVar2) == a12) {
                return d7;
            }
            throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int a14 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (yVar == j$.time.format.y.LENIENT) {
            return K(A(a14, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC0837b m2 = A(a14, 1).d((W(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(DayOfWeek.s(W(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).q(), 0));
        if (yVar != j$.time.format.y.STRICT || m2.i(aVar2) == a14) {
            return m2;
        }
        throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
    }

    void U(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (yVar != j$.time.format.y.LENIENT) {
                aVar.d0(l.longValue());
            }
            InterfaceC0837b b9 = N().b(1L, (j$.time.temporal.p) j$.time.temporal.a.DAY_OF_MONTH).b(l.longValue(), (j$.time.temporal.p) aVar);
            q(map, j$.time.temporal.a.MONTH_OF_YEAR, b9.i(r0));
            q(map, j$.time.temporal.a.YEAR, b9.i(r0));
        }
    }

    InterfaceC0837b Y(Map map, j$.time.format.y yVar) {
        int intExact;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            Long l8 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (yVar != j$.time.format.y.LENIENT) {
                intExact = W(aVar).a(l.longValue(), aVar);
            } else {
                intExact = Math.toIntExact(l.longValue());
            }
            if (l8 != null) {
                q(map, j$.time.temporal.a.YEAR, x(P(W(r2).a(l8.longValue(), r2)), intExact));
                return null;
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar2)) {
                q(map, aVar2, x(A(W(aVar2).a(((Long) map.get(aVar2)).longValue(), aVar2), 1).v(), intExact));
                return null;
            }
            if (yVar == j$.time.format.y.STRICT) {
                map.put(aVar, l);
                return null;
            }
            if (D().isEmpty()) {
                q(map, aVar2, intExact);
                return null;
            }
            q(map, aVar2, x((m) r9.get(r9.size() - 1), intExact));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        W(aVar3).b(((Long) map.get(aVar3)).longValue(), aVar3);
        return null;
    }

    InterfaceC0837b V(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int a2 = W(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (yVar == j$.time.format.y.LENIENT) {
            long subtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return G(a2, 1, 1).d(subtractExact, (TemporalUnit) ChronoUnit.MONTHS).d(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int a4 = W(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int a6 = W(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (yVar != j$.time.format.y.SMART) {
            return G(a2, a4, a6);
        }
        try {
            return G(a2, a4, a6);
        } catch (j$.time.c unused) {
            return G(a2, a4, 1).m(new j$.time.temporal.n(0));
        }
    }

    static InterfaceC0837b K(InterfaceC0837b interfaceC0837b, long j9, long j10, long j11) {
        long j12;
        InterfaceC0837b d4 = interfaceC0837b.d(j9, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        InterfaceC0837b d7 = d4.d(j10, (TemporalUnit) chronoUnit);
        if (j11 > 7) {
            long j13 = j11 - 1;
            d7 = d7.d(j13 / 7, (TemporalUnit) chronoUnit);
            j12 = j13 % 7;
        } else {
            if (j11 < 1) {
                d7 = d7.d(Math.subtractExact(j11, 7L) / 7, (TemporalUnit) chronoUnit);
                j12 = (j11 + 6) % 7;
            }
            return d7.m(new j$.time.temporal.m(DayOfWeek.s((int) j11).q(), 0));
        }
        j11 = j12 + 1;
        return d7.m(new j$.time.temporal.m(DayOfWeek.s((int) j11).q(), 0));
    }

    static void q(Map map, j$.time.temporal.a aVar, long j9) {
        Long l = (Long) map.get(aVar);
        if (l != null && l.longValue() != j9) {
            throw new j$.time.c("Conflict found: " + aVar + StringUtils.SPACE + l + " differs from " + aVar + StringUtils.SPACE + j9);
        }
        map.put(aVar, Long.valueOf(j9));
    }

    @Override // j$.time.chrono.l
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC0836a) && t().compareTo(((AbstractC0836a) obj).t()) == 0;
    }

    @Override // j$.time.chrono.l
    public final int hashCode() {
        return getClass().hashCode() ^ t().hashCode();
    }

    @Override // j$.time.chrono.l
    public final String toString() {
        return t();
    }
}
