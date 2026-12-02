package j$.time.format;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class g implements e {

    /* renamed from: b, reason: collision with root package name */
    public static volatile Map.Entry f10596b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile Map.Entry f10597c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10598a;

    public /* synthetic */ g(int i6) {
        this.f10598a = i6;
    }

    @Override // j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        switch (this.f10598a) {
            case 0:
                Long a6 = sVar.a(j$.time.temporal.a.INSTANT_SECONDS);
                TemporalAccessor temporalAccessor = sVar.f10636a;
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
                Long valueOf = temporalAccessor.h(aVar) ? Long.valueOf(temporalAccessor.i(aVar)) : null;
                int i6 = 0;
                if (a6 == null) {
                    return false;
                }
                long longValue = a6.longValue();
                int a7 = aVar.f10691b.a(valueOf != null ? valueOf.longValue() : 0L, aVar);
                if (longValue >= -62167219200L) {
                    long j = longValue - 253402300800L;
                    long k6 = j$.com.android.tools.r8.a.k(j, 315569520000L) + 1;
                    LocalDateTime P6 = LocalDateTime.P(j$.com.android.tools.r8.a.l(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                    if (k6 > 0) {
                        sb.append('+');
                        sb.append(k6);
                    }
                    sb.append(P6);
                    if (P6.f10503b.f10668c == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j6 = longValue + 62167219200L;
                    long j7 = j6 / 315569520000L;
                    long j8 = j6 % 315569520000L;
                    LocalDateTime P7 = LocalDateTime.P(j8 - 62167219200L, 0, ZoneOffset.UTC);
                    int length = sb.length();
                    sb.append(P7);
                    if (P7.f10503b.f10668c == 0) {
                        sb.append(":00");
                    }
                    if (j7 < 0) {
                        if (P7.f10502a.f10655a == -10000) {
                            sb.replace(length, length + 2, Long.toString(j7 - 1));
                        } else if (j8 == 0) {
                            sb.insert(length, j7);
                        } else {
                            sb.insert(length + 1, Math.abs(j7));
                        }
                    }
                }
                if (a7 > 0) {
                    sb.append('.');
                    int i7 = 100000000;
                    while (true) {
                        if (a7 > 0 || i6 % 3 != 0 || i6 < -2) {
                            int i8 = a7 / i7;
                            sb.append((char) (i8 + 48));
                            a7 -= i8 * i7;
                            i7 /= 10;
                            i6++;
                        }
                    }
                }
                sb.append('Z');
                return true;
            default:
                j$.time.h hVar = o.f10622f;
                TemporalAccessor temporalAccessor2 = sVar.f10636a;
                Object b6 = temporalAccessor2.b(hVar);
                if (b6 == null && sVar.f10638c == 0) {
                    throw new RuntimeException("Unable to extract " + hVar + " from temporal " + temporalAccessor2);
                }
                ZoneId zoneId = (ZoneId) b6;
                if (zoneId == null) {
                    return false;
                }
                sb.append(zoneId.q());
                return true;
        }
    }

    @Override // j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        int i7;
        int i8 = 1;
        switch (this.f10598a) {
            case 0:
                o oVar = new o();
                oVar.a(DateTimeFormatter.ISO_LOCAL_DATE);
                oVar.c('T');
                j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
                oVar.g(aVar, 2);
                oVar.c(':');
                j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
                oVar.g(aVar2, 2);
                oVar.c(':');
                j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
                oVar.g(aVar3, 2);
                j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
                oVar.b(new f(aVar4));
                oVar.c('Z');
                d dVar = oVar.l(Locale.getDefault(), x.SMART, null).f10584a;
                if (dVar.f10594b) {
                    dVar = new d(dVar.f10593a, false);
                }
                p pVar2 = new p(pVar.f10628a);
                pVar2.f10629b = pVar.f10629b;
                pVar2.f10630c = pVar.f10630c;
                int A6 = dVar.A(pVar2, charSequence, i6);
                if (A6 < 0) {
                    return A6;
                }
                long longValue = pVar2.d(j$.time.temporal.a.YEAR).longValue();
                int intValue = pVar2.d(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
                int intValue2 = pVar2.d(j$.time.temporal.a.DAY_OF_MONTH).intValue();
                int intValue3 = pVar2.d(aVar).intValue();
                int intValue4 = pVar2.d(aVar2).intValue();
                Long d6 = pVar2.d(aVar3);
                Long d7 = pVar2.d(aVar4);
                int intValue5 = d6 != null ? d6.intValue() : 0;
                int intValue6 = d7 != null ? d7.intValue() : 0;
                if (intValue3 == 24 && intValue4 == 0 && intValue5 == 0 && intValue6 == 0) {
                    intValue3 = 0;
                } else if (intValue3 == 23 && intValue4 == 59 && intValue5 == 60) {
                    pVar.c().f10645d = true;
                    i8 = 0;
                    intValue5 = 59;
                } else {
                    i8 = 0;
                }
                int i9 = ((int) longValue) % ModuleDescriptor.MODULE_VERSION;
                try {
                    LocalDateTime localDateTime = LocalDateTime.f10500c;
                    return pVar.f(aVar4, intValue6, i6, pVar.f(j$.time.temporal.a.INSTANT_SECONDS, new LocalDateTime(j$.time.g.b0(i9, intValue, intValue2), j$.time.k.P(intValue3, intValue4, intValue5, 0)).plusDays(i8).w(ZoneOffset.UTC) + j$.com.android.tools.r8.a.p(longValue / 10000, 315569520000L), i6, A6));
                } catch (RuntimeException unused) {
                    return ~i6;
                }
            default:
                int length = charSequence.length();
                if (i6 > length) {
                    throw new IndexOutOfBoundsException();
                }
                if (i6 != length) {
                    char charAt = charSequence.charAt(i6);
                    if (charAt == '+' || charAt == '-') {
                        return a(pVar, charSequence, i6, i6, i.f10606e);
                    }
                    int i10 = i6 + 2;
                    if (length >= i10) {
                        char charAt2 = charSequence.charAt(i6 + 1);
                        if (pVar.a(charAt, 'U') && pVar.a(charAt2, 'T')) {
                            int i11 = i6 + 3;
                            return (length < i11 || !pVar.a(charSequence.charAt(i10), 'C')) ? a(pVar, charSequence, i6, i10, i.f10607f) : a(pVar, charSequence, i6, i11, i.f10607f);
                        }
                        if (pVar.a(charAt, 'G') && length >= (i7 = i6 + 3) && pVar.a(charAt2, 'M') && pVar.a(charSequence.charAt(i10), 'T')) {
                            int i12 = i6 + 4;
                            if (length < i12 || !pVar.a(charSequence.charAt(i7), '0')) {
                                return a(pVar, charSequence, i6, i7, i.f10607f);
                            }
                            pVar.e(ZoneId.of("GMT0"));
                            return i12;
                        }
                    }
                    Set<String> set = j$.time.zone.i.f10763d;
                    int size = set.size();
                    Map.Entry entry = pVar.f10629b ? f10596b : f10597c;
                    if (entry == null || ((Integer) entry.getKey()).intValue() != size) {
                        synchronized (this) {
                            try {
                                entry = pVar.f10629b ? f10596b : f10597c;
                                if (entry == null || ((Integer) entry.getKey()).intValue() != size) {
                                    Integer valueOf = Integer.valueOf(size);
                                    k kVar = pVar.f10629b ? new k("", null, null) : new k("", null, null);
                                    for (String str : set) {
                                        kVar.a(str, str);
                                    }
                                    entry = new AbstractMap.SimpleImmutableEntry(valueOf, kVar);
                                    if (pVar.f10629b) {
                                        f10596b = entry;
                                    } else {
                                        f10597c = entry;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    k kVar2 = (k) entry.getValue();
                    ParsePosition parsePosition = new ParsePosition(i6);
                    String c6 = kVar2.c(charSequence, parsePosition);
                    if (c6 != null) {
                        pVar.e(ZoneId.of(c6));
                        return parsePosition.getIndex();
                    }
                    if (pVar.a(charAt, 'Z')) {
                        pVar.e(ZoneOffset.UTC);
                        return i6 + 1;
                    }
                }
                return ~i6;
        }
    }

    public static int a(p pVar, CharSequence charSequence, int i6, int i7, i iVar) {
        String upperCase = charSequence.subSequence(i6, i7).toString().toUpperCase();
        if (i7 >= charSequence.length()) {
            pVar.e(ZoneId.of(upperCase));
            return i7;
        }
        if (charSequence.charAt(i7) != '0' && !pVar.a(charSequence.charAt(i7), 'Z')) {
            p pVar2 = new p(pVar.f10628a);
            pVar2.f10629b = pVar.f10629b;
            pVar2.f10630c = pVar.f10630c;
            int A6 = iVar.A(pVar2, charSequence, i7);
            try {
                if (A6 < 0) {
                    if (iVar == i.f10606e) {
                        return ~i6;
                    }
                    pVar.e(ZoneId.of(upperCase));
                    return i7;
                }
                pVar.e(ZoneId.F(upperCase, ZoneOffset.Y((int) pVar2.d(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
                return A6;
            } catch (j$.time.b unused) {
                return ~i6;
            }
        }
        pVar.e(ZoneId.of(upperCase));
        return i7;
    }

    public final String toString() {
        switch (this.f10598a) {
            case 0:
                return "Instant()";
            default:
                return "ZoneRegionId()";
        }
    }
}
