package io.sentry.vendor;

/* loaded from: classes4.dex */
final class SentryMath {
    private SentryMath() {
    }

    static long floorDiv(long j, long j2) {
        int i;
        long j3 = j / j2;
        return (j - (j2 * j3) != 0 && (i = ((int) ((j ^ j2) >> 63)) | 1) < 0) ? j3 + i : j3;
    }

    static long floorMod(long j, long j2) {
        return j - (floorDiv(j, j2) * j2);
    }
}
