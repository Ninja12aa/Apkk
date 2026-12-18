package com.dynatrace.android.agent.conf;

/* loaded from: classes.dex */
public final class RageTapConfiguration {
    public static final RageTapConfiguration DEFAULT_RAGE_TAP_CONFIGURATION = builder().build();
    private final int dispersionRadius;
    private final int minimumNumberOfTaps;
    private final int tapDuration;
    private final int timespanDifference;

    private RageTapConfiguration(Builder builder) {
        this.tapDuration = builder.tapDuration;
        this.dispersionRadius = builder.dispersionRadius;
        this.timespanDifference = builder.timespanDifference;
        this.minimumNumberOfTaps = builder.minimumNumberOfTaps;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public int getTapDuration() {
        return this.tapDuration;
    }

    public int getDispersionRadius() {
        return this.dispersionRadius;
    }

    public int getTimespanDifference() {
        return this.timespanDifference;
    }

    public int getMinimumNumberOfTaps() {
        return this.minimumNumberOfTaps;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RageTapConfiguration.class == obj.getClass()) {
            RageTapConfiguration rageTapConfiguration = (RageTapConfiguration) obj;
            if (this.tapDuration == rageTapConfiguration.tapDuration && this.dispersionRadius == rageTapConfiguration.dispersionRadius && this.timespanDifference == rageTapConfiguration.timespanDifference && this.minimumNumberOfTaps == rageTapConfiguration.minimumNumberOfTaps) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((this.tapDuration * 31) + this.dispersionRadius) * 31) + this.timespanDifference) * 31) + this.minimumNumberOfTaps;
    }

    public String toString() {
        return "RageTapConfiguration{tapDuration=" + this.tapDuration + ", dispersionRadius=" + this.dispersionRadius + ", timespanDifference=" + this.timespanDifference + ", minimumNumberOfTaps=" + this.minimumNumberOfTaps + '}';
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private int dispersionRadius;
        private int minimumNumberOfTaps;
        private int tapDuration;
        private int timespanDifference;

        public Builder() {
            this.tapDuration = 100;
            this.dispersionRadius = 100;
            this.timespanDifference = 300;
            this.minimumNumberOfTaps = 3;
        }

        public Builder(RageTapConfiguration rageTapConfiguration) {
            this.tapDuration = rageTapConfiguration.tapDuration;
            this.dispersionRadius = rageTapConfiguration.dispersionRadius;
            this.timespanDifference = rageTapConfiguration.timespanDifference;
            this.minimumNumberOfTaps = rageTapConfiguration.minimumNumberOfTaps;
        }

        public Builder withTapDuration(int i) {
            this.tapDuration = i;
            return this;
        }

        public Builder withDispersionRadius(int i) {
            this.dispersionRadius = i;
            return this;
        }

        public Builder withTimespanDifference(int i) {
            this.timespanDifference = i;
            return this;
        }

        public Builder withMinimumNumberOfTaps(int i) {
            this.minimumNumberOfTaps = i;
            return this;
        }

        public RageTapConfiguration build() {
            return new RageTapConfiguration(this);
        }
    }
}
