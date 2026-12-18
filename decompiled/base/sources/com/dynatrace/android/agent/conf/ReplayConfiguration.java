package com.dynatrace.android.agent.conf;

/* loaded from: classes.dex */
public final class ReplayConfiguration {
    public static final ReplayConfiguration DEFAULT_REPLAY_CONFIGURATION = builder().build();
    private final boolean capture;
    private final boolean colorMaskingEnabled;
    private final boolean composeEnabled;
    private final boolean crashesEnabled;
    private final boolean fullSessionConfigReceived;
    private final boolean pixelCopyEnabled;
    private final int protocolVersion;
    private final int retentionTimeInMinutes;
    private final int selfMonitoring;
    private final int trafficControlPercentage;

    private ReplayConfiguration(Builder builder) {
        this.capture = builder.capture;
        this.fullSessionConfigReceived = builder.fullSessionConfigReceived;
        this.crashesEnabled = builder.crashesEnabled;
        this.trafficControlPercentage = builder.trafficControlPercentage;
        this.retentionTimeInMinutes = builder.retentionTimeInMinutes;
        this.protocolVersion = builder.protocolVersion;
        this.selfMonitoring = builder.selfMonitoring;
        this.pixelCopyEnabled = builder.pixelCopyEnabled;
        this.colorMaskingEnabled = builder.colorMaskingEnabled;
        this.composeEnabled = builder.composeEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean isCaptureOn() {
        return this.capture;
    }

    public boolean getFullSessionConfigReceived() {
        return this.fullSessionConfigReceived;
    }

    public boolean getCrashesEnabled() {
        return this.crashesEnabled;
    }

    public int getTrafficControlPercentage() {
        return this.trafficControlPercentage;
    }

    public int getRetentionTimeInMinutes() {
        return this.retentionTimeInMinutes;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    public int getSelfMonitoring() {
        return this.selfMonitoring;
    }

    public boolean isPixelCopyEnabled() {
        return this.pixelCopyEnabled;
    }

    public boolean isColorMaskingEnabled() {
        return this.colorMaskingEnabled;
    }

    public boolean isComposeEnabled() {
        return this.composeEnabled;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ReplayConfiguration.class == obj.getClass()) {
            ReplayConfiguration replayConfiguration = (ReplayConfiguration) obj;
            if (this.capture == replayConfiguration.capture && this.fullSessionConfigReceived == replayConfiguration.fullSessionConfigReceived && this.retentionTimeInMinutes == replayConfiguration.retentionTimeInMinutes && this.crashesEnabled == replayConfiguration.crashesEnabled && this.protocolVersion == replayConfiguration.protocolVersion && this.selfMonitoring == replayConfiguration.selfMonitoring && this.trafficControlPercentage == replayConfiguration.trafficControlPercentage && this.pixelCopyEnabled == replayConfiguration.pixelCopyEnabled && this.colorMaskingEnabled == replayConfiguration.colorMaskingEnabled && this.composeEnabled == replayConfiguration.composeEnabled) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((((((this.capture ? 1 : 0) * 31) + (this.fullSessionConfigReceived ? 1 : 0)) * 31) + (this.crashesEnabled ? 1 : 0)) * 31) + this.trafficControlPercentage) * 31;
        int i2 = this.retentionTimeInMinutes;
        return ((((((((((i + (i2 ^ (i2 >>> 32))) * 31) + this.protocolVersion) * 31) + this.selfMonitoring) * 31) + (this.pixelCopyEnabled ? 1 : 0)) * 31) + (this.colorMaskingEnabled ? 1 : 0)) * 31) + (this.composeEnabled ? 1 : 0);
    }

    public String toString() {
        return "ReplayConfiguration{capture=" + this.capture + ", fullSessionConfigReceived=" + this.fullSessionConfigReceived + ", crashesEnabled=" + this.crashesEnabled + ", trafficControlPercentage=" + this.trafficControlPercentage + ", retentionTime=" + this.retentionTimeInMinutes + ", protocolVersion=" + this.protocolVersion + ", selfMonitoring=" + this.selfMonitoring + ", pixelCopy=" + this.pixelCopyEnabled + ", colorMasking=" + this.colorMaskingEnabled + ", composeEnabled=" + this.composeEnabled + '}';
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private boolean capture;
        private boolean colorMaskingEnabled;
        private boolean composeEnabled;
        private boolean crashesEnabled;
        private boolean fullSessionConfigReceived;
        private boolean pixelCopyEnabled;
        private int protocolVersion;
        private int retentionTimeInMinutes;
        private int selfMonitoring;
        private int trafficControlPercentage;

        public Builder() {
            this.capture = false;
            this.fullSessionConfigReceived = false;
            this.crashesEnabled = false;
            this.trafficControlPercentage = 0;
            this.retentionTimeInMinutes = 0;
            this.protocolVersion = 1;
            this.selfMonitoring = 0;
            this.pixelCopyEnabled = false;
            this.colorMaskingEnabled = false;
            this.composeEnabled = true;
        }

        public Builder(ReplayConfiguration replayConfiguration) {
            this.capture = replayConfiguration.capture;
            this.fullSessionConfigReceived = replayConfiguration.fullSessionConfigReceived;
            this.crashesEnabled = replayConfiguration.crashesEnabled;
            this.trafficControlPercentage = replayConfiguration.trafficControlPercentage;
            this.retentionTimeInMinutes = replayConfiguration.retentionTimeInMinutes;
            this.protocolVersion = replayConfiguration.protocolVersion;
            this.selfMonitoring = replayConfiguration.selfMonitoring;
            this.pixelCopyEnabled = replayConfiguration.pixelCopyEnabled;
            this.colorMaskingEnabled = replayConfiguration.colorMaskingEnabled;
            this.composeEnabled = replayConfiguration.composeEnabled;
        }

        public Builder withCapture(boolean z) {
            this.capture = z;
            return this;
        }

        public Builder withFullSessionConfigReceived(boolean z) {
            this.fullSessionConfigReceived = z;
            return this;
        }

        public Builder withCrashesEnabled(boolean z) {
            this.crashesEnabled = z;
            return this;
        }

        public Builder withTrafficControlPercentage(int i) {
            this.trafficControlPercentage = i;
            return this;
        }

        public Builder withRetentionTimeInMinutes(int i) {
            this.retentionTimeInMinutes = i;
            return this;
        }

        public Builder withProtocolVersion(int i) {
            this.protocolVersion = i;
            return this;
        }

        public Builder withSelfMonitoring(int i) {
            this.selfMonitoring = i;
            return this;
        }

        public Builder withPixelCopyEnabled(boolean z) {
            this.pixelCopyEnabled = z;
            return this;
        }

        public Builder withColorMaskingEnabled(boolean z) {
            this.colorMaskingEnabled = z;
            return this;
        }

        public Builder withComposeEnabled(boolean z) {
            this.composeEnabled = z;
            return this;
        }

        public ReplayConfiguration build() {
            return new ReplayConfiguration(this);
        }
    }
}
