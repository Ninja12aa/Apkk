package io.sentry;

import io.sentry.vendor.SentryIso8601Utils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;

/* loaded from: classes4.dex */
public final class DateUtils {
    public static long millisToNanos(long j) {
        return j * 1000000;
    }

    public static double millisToSeconds(double d) {
        return d / 1000.0d;
    }

    public static double nanosToMillis(double d) {
        return d / 1000000.0d;
    }

    public static double nanosToSeconds(long j) {
        return j / 1.0E9d;
    }

    public static long secondsToNanos(long j) {
        return j * 1000000000;
    }

    private DateUtils() {
    }

    public static Date getCurrentDateTime() {
        return new Date();
    }

    public static Date getDateTime(String str) throws IllegalArgumentException {
        try {
            return getDateTime(SentryIso8601Utils.parseTimestamp(str));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("timestamp is not ISO format " + str);
        }
    }

    public static Date getDateTimeWithMillisPrecision(String str) throws IllegalArgumentException {
        try {
            return getDateTime(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("timestamp is not millis format " + str);
        }
    }

    public static String getTimestamp(Date date) {
        return getTimestampFromMillis(date.getTime());
    }

    static String getTimestampFromMillis(long j) {
        return SentryIso8601Utils.formatTimestamp(j);
    }

    public static Date getDateTime(long j) {
        return new Date(j);
    }

    public static Date nanosToDate(long j) {
        return getDateTime((long) nanosToMillis(j));
    }

    public static Date toUtilDate(SentryDate sentryDate) {
        if (sentryDate == null) {
            return null;
        }
        return toUtilDateNotNull(sentryDate);
    }

    public static Date toUtilDateNotNull(SentryDate sentryDate) {
        return nanosToDate(sentryDate.nanoTimestamp());
    }

    public static double dateToSeconds(Date date) {
        return millisToSeconds(date.getTime());
    }

    public static BigDecimal doubleToBigDecimal(double d) {
        return BigDecimal.valueOf(d).setScale(6, RoundingMode.DOWN);
    }
}
