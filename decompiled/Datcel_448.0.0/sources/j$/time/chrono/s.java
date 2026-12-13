package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class s extends AbstractC0836a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final s f13071d = new s();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.l
    public final m P(int i9) {
        if (i9 == 0) {
            return t.BCE;
        }
        if (i9 == 1) {
            return t.CE;
        }
        throw new j$.time.c("Invalid era: " + i9);
    }

    @Override // j$.time.chrono.l
    public final String t() {
        return "ISO";
    }

    @Override // j$.time.chrono.l
    public final String T() {
        return "iso8601";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b G(int i9, int i10, int i11) {
        return j$.time.h.l0(i9, i10, i11);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b A(int i9, int i10) {
        return j$.time.h.o0(i9, i10);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b r(long j9) {
        return j$.time.h.n0(j9);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b u(TemporalAccessor temporalAccessor) {
        return j$.time.h.K(temporalAccessor);
    }

    private s() {
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0840e a0(Temporal temporal) {
        return LocalDateTime.C(temporal);
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime M(Temporal temporal) {
        return ZonedDateTime.C(temporal);
    }

    @Override // j$.time.chrono.l
    public final ChronoZonedDateTime y(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.K(instant, zoneId);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0837b N() {
        return j$.time.h.K(j$.time.h.k0(j$.time.b.c()));
    }

    public static boolean c0(long j9) {
        if ((3 & j9) == 0) {
            return j9 % 100 != 0 || j9 % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.l
    public final int x(m mVar, int i9) {
        if (mVar instanceof t) {
            return mVar == t.CE ? i9 : 1 - i9;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.b.b(t.values());
    }

    @Override // j$.time.chrono.AbstractC0836a, j$.time.chrono.l
    public final InterfaceC0837b R(Map map, j$.time.format.y yVar) {
        return (j$.time.h) super.R(map, yVar);
    }

    @Override // j$.time.chrono.AbstractC0836a
    final void U(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (yVar != j$.time.format.y.LENIENT) {
                aVar.d0(l.longValue());
            }
            AbstractC0836a.q(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l.longValue(), r4)) + 1);
            AbstractC0836a.q(map, j$.time.temporal.a.YEAR, Math.floorDiv(l.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.AbstractC0836a
    final InterfaceC0837b Y(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (yVar != j$.time.format.y.LENIENT) {
                aVar.d0(l.longValue());
            }
            Long l8 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l8 != null) {
                if (l8.longValue() == 1) {
                    AbstractC0836a.q(map, j$.time.temporal.a.YEAR, l.longValue());
                    return null;
                }
                if (l8.longValue() == 0) {
                    AbstractC0836a.q(map, j$.time.temporal.a.YEAR, Math.subtractExact(1L, l.longValue()));
                    return null;
                }
                throw new j$.time.c("Invalid value for era: " + l8);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l9 = (Long) map.get(aVar2);
            if (yVar != j$.time.format.y.STRICT) {
                AbstractC0836a.q(map, aVar2, (l9 == null || l9.longValue() > 0) ? l.longValue() : Math.subtractExact(1L, l.longValue()));
                return null;
            }
            if (l9 != null) {
                long longValue = l9.longValue();
                long longValue2 = l.longValue();
                if (longValue <= 0) {
                    longValue2 = Math.subtractExact(1L, longValue2);
                }
                AbstractC0836a.q(map, aVar2, longValue2);
                return null;
            }
            map.put(aVar, l);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.d0(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.AbstractC0836a
    final InterfaceC0837b V(Map map, j$.time.format.y yVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int c02 = aVar.c0(((Long) map.remove(aVar)).longValue());
        boolean z8 = true;
        if (yVar == j$.time.format.y.LENIENT) {
            return j$.time.h.l0(c02, 1, 1).r0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).q0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int c03 = aVar2.c0(((Long) map.remove(aVar2)).longValue());
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int c04 = aVar3.c0(((Long) map.remove(aVar3)).longValue());
        if (yVar == j$.time.format.y.SMART) {
            if (c03 == 4 || c03 == 6 || c03 == 9 || c03 == 11) {
                c04 = Math.min(c04, 30);
            } else if (c03 == 2) {
                j$.time.n nVar = j$.time.n.FEBRUARY;
                long j9 = c02;
                int i9 = j$.time.w.f13232b;
                if ((3 & j9) != 0 || (j9 % 100 == 0 && j9 % 400 != 0)) {
                    z8 = false;
                }
                c04 = Math.min(c04, nVar.C(z8));
            }
        }
        return j$.time.h.l0(c02, c03, c04);
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.t W(j$.time.temporal.a aVar) {
        return aVar.C();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }
}
