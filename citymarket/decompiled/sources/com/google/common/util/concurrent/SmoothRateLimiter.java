package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.math.LongMath;
import com.google.common.util.concurrent.RateLimiter;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
/* loaded from: classes2.dex */
abstract class SmoothRateLimiter extends RateLimiter {
    double maxPermits;
    private long nextFreeTicketMicros;
    double stableIntervalMicros;
    double storedPermits;

    static final class SmoothBursty extends SmoothRateLimiter {
        final double maxBurstSeconds;

        SmoothBursty(RateLimiter.SleepingStopwatch sleepingStopwatch, double d10) {
            super(sleepingStopwatch);
            this.maxBurstSeconds = d10;
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        double coolDownIntervalMicros() {
            return this.stableIntervalMicros;
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        void doSetRate(double d10, double d11) {
            double d12 = this.maxPermits;
            double d13 = this.maxBurstSeconds * d10;
            this.maxPermits = d13;
            if (d12 == Double.POSITIVE_INFINITY) {
                this.storedPermits = d13;
            } else {
                this.storedPermits = d12 != 0.0d ? (this.storedPermits * d13) / d12 : 0.0d;
            }
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        long storedPermitsToWaitTime(double d10, double d11) {
            return 0L;
        }
    }

    static final class SmoothWarmingUp extends SmoothRateLimiter {
        private double coldFactor;
        private double slope;
        private double thresholdPermits;
        private final long warmupPeriodMicros;

        SmoothWarmingUp(RateLimiter.SleepingStopwatch sleepingStopwatch, long j10, TimeUnit timeUnit, double d10) {
            super(sleepingStopwatch);
            this.warmupPeriodMicros = timeUnit.toMicros(j10);
            this.coldFactor = d10;
        }

        private double permitsToTime(double d10) {
            return this.stableIntervalMicros + (d10 * this.slope);
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        double coolDownIntervalMicros() {
            return this.warmupPeriodMicros / this.maxPermits;
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        void doSetRate(double d10, double d11) {
            double d12 = this.maxPermits;
            double d13 = this.coldFactor * d11;
            long j10 = this.warmupPeriodMicros;
            double d14 = (j10 * 0.5d) / d11;
            this.thresholdPermits = d14;
            double d15 = ((j10 * 2.0d) / (d11 + d13)) + d14;
            this.maxPermits = d15;
            this.slope = (d13 - d11) / (d15 - d14);
            if (d12 == Double.POSITIVE_INFINITY) {
                this.storedPermits = 0.0d;
                return;
            }
            if (d12 != 0.0d) {
                d15 = (this.storedPermits * d15) / d12;
            }
            this.storedPermits = d15;
        }

        @Override // com.google.common.util.concurrent.SmoothRateLimiter
        long storedPermitsToWaitTime(double d10, double d11) {
            long j10;
            double d12 = d10 - this.thresholdPermits;
            if (d12 > 0.0d) {
                double min = Math.min(d12, d11);
                j10 = (long) (((permitsToTime(d12) + permitsToTime(d12 - min)) * min) / 2.0d);
                d11 -= min;
            } else {
                j10 = 0;
            }
            return j10 + ((long) (this.stableIntervalMicros * d11));
        }
    }

    private SmoothRateLimiter(RateLimiter.SleepingStopwatch sleepingStopwatch) {
        super(sleepingStopwatch);
        this.nextFreeTicketMicros = 0L;
    }

    abstract double coolDownIntervalMicros();

    @Override // com.google.common.util.concurrent.RateLimiter
    final double doGetRate() {
        return TimeUnit.SECONDS.toMicros(1L) / this.stableIntervalMicros;
    }

    abstract void doSetRate(double d10, double d11);

    @Override // com.google.common.util.concurrent.RateLimiter
    final void doSetRate(double d10, long j10) {
        resync(j10);
        double micros = TimeUnit.SECONDS.toMicros(1L) / d10;
        this.stableIntervalMicros = micros;
        doSetRate(d10, micros);
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final long queryEarliestAvailable(long j10) {
        return this.nextFreeTicketMicros;
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final long reserveEarliestAvailable(int i10, long j10) {
        resync(j10);
        long j11 = this.nextFreeTicketMicros;
        double d10 = i10;
        double min = Math.min(d10, this.storedPermits);
        this.nextFreeTicketMicros = LongMath.saturatedAdd(this.nextFreeTicketMicros, storedPermitsToWaitTime(this.storedPermits, min) + ((long) ((d10 - min) * this.stableIntervalMicros)));
        this.storedPermits -= min;
        return j11;
    }

    void resync(long j10) {
        if (j10 > this.nextFreeTicketMicros) {
            this.storedPermits = Math.min(this.maxPermits, this.storedPermits + ((j10 - r0) / coolDownIntervalMicros()));
            this.nextFreeTicketMicros = j10;
        }
    }

    abstract long storedPermitsToWaitTime(double d10, double d11);
}
