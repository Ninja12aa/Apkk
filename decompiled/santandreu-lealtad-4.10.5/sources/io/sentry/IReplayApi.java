package io.sentry;

/* loaded from: classes4.dex */
public interface IReplayApi {
    void disableDebugMaskingOverlay();

    void enableDebugMaskingOverlay();

    void flush();

    void pause();

    void resume();

    void start();

    void startBuffering();

    void stop();
}
