package io.sentry.android.core;

import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import io.sentry.ILogger;
import io.sentry.IPerformanceSnapshotCollector;
import io.sentry.PerformanceCollectionData;
import io.sentry.util.Objects;

/* loaded from: classes4.dex */
public final class AndroidCpuCollector implements IPerformanceSnapshotCollector {
    private static final long NANOSECONDS_PER_MILLISECOND = 1000000;
    private long lastRealtimeNanos = 0;
    private long lastCpuNanos = 0;
    private long numCores = 1;
    private boolean isEnabled = false;

    public AndroidCpuCollector(ILogger iLogger) {
        Objects.requireNonNull(iLogger, "Logger is required.");
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    public void setup() {
        this.isEnabled = true;
        this.numCores = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.lastRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.lastCpuNanos = readTotalCpuNanos();
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    public void collect(PerformanceCollectionData performanceCollectionData) {
        if (this.isEnabled) {
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j = elapsedRealtimeNanos - this.lastRealtimeNanos;
            this.lastRealtimeNanos = elapsedRealtimeNanos;
            long readTotalCpuNanos = readTotalCpuNanos();
            long j2 = readTotalCpuNanos - this.lastCpuNanos;
            this.lastCpuNanos = readTotalCpuNanos;
            performanceCollectionData.setCpuUsagePercentage(((j2 / j) / this.numCores) * 100.0d);
        }
    }

    private long readTotalCpuNanos() {
        return Process.getElapsedCpuTime() * 1000000;
    }
}
