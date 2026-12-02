package io.sentry.android.replay;

import O2.Y6;
import V4.ViewTreeObserverOnPreDrawListenerC0632f;
import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import t5.AbstractC1729h;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B implements Recorder, g {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9481H;

    /* renamed from: L, reason: collision with root package name */
    public final ReplayIntegration f9482L;

    /* renamed from: M, reason: collision with root package name */
    public final ReplayIntegration f9483M;

    /* renamed from: Q, reason: collision with root package name */
    public final MainLooperHandler f9484Q;

    /* renamed from: X, reason: collision with root package name */
    public final ScheduledExecutorService f9485X;

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicBoolean f9486Y;

    /* renamed from: Z, reason: collision with root package name */
    public final ArrayList f9487Z;

    /* renamed from: a0, reason: collision with root package name */
    public final Point f9488a0;

    /* renamed from: b0, reason: collision with root package name */
    public final WeakHashMap f9489b0;

    /* renamed from: c0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9490c0;

    /* renamed from: d0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9491d0;

    /* renamed from: e0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9492e0;

    /* renamed from: f0, reason: collision with root package name */
    public volatile z f9493f0;

    /* renamed from: g0, reason: collision with root package name */
    public volatile HandlerThread f9494g0;
    public volatile Handler h0;

    /* JADX WARN: Type inference failed for: r2v5, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public B(SentryOptions sentryOptions, ReplayIntegration replayIntegration, ReplayIntegration replayIntegration2, MainLooperHandler mainLooperHandler, ReplayExecutorService replayExecutorService) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("mainLooperHandler", mainLooperHandler);
        G5.i.f("replayExecutor", replayExecutorService);
        this.f9481H = sentryOptions;
        this.f9482L = replayIntegration;
        this.f9483M = replayIntegration2;
        this.f9484Q = mainLooperHandler;
        this.f9485X = replayExecutorService;
        this.f9486Y = new AtomicBoolean(false);
        this.f9487Z = new ArrayList();
        this.f9488a0 = new Point();
        this.f9489b0 = new WeakHashMap();
        this.f9490c0 = new Object();
        this.f9491d0 = new Object();
        this.f9492e0 = new Object();
    }

    @Override // io.sentry.android.replay.g
    public final void a(View view, boolean z3) {
        View view2;
        s sVar;
        s sVar2;
        s sVar3;
        G5.i.f("root", view);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9490c0;
        autoClosableReentrantLock.a();
        try {
            if (z3) {
                if (Y6.a(view) == null) {
                    this.f9481H.getLogger().r(SentryLevel.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    N2.s.a(autoClosableReentrantLock, null);
                    return;
                }
                this.f9487Z.add(new WeakReference(view));
                z zVar = this.f9493f0;
                if (zVar != null && (sVar3 = (s) zVar.f9780Q) != null) {
                    sVar3.a(view);
                }
                b(view);
                WeakHashMap weakHashMap = this.f9489b0;
                if (!weakHashMap.containsKey(view)) {
                    View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.y
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view3, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                            View view4;
                            int i14 = i9 - i7;
                            int i15 = i13 - i11;
                            if (i8 - i6 != i12 - i10 || i14 != i15) {
                                B b6 = B.this;
                                WeakReference weakReference = (WeakReference) AbstractC1729h.s(b6.f9487Z);
                                if (weakReference != null) {
                                    view4 = (View) weakReference.get();
                                } else {
                                    view4 = null;
                                }
                                if (!G5.i.a(view3, view4)) {
                                    return;
                                }
                                G5.i.c(view3);
                                b6.b(view3);
                            }
                        }
                    };
                    weakHashMap.put(view, onLayoutChangeListener);
                    view.addOnLayoutChangeListener(onLayoutChangeListener);
                }
            } else {
                View.OnLayoutChangeListener onLayoutChangeListener2 = (View.OnLayoutChangeListener) this.f9489b0.remove(view);
                if (onLayoutChangeListener2 != null) {
                    view.removeOnLayoutChangeListener(onLayoutChangeListener2);
                }
                z zVar2 = this.f9493f0;
                if (zVar2 != null && (sVar2 = (s) zVar2.f9780Q) != null) {
                    sVar2.c(view);
                }
                AbstractC1735n.i(this.f9487Z, new A(view, 0));
                WeakReference weakReference = (WeakReference) AbstractC1729h.s(this.f9487Z);
                if (weakReference != null) {
                    view2 = (View) weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && !view.equals(view2)) {
                    z zVar3 = this.f9493f0;
                    if (zVar3 != null && (sVar = (s) zVar3.f9780Q) != null) {
                        sVar.a(view2);
                    }
                    b(view2);
                    WeakHashMap weakHashMap2 = this.f9489b0;
                    if (!weakHashMap2.containsKey(view2)) {
                        View.OnLayoutChangeListener onLayoutChangeListener3 = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.y
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view3, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                                View view4;
                                int i14 = i9 - i7;
                                int i15 = i13 - i11;
                                if (i8 - i6 != i12 - i10 || i14 != i15) {
                                    B b6 = B.this;
                                    WeakReference weakReference2 = (WeakReference) AbstractC1729h.s(b6.f9487Z);
                                    if (weakReference2 != null) {
                                        view4 = (View) weakReference2.get();
                                    } else {
                                        view4 = null;
                                    }
                                    if (!G5.i.a(view3, view4)) {
                                        return;
                                    }
                                    G5.i.c(view3);
                                    b6.b(view3);
                                }
                            }
                        };
                        weakHashMap2.put(view2, onLayoutChangeListener3);
                        view2.addOnLayoutChangeListener(onLayoutChangeListener3);
                    }
                }
            }
            N2.s.a(autoClosableReentrantLock, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                N2.s.a(autoClosableReentrantLock, th);
                throw th2;
            }
        }
    }

    public final void b(View view) {
        G5.i.f("root", view);
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            int width = view.getWidth();
            Point point = this.f9488a0;
            if (width != point.x || view.getHeight() != point.y) {
                point.set(view.getWidth(), view.getHeight());
                this.f9483M.onWindowSizeChanged(view.getWidth(), view.getHeight());
                return;
            }
            return;
        }
        ViewTreeObserverOnPreDrawListenerC0632f viewTreeObserverOnPreDrawListenerC0632f = new ViewTreeObserverOnPreDrawListenerC0632f(this, view);
        if (view.getViewTreeObserver() != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0632f);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public final Handler c() {
        if (this.h0 == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9492e0;
            autoClosableReentrantLock.a();
            try {
                if (this.h0 == null) {
                    this.f9494g0 = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.f9494g0;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.f9494g0;
                    G5.i.c(handlerThread2);
                    this.h0 = new Handler(handlerThread2.getLooper());
                }
                N2.s.a(autoClosableReentrantLock, null);
            } finally {
            }
        }
        Handler handler = this.h0;
        G5.i.c(handler);
        return handler;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        reset();
        MainLooperHandler mainLooperHandler = this.f9484Q;
        z zVar = this.f9493f0;
        Handler handler = mainLooperHandler.f9709a;
        if (zVar != null) {
            handler.removeCallbacks(zVar);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9492e0;
        autoClosableReentrantLock.a();
        try {
            Handler handler2 = this.h0;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.f9494g0;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            N2.s.a(autoClosableReentrantLock, null);
            stop();
        } finally {
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        boolean postDelayed;
        z zVar;
        s sVar;
        if (this.f9486Y.get()) {
            View view = null;
            if (this.f9493f0 == null) {
                AutoClosableReentrantLock autoClosableReentrantLock = this.f9491d0;
                autoClosableReentrantLock.a();
                try {
                    if (this.f9493f0 == null) {
                        this.f9493f0 = new z(this.f9481H, this.f9484Q);
                    }
                    N2.s.a(autoClosableReentrantLock, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        N2.s.a(autoClosableReentrantLock, th);
                        throw th2;
                    }
                }
            }
            z zVar2 = this.f9493f0;
            if (zVar2 != null) {
                zVar2.f9781X = screenshotRecorderConfig;
            }
            z zVar3 = this.f9493f0;
            if (zVar3 != null) {
                zVar3.f9780Q = new s(this.f9481H, this.f9482L, screenshotRecorderConfig, this);
            }
            WeakReference weakReference = (WeakReference) AbstractC1729h.s(this.f9487Z);
            if (weakReference != null) {
                view = (View) weakReference.get();
            }
            if (view != null && (zVar = this.f9493f0) != null && (sVar = (s) zVar.f9780Q) != null) {
                sVar.a(view);
            }
            MainLooperHandler mainLooperHandler = this.f9484Q;
            z zVar4 = this.f9493f0;
            Handler handler = mainLooperHandler.f9709a;
            if (zVar4 != null) {
                handler.removeCallbacks(zVar4);
            }
            MainLooperHandler mainLooperHandler2 = this.f9484Q;
            z zVar5 = this.f9493f0;
            Handler handler2 = mainLooperHandler2.f9709a;
            if (zVar5 == null) {
                postDelayed = false;
            } else {
                postDelayed = handler2.postDelayed(zVar5, 100L);
            }
            if (!postDelayed) {
                this.f9481H.getLogger().r(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void pause() {
        View view;
        z zVar = this.f9493f0;
        if (zVar != null) {
            s sVar = (s) zVar.f9780Q;
            if (sVar != null) {
                sVar.f9633M.set(false);
                WeakReference weakReference = sVar.f9632L;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                sVar.c(view);
            }
            ((AtomicBoolean) zVar.f9782Y).getAndSet(false);
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void reset() {
        s sVar;
        this.f9488a0.set(0, 0);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9490c0;
        autoClosableReentrantLock.a();
        try {
            Iterator it = this.f9487Z.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.f9489b0.remove(view);
                    if (onLayoutChangeListener != null) {
                        view.removeOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    z zVar = this.f9493f0;
                    if (zVar != null && (sVar = (s) zVar.f9780Q) != null) {
                        sVar.c(view);
                    }
                }
            }
            this.f9487Z.clear();
            N2.s.a(autoClosableReentrantLock, null);
        } finally {
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void resume() {
        View view;
        z zVar = this.f9493f0;
        if (zVar != null) {
            MainLooperHandler mainLooperHandler = (MainLooperHandler) zVar.f9779M;
            SentryOptions sentryOptions = (SentryOptions) zVar.f9778L;
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Resuming the capture runnable.", new Object[0]);
            }
            s sVar = (s) zVar.f9780Q;
            if (sVar != null) {
                WeakReference weakReference = sVar.f9632L;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    O3.u.a(view, sVar);
                }
                sVar.f9633M.set(true);
            }
            ((AtomicBoolean) zVar.f9782Y).getAndSet(true);
            mainLooperHandler.f9709a.removeCallbacks(zVar);
            if (!mainLooperHandler.a(zVar)) {
                sentryOptions.getLogger().r(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void start() {
        this.f9486Y.getAndSet(true);
    }

    @Override // io.sentry.android.replay.Recorder
    public final void stop() {
        View view;
        z zVar = this.f9493f0;
        if (zVar != null) {
            s sVar = (s) zVar.f9780Q;
            if (sVar != null) {
                sVar.f9633M.set(false);
                WeakReference weakReference = sVar.f9632L;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                sVar.c(view);
                WeakReference weakReference2 = sVar.f9632L;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                sVar.f9636Y.close();
            }
            zVar.f9780Q = null;
            ((AtomicBoolean) zVar.f9782Y).getAndSet(false);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9491d0;
        autoClosableReentrantLock.a();
        try {
            this.f9493f0 = null;
            N2.s.a(autoClosableReentrantLock, null);
            this.f9486Y.set(false);
        } finally {
        }
    }
}
