package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface CaptureStrategy {
    void a(int i6);

    void b(Function1 function1);

    File c();

    int d();

    void e(Function2 function2);

    SentryId f();

    CaptureStrategy g();

    void h(int i6, SentryId sentryId, SentryReplayEvent.ReplayType replayType);

    void i(boolean z3, Function1 function1);

    void j();

    void k(Date date);

    void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig);

    void onTouchEvent(MotionEvent motionEvent);

    void pause();

    void registerSegmentName(String str);

    void registerTraceId(SentryId sentryId);

    void resume();

    void stop();
}
