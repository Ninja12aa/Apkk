package io.sentry.android.replay;

import O2.Y6;
import android.view.View;
import android.view.ViewOverlay;
import android.view.ViewTreeObserver;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements ViewTreeObserver.OnDrawListener {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9631H;

    /* renamed from: L, reason: collision with root package name */
    public WeakReference f9632L;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f9633M;

    /* renamed from: Q, reason: collision with root package name */
    public final io.sentry.android.replay.util.c f9634Q;

    /* renamed from: X, reason: collision with root package name */
    public final AtomicBoolean f9635X;

    /* renamed from: Y, reason: collision with root package name */
    public final io.sentry.android.replay.screenshot.l f9636Y;

    public s(SentryOptions sentryOptions, ReplayIntegration replayIntegration, ScreenshotRecorderConfig screenshotRecorderConfig, B b6) {
        io.sentry.android.replay.screenshot.l dVar;
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9631H = sentryOptions;
        this.f9633M = new AtomicBoolean(true);
        io.sentry.android.replay.util.c cVar = new io.sentry.android.replay.util.c();
        this.f9634Q = cVar;
        this.f9635X = new AtomicBoolean(false);
        int i6 = r.f9630a[sentryOptions.getSessionReplay().getScreenshotStrategy().ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                dVar = new io.sentry.android.replay.screenshot.k(b6, replayIntegration, sentryOptions, screenshotRecorderConfig, cVar, new T0.j(2, this));
            } else {
                throw new C1677e();
            }
        } else {
            dVar = new io.sentry.android.replay.screenshot.d(sentryOptions, replayIntegration, screenshotRecorderConfig, b6);
        }
        this.f9636Y = dVar;
    }

    public final void a(View view) {
        View view2;
        G5.i.f("root", view);
        WeakReference weakReference = this.f9632L;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        c(view2);
        WeakReference weakReference2 = this.f9632L;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f9632L = new WeakReference(view);
        O3.u.a(view, this);
        this.f9635X.set(true);
        this.f9636Y.onContentChanged();
    }

    public final void b() {
        View view;
        SentryOptions sentryOptions = this.f9631H;
        boolean isDebug = sentryOptions.getSessionReplay().isDebug();
        AtomicBoolean atomicBoolean = this.f9633M;
        if (isDebug) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing screenshot, isCapturing: %s", Boolean.valueOf(atomicBoolean.get()));
        }
        if (!atomicBoolean.get()) {
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
                return;
            }
            return;
        }
        boolean isDebug2 = sentryOptions.getSessionReplay().isDebug();
        io.sentry.android.replay.screenshot.l lVar = this.f9636Y;
        AtomicBoolean atomicBoolean2 = this.f9635X;
        if (isDebug2) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", Boolean.valueOf(atomicBoolean2.get()), Boolean.valueOf(lVar.a()));
        }
        if (!atomicBoolean2.get()) {
            lVar.c();
            return;
        }
        WeakReference weakReference = this.f9632L;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0 && view.isShown()) {
            if (Y6.a(view) == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
                return;
            }
            try {
                atomicBoolean2.set(false);
                lVar.b(view);
                return;
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to capture replay recording", th);
                return;
            }
        }
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
    }

    public final void c(View view) {
        ViewOverlay overlay;
        if (this.f9631H.getReplayController().isDebugMaskingOverlayEnabled() && view != null && (overlay = view.getOverlay()) != null) {
            overlay.remove(this.f9634Q);
        }
        if (view != null && view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnDrawListener(this);
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        View view;
        if (!this.f9633M.get()) {
            return;
        }
        WeakReference weakReference = this.f9632L;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0 && view.isShown()) {
            this.f9635X.set(true);
            this.f9636Y.onContentChanged();
        } else {
            this.f9631H.getLogger().r(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
        }
    }
}
