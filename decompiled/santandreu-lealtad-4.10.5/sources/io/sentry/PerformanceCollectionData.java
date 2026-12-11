package io.sentry;

/* loaded from: classes4.dex */
public final class PerformanceCollectionData {
    private double cpuUsagePercentage;
    private boolean hasCpuUsagePercentage;
    private boolean hasUsedHeapMemory;
    private boolean hasUsedNativeMemory;
    private final long nanoTimestamp;
    private long usedHeapMemory;
    private long usedNativeMemory;

    public PerformanceCollectionData(long j) {
        this.nanoTimestamp = j;
    }

    public void setCpuUsagePercentage(double d) {
        this.cpuUsagePercentage = d;
        this.hasCpuUsagePercentage = true;
    }

    public double getCpuUsagePercentage() {
        return this.cpuUsagePercentage;
    }

    public boolean hasCpuUsagePercentage() {
        return this.hasCpuUsagePercentage;
    }

    public void setUsedHeapMemory(long j) {
        this.usedHeapMemory = j;
        this.hasUsedHeapMemory = true;
    }

    public long getUsedHeapMemory() {
        return this.usedHeapMemory;
    }

    public boolean hasUsedHeapMemory() {
        return this.hasUsedHeapMemory;
    }

    public void setUsedNativeMemory(long j) {
        this.usedNativeMemory = j;
        this.hasUsedNativeMemory = true;
    }

    public long getUsedNativeMemory() {
        return this.usedNativeMemory;
    }

    public boolean hasUsedNativeMemory() {
        return this.hasUsedNativeMemory;
    }

    public long getNanoTimestamp() {
        return this.nanoTimestamp;
    }
}
