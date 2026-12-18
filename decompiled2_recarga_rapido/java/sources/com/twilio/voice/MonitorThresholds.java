package com.twilio.voice;

/* loaded from: classes3.dex */
class MonitorThresholds {
    private int maxDurationConstantAudioInputLevel;
    private int maxDurationConstantAudioOutputLevel;
    private int maxJitterThreshold;
    private int maxPacketsLostFraction;
    private int maxRttThreshold;
    private int minMosScoreThreshhold;

    private MonitorThresholds(Builder builder) {
        this.minMosScoreThreshhold = builder.minMosScoreThreshhold;
        this.maxDurationConstantAudioOutputLevel = builder.maxDurationConstantAudioOutputLevel;
        this.maxDurationConstantAudioInputLevel = builder.maxDurationConstantAudioInputLevel;
        this.maxPacketsLostFraction = builder.maxPacketsLostFraction;
        this.maxJitterThreshold = builder.maxJitterThreshold;
        this.maxRttThreshold = builder.maxRttThreshold;
    }

    int getMinMosScoreThreshhold() {
        return this.minMosScoreThreshhold;
    }

    int getMaxDurationConstantAudioInputLevel() {
        return this.maxDurationConstantAudioInputLevel;
    }

    int getMaxDurationConstantAudioOutputLevel() {
        return this.maxDurationConstantAudioOutputLevel;
    }

    int getMaxPacketsLostFraction() {
        return this.maxPacketsLostFraction;
    }

    int getMaxJitterThreshold() {
        return this.maxJitterThreshold;
    }

    int getMaxRttThreshold() {
        return this.maxRttThreshold;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class Builder {
        private int minMosScoreThreshhold = -1;
        private int maxDurationConstantAudioInputLevel = -1;
        private int maxDurationConstantAudioOutputLevel = -1;
        private int maxPacketsLostFraction = -1;
        private int maxJitterThreshold = -1;
        private int maxRttThreshold = -1;

        Builder() {
        }

        Builder mosScoreThreshhold(int i) {
            this.minMosScoreThreshhold = i;
            return this;
        }

        Builder audioConstantInputLevelSampleCounter(int i) {
            this.maxDurationConstantAudioInputLevel = i;
            return this;
        }

        Builder audioConstantOutputLevelSampleCounter(int i) {
            this.maxDurationConstantAudioOutputLevel = i;
            return this;
        }

        Builder packetsLostFraction(int i) {
            this.maxPacketsLostFraction = i;
            return this;
        }

        Builder jitterThreshold(int i) {
            this.maxJitterThreshold = i;
            return this;
        }

        Builder rttThreshold(int i) {
            this.maxRttThreshold = i;
            return this;
        }

        MonitorThresholds build() {
            return new MonitorThresholds(this);
        }
    }
}
