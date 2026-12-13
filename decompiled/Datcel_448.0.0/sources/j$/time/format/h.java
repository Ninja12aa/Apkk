package j$.time.format;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes2.dex */
final class h implements f {
    @Override // j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        boolean z8;
        Long e9 = tVar.e(j$.time.temporal.a.INSTANT_SECONDS);
        TemporalAccessor d4 = tVar.d();
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        Long valueOf = d4.f(aVar) ? Long.valueOf(tVar.d().g(aVar)) : null;
        int i9 = 0;
        if (e9 == null) {
            return false;
        }
        long longValue = e9.longValue();
        int c02 = aVar.c0(valueOf != null ? valueOf.longValue() : 0L);
        if (longValue >= -62167219200L) {
            long j9 = longValue - 253402300800L;
            long floorDiv = Math.floorDiv(j9, 315569520000L) + 1;
            LocalDateTime l02 = LocalDateTime.l0(Math.floorMod(j9, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (floorDiv > 0) {
                sb.append('+');
                sb.append(floorDiv);
            }
            sb.append(l02);
            if (l02.e0() == 0) {
                sb.append(":00");
            }
            z8 = true;
        } else {
            long j10 = longValue + 62167219200L;
            z8 = true;
            long j11 = j10 / 315569520000L;
            long j12 = j10 % 315569520000L;
            LocalDateTime l03 = LocalDateTime.l0(j12 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb.length();
            sb.append(l03);
            if (l03.e0() == 0) {
                sb.append(":00");
            }
            if (j11 < 0) {
                if (l03.f0() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j11 - 1));
                } else if (j12 == 0) {
                    sb.insert(length, j11);
                } else {
                    sb.insert(length + 1, Math.abs(j11));
                }
            }
        }
        if (c02 > 0) {
            sb.append('.');
            int i10 = 100000000;
            while (true) {
                if (c02 <= 0 && i9 % 3 == 0 && i9 >= -2) {
                    break;
                }
                int i11 = c02 / i10;
                sb.append((char) (i11 + 48));
                c02 -= i11 * i10;
                i10 /= 10;
                i9++;
            }
        }
        sb.append('Z');
        return z8;
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        int i10;
        int i11;
        p pVar = new p();
        pVar.a(DateTimeFormatter.ISO_LOCAL_DATE);
        pVar.e('T');
        j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
        pVar.k(aVar, 2);
        pVar.e(':');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
        pVar.k(aVar2, 2);
        pVar.e(':');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
        pVar.k(aVar3, 2);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
        pVar.b(aVar4);
        pVar.e('Z');
        e f9 = pVar.t().f();
        q c3 = qVar.c();
        int s5 = f9.s(c3, charSequence, i9);
        if (s5 < 0) {
            return s5;
        }
        long longValue = c3.i(j$.time.temporal.a.YEAR).longValue();
        int intValue = c3.i(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
        int intValue2 = c3.i(j$.time.temporal.a.DAY_OF_MONTH).intValue();
        int intValue3 = c3.i(aVar).intValue();
        int intValue4 = c3.i(aVar2).intValue();
        Long i12 = c3.i(aVar3);
        Long i13 = c3.i(aVar4);
        int i14 = 0;
        int intValue5 = i12 != null ? i12.intValue() : 0;
        int intValue6 = i13 != null ? i13.intValue() : 0;
        if (intValue3 == 24 && intValue4 == 0 && intValue5 == 0 && intValue6 == 0) {
            i11 = intValue5;
            i10 = 0;
            i14 = 1;
        } else if (intValue3 == 23 && intValue4 == 59 && intValue5 == 60) {
            qVar.o();
            i10 = intValue3;
            i11 = 59;
        } else {
            i10 = intValue3;
            i11 = intValue5;
        }
        try {
            return qVar.n(aVar4, intValue6, i9, qVar.n(j$.time.temporal.a.INSTANT_SECONDS, LocalDateTime.j0(((int) longValue) % PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, intValue, intValue2, i10, intValue4, i11, 0).plusDays(i14).b0(ZoneOffset.UTC) + Math.multiplyExact(longValue / 10000, 315569520000L), i9, s5));
        } catch (RuntimeException unused) {
            return ~i9;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
