package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC1194b;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class w implements TemporalAccessor {

    /* renamed from: b, reason: collision with root package name */
    public ZoneId f10643b;

    /* renamed from: c, reason: collision with root package name */
    public j$.time.chrono.l f10644c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10645d;

    /* renamed from: e, reason: collision with root package name */
    public x f10646e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC1194b f10647f;

    /* renamed from: g, reason: collision with root package name */
    public j$.time.k f10648g;

    /* renamed from: a, reason: collision with root package name */
    public final Map f10642a = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public j$.time.r f10649h = j$.time.r.f10681d;

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(j$.time.temporal.q qVar) {
        if (((HashMap) this.f10642a).containsKey(qVar)) {
            return true;
        }
        InterfaceC1194b interfaceC1194b = this.f10647f;
        if (interfaceC1194b != null && interfaceC1194b.h(qVar)) {
            return true;
        }
        j$.time.k kVar = this.f10648g;
        if (kVar == null || !kVar.h(qVar)) {
            return (qVar == null || (qVar instanceof j$.time.temporal.a) || !qVar.s(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long i(j$.time.temporal.q qVar) {
        Objects.requireNonNull(qVar, "field");
        Long l4 = (Long) ((HashMap) this.f10642a).get(qVar);
        if (l4 != null) {
            return l4.longValue();
        }
        InterfaceC1194b interfaceC1194b = this.f10647f;
        if (interfaceC1194b != null && interfaceC1194b.h(qVar)) {
            return this.f10647f.i(qVar);
        }
        j$.time.k kVar = this.f10648g;
        if (kVar != null && kVar.h(qVar)) {
            return this.f10648g.i(qVar);
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.c.a("Unsupported field: ", qVar));
        }
        return qVar.P(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object b(j$.time.h hVar) {
        if (hVar == j$.time.temporal.r.f10709a) {
            return this.f10643b;
        }
        if (hVar == j$.time.temporal.r.f10710b) {
            return this.f10644c;
        }
        if (hVar == j$.time.temporal.r.f10714f) {
            InterfaceC1194b interfaceC1194b = this.f10647f;
            if (interfaceC1194b != null) {
                return j$.time.g.F(interfaceC1194b);
            }
            return null;
        }
        if (hVar == j$.time.temporal.r.f10715g) {
            return this.f10648g;
        }
        if (hVar == j$.time.temporal.r.f10712d) {
            Long l4 = (Long) ((HashMap) this.f10642a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l4 != null) {
                return ZoneOffset.Y(l4.intValue());
            }
            ZoneId zoneId = this.f10643b;
            return zoneId instanceof ZoneOffset ? zoneId : hVar.k(this);
        }
        if (hVar == j$.time.temporal.r.f10713e) {
            return hVar.k(this);
        }
        if (hVar == j$.time.temporal.r.f10711c) {
            return null;
        }
        return hVar.k(this);
    }

    public final void z(j$.time.temporal.q qVar, j$.time.temporal.a aVar, Long l4) {
        Long l6 = (Long) ((HashMap) this.f10642a).put(aVar, l4);
        if (l6 == null || l6.longValue() == l4.longValue()) {
            return;
        }
        throw new RuntimeException("Conflict found: " + aVar + " " + l6 + " differs from " + aVar + " " + l4 + " while resolving  " + qVar);
    }

    public final void q() {
        if (((HashMap) this.f10642a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f10643b;
            if (zoneId != null) {
                r(zoneId);
                return;
            }
            Long l4 = (Long) ((HashMap) this.f10642a).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l4 != null) {
                r(ZoneOffset.Y(l4.intValue()));
            }
        }
    }

    public final void r(ZoneId zoneId) {
        Map map = this.f10642a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        y(this.f10644c.T(Instant.s(((Long) ((HashMap) map).remove(aVar)).longValue(), 0), zoneId).n());
        z(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(r5.j().e0()));
    }

    public final void y(InterfaceC1194b interfaceC1194b) {
        InterfaceC1194b interfaceC1194b2 = this.f10647f;
        if (interfaceC1194b2 != null) {
            if (interfaceC1194b == null || interfaceC1194b2.equals(interfaceC1194b)) {
                return;
            }
            throw new RuntimeException("Conflict found: Fields resolved to two different dates: " + this.f10647f + " " + interfaceC1194b);
        }
        if (interfaceC1194b != null) {
            if (!this.f10644c.equals(interfaceC1194b.f())) {
                throw new RuntimeException("ChronoLocalDate must use the effective parsed chronology: " + this.f10644c);
            }
            this.f10647f = interfaceC1194b;
        }
    }

    public final void u() {
        Map map = this.f10642a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(aVar)) {
            long longValue = ((Long) ((HashMap) this.f10642a).remove(aVar)).longValue();
            x xVar = this.f10646e;
            if (xVar == x.STRICT || (xVar == x.SMART && longValue != 0)) {
                aVar.X(longValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (longValue == 24) {
                longValue = 0;
            }
            z(aVar, aVar2, Long.valueOf(longValue));
        }
        Map map2 = this.f10642a;
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(aVar3)) {
            long longValue2 = ((Long) ((HashMap) this.f10642a).remove(aVar3)).longValue();
            x xVar2 = this.f10646e;
            if (xVar2 == x.STRICT || (xVar2 == x.SMART && longValue2 != 0)) {
                aVar3.X(longValue2);
            }
            z(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(longValue2 != 12 ? longValue2 : 0L));
        }
        Map map3 = this.f10642a;
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(aVar4)) {
            Map map4 = this.f10642a;
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(aVar5)) {
                long longValue3 = ((Long) ((HashMap) this.f10642a).remove(aVar4)).longValue();
                long longValue4 = ((Long) ((HashMap) this.f10642a).remove(aVar5)).longValue();
                if (this.f10646e == x.LENIENT) {
                    z(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(j$.com.android.tools.r8.a.a(Math.multiplyExact(longValue3, 12), longValue4)));
                } else {
                    aVar4.X(longValue3);
                    aVar5.X(longValue3);
                    z(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((longValue3 * 12) + longValue4));
                }
            }
        }
        Map map5 = this.f10642a;
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(aVar6)) {
            long longValue5 = ((Long) ((HashMap) this.f10642a).remove(aVar6)).longValue();
            if (this.f10646e != x.LENIENT) {
                aVar6.X(longValue5);
            }
            z(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue5 / 3600000000000L));
            z(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue5 / 60000000000L) % 60));
            z(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((longValue5 / 1000000000) % 60));
            z(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue5 % 1000000000));
        }
        Map map6 = this.f10642a;
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(aVar7)) {
            long longValue6 = ((Long) ((HashMap) this.f10642a).remove(aVar7)).longValue();
            if (this.f10646e != x.LENIENT) {
                aVar7.X(longValue6);
            }
            z(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue6 / 1000000));
            z(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue6 % 1000000));
        }
        Map map7 = this.f10642a;
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(aVar8)) {
            long longValue7 = ((Long) ((HashMap) this.f10642a).remove(aVar8)).longValue();
            if (this.f10646e != x.LENIENT) {
                aVar8.X(longValue7);
            }
            z(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue7 / 1000));
            z(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue7 % 1000));
        }
        Map map8 = this.f10642a;
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(aVar9)) {
            long longValue8 = ((Long) ((HashMap) this.f10642a).remove(aVar9)).longValue();
            if (this.f10646e != x.LENIENT) {
                aVar9.X(longValue8);
            }
            z(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue8 / 3600));
            z(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue8 / 60) % 60));
            z(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(longValue8 % 60));
        }
        Map map9 = this.f10642a;
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(aVar10)) {
            long longValue9 = ((Long) ((HashMap) this.f10642a).remove(aVar10)).longValue();
            if (this.f10646e != x.LENIENT) {
                aVar10.X(longValue9);
            }
            z(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue9 / 60));
            z(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(longValue9 % 60));
        }
        Map map10 = this.f10642a;
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(aVar11)) {
            long longValue10 = ((Long) ((HashMap) this.f10642a).get(aVar11)).longValue();
            x xVar3 = this.f10646e;
            x xVar4 = x.LENIENT;
            if (xVar3 != xVar4) {
                aVar11.X(longValue10);
            }
            Map map11 = this.f10642a;
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(aVar12)) {
                long longValue11 = ((Long) ((HashMap) this.f10642a).remove(aVar12)).longValue();
                if (this.f10646e != xVar4) {
                    aVar12.X(longValue11);
                }
                longValue10 = (longValue10 % 1000) + (longValue11 * 1000);
                z(aVar12, aVar11, Long.valueOf(longValue10));
            }
            Map map12 = this.f10642a;
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(aVar13)) {
                long longValue12 = ((Long) ((HashMap) this.f10642a).remove(aVar13)).longValue();
                if (this.f10646e != xVar4) {
                    aVar13.X(longValue12);
                }
                z(aVar13, aVar11, Long.valueOf((longValue10 % 1000000) + (longValue12 * 1000000)));
            }
        }
        Map map13 = this.f10642a;
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(aVar14)) {
            Map map14 = this.f10642a;
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(aVar15)) {
                Map map15 = this.f10642a;
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(aVar16) && ((HashMap) this.f10642a).containsKey(aVar11)) {
                    s(((Long) ((HashMap) this.f10642a).remove(aVar14)).longValue(), ((Long) ((HashMap) this.f10642a).remove(aVar15)).longValue(), ((Long) ((HashMap) this.f10642a).remove(aVar16)).longValue(), ((Long) ((HashMap) this.f10642a).remove(aVar11)).longValue());
                }
            }
        }
    }

    public final void s(long j, long j6, long j7, long j8) {
        if (this.f10646e == x.LENIENT) {
            long a6 = j$.com.android.tools.r8.a.a(j$.com.android.tools.r8.a.a(j$.com.android.tools.r8.a.a(j$.com.android.tools.r8.a.p(j, 3600000000000L), j$.com.android.tools.r8.a.p(j6, 60000000000L)), j$.com.android.tools.r8.a.p(j7, 1000000000L)), j8);
            v(j$.time.k.V(j$.com.android.tools.r8.a.l(a6, 86400000000000L)), j$.time.r.a(0, 0, (int) j$.com.android.tools.r8.a.k(a6, 86400000000000L)));
            return;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.MINUTE_OF_HOUR;
        int a7 = aVar.f10691b.a(j6, aVar);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
        int a8 = aVar2.f10691b.a(j8, aVar2);
        if (this.f10646e == x.SMART && j == 24 && a7 == 0 && j7 == 0 && a8 == 0) {
            v(j$.time.k.f10664g, j$.time.r.a(0, 0, 1));
            return;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.HOUR_OF_DAY;
        int a9 = aVar3.f10691b.a(j, aVar3);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.SECOND_OF_MINUTE;
        v(j$.time.k.P(a9, a7, aVar4.f10691b.a(j7, aVar4), a8), j$.time.r.f10681d);
    }

    public final void v(j$.time.k kVar, j$.time.r rVar) {
        j$.time.k kVar2 = this.f10648g;
        if (kVar2 != null) {
            if (!kVar2.equals(kVar)) {
                throw new RuntimeException("Conflict found: Fields resolved to different times: " + this.f10648g + " " + kVar);
            }
            j$.time.r rVar2 = this.f10649h;
            rVar2.getClass();
            j$.time.r rVar3 = j$.time.r.f10681d;
            if (rVar2 != rVar3 && rVar != rVar3 && !this.f10649h.equals(rVar)) {
                throw new RuntimeException("Conflict found: Fields resolved to different excess periods: " + this.f10649h + " " + rVar);
            }
            this.f10649h = rVar;
            return;
        }
        this.f10648g = kVar;
        this.f10649h = rVar;
    }

    public final void p(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.f10642a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.q qVar = (j$.time.temporal.q) entry.getKey();
            if (temporalAccessor.h(qVar)) {
                try {
                    long i6 = temporalAccessor.i(qVar);
                    long longValue = ((Long) entry.getValue()).longValue();
                    if (i6 != longValue) {
                        throw new RuntimeException("Conflict found: Field " + qVar + " " + i6 + " differs from " + qVar + " " + longValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.f10642a);
        sb.append(',');
        sb.append(this.f10644c);
        if (this.f10643b != null) {
            sb.append(',');
            sb.append(this.f10643b);
        }
        if (this.f10647f != null || this.f10648g != null) {
            sb.append(" resolved to ");
            InterfaceC1194b interfaceC1194b = this.f10647f;
            if (interfaceC1194b != null) {
                sb.append(interfaceC1194b);
                if (this.f10648g != null) {
                    sb.append('T');
                    sb.append(this.f10648g);
                }
            } else {
                sb.append(this.f10648g);
            }
        }
        return sb.toString();
    }
}
