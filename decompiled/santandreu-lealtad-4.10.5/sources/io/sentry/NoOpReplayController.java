package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final class NoOpReplayController implements ReplayController {
    private static final NoOpReplayController instance = new NoOpReplayController();

    @Override // io.sentry.IReplayApi
    public void disableDebugMaskingOverlay() {
    }

    @Override // io.sentry.IReplayApi
    public void enableDebugMaskingOverlay() {
    }

    @Override // io.sentry.IReplayApi
    public void flush() {
    }

    @Override // io.sentry.ReplayController
    public boolean isDebugMaskingOverlayEnabled() {
        return false;
    }

    @Override // io.sentry.ReplayController
    public boolean isRecording() {
        return false;
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(boolean z) {
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
    }

    @Override // io.sentry.IReplayApi
    public void pause() {
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String str) {
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId sentryId) {
    }

    @Override // io.sentry.IReplayApi
    public void resume() {
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter) {
    }

    @Override // io.sentry.IReplayApi
    public void start() {
    }

    @Override // io.sentry.IReplayApi
    public void startBuffering() {
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
    }

    public static NoOpReplayController getInstance() {
        return instance;
    }

    private NoOpReplayController() {
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean bool) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ReplayController
    public ReplayBreadcrumbConverter getBreadcrumbConverter() {
        return NoOpReplayBreadcrumbConverter.getInstance();
    }
}
