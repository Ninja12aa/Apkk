package io.sentry.android.replay;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.C1373a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9777H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final Object f9778L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f9779M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f9780Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f9781X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f9782Y;

    public /* synthetic */ z(l3.e eVar, Q3.c cVar, Q3.c cVar2, Callable callable, b3.j jVar) {
        this.f9778L = eVar;
        this.f9779M = cVar;
        this.f9780Q = cVar2;
        this.f9781X = callable;
        this.f9782Y = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        switch (this.f9777H) {
            case 0:
                SentryOptions sentryOptions = (SentryOptions) this.f9778L;
                if (!((AtomicBoolean) this.f9782Y).get()) {
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                        return;
                    }
                    return;
                }
                try {
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing a frame.", new Object[0]);
                    }
                    s sVar = (s) this.f9780Q;
                    if (sVar != null) {
                        sVar.b();
                    }
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to capture a frame", th);
                }
                int i7 = 1;
                if (sentryOptions.getSessionReplay().isDebug()) {
                    ILogger logger = sentryOptions.getLogger();
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    StringBuilder sb = new StringBuilder("Posting the capture runnable again, frame rate is ");
                    ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f9781X;
                    if (screenshotRecorderConfig != null) {
                        i6 = screenshotRecorderConfig.getFrameRate();
                    } else {
                        i6 = 1;
                    }
                    logger.r(sentryLevel, AbstractC0025m0.n(sb, i6, " fps."), new Object[0]);
                }
                MainLooperHandler mainLooperHandler = (MainLooperHandler) this.f9779M;
                ScreenshotRecorderConfig screenshotRecorderConfig2 = (ScreenshotRecorderConfig) this.f9781X;
                if (screenshotRecorderConfig2 != null) {
                    i7 = screenshotRecorderConfig2.getFrameRate();
                }
                if (!mainLooperHandler.f9709a.postDelayed(this, 1000 / i7)) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
                    return;
                }
                return;
            default:
                l3.e eVar = (l3.e) this.f9778L;
                Q3.c cVar = (Q3.c) this.f9779M;
                Q3.c cVar2 = (Q3.c) this.f9780Q;
                Callable callable = (Callable) this.f9781X;
                b3.j jVar = (b3.j) this.f9782Y;
                try {
                    if (((b3.o) cVar.f3867L).f()) {
                        cVar2.m();
                        return;
                    }
                    try {
                        if (!((AtomicBoolean) eVar.f11505c).get()) {
                            u4.f fVar = (u4.f) eVar;
                            synchronized (fVar) {
                                fVar.f13611i = fVar.f13607e.c();
                            }
                            ((AtomicBoolean) eVar.f11505c).set(true);
                        }
                        if (((b3.o) cVar.f3867L).f()) {
                            cVar2.m();
                            return;
                        }
                        Object call = callable.call();
                        if (((b3.o) cVar.f3867L).f()) {
                            cVar2.m();
                            return;
                        } else {
                            jVar.b(call);
                            return;
                        }
                    } catch (RuntimeException e5) {
                        throw new C1373a("Internal error has occurred when executing ML Kit tasks", e5);
                    }
                } catch (Exception e6) {
                    if (((b3.o) cVar.f3867L).f()) {
                        cVar2.m();
                        return;
                    } else {
                        jVar.a(e6);
                        return;
                    }
                }
        }
    }

    public z(SentryOptions sentryOptions, MainLooperHandler mainLooperHandler) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("mainLooperHandler", mainLooperHandler);
        this.f9778L = sentryOptions;
        this.f9779M = mainLooperHandler;
        this.f9782Y = new AtomicBoolean(true);
    }
}
