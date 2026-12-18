package com.twilio.voice;

import androidx.recyclerview.widget.ItemTouchHelper;

/* loaded from: classes3.dex */
public class AudioOptions {
    private final int audioJitterBufferMaxPackets;
    private final int audioJitterBufferMinDelayMs;
    private final boolean autoGainControl;
    private final boolean echoCancellation;
    private final boolean highpassFilter;
    private final boolean noiseSuppression;

    private AudioOptions(Builder builder) {
        this.echoCancellation = builder.echoCancellation;
        this.autoGainControl = builder.autoGainControl;
        this.noiseSuppression = builder.noiseSuppression;
        this.highpassFilter = builder.highpassFilter;
        this.audioJitterBufferMaxPackets = builder.audioJitterBufferMaxPackets;
        this.audioJitterBufferMinDelayMs = builder.audioJitterBufferMinDelayMs;
    }

    public String toString() {
        return "AudioOptions{echoCancellation=" + this.echoCancellation + ", autoGainControl=" + this.autoGainControl + ", noiseSuppression=" + this.noiseSuppression + ", highpassFilter=" + this.highpassFilter + ", audioJitterBufferMaxPackets=" + this.audioJitterBufferMaxPackets + ", audioJitterBufferMinDelayMs=" + this.audioJitterBufferMinDelayMs + '}';
    }

    public boolean isEchoCancellationEnabled() {
        return this.echoCancellation;
    }

    public boolean isAutoGainControlEnabled() {
        return this.autoGainControl;
    }

    public boolean isNoiseSuppressionEnabled() {
        return this.noiseSuppression;
    }

    public boolean isHighpassFilterEnabled() {
        return this.highpassFilter;
    }

    public int getAudioJitterBufferMaxPackets() {
        return this.audioJitterBufferMaxPackets;
    }

    public int getAudioJitterBufferMinDelayMs() {
        return this.audioJitterBufferMinDelayMs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AudioOptions)) {
            return false;
        }
        AudioOptions audioOptions = (AudioOptions) obj;
        return this.echoCancellation == audioOptions.echoCancellation && this.autoGainControl == audioOptions.autoGainControl && this.noiseSuppression == audioOptions.noiseSuppression && this.highpassFilter == audioOptions.highpassFilter && this.audioJitterBufferMaxPackets == audioOptions.audioJitterBufferMaxPackets && this.audioJitterBufferMinDelayMs == audioOptions.audioJitterBufferMinDelayMs;
    }

    /* loaded from: classes3.dex */
    public static final class Builder {
        private boolean echoCancellation = true;
        private boolean autoGainControl = true;
        private boolean noiseSuppression = true;
        private boolean highpassFilter = true;
        private int audioJitterBufferMaxPackets = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        private int audioJitterBufferMinDelayMs = 0;

        public Builder echoCancellation(boolean z) {
            this.echoCancellation = z;
            return this;
        }

        public Builder autoGainControl(boolean z) {
            this.autoGainControl = z;
            return this;
        }

        public Builder noiseSuppression(boolean z) {
            this.noiseSuppression = z;
            return this;
        }

        public Builder highpassFilter(boolean z) {
            this.highpassFilter = z;
            return this;
        }

        public Builder audioJitterBufferMaxPackets(int i) {
            if (i < 20) {
                i = 20;
            }
            this.audioJitterBufferMaxPackets = i;
            return this;
        }

        public Builder audioJitterBufferMinDelayMs(int i) {
            if (i < 0) {
                i = 0;
            }
            this.audioJitterBufferMinDelayMs = i;
            return this;
        }

        public AudioOptions build() {
            return new AudioOptions(this);
        }
    }
}
