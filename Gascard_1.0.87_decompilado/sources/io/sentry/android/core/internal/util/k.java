package io.sentry.android.core.internal.util;

import O2.AbstractC0162a7;
import O3.u;
import android.view.PixelCopy;
import android.view.View;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9286a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9287b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9288c;

    public /* synthetic */ k(Object obj, int i6, Object obj2) {
        this.f9286a = i6;
        this.f9287b = obj;
        this.f9288c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i6) {
        switch (this.f9286a) {
            case 0:
                AtomicInteger atomicInteger = (AtomicInteger) this.f9287b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f9288c;
                atomicInteger.set(i6);
                countDownLatch.countDown();
                return;
            default:
                final io.sentry.android.replay.screenshot.k kVar = (io.sentry.android.replay.screenshot.k) this.f9287b;
                final View view = (View) this.f9288c;
                AtomicBoolean atomicBoolean = kVar.f9692n;
                AtomicBoolean atomicBoolean2 = kVar.j;
                AtomicInteger atomicInteger2 = kVar.f9691m;
                SentryOptions sentryOptions = kVar.f9681b;
                if (atomicBoolean.get()) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
                    kVar.h();
                    return;
                }
                if (i6 != 0) {
                    sentryOptions.getLogger().r(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i6));
                    atomicInteger2.set(0);
                    atomicBoolean2.set(false);
                    kVar.h();
                    return;
                }
                final boolean z3 = kVar.f9690l.get();
                if (z3 && atomicInteger2.incrementAndGet() <= 1) {
                    sentryOptions.getLogger().r(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                    atomicBoolean2.set(false);
                    kVar.h();
                    return;
                }
                try {
                    SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
                    G5.i.e("getSessionReplay(...)", sessionReplay);
                    ArrayList arrayList = null;
                    final io.sentry.android.replay.viewhierarchy.h a6 = AbstractC0162a7.a(view, null, sessionReplay);
                    if (sentryOptions.getSessionReplay().isCaptureSurfaceViews()) {
                        arrayList = new ArrayList();
                    }
                    SentryReplayOptions sessionReplay2 = sentryOptions.getSessionReplay();
                    G5.i.e("getSessionReplay(...)", sessionReplay2);
                    ILogger logger = sentryOptions.getLogger();
                    G5.i.e("getLogger(...)", logger);
                    u.m(view, a6, sessionReplay2, logger, arrayList);
                    if (arrayList != null && !arrayList.isEmpty()) {
                        kVar.f9684e.invoke();
                        kVar.e(view, arrayList, a6, !z3);
                        return;
                    }
                    if (kVar.f9685f.submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.screenshot.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            k kVar2 = k.this;
                            try {
                                kVar2.d(view, a6, !z3);
                            } finally {
                                kVar2.h();
                            }
                        }
                    }, "screenshot_recorder.mask")) == null) {
                        kVar.h();
                        return;
                    }
                    return;
                } catch (RuntimeException e5) {
                    sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to process replay frame", e5);
                    kVar.h();
                    return;
                }
        }
    }
}
