package com.dynatrace.android.agent.conf;

/* loaded from: classes.dex */
public final class SessionSplitConfiguration {
    static final SessionSplitConfiguration DEFAULT_SESSION_SPLIT_CONFIGURATION = builder().build();
    private final int inactivityTimeout;
    private final int maxSessionDuration;

    private SessionSplitConfiguration(Builder builder) {
        this.maxSessionDuration = builder.maxSessionDuration;
        this.inactivityTimeout = builder.inactivityTimeout;
    }

    public static Builder builder() {
        return new Builder();
    }

    public long getMaxSessionDurationMs() {
        return this.maxSessionDuration * 60 * 1000;
    }

    public long getMaxSessionDurationMinutes() {
        return this.maxSessionDuration;
    }

    public long getInactivityTimeoutMs() {
        return this.inactivityTimeout * 1000;
    }

    public long getInactivityTimeoutSeconds() {
        return this.inactivityTimeout;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SessionSplitConfiguration.class == obj.getClass()) {
            SessionSplitConfiguration sessionSplitConfiguration = (SessionSplitConfiguration) obj;
            if (this.maxSessionDuration == sessionSplitConfiguration.maxSessionDuration && this.inactivityTimeout == sessionSplitConfiguration.inactivityTimeout) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.maxSessionDuration * 31) + this.inactivityTimeout;
    }

    public String toString() {
        return "SessionSplitConfiguration{maxSessionDuration=" + this.maxSessionDuration + ", inactivityTimeout=" + this.inactivityTimeout + '}';
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private int inactivityTimeout;
        private int maxSessionDuration;

        public Builder() {
            this.maxSessionDuration = 360;
            this.inactivityTimeout = 600;
        }

        public Builder(SessionSplitConfiguration sessionSplitConfiguration) {
            this.maxSessionDuration = sessionSplitConfiguration.maxSessionDuration;
            this.inactivityTimeout = sessionSplitConfiguration.inactivityTimeout;
        }

        public Builder withMaxSessionDuration(int i) {
            this.maxSessionDuration = i;
            return this;
        }

        public Builder withInactivityTimeout(int i) {
            this.inactivityTimeout = i;
            return this;
        }

        public SessionSplitConfiguration build() {
            return new SessionSplitConfiguration(this);
        }
    }
}
