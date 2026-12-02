package io.sentry.flutter;

import G5.i;
import U1.y;
import android.os.Handler;
import android.os.Looper;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Recorder {

    /* renamed from: H, reason: collision with root package name */
    public final ReplayRecorderCallbacks f9905H;

    /* renamed from: L, reason: collision with root package name */
    public final ReplayIntegration f9906L;

    public c(SafeReplayRecorderCallbacks safeReplayRecorderCallbacks, ReplayIntegration replayIntegration) {
        i.f("callbacks", safeReplayRecorderCallbacks);
        this.f9905H = safeReplayRecorderCallbacks;
        this.f9906L = replayIntegration;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        stop();
    }

    @Override // io.sentry.android.replay.Recorder
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        new Handler(Looper.getMainLooper()).post(new y(this, 23, screenshotRecorderConfig));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void pause() {
        new Handler(Looper.getMainLooper()).post(new b(this, 1));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void reset() {
        new Handler(Looper.getMainLooper()).post(new b(this, 4));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void resume() {
        new Handler(Looper.getMainLooper()).post(new b(this, 3));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void start() {
        new Handler(Looper.getMainLooper()).post(new b(this, 0));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void stop() {
        new Handler(Looper.getMainLooper()).post(new b(this, 2));
    }
}
