package io.sentry;

import io.sentry.profiling.ProfileRecordingState;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public interface IContinuousProfiler {
    void close(boolean z);

    SentryId getChunkId();

    ProfileRecordingState getProfileRecordingState(SentryId sentryId, SentryDate sentryDate, SentryDate sentryDate2);

    SentryId getProfilerId();

    boolean isRunning();

    void reevaluateSampling();

    void startProfiler(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler);

    void stopProfiler(ProfileLifecycle profileLifecycle);
}
