package io.sentry.android.replay.capture;

import N2.s;
import U1.w;
import U1.y;
import android.view.MotionEvent;
import androidx.lifecycle.G;
import io.sentry.DataCategory;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.clientreport.DiscardReason;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: w, reason: collision with root package name */
    public final SentryOptions f9559w;

    /* renamed from: x, reason: collision with root package name */
    public final IScopes f9560x;

    /* renamed from: y, reason: collision with root package name */
    public final ICurrentDateProvider f9561y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f9562z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, ReplayExecutorService replayExecutorService, ReplayExecutorService replayExecutorService2, Function1 function1) {
        super(sentryOptions, iScopes, iCurrentDateProvider, replayExecutorService, replayExecutorService2, function1);
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("dateProvider", iCurrentDateProvider);
        G5.i.f("executor", replayExecutorService);
        G5.i.f("persistingExecutor", replayExecutorService2);
        this.f9559w = sentryOptions;
        this.f9560x = iScopes;
        this.f9561y = iCurrentDateProvider;
        this.f9562z = new ArrayList();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void b(Function1 function1) {
        i(false, function1);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void e(Function2 function2) {
        this.f9534d.submit(new io.sentry.android.replay.util.i(new G1.a(this, function2, this.f9561y.b()), "BufferCaptureStrategy.add_frame"));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final CaptureStrategy g() {
        RateLimiter rateLimiter;
        boolean z3 = this.f9538h.get();
        SentryOptions sentryOptions = this.f9559w;
        if (z3) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        IScopes iScopes = this.f9560x;
        if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay))) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not converting to session mode, because replay is rate-limited", new Object[0]);
            return this;
        }
        p pVar = new p(this.f9559w, this.f9560x, this.f9561y, this.f9534d, this.f9535e, null);
        pVar.n(m());
        pVar.h(d(), f(), SentryReplayEvent.ReplayType.BUFFER);
        return pVar;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void i(boolean z3, Function1 function1) {
        RateLimiter rateLimiter;
        G5.i.f("onSegmentSent", function1);
        SentryOptions sentryOptions = this.f9559w;
        if (z3) {
            this.f9538h.set(true);
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
            return;
        }
        IScopes iScopes = this.f9560x;
        if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay))) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Replay is rate-limited, not capturing for event", new Object[0]);
            sentryOptions.getClientReportRecorder().b(DiscardReason.RATELIMIT_BACKOFF, DataCategory.Replay);
        } else {
            o("capture_replay", new w(this, 1, function1));
        }
    }

    public final void o(String str, final Function1 function1) {
        final Date date;
        Long l4;
        final ScreenshotRecorderConfig m6 = m();
        SentryOptions sentryOptions = this.f9559w;
        if (m6 == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Recorder config is not set, not creating segment for task: ".concat(str), new Object[0]);
            return;
        }
        long errorReplayDuration = sentryOptions.getSessionReplay().getErrorReplayDuration();
        long b6 = this.f9561y.b();
        ReplayCache replayCache = this.f9539i;
        if (replayCache != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = replayCache.f9501X;
            autoClosableReentrantLock.a();
            try {
                io.sentry.android.replay.l lVar = (io.sentry.android.replay.l) AbstractC1729h.o(replayCache.f9504a0);
                if (lVar != null) {
                    l4 = Long.valueOf(lVar.f9620b);
                } else {
                    l4 = null;
                }
                s.a(autoClosableReentrantLock, null);
                if (l4 != null) {
                    date = new Date(l4.longValue());
                    final long time = b6 - date.getTime();
                    final SentryId f2 = f();
                    this.f9534d.submit(new io.sentry.android.replay.util.i(new Runnable(time, date, f2, m6, function1) { // from class: io.sentry.android.replay.capture.e

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ long f9552L;

                        /* renamed from: M, reason: collision with root package name */
                        public final /* synthetic */ Date f9553M;

                        /* renamed from: Q, reason: collision with root package name */
                        public final /* synthetic */ SentryId f9554Q;

                        /* renamed from: X, reason: collision with root package name */
                        public final /* synthetic */ ScreenshotRecorderConfig f9555X;

                        /* renamed from: Y, reason: collision with root package name */
                        public final /* synthetic */ G5.j f9556Y;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f9556Y = (G5.j) function1;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function1, G5.j] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            g gVar = g.this;
                            int d6 = gVar.d();
                            ScreenshotRecorderConfig screenshotRecorderConfig = this.f9555X;
                            this.f9556Y.invoke(d.l(gVar, this.f9552L, this.f9553M, this.f9554Q, d6, screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate()));
                        }
                    }, "BufferCaptureStrategy.".concat(str)));
                }
            } finally {
            }
        }
        date = new Date(b6 - errorReplayDuration);
        final long time2 = b6 - date.getTime();
        final SentryId f22 = f();
        this.f9534d.submit(new io.sentry.android.replay.util.i(new Runnable(time2, date, f22, m6, function1) { // from class: io.sentry.android.replay.capture.e

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ long f9552L;

            /* renamed from: M, reason: collision with root package name */
            public final /* synthetic */ Date f9553M;

            /* renamed from: Q, reason: collision with root package name */
            public final /* synthetic */ SentryId f9554Q;

            /* renamed from: X, reason: collision with root package name */
            public final /* synthetic */ ScreenshotRecorderConfig f9555X;

            /* renamed from: Y, reason: collision with root package name */
            public final /* synthetic */ G5.j f9556Y;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.f9556Y = (G5.j) function1;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function1, G5.j] */
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = g.this;
                int d6 = gVar.d();
                ScreenshotRecorderConfig screenshotRecorderConfig = this.f9555X;
                this.f9556Y.invoke(d.l(gVar, this.f9552L, this.f9553M, this.f9554Q, d6, screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate()));
            }
        }, "BufferCaptureStrategy.".concat(str)));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        o("configuration_changed", new f(this, 0));
        n(screenshotRecorderConfig);
    }

    @Override // io.sentry.android.replay.capture.d, io.sentry.android.replay.capture.CaptureStrategy
    public final void onTouchEvent(MotionEvent motionEvent) {
        G5.i.f("event", motionEvent);
        super.onTouchEvent(motionEvent);
        long b6 = this.f9561y.b() - this.f9559w.getSessionReplay().getErrorReplayDuration();
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f9547r;
        G5.i.f("events", concurrentLinkedDeque);
        Iterator it = concurrentLinkedDeque.iterator();
        G5.i.e("iterator(...)", it);
        while (it.hasNext()) {
            if (((RRWebEvent) it.next()).getTimestamp() < b6) {
                it.remove();
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void pause() {
        o("pause", new f(this, 1));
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
        io.sentry.android.replay.util.i iVar = new io.sentry.android.replay.util.i(new y(file, 20, this), "BufferCaptureStrategy.stop");
        ScheduledExecutorService scheduledExecutorService = this.f9534d;
        scheduledExecutorService.submit(iVar);
        scheduledExecutorService.submit(new io.sentry.android.replay.util.i(new G(21, this), "CaptureStrategy.stop"));
    }
}
