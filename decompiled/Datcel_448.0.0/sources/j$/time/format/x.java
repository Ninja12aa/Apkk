package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC0837b;
import j$.time.chrono.InterfaceC0840e;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
final class x implements TemporalAccessor {

    /* renamed from: b, reason: collision with root package name */
    ZoneId f13153b;

    /* renamed from: c, reason: collision with root package name */
    j$.time.chrono.l f13154c;

    /* renamed from: d, reason: collision with root package name */
    boolean f13155d;

    /* renamed from: e, reason: collision with root package name */
    private y f13156e;

    /* renamed from: f, reason: collision with root package name */
    private InterfaceC0837b f13157f;

    /* renamed from: g, reason: collision with root package name */
    private j$.time.l f13158g;

    /* renamed from: a, reason: collision with root package name */
    final HashMap f13152a = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    j$.time.t f13159h = j$.time.t.f13190d;

    x() {
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.p pVar) {
        if (this.f13152a.containsKey(pVar)) {
            return true;
        }
        InterfaceC0837b interfaceC0837b = this.f13157f;
        if (interfaceC0837b != null && interfaceC0837b.f(pVar)) {
            return true;
        }
        j$.time.l lVar = this.f13158g;
        if (lVar == null || !lVar.f(pVar)) {
            return (pVar == null || (pVar instanceof j$.time.temporal.a) || !pVar.Y(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long g(j$.time.temporal.p pVar) {
        Objects.requireNonNull(pVar, "field");
        Long l = (Long) this.f13152a.get(pVar);
        if (l != null) {
            return l.longValue();
        }
        InterfaceC0837b interfaceC0837b = this.f13157f;
        if (interfaceC0837b != null && interfaceC0837b.f(pVar)) {
            return this.f13157f.g(pVar);
        }
        j$.time.l lVar = this.f13158g;
        if (lVar != null && lVar.f(pVar)) {
            return this.f13158g.g(pVar);
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.s(j$.time.d.a("Unsupported field: ", pVar));
        }
        return pVar.s(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g()) {
            return this.f13153b;
        }
        if (rVar == j$.time.temporal.q.a()) {
            return this.f13154c;
        }
        if (rVar == j$.time.temporal.q.b()) {
            InterfaceC0837b interfaceC0837b = this.f13157f;
            if (interfaceC0837b != null) {
                return j$.time.h.K(interfaceC0837b);
            }
            return null;
        }
        if (rVar == j$.time.temporal.q.c()) {
            return this.f13158g;
        }
        if (rVar == j$.time.temporal.q.d()) {
            Long l = (Long) this.f13152a.get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l != null) {
                return ZoneOffset.h0(l.intValue());
            }
            ZoneId zoneId = this.f13153b;
            return zoneId instanceof ZoneOffset ? zoneId : rVar.j(this);
        }
        if (rVar == j$.time.temporal.q.f()) {
            return rVar.j(this);
        }
        if (rVar == j$.time.temporal.q.e()) {
            return null;
        }
        return rVar.j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void s(y yVar) {
        long j9;
        long j10;
        InterfaceC0837b interfaceC0837b;
        j$.time.l lVar;
        j$.time.temporal.a aVar;
        j$.time.t tVar;
        j$.time.t tVar2;
        HashMap hashMap = this.f13152a;
        this.f13156e = yVar;
        t();
        C(this.f13154c.R(hashMap, this.f13156e));
        y();
        if (hashMap.size() > 0) {
            int i9 = 0;
            loop0: while (i9 < 50) {
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    j$.time.temporal.p pVar = (j$.time.temporal.p) ((Map.Entry) it.next()).getKey();
                    TemporalAccessor U8 = pVar.U(hashMap, this, this.f13156e);
                    if (U8 != null) {
                        if (U8 instanceof ChronoZonedDateTime) {
                            ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) U8;
                            ZoneId zoneId = this.f13153b;
                            if (zoneId == null) {
                                this.f13153b = chronoZonedDateTime.S();
                            } else if (!zoneId.equals(chronoZonedDateTime.S())) {
                                throw new j$.time.c("ChronoZonedDateTime must use the effective parsed zone: " + this.f13153b);
                            }
                            U8 = chronoZonedDateTime.B();
                        }
                        if (U8 instanceof InterfaceC0840e) {
                            InterfaceC0840e interfaceC0840e = (InterfaceC0840e) U8;
                            A(interfaceC0840e.o(), j$.time.t.f13190d);
                            C(interfaceC0840e.p());
                        } else if (U8 instanceof InterfaceC0837b) {
                            C((InterfaceC0837b) U8);
                        } else if (U8 instanceof j$.time.l) {
                            A((j$.time.l) U8, j$.time.t.f13190d);
                        } else {
                            throw new j$.time.c("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                        }
                    } else if (!hashMap.containsKey(pVar)) {
                        break;
                    }
                    i9++;
                }
            }
            if (i9 == 50) {
                throw new j$.time.c("One of the parsed fields has an incorrectly implemented resolve method");
            }
            if (i9 > 0) {
                t();
                C(this.f13154c.R(hashMap, this.f13156e));
                y();
            }
        }
        if (this.f13158g == null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (hashMap.containsKey(aVar2)) {
                long longValue = ((Long) hashMap.remove(aVar2)).longValue();
                j$.time.temporal.a aVar3 = j$.time.temporal.a.MICRO_OF_SECOND;
                if (hashMap.containsKey(aVar3)) {
                    long longValue2 = (((Long) hashMap.get(aVar3)).longValue() % 1000) + (longValue * 1000);
                    D(aVar2, aVar3, Long.valueOf(longValue2));
                    hashMap.remove(aVar3);
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue2 * 1000));
                } else {
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue * 1000000));
                }
            } else {
                Object obj = j$.time.temporal.a.MICRO_OF_SECOND;
                if (hashMap.containsKey(obj)) {
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(((Long) hashMap.remove(obj)).longValue() * 1000));
                }
            }
            Object obj2 = j$.time.temporal.a.HOUR_OF_DAY;
            Long l = (Long) hashMap.get(obj2);
            if (l != null) {
                Object obj3 = j$.time.temporal.a.MINUTE_OF_HOUR;
                Long l8 = (Long) hashMap.get(obj3);
                Object obj4 = j$.time.temporal.a.SECOND_OF_MINUTE;
                Long l9 = (Long) hashMap.get(obj4);
                Object obj5 = j$.time.temporal.a.NANO_OF_SECOND;
                Long l10 = (Long) hashMap.get(obj5);
                if ((l8 != null || (l9 == null && l10 == null)) && (l8 == null || l9 != null || l10 == null)) {
                    j10 = 0;
                    j9 = 1000000;
                    x(l.longValue(), l8 != null ? l8.longValue() : 0L, l9 != null ? l9.longValue() : 0L, l10 != null ? l10.longValue() : 0L);
                    hashMap.remove(obj2);
                    hashMap.remove(obj3);
                    hashMap.remove(obj4);
                    hashMap.remove(obj5);
                    if (this.f13156e != y.LENIENT && hashMap.size() > 0) {
                        for (Map.Entry entry : hashMap.entrySet()) {
                            j$.time.temporal.p pVar2 = (j$.time.temporal.p) entry.getKey();
                            if ((pVar2 instanceof j$.time.temporal.a) && ((j$.time.temporal.a) pVar2).e0()) {
                                ((j$.time.temporal.a) pVar2).d0(((Long) entry.getValue()).longValue());
                            }
                        }
                    }
                    interfaceC0837b = this.f13157f;
                    if (interfaceC0837b != null) {
                        r(interfaceC0837b);
                    }
                    lVar = this.f13158g;
                    if (lVar != null) {
                        r(lVar);
                        if (this.f13157f != null && hashMap.size() > 0) {
                            r(this.f13157f.L(this.f13158g));
                        }
                    }
                    if (this.f13157f != null && this.f13158g != null) {
                        tVar = this.f13159h;
                        tVar.getClass();
                        tVar2 = j$.time.t.f13190d;
                        if (tVar != tVar2) {
                            this.f13157f = this.f13157f.O(this.f13159h);
                            this.f13159h = tVar2;
                        }
                    }
                    if (this.f13158g == null && (hashMap.containsKey(j$.time.temporal.a.INSTANT_SECONDS) || hashMap.containsKey(j$.time.temporal.a.SECOND_OF_DAY) || hashMap.containsKey(j$.time.temporal.a.SECOND_OF_MINUTE))) {
                        aVar = j$.time.temporal.a.NANO_OF_SECOND;
                        if (!hashMap.containsKey(aVar)) {
                            long longValue3 = ((Long) hashMap.get(aVar)).longValue();
                            hashMap.put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue3 / 1000));
                            hashMap.put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue3 / j9));
                        } else {
                            hashMap.put(aVar, Long.valueOf(j10));
                            hashMap.put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(j10));
                            hashMap.put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(j10));
                        }
                    }
                    if (this.f13157f == null || this.f13158g == null) {
                        return;
                    }
                    Long l11 = (Long) hashMap.get(j$.time.temporal.a.OFFSET_SECONDS);
                    if (l11 != null) {
                        hashMap.put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(this.f13157f.L(this.f13158g).I(ZoneOffset.h0(l11.intValue())).Q()));
                        return;
                    } else {
                        if (this.f13153b != null) {
                            hashMap.put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(this.f13157f.L(this.f13158g).I(this.f13153b).Q()));
                            return;
                        }
                        return;
                    }
                }
                j9 = 1000000;
                j10 = 0;
                interfaceC0837b = this.f13157f;
                if (interfaceC0837b != null) {
                }
                lVar = this.f13158g;
                if (lVar != null) {
                }
                if (this.f13157f != null) {
                    tVar = this.f13159h;
                    tVar.getClass();
                    tVar2 = j$.time.t.f13190d;
                    if (tVar != tVar2) {
                    }
                }
                if (this.f13158g == null) {
                    aVar = j$.time.temporal.a.NANO_OF_SECOND;
                    if (!hashMap.containsKey(aVar)) {
                    }
                }
                if (this.f13157f == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        j9 = 1000000;
        j10 = 0;
        if (this.f13156e != y.LENIENT) {
            while (r1.hasNext()) {
            }
        }
        interfaceC0837b = this.f13157f;
        if (interfaceC0837b != null) {
        }
        lVar = this.f13158g;
        if (lVar != null) {
        }
        if (this.f13157f != null) {
        }
        if (this.f13158g == null) {
        }
        if (this.f13157f == null) {
        }
    }

    private void D(j$.time.temporal.p pVar, j$.time.temporal.a aVar, Long l) {
        Long l8 = (Long) this.f13152a.put(aVar, l);
        if (l8 == null || l8.longValue() == l.longValue()) {
            return;
        }
        throw new j$.time.c("Conflict found: " + aVar + StringUtils.SPACE + l8 + " differs from " + aVar + StringUtils.SPACE + l + " while resolving  " + pVar);
    }

    private void t() {
        HashMap hashMap = this.f13152a;
        if (hashMap.containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f13153b;
            if (zoneId != null) {
                u(zoneId);
                return;
            }
            Long l = (Long) hashMap.get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l != null) {
                u(ZoneOffset.h0(l.intValue()));
            }
        }
    }

    private void u(ZoneId zoneId) {
        HashMap hashMap = this.f13152a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        C(this.f13154c.y(Instant.Y(((Long) hashMap.remove(aVar)).longValue()), zoneId).p());
        D(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(r5.o().p0()));
    }

    private void C(InterfaceC0837b interfaceC0837b) {
        InterfaceC0837b interfaceC0837b2 = this.f13157f;
        if (interfaceC0837b2 != null) {
            if (interfaceC0837b == null || interfaceC0837b2.equals(interfaceC0837b)) {
                return;
            }
            throw new j$.time.c("Conflict found: Fields resolved to two different dates: " + this.f13157f + StringUtils.SPACE + interfaceC0837b);
        }
        if (interfaceC0837b != null) {
            if (!this.f13154c.equals(interfaceC0837b.h())) {
                throw new j$.time.c("ChronoLocalDate must use the effective parsed chronology: " + this.f13154c);
            }
            this.f13157f = interfaceC0837b;
        }
    }

    private void y() {
        HashMap hashMap = this.f13152a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (hashMap.containsKey(aVar)) {
            long longValue = ((Long) hashMap.remove(aVar)).longValue();
            y yVar = this.f13156e;
            if (yVar == y.STRICT || (yVar == y.SMART && longValue != 0)) {
                aVar.d0(longValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (longValue == 24) {
                longValue = 0;
            }
            D(aVar, aVar2, Long.valueOf(longValue));
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (hashMap.containsKey(aVar3)) {
            long longValue2 = ((Long) hashMap.remove(aVar3)).longValue();
            y yVar2 = this.f13156e;
            if (yVar2 == y.STRICT || (yVar2 == y.SMART && longValue2 != 0)) {
                aVar3.d0(longValue2);
            }
            D(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(longValue2 != 12 ? longValue2 : 0L));
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (hashMap.containsKey(aVar4)) {
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (hashMap.containsKey(aVar5)) {
                long longValue3 = ((Long) hashMap.remove(aVar4)).longValue();
                long longValue4 = ((Long) hashMap.remove(aVar5)).longValue();
                if (this.f13156e == y.LENIENT) {
                    D(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(longValue3, 12), longValue4)));
                } else {
                    aVar4.d0(longValue3);
                    aVar5.d0(longValue3);
                    D(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((longValue3 * 12) + longValue4));
                }
            }
        }
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (hashMap.containsKey(aVar6)) {
            long longValue5 = ((Long) hashMap.remove(aVar6)).longValue();
            if (this.f13156e != y.LENIENT) {
                aVar6.d0(longValue5);
            }
            D(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue5 / 3600000000000L));
            D(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue5 / 60000000000L) % 60));
            D(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((longValue5 / 1000000000) % 60));
            D(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue5 % 1000000000));
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (hashMap.containsKey(aVar7)) {
            long longValue6 = ((Long) hashMap.remove(aVar7)).longValue();
            if (this.f13156e != y.LENIENT) {
                aVar7.d0(longValue6);
            }
            D(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue6 / 1000000));
            D(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue6 % 1000000));
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (hashMap.containsKey(aVar8)) {
            long longValue7 = ((Long) hashMap.remove(aVar8)).longValue();
            if (this.f13156e != y.LENIENT) {
                aVar8.d0(longValue7);
            }
            D(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue7 / 1000));
            D(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue7 % 1000));
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (hashMap.containsKey(aVar9)) {
            long longValue8 = ((Long) hashMap.remove(aVar9)).longValue();
            if (this.f13156e != y.LENIENT) {
                aVar9.d0(longValue8);
            }
            D(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue8 / 3600));
            D(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue8 / 60) % 60));
            D(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(longValue8 % 60));
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (hashMap.containsKey(aVar10)) {
            long longValue9 = ((Long) hashMap.remove(aVar10)).longValue();
            if (this.f13156e != y.LENIENT) {
                aVar10.d0(longValue9);
            }
            D(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue9 / 60));
            D(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(longValue9 % 60));
        }
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (hashMap.containsKey(aVar11)) {
            long longValue10 = ((Long) hashMap.get(aVar11)).longValue();
            y yVar3 = this.f13156e;
            y yVar4 = y.LENIENT;
            if (yVar3 != yVar4) {
                aVar11.d0(longValue10);
            }
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (hashMap.containsKey(aVar12)) {
                long longValue11 = ((Long) hashMap.remove(aVar12)).longValue();
                if (this.f13156e != yVar4) {
                    aVar12.d0(longValue11);
                }
                longValue10 = (longValue10 % 1000) + (longValue11 * 1000);
                D(aVar12, aVar11, Long.valueOf(longValue10));
            }
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (hashMap.containsKey(aVar13)) {
                long longValue12 = ((Long) hashMap.remove(aVar13)).longValue();
                if (this.f13156e != yVar4) {
                    aVar13.d0(longValue12);
                }
                D(aVar13, aVar11, Long.valueOf((longValue10 % 1000000) + (longValue12 * 1000000)));
            }
        }
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (hashMap.containsKey(aVar14)) {
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (hashMap.containsKey(aVar15)) {
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (hashMap.containsKey(aVar16) && hashMap.containsKey(aVar11)) {
                    x(((Long) hashMap.remove(aVar14)).longValue(), ((Long) hashMap.remove(aVar15)).longValue(), ((Long) hashMap.remove(aVar16)).longValue(), ((Long) hashMap.remove(aVar11)).longValue());
                }
            }
        }
    }

    private void x(long j9, long j10, long j11, long j12) {
        if (this.f13156e == y.LENIENT) {
            long addExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j9, 3600000000000L), Math.multiplyExact(j10, 60000000000L)), Math.multiplyExact(j11, 1000000000L)), j12);
            A(j$.time.l.g0(Math.floorMod(addExact, 86400000000000L)), j$.time.t.b((int) Math.floorDiv(addExact, 86400000000000L)));
            return;
        }
        int c02 = j$.time.temporal.a.MINUTE_OF_HOUR.c0(j10);
        int c03 = j$.time.temporal.a.NANO_OF_SECOND.c0(j12);
        if (this.f13156e == y.SMART && j9 == 24 && c02 == 0 && j11 == 0 && c03 == 0) {
            A(j$.time.l.f13174g, j$.time.t.b(1));
        } else {
            A(j$.time.l.f0(j$.time.temporal.a.HOUR_OF_DAY.c0(j9), c02, j$.time.temporal.a.SECOND_OF_MINUTE.c0(j11), c03), j$.time.t.f13190d);
        }
    }

    private void A(j$.time.l lVar, j$.time.t tVar) {
        j$.time.l lVar2 = this.f13158g;
        if (lVar2 != null) {
            if (!lVar2.equals(lVar)) {
                throw new j$.time.c("Conflict found: Fields resolved to different times: " + this.f13158g + StringUtils.SPACE + lVar);
            }
            j$.time.t tVar2 = this.f13159h;
            tVar2.getClass();
            j$.time.t tVar3 = j$.time.t.f13190d;
            if (tVar2 != tVar3 && tVar != tVar3 && !this.f13159h.equals(tVar)) {
                throw new j$.time.c("Conflict found: Fields resolved to different excess periods: " + this.f13159h + StringUtils.SPACE + tVar);
            }
            this.f13159h = tVar;
            return;
        }
        this.f13158g = lVar;
        this.f13159h = tVar;
    }

    private void r(TemporalAccessor temporalAccessor) {
        Iterator it = this.f13152a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.p pVar = (j$.time.temporal.p) entry.getKey();
            if (temporalAccessor.f(pVar)) {
                try {
                    long g2 = temporalAccessor.g(pVar);
                    long longValue = ((Long) entry.getValue()).longValue();
                    if (g2 != longValue) {
                        throw new j$.time.c("Conflict found: Field " + pVar + StringUtils.SPACE + g2 + " differs from " + pVar + StringUtils.SPACE + longValue + " derived from " + temporalAccessor);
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
        sb.append(this.f13152a);
        sb.append(',');
        sb.append(this.f13154c);
        if (this.f13153b != null) {
            sb.append(',');
            sb.append(this.f13153b);
        }
        if (this.f13157f != null || this.f13158g != null) {
            sb.append(" resolved to ");
            InterfaceC0837b interfaceC0837b = this.f13157f;
            if (interfaceC0837b != null) {
                sb.append(interfaceC0837b);
                if (this.f13158g != null) {
                    sb.append('T');
                    sb.append(this.f13158g);
                }
            } else {
                sb.append(this.f13158g);
            }
        }
        return sb.toString();
    }
}
