package io.sentry.android.core.internal.profiling;

import io.sentry.SentryDate;
import io.sentry.profiling.ProfileRecordingState;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final class ChunkRecord {
    private final SentryId profilerId;
    private final SentryDate startTimestamp;
    private volatile SentryDate endTimestamp = null;
    private ProfileRecordingState recordingState = ProfileRecordingState.UNKNOWN;

    public ChunkRecord(SentryId sentryId, SentryDate sentryDate) {
        this.profilerId = sentryId;
        this.startTimestamp = sentryDate;
    }

    public void setEndTimestamp(SentryDate sentryDate) {
        this.endTimestamp = sentryDate;
    }

    public boolean hasEnded() {
        return this.endTimestamp != null;
    }

    public synchronized void setRecordingState(ProfileRecordingState profileRecordingState) {
        if (this.recordingState == ProfileRecordingState.NOT_RECORDED) {
            return;
        }
        this.recordingState = profileRecordingState;
    }

    public synchronized ProfileRecordingState getRecordingState() {
        return this.recordingState;
    }

    public SentryId getProfilerId() {
        return this.profilerId;
    }

    public SentryDate getStartTimestamp() {
        return this.startTimestamp;
    }

    public boolean overlaps(SentryDate sentryDate, SentryDate sentryDate2) {
        if (sentryDate2.isBefore(this.startTimestamp)) {
            return false;
        }
        SentryDate sentryDate3 = this.endTimestamp;
        return sentryDate3 == null || !sentryDate.isAfter(sentryDate3);
    }
}
