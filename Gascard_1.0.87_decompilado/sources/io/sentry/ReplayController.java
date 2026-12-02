package io.sentry;

import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ReplayController extends IReplayApi {
    SentryId captureReplay(Boolean bool);

    ReplayBreadcrumbConverter getBreadcrumbConverter();

    SentryId getReplayId();

    boolean isDebugMaskingOverlayEnabled();

    void onAppBackgrounded();

    void onAppForegrounded(boolean z3);

    void onAppSessionEnded();

    void registerSegmentName(String str);

    void registerTraceId(SentryId sentryId);

    void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter);
}
