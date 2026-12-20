package com.pairip.licensecheck;

/* JADX INFO: loaded from: classes2.dex */
public class RepeatedCheckMetadata {
    private final long durationToRetryMillis;
    private final long timeToRetryMillis;

    public RepeatedCheckMetadata(long j10, long j11) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("Duration to retry must be positive.");
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException("Time to retry must be positive.");
        }
        this.durationToRetryMillis = j10;
        this.timeToRetryMillis = j11;
    }

    public long getDurationToRetryMillis() {
        return this.durationToRetryMillis;
    }

    public long getTimeToRetryMillis() {
        return this.timeToRetryMillis;
    }
}
