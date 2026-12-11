package io.sentry;

import java.util.Date;

/* loaded from: classes4.dex */
public final class SentryNanotimeDate extends SentryDate {
    private final long nanos;
    private final long unixDateMillis;

    public SentryNanotimeDate() {
        this(System.currentTimeMillis(), System.nanoTime());
    }

    @Deprecated
    public SentryNanotimeDate(Date date, long j) {
        this(date.getTime(), j);
    }

    public SentryNanotimeDate(long j, long j2) {
        this.unixDateMillis = j;
        this.nanos = j2;
    }

    @Override // io.sentry.SentryDate
    public long diff(SentryDate sentryDate) {
        if (sentryDate instanceof SentryNanotimeDate) {
            return this.nanos - ((SentryNanotimeDate) sentryDate).nanos;
        }
        return super.diff(sentryDate);
    }

    @Override // io.sentry.SentryDate
    public long nanoTimestamp() {
        return DateUtils.millisToNanos(this.unixDateMillis);
    }

    @Override // io.sentry.SentryDate
    public long laterDateNanosTimestampByDiff(SentryDate sentryDate) {
        if (sentryDate instanceof SentryNanotimeDate) {
            SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
            if (compareTo(sentryDate) < 0) {
                return nanotimeDiff(this, sentryNanotimeDate);
            }
            return nanotimeDiff(sentryNanotimeDate, this);
        }
        return super.laterDateNanosTimestampByDiff(sentryDate);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.sentry.SentryDate, java.lang.Comparable
    public int compareTo(SentryDate sentryDate) {
        if (sentryDate instanceof SentryNanotimeDate) {
            SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
            long j = this.unixDateMillis;
            long j2 = sentryNanotimeDate.unixDateMillis;
            if (j == j2) {
                return Long.compare(this.nanos, sentryNanotimeDate.nanos);
            }
            return Long.compare(j, j2);
        }
        return super.compareTo(sentryDate);
    }

    private long nanotimeDiff(SentryNanotimeDate sentryNanotimeDate, SentryNanotimeDate sentryNanotimeDate2) {
        return sentryNanotimeDate.nanoTimestamp() + (sentryNanotimeDate2.nanos - sentryNanotimeDate.nanos);
    }
}
