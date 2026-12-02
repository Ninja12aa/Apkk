package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class s extends AbstractC1193a implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final s f10562c = new s();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.l
    public final m B(int i6) {
        if (i6 == 0) {
            return t.BCE;
        }
        if (i6 == 1) {
            return t.CE;
        }
        throw new RuntimeException("Invalid era: " + i6);
    }

    @Override // j$.time.chrono.l
    public final String q() {
        return "ISO";
    }

    @Override // j$.time.chrono.l
    public final String u() {
        return "iso8601";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b Q(int i6, int i7, int i8) {
        return j$.time.g.b0(i6, i7, i8);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b v(int i6, int i7) {
        return j$.time.g.d0(i6, i7);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b p(long j) {
        return j$.time.g.c0(j);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b G(TemporalAccessor temporalAccessor) {
        return j$.time.g.F(temporalAccessor);
    }

    private s() {
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1197e H(LocalDateTime localDateTime) {
        return LocalDateTime.A(localDateTime);
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ZonedDateTime.s(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC1194b M() {
        return j$.time.g.F(j$.time.g.a0(j$.com.android.tools.r8.a.r()));
    }

    public static boolean X(long j) {
        if ((3 & j) == 0) {
            return j % 100 != 0 || j % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.l
    public final int C(m mVar, int i6) {
        if (mVar instanceof t) {
            return mVar == t.CE ? i6 : 1 - i6;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.l
    public final List z() {
        return j$.com.android.tools.r8.a.m(t.values());
    }

    @Override // j$.time.chrono.AbstractC1193a, j$.time.chrono.l
    public final InterfaceC1194b S(Map map, j$.time.format.x xVar) {
        return (j$.time.g) super.S(map, xVar);
    }

    @Override // j$.time.chrono.AbstractC1193a
    public final void I(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l4 = (Long) map.remove(aVar);
        if (l4 != null) {
            if (xVar != j$.time.format.x.LENIENT) {
                aVar.X(l4.longValue());
            }
            AbstractC1193a.s(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l4.longValue(), r4)) + 1);
            AbstractC1193a.s(map, j$.time.temporal.a.YEAR, Math.floorDiv(l4.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.AbstractC1193a
    public final InterfaceC1194b V(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l4 = (Long) map.remove(aVar);
        if (l4 != null) {
            if (xVar != j$.time.format.x.LENIENT) {
                aVar.X(l4.longValue());
            }
            Long l6 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l6 != null) {
                if (l6.longValue() == 1) {
                    AbstractC1193a.s(map, j$.time.temporal.a.YEAR, l4.longValue());
                    return null;
                }
                if (l6.longValue() == 0) {
                    AbstractC1193a.s(map, j$.time.temporal.a.YEAR, j$.com.android.tools.r8.a.q(1L, l4.longValue()));
                    return null;
                }
                throw new RuntimeException("Invalid value for era: " + l6);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l7 = (Long) map.get(aVar2);
            if (xVar != j$.time.format.x.STRICT) {
                AbstractC1193a.s(map, aVar2, (l7 == null || l7.longValue() > 0) ? l4.longValue() : j$.com.android.tools.r8.a.q(1L, l4.longValue()));
                return null;
            }
            if (l7 != null) {
                long longValue = l7.longValue();
                long longValue2 = l4.longValue();
                if (longValue <= 0) {
                    longValue2 = j$.com.android.tools.r8.a.q(1L, longValue2);
                }
                AbstractC1193a.s(map, aVar2, longValue2);
                return null;
            }
            map.put(aVar, l4);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.X(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.AbstractC1193a
    public final InterfaceC1194b P(Map map, j$.time.format.x xVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int a6 = aVar.f10691b.a(((Long) map.remove(aVar)).longValue(), aVar);
        boolean z3 = true;
        if (xVar == j$.time.format.x.LENIENT) {
            return j$.time.g.b0(a6, 1, 1).g0(j$.com.android.tools.r8.a.q(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).f0(j$.com.android.tools.r8.a.q(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int a7 = aVar2.f10691b.a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int a8 = aVar3.f10691b.a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (xVar == j$.time.format.x.SMART) {
            if (a7 == 4 || a7 == 6 || a7 == 9 || a7 == 11) {
                a8 = Math.min(a8, 30);
            } else if (a7 == 2) {
                j$.time.m mVar = j$.time.m.FEBRUARY;
                long j = a6;
                int i6 = j$.time.u.f10720b;
                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                    z3 = false;
                }
                a8 = Math.min(a8, mVar.A(z3));
            }
        }
        return j$.time.g.b0(a6, a7, a8);
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.u y(j$.time.temporal.a aVar) {
        return aVar.f10691b;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new E((byte) 1, this);
    }
}
