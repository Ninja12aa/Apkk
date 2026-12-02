package O2;

import B.AbstractC0025m0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class R6 {
    public static BigDecimal a(double d6) {
        return BigDecimal.valueOf(d6).setScale(6, RoundingMode.DOWN);
    }

    public static Date b(String str) {
        try {
            return new Date(io.sentry.vendor.a.h(str));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(AbstractC0025m0.C("timestamp is not ISO format ", str));
        }
    }

    public static String c(Date date) {
        return d(date.getTime());
    }

    public static String d(long j) {
        int i6;
        int i7;
        if (j < -12219292800000L) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
            gregorianCalendar.setTimeInMillis(j);
            StringBuilder sb = new StringBuilder(24);
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(1), 4);
            sb.append('-');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(2) + 1, 2);
            sb.append('-');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(5), 2);
            sb.append('T');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(13), 2);
            sb.append('.');
            io.sentry.vendor.a.f(sb, gregorianCalendar.get(14), 3);
            sb.append('Z');
            return sb.toString();
        }
        long e5 = io.sentry.vendor.a.e(j, 86400000L);
        int e6 = (int) (j - (io.sentry.vendor.a.e(j, 86400000L) * 86400000));
        long j6 = e5 + 719468;
        long e7 = io.sentry.vendor.a.e(j6, 146097L);
        int i8 = (int) (j6 - (146097 * e7));
        int i9 = (((i8 / 36524) + (i8 - (i8 / 1460))) - (i8 / 146096)) / 365;
        int i10 = (int) ((e7 * 400) + i9);
        int i11 = i8 - (((i9 / 4) + (i9 * 365)) - (i9 / 100));
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = (i11 - (((i12 * 153) + 2) / 5)) + 1;
        if (i12 < 10) {
            i6 = i12 + 3;
        } else {
            i6 = i12 - 9;
        }
        if (i6 <= 2) {
            i7 = 1;
        } else {
            i7 = 0;
        }
        int[] iArr = {i10 + i7, i6, i13};
        int i14 = e6 / 3600000;
        int i15 = e6 - (3600000 * i14);
        int i16 = i15 / 60000;
        int i17 = i15 - (60000 * i16);
        int i18 = i17 / 1000;
        StringBuilder sb2 = new StringBuilder(24);
        io.sentry.vendor.a.f(sb2, iArr[0], 4);
        sb2.append('-');
        io.sentry.vendor.a.f(sb2, iArr[1], 2);
        sb2.append('-');
        io.sentry.vendor.a.f(sb2, iArr[2], 2);
        sb2.append('T');
        io.sentry.vendor.a.f(sb2, i14, 2);
        sb2.append(':');
        io.sentry.vendor.a.f(sb2, i16, 2);
        sb2.append(':');
        io.sentry.vendor.a.f(sb2, i18, 2);
        sb2.append('.');
        io.sentry.vendor.a.f(sb2, i17 - (i18 * 1000), 3);
        sb2.append('Z');
        return sb2.toString();
    }
}
