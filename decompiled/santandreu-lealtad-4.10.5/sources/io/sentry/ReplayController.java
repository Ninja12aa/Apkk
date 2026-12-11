package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public interface ReplayController extends IReplayApi {
    SentryId captureReplay(Boolean bool);

    ReplayBreadcrumbConverter getBreadcrumbConverter();

    SentryId getReplayId();

    boolean isDebugMaskingOverlayEnabled();

    boolean isRecording();

    void onAppBackgrounded();

    void onAppForegrounded(boolean z);

    void onAppSessionEnded();

    void registerSegmentName(String str);

    void registerTraceId(SentryId sentryId);

    void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter);
}
