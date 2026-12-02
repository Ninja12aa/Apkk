package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.InterfaceC1194b;
import j$.time.chrono.InterfaceC1197e;
import j$.time.temporal.TemporalAccessor;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_INSTANT;
    public static final DateTimeFormatter ISO_LOCAL_DATE;
    public static final DateTimeFormatter ISO_LOCAL_DATE_TIME;

    /* renamed from: a, reason: collision with root package name */
    public final d f10584a;

    /* renamed from: b, reason: collision with root package name */
    public final Locale f10585b;

    /* renamed from: c, reason: collision with root package name */
    public final v f10586c;

    /* renamed from: d, reason: collision with root package name */
    public final x f10587d;

    /* renamed from: e, reason: collision with root package name */
    public final j$.time.chrono.l f10588e;

    static {
        o oVar = new o();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        y yVar = y.EXCEEDS_PAD;
        oVar.h(aVar, 4, 10, yVar);
        oVar.c('-');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        oVar.g(aVar2, 2);
        oVar.c('-');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        oVar.g(aVar3, 2);
        x xVar = x.STRICT;
        j$.time.chrono.s sVar = j$.time.chrono.s.f10562c;
        DateTimeFormatter k6 = oVar.k(xVar, sVar);
        ISO_LOCAL_DATE = k6;
        o oVar2 = new o();
        l lVar = l.INSENSITIVE;
        oVar2.b(lVar);
        oVar2.a(k6);
        i iVar = i.f10606e;
        oVar2.b(iVar);
        oVar2.k(xVar, sVar);
        o oVar3 = new o();
        oVar3.b(lVar);
        oVar3.a(k6);
        oVar3.j();
        oVar3.b(iVar);
        oVar3.k(xVar, sVar);
        o oVar4 = new o();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        oVar4.g(aVar4, 2);
        oVar4.c(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        oVar4.g(aVar5, 2);
        oVar4.j();
        oVar4.c(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        oVar4.g(aVar6, 2);
        oVar4.j();
        oVar4.b(new f(j$.time.temporal.a.NANO_OF_SECOND));
        DateTimeFormatter k7 = oVar4.k(xVar, null);
        o oVar5 = new o();
        oVar5.b(lVar);
        oVar5.a(k7);
        oVar5.b(iVar);
        oVar5.k(xVar, null);
        o oVar6 = new o();
        oVar6.b(lVar);
        oVar6.a(k7);
        oVar6.j();
        oVar6.b(iVar);
        oVar6.k(xVar, null);
        o oVar7 = new o();
        oVar7.b(lVar);
        oVar7.a(k6);
        oVar7.c('T');
        oVar7.a(k7);
        DateTimeFormatter k8 = oVar7.k(xVar, sVar);
        ISO_LOCAL_DATE_TIME = k8;
        o oVar8 = new o();
        oVar8.b(lVar);
        oVar8.a(k8);
        l lVar2 = l.LENIENT;
        oVar8.b(lVar2);
        oVar8.b(iVar);
        l lVar3 = l.STRICT;
        oVar8.b(lVar3);
        DateTimeFormatter k9 = oVar8.k(xVar, sVar);
        o oVar9 = new o();
        oVar9.a(k9);
        oVar9.j();
        oVar9.c('[');
        l lVar4 = l.SENSITIVE;
        oVar9.b(lVar4);
        oVar9.b(new g(1));
        oVar9.c(']');
        oVar9.k(xVar, sVar);
        o oVar10 = new o();
        oVar10.a(k8);
        oVar10.j();
        oVar10.b(iVar);
        oVar10.j();
        oVar10.c('[');
        oVar10.b(lVar4);
        oVar10.b(new g(1));
        oVar10.c(']');
        oVar10.k(xVar, sVar);
        o oVar11 = new o();
        oVar11.b(lVar);
        oVar11.h(aVar, 4, 10, yVar);
        oVar11.c('-');
        oVar11.g(j$.time.temporal.a.DAY_OF_YEAR, 3);
        oVar11.j();
        oVar11.b(iVar);
        oVar11.k(xVar, sVar);
        o oVar12 = new o();
        oVar12.b(lVar);
        oVar12.h(j$.time.temporal.j.f10701c, 4, 10, yVar);
        oVar12.d("-W");
        oVar12.g(j$.time.temporal.j.f10700b, 2);
        oVar12.c('-');
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        oVar12.g(aVar7, 1);
        oVar12.j();
        oVar12.b(iVar);
        oVar12.k(xVar, sVar);
        o oVar13 = new o();
        oVar13.b(lVar);
        oVar13.b(new g(0));
        ISO_INSTANT = oVar13.k(xVar, null);
        o oVar14 = new o();
        oVar14.b(lVar);
        oVar14.g(aVar, 4);
        oVar14.g(aVar2, 2);
        oVar14.g(aVar3, 2);
        oVar14.j();
        oVar14.b(lVar2);
        oVar14.b(new i("+HHMMss", "Z"));
        oVar14.b(lVar3);
        oVar14.k(xVar, sVar);
        HashMap hashMap = new HashMap();
        hashMap.put(1L, "Mon");
        hashMap.put(2L, "Tue");
        hashMap.put(3L, "Wed");
        hashMap.put(4L, "Thu");
        hashMap.put(5L, "Fri");
        hashMap.put(6L, "Sat");
        hashMap.put(7L, "Sun");
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1L, "Jan");
        hashMap2.put(2L, "Feb");
        hashMap2.put(3L, "Mar");
        hashMap2.put(4L, "Apr");
        hashMap2.put(5L, "May");
        hashMap2.put(6L, "Jun");
        hashMap2.put(7L, "Jul");
        hashMap2.put(8L, "Aug");
        hashMap2.put(9L, "Sep");
        hashMap2.put(10L, "Oct");
        hashMap2.put(11L, "Nov");
        hashMap2.put(12L, "Dec");
        o oVar15 = new o();
        oVar15.b(lVar);
        oVar15.b(lVar2);
        oVar15.j();
        oVar15.e(aVar7, hashMap);
        oVar15.d(", ");
        oVar15.i();
        oVar15.h(aVar3, 1, 2, y.NOT_NEGATIVE);
        oVar15.c(' ');
        oVar15.e(aVar2, hashMap2);
        oVar15.c(' ');
        oVar15.g(aVar, 4);
        oVar15.c(' ');
        oVar15.g(aVar4, 2);
        oVar15.c(':');
        oVar15.g(aVar5, 2);
        oVar15.j();
        oVar15.c(':');
        oVar15.g(aVar6, 2);
        oVar15.i();
        oVar15.c(' ');
        oVar15.b(new i("+HHMM", "GMT"));
        oVar15.k(x.SMART, sVar);
    }

    public DateTimeFormatter(d dVar, Locale locale, x xVar, j$.time.chrono.l lVar) {
        v vVar = v.f10641a;
        this.f10584a = dVar;
        Objects.requireNonNull(locale, "locale");
        this.f10585b = locale;
        this.f10586c = vVar;
        Objects.requireNonNull(xVar, "resolverStyle");
        this.f10587d = xVar;
        this.f10588e = lVar;
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        d dVar = this.f10584a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            dVar.s(new s(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e5) {
            throw new RuntimeException(e5.getMessage(), e5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0320, code lost:
    
        if (((java.util.HashMap) r9.f10642a).containsKey(j$.time.temporal.a.SECOND_OF_MINUTE) != false) goto L132;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w a(CharSequence charSequence) {
        String charSequence2;
        long j;
        InterfaceC1194b interfaceC1194b;
        j$.time.k kVar;
        Long l4;
        j$.time.r rVar;
        j$.time.r rVar2;
        int i6 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        p pVar = new p(this);
        int A6 = this.f10584a.A(pVar, charSequence, parsePosition.getIndex());
        ZoneId zoneId = null;
        if (A6 < 0) {
            parsePosition.setErrorIndex(~A6);
            pVar = null;
        } else {
            parsePosition.setIndex(A6);
        }
        if (pVar != null) {
            DateTimeFormatter dateTimeFormatter = pVar.f10628a;
            if (parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
                w c6 = pVar.c();
                j$.time.chrono.l lVar = pVar.c().f10644c;
                if (lVar == null && (lVar = dateTimeFormatter.f10588e) == null) {
                    lVar = j$.time.chrono.s.f10562c;
                }
                c6.f10644c = lVar;
                ZoneId zoneId2 = c6.f10643b;
                if (zoneId2 != null) {
                    zoneId = zoneId2;
                } else {
                    dateTimeFormatter.getClass();
                }
                c6.f10643b = zoneId;
                c6.f10646e = this.f10587d;
                c6.q();
                c6.y(c6.f10644c.S(c6.f10642a, c6.f10646e));
                c6.u();
                if (((HashMap) c6.f10642a).size() > 0) {
                    loop0: while (i6 < 50) {
                        Iterator it = ((HashMap) c6.f10642a).entrySet().iterator();
                        while (it.hasNext()) {
                            j$.time.temporal.q qVar = (j$.time.temporal.q) ((Map.Entry) it.next()).getKey();
                            TemporalAccessor F6 = qVar.F(c6.f10642a, c6, c6.f10646e);
                            if (F6 != null) {
                                if (F6 instanceof ChronoZonedDateTime) {
                                    ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) F6;
                                    ZoneId zoneId3 = c6.f10643b;
                                    if (zoneId3 == null) {
                                        c6.f10643b = chronoZonedDateTime.J();
                                    } else if (!zoneId3.equals(chronoZonedDateTime.J())) {
                                        throw new RuntimeException("ChronoZonedDateTime must use the effective parsed zone: " + c6.f10643b);
                                    }
                                    F6 = chronoZonedDateTime.x();
                                }
                                if (F6 instanceof InterfaceC1197e) {
                                    InterfaceC1197e interfaceC1197e = (InterfaceC1197e) F6;
                                    c6.v(interfaceC1197e.j(), j$.time.r.f10681d);
                                    c6.y(interfaceC1197e.n());
                                } else if (F6 instanceof InterfaceC1194b) {
                                    c6.y((InterfaceC1194b) F6);
                                } else if (F6 instanceof j$.time.k) {
                                    c6.v((j$.time.k) F6, j$.time.r.f10681d);
                                } else {
                                    throw new RuntimeException("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                                }
                            } else if (!((HashMap) c6.f10642a).containsKey(qVar)) {
                                break;
                            }
                            i6++;
                        }
                    }
                    if (i6 == 50) {
                        throw new RuntimeException("One of the parsed fields has an incorrectly implemented resolve method");
                    }
                    if (i6 > 0) {
                        c6.q();
                        c6.y(c6.f10644c.S(c6.f10642a, c6.f10646e));
                        c6.u();
                    }
                }
                if (c6.f10648g == null) {
                    Map map = c6.f10642a;
                    j$.time.temporal.a aVar = j$.time.temporal.a.MILLI_OF_SECOND;
                    if (((HashMap) map).containsKey(aVar)) {
                        long longValue = ((Long) ((HashMap) c6.f10642a).remove(aVar)).longValue();
                        Map map2 = c6.f10642a;
                        j$.time.temporal.a aVar2 = j$.time.temporal.a.MICRO_OF_SECOND;
                        if (((HashMap) map2).containsKey(aVar2)) {
                            long longValue2 = (((Long) ((HashMap) c6.f10642a).get(aVar2)).longValue() % 1000) + (longValue * 1000);
                            c6.z(aVar, aVar2, Long.valueOf(longValue2));
                            ((HashMap) c6.f10642a).remove(aVar2);
                            ((HashMap) c6.f10642a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue2 * 1000));
                        } else {
                            ((HashMap) c6.f10642a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue * 1000000));
                        }
                    } else {
                        Map map3 = c6.f10642a;
                        j$.time.temporal.a aVar3 = j$.time.temporal.a.MICRO_OF_SECOND;
                        if (((HashMap) map3).containsKey(aVar3)) {
                            ((HashMap) c6.f10642a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) c6.f10642a).remove(aVar3)).longValue() * 1000));
                        }
                    }
                    Map map4 = c6.f10642a;
                    j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
                    Long l6 = (Long) ((HashMap) map4).get(aVar4);
                    if (l6 != null) {
                        Map map5 = c6.f10642a;
                        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
                        Long l7 = (Long) ((HashMap) map5).get(aVar5);
                        Map map6 = c6.f10642a;
                        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
                        Long l8 = (Long) ((HashMap) map6).get(aVar6);
                        Map map7 = c6.f10642a;
                        j$.time.temporal.a aVar7 = j$.time.temporal.a.NANO_OF_SECOND;
                        Long l9 = (Long) ((HashMap) map7).get(aVar7);
                        if ((l7 != null || (l8 == null && l9 == null)) && (l7 == null || l8 != null || l9 == null)) {
                            long longValue3 = l7 != null ? l7.longValue() : 0L;
                            long longValue4 = l8 != null ? l8.longValue() : 0L;
                            long longValue5 = l9 != null ? l9.longValue() : 0L;
                            long j6 = longValue4;
                            j = 1000000;
                            c6.s(l6.longValue(), longValue3, j6, longValue5);
                            ((HashMap) c6.f10642a).remove(aVar4);
                            ((HashMap) c6.f10642a).remove(aVar5);
                            ((HashMap) c6.f10642a).remove(aVar6);
                            ((HashMap) c6.f10642a).remove(aVar7);
                            if (c6.f10646e != x.LENIENT && ((HashMap) c6.f10642a).size() > 0) {
                                for (Map.Entry entry : ((HashMap) c6.f10642a).entrySet()) {
                                    j$.time.temporal.q qVar2 = (j$.time.temporal.q) entry.getKey();
                                    if (qVar2 instanceof j$.time.temporal.a) {
                                        j$.time.temporal.a aVar8 = (j$.time.temporal.a) qVar2;
                                        if (aVar8.Y()) {
                                            aVar8.X(((Long) entry.getValue()).longValue());
                                        }
                                    }
                                }
                            }
                            interfaceC1194b = c6.f10647f;
                            if (interfaceC1194b != null) {
                                c6.p(interfaceC1194b);
                            }
                            kVar = c6.f10648g;
                            if (kVar != null) {
                                c6.p(kVar);
                                if (c6.f10647f != null && ((HashMap) c6.f10642a).size() > 0) {
                                    c6.p(c6.f10647f.L(c6.f10648g));
                                }
                            }
                            if (c6.f10647f != null && c6.f10648g != null) {
                                rVar = c6.f10649h;
                                rVar.getClass();
                                rVar2 = j$.time.r.f10681d;
                                if (rVar != rVar2) {
                                    c6.f10647f = c6.f10647f.R(c6.f10649h);
                                    c6.f10649h = rVar2;
                                }
                            }
                            if (c6.f10648g == null) {
                                if (!((HashMap) c6.f10642a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
                                    if (!((HashMap) c6.f10642a).containsKey(j$.time.temporal.a.SECOND_OF_DAY)) {
                                    }
                                }
                                Map map8 = c6.f10642a;
                                j$.time.temporal.a aVar9 = j$.time.temporal.a.NANO_OF_SECOND;
                                if (((HashMap) map8).containsKey(aVar9)) {
                                    long longValue6 = ((Long) ((HashMap) c6.f10642a).get(aVar9)).longValue();
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue6 / 1000));
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue6 / j));
                                } else {
                                    ((HashMap) c6.f10642a).put(aVar9, 0L);
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                                }
                            }
                            if (c6.f10647f != null && c6.f10648g != null) {
                                l4 = (Long) ((HashMap) c6.f10642a).get(j$.time.temporal.a.OFFSET_SECONDS);
                                if (l4 == null) {
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(c6.f10647f.L(c6.f10648g).E(ZoneOffset.Y(l4.intValue())).W()));
                                    return c6;
                                }
                                if (c6.f10643b != null) {
                                    ((HashMap) c6.f10642a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(c6.f10647f.L(c6.f10648g).E(c6.f10643b).W()));
                                }
                            }
                            return c6;
                        }
                        j = 1000000;
                        interfaceC1194b = c6.f10647f;
                        if (interfaceC1194b != null) {
                        }
                        kVar = c6.f10648g;
                        if (kVar != null) {
                        }
                        if (c6.f10647f != null) {
                            rVar = c6.f10649h;
                            rVar.getClass();
                            rVar2 = j$.time.r.f10681d;
                            if (rVar != rVar2) {
                            }
                        }
                        if (c6.f10648g == null) {
                        }
                        if (c6.f10647f != null) {
                            l4 = (Long) ((HashMap) c6.f10642a).get(j$.time.temporal.a.OFFSET_SECONDS);
                            if (l4 == null) {
                            }
                        }
                        return c6;
                    }
                }
                j = 1000000;
                if (c6.f10646e != x.LENIENT) {
                    while (r1.hasNext()) {
                    }
                }
                interfaceC1194b = c6.f10647f;
                if (interfaceC1194b != null) {
                }
                kVar = c6.f10648g;
                if (kVar != null) {
                }
                if (c6.f10647f != null) {
                }
                if (c6.f10648g == null) {
                }
                if (c6.f10647f != null) {
                }
                return c6;
            }
        }
        if (charSequence.length() > 64) {
            charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            charSequence2 = charSequence.toString();
        }
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + charSequence2 + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new q(str, charSequence);
        }
        String str2 = "Text '" + charSequence2 + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new q(str2, charSequence);
    }

    public final String toString() {
        String dVar = this.f10584a.toString();
        return dVar.startsWith("[") ? dVar : dVar.substring(1, dVar.length() - 1);
    }
}
