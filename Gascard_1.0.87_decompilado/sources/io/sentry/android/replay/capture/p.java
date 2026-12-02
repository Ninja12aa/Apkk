package io.sentry.android.replay.capture;

import U1.w;
import androidx.lifecycle.G;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.Z;
import io.sentry.android.core.p0;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends d {

    /* renamed from: w, reason: collision with root package name */
    public final SentryOptions f9581w;

    /* renamed from: x, reason: collision with root package name */
    public final IScopes f9582x;

    /* renamed from: y, reason: collision with root package name */
    public final ICurrentDateProvider f9583y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, Function1 function1) {
        super(sentryOptions, iScopes, iCurrentDateProvider, scheduledExecutorService, scheduledExecutorService2, function1);
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("dateProvider", iCurrentDateProvider);
        G5.i.f("executor", scheduledExecutorService);
        G5.i.f("persistingExecutor", scheduledExecutorService2);
        this.f9581w = sentryOptions;
        this.f9582x = iScopes;
        this.f9583y = iCurrentDateProvider;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void b(Function1 function1) {
        o("flush", new o(this, 0));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void e(Function2 function2) {
        this.f9534d.submit(new io.sentry.android.replay.util.i(new n(this, function2, this.f9583y.b(), m()), "SessionCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.d, io.sentry.android.replay.capture.CaptureStrategy
    public final void h(int i6, SentryId sentryId, SentryReplayEvent.ReplayType replayType) {
        G5.i.f("replayId", sentryId);
        super.h(i6, sentryId, replayType);
        IScopes iScopes = this.f9582x;
        if (iScopes != null) {
            iScopes.configureScope(new Z(9, this));
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void i(boolean z3, Function1 function1) {
        G5.i.f("onSegmentSent", function1);
        SentryOptions sentryOptions = this.f9581w;
        if (sentryOptions.getSessionReplay().isDebug()) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        }
        this.f9538h.set(z3);
    }

    public final void o(String str, Function1 function1) {
        ScreenshotRecorderConfig m6 = m();
        if (m6 == null) {
            this.f9581w.getLogger().r(SentryLevel.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long b6 = this.f9583y.b();
        SentryId f2 = f();
        this.f9534d.submit(new io.sentry.android.replay.util.i(new m(this, b6, f2, m6, function1), "SessionCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        o("onConfigurationChanged", new o(this, 1));
        n(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void pause() {
        o("pause", new o(this, 2));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void stop() {
        File file;
        ReplayCache replayCache = this.f9539i;
        if (replayCache != null) {
            file = replayCache.c();
        } else {
            file = null;
        }
        o("stop", new w(this, 2, file));
        IScopes iScopes = this.f9582x;
        if (iScopes != null) {
            iScopes.configureScope(new p0(5));
        }
        this.f9534d.submit(new io.sentry.android.replay.util.i(new G(21, this), "CaptureStrategy.stop"));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final CaptureStrategy g() {
        return this;
    }
}
