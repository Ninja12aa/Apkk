package io.sentry.vendor;

import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes4.dex */
public final class SentryIso8601Utils {
    private static final int DAYS_0000_TO_1970 = 719468;
    private static final long GREGORIAN_CUTOVER_MILLIS = -12219292800000L;
    private static final long MILLIS_PER_DAY = 86400000;
    private static final long MILLIS_PER_HOUR = 3600000;
    private static final long MILLIS_PER_MINUTE = 60000;
    private static final long MILLIS_PER_SECOND = 1000;

    private static boolean isBeforeGregorianCutover(int i, int i2, int i3) {
        if (i < 1582) {
            return true;
        }
        if (i != 1582) {
            return false;
        }
        if (i2 >= 10) {
            return i2 == 10 && i3 < 15;
        }
        return true;
    }

    private SentryIso8601Utils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long parseTimestamp(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.SentryIso8601Utils.parseTimestamp(java.lang.String):long");
    }

    public static String formatTimestamp(long j) {
        if (j < GREGORIAN_CUTOVER_MILLIS) {
            return formatTimestampWithCalendar(j);
        }
        long floorDiv = SentryMath.floorDiv(j, MILLIS_PER_DAY);
        int floorMod = (int) SentryMath.floorMod(j, MILLIS_PER_DAY);
        int[] epochDayToYearMonthDay = epochDayToYearMonthDay(floorDiv);
        int i = floorMod / 3600000;
        int i2 = floorMod - (3600000 * i);
        int i3 = i2 / 60000;
        int i4 = i2 - (60000 * i3);
        int i5 = i4 / 1000;
        StringBuilder sb = new StringBuilder("yyyy-MM-ddThh:mm:ss.sssZ".length());
        padInt(sb, epochDayToYearMonthDay[0], "yyyy".length());
        sb.append('-');
        padInt(sb, epochDayToYearMonthDay[1], "MM".length());
        sb.append('-');
        padInt(sb, epochDayToYearMonthDay[2], "dd".length());
        sb.append('T');
        padInt(sb, i, "hh".length());
        sb.append(AbstractJsonLexerKt.COLON);
        padInt(sb, i3, "mm".length());
        sb.append(AbstractJsonLexerKt.COLON);
        padInt(sb, i5, "ss".length());
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        padInt(sb, i4 - (i5 * 1000), "sss".length());
        sb.append('Z');
        return sb.toString();
    }

    private static long dateOnlyEpochMillis(int i, int i2, int i3) {
        return new GregorianCalendar(i, i2 - 1, i3).getTimeInMillis();
    }

    private static long dateOnlyEpochMillisWithTimezone(String str, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        char charAt = str.charAt(i2);
        boolean z = false;
        if (charAt == 'Z') {
            i7 = i2 + 1;
            i8 = 0;
            z = true;
        } else if (charAt == '+' || charAt == '-') {
            int i9 = charAt != '+' ? -1 : 1;
            int i10 = i2 + 3;
            int parseInt = parseInt(str, i2 + 1, i10);
            if (checkOffset(str, i10, AbstractJsonLexerKt.COLON)) {
                i10 = i2 + 4;
            }
            int i11 = i10 + 2;
            if (i >= i11) {
                i6 = parseInt(str, i10, i11);
            } else {
                i11 = i10;
                i6 = 0;
            }
            validateTimezone(parseInt, i6);
            int i12 = i9 * ((int) ((parseInt * MILLIS_PER_HOUR) + (i6 * 60000)));
            i7 = i11;
            i8 = i12;
        } else {
            throw new IllegalArgumentException("Invalid time zone indicator");
        }
        if (!z && i7 != i) {
            throw new IllegalArgumentException("Invalid trailing characters");
        }
        if (isBeforeGregorianCutover(i3, i4, i5)) {
            return epochMillisWithCalendar(i3, i4, i5, 0, 0, 0, 0, i8);
        }
        validateDate(i3, i4, i5);
        return epochMillis(i3, i4, i5, 0, 0, 0, 0, i8);
    }

    private static long epochMillisWithCalendar(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i8, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, i7);
        return gregorianCalendar.getTimeInMillis();
    }

    private static String formatTimestampWithCalendar(long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
        gregorianCalendar.setTimeInMillis(j);
        StringBuilder sb = new StringBuilder("yyyy-MM-ddThh:mm:ss.sssZ".length());
        padInt(sb, gregorianCalendar.get(1), "yyyy".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(2) + 1, "MM".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(5), "dd".length());
        sb.append('T');
        padInt(sb, gregorianCalendar.get(11), "hh".length());
        sb.append(AbstractJsonLexerKt.COLON);
        padInt(sb, gregorianCalendar.get(12), "mm".length());
        sb.append(AbstractJsonLexerKt.COLON);
        padInt(sb, gregorianCalendar.get(13), "ss".length());
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        padInt(sb, gregorianCalendar.get(14), "sss".length());
        sb.append('Z');
        return sb.toString();
    }

    private static long epochMillis(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return (((((daysFromYearMonthDay(i, i2, i3) * MILLIS_PER_DAY) + (i4 * MILLIS_PER_HOUR)) + (i5 * 60000)) + (i6 * 1000)) + i7) - i8;
    }

    private static long daysFromYearMonthDay(int i, int i2, int i3) {
        long j = i - (i2 <= 2 ? 1 : 0);
        long floorDiv = SentryMath.floorDiv(j, 400L);
        int i4 = (int) (j - (400 * floorDiv));
        return ((floorDiv * 146097) + ((((i4 * 365) + (i4 / 4)) - (i4 / 100)) + ((((((i2 + (i2 > 2 ? -3 : 9)) * 153) + 2) / 5) + i3) - 1))) - 719468;
    }

    private static int[] epochDayToYearMonthDay(long j) {
        long j2 = j + 719468;
        long floorDiv = SentryMath.floorDiv(j2, 146097L);
        int i = (int) (j2 - (146097 * floorDiv));
        int i2 = (((i - (i / 1460)) + (i / 36524)) - (i / 146096)) / 365;
        int i3 = (int) (i2 + (floorDiv * 400));
        int i4 = i - (((i2 * 365) + (i2 / 4)) - (i2 / 100));
        int i5 = ((i4 * 5) + 2) / 153;
        int i6 = (i4 - (((i5 * 153) + 2) / 5)) + 1;
        int i7 = i5 < 10 ? i5 + 3 : i5 - 9;
        return new int[]{i3 + (i7 > 2 ? 0 : 1), i7, i6};
    }

    private static void validateDate(int i, int i2, int i3) {
        if (i < 1 || i2 < 1 || i2 > 12 || i3 < 1 || i3 > daysInMonth(i, i2)) {
            throw new IllegalArgumentException("Invalid date");
        }
    }

    private static void validateTime(int i, int i2, int i3, int i4) {
        if (i < 0 || i > 23 || i2 < 0 || i2 > 59 || i3 < 0 || i3 > 59 || i4 < 0 || i4 > 999) {
            throw new IllegalArgumentException("Invalid time");
        }
    }

    private static void validateTimezone(int i, int i2) {
        if (i < 0 || i > 23 || i2 < 0 || i2 > 59) {
            throw new IllegalArgumentException("Invalid time zone");
        }
    }

    private static int daysInMonth(int i, int i2) {
        return i2 != 2 ? (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31 : isLeapYear(i) ? 29 : 28;
    }

    private static boolean isLeapYear(int i) {
        if (i % 4 == 0) {
            return i % 100 != 0 || i % 400 == 0;
        }
        return false;
    }

    private static boolean checkOffset(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int parseInt(String str, int i, int i2) {
        if (i < 0 || i2 > str.length() || i >= i2) {
            throw new NumberFormatException(str);
        }
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char charAt = str.charAt(i4);
            if (charAt < '0' || charAt > '9') {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = ((i3 * 10) + charAt) - 48;
        }
        return i3;
    }

    private static void padInt(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            padInt(sb, -i, i2);
            return;
        }
        String num = Integer.toString(i);
        for (int length = i2 - num.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(num);
    }

    private static int indexOfNonDigit(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt < '0' || charAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }
}
