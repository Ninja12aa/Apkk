package io.sentry.android.replay;

import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface Recorder extends Closeable {
    void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig);

    void pause();

    void reset();

    void resume();

    void start();

    void stop();
}
