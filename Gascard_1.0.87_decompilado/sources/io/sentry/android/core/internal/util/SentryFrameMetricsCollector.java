package io.sentry.android.core.internal.util;

import O2.S6;
import U1.y;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.Q;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryFrameMetricsCollector implements Application.ActivityLifecycleCallbacks {

    /* renamed from: i0, reason: collision with root package name */
    public static final long f9227i0 = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: j0, reason: collision with root package name */
    public static final long f9228j0 = TimeUnit.MILLISECONDS.toNanos(700);

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f9229k0 = 0;

    /* renamed from: H, reason: collision with root package name */
    public final Q f9230H;

    /* renamed from: L, reason: collision with root package name */
    public final CopyOnWriteArraySet f9231L;

    /* renamed from: M, reason: collision with root package name */
    public final ILogger f9232M;

    /* renamed from: Q, reason: collision with root package name */
    public volatile Handler f9233Q;

    /* renamed from: X, reason: collision with root package name */
    public final AutoClosableReentrantLock f9234X;

    /* renamed from: Y, reason: collision with root package name */
    public WeakReference f9235Y;

    /* renamed from: Z, reason: collision with root package name */
    public final ConcurrentHashMap f9236Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f9237a0;

    /* renamed from: b0, reason: collision with root package name */
    public final d f9238b0;

    /* renamed from: c0, reason: collision with root package name */
    public final m f9239c0;

    /* renamed from: d0, reason: collision with root package name */
    public volatile Choreographer f9240d0;

    /* renamed from: e0, reason: collision with root package name */
    public volatile Field f9241e0;

    /* renamed from: f0, reason: collision with root package name */
    public long f9242f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f9243g0;
    public final ConcurrentSkipListSet h0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, io.sentry.android.core.internal.util.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.android.core.internal.util.m] */
    public SentryFrameMetricsCollector(Context context, ILogger iLogger, final Q q6) {
        ?? obj = new Object();
        this.f9231L = new CopyOnWriteArraySet();
        this.f9234X = new Object();
        this.f9236Z = new ConcurrentHashMap();
        this.f9237a0 = false;
        this.f9242f0 = 0L;
        this.f9243g0 = 0L;
        this.h0 = new ConcurrentSkipListSet();
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        io.sentry.util.a.s("Logger is required", iLogger);
        this.f9232M = iLogger;
        io.sentry.util.a.s("BuildInfoProvider is required", q6);
        this.f9230H = q6;
        this.f9238b0 = obj;
        if (!(context instanceof Application)) {
            return;
        }
        this.f9237a0 = true;
        ((Application) context).registerActivityLifecycleCallbacks(this);
        new Handler(Looper.getMainLooper()).post(new y(this, 14, iLogger));
        this.f9239c0 = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.m
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i6) {
                SentryFrameMetricsCollector.a(SentryFrameMetricsCollector.this, q6, window, frameMetrics);
            }
        };
    }

    public static void a(SentryFrameMetricsCollector sentryFrameMetricsCollector, Q q6, Window window, FrameMetrics frameMetrics) {
        float refreshRate;
        long b6;
        boolean z3;
        boolean z4;
        ConcurrentSkipListSet concurrentSkipListSet = sentryFrameMetricsCollector.h0;
        long nanoTime = System.nanoTime();
        q6.getClass();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            refreshRate = window.getContext().getDisplay().getRefreshRate();
        } else {
            refreshRate = window.getWindowManager().getDefaultDisplay().getRefreshRate();
        }
        float f2 = refreshRate;
        float f6 = (float) f9227i0;
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long max = Math.max(0L, metric - (f6 / f2));
        sentryFrameMetricsCollector.f9230H.getClass();
        if (i6 >= 26) {
            b6 = frameMetrics.getMetric(10);
        } else {
            b6 = sentryFrameMetricsCollector.b();
        }
        if (b6 < 0) {
            b6 = nanoTime - metric;
        }
        long max2 = Math.max(b6, sentryFrameMetricsCollector.f9243g0);
        if (max2 != sentryFrameMetricsCollector.f9242f0) {
            sentryFrameMetricsCollector.f9242f0 = max2;
            long j = max2 + metric;
            sentryFrameMetricsCollector.f9243g0 = j;
            if (metric > f6 / (f2 - 1.0f)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && metric > f9228j0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (max > 0) {
                long j6 = j - 300000000000L;
                concurrentSkipListSet.headSet((ConcurrentSkipListSet) new o(j6, j6)).clear();
                if (concurrentSkipListSet.size() < 3600) {
                    concurrentSkipListSet.add(new o(max2, sentryFrameMetricsCollector.f9243g0));
                }
            }
            Iterator it = sentryFrameMetricsCollector.f9236Z.values().iterator();
            while (it.hasNext()) {
                long j7 = metric;
                long j8 = max;
                ((p) it.next()).c(max2, sentryFrameMetricsCollector.f9243g0, j7, j8, z3, z4, f2);
                max = j8;
                metric = j7;
            }
        }
    }

    public final long b() {
        if (this.f9240d0 != null && this.f9241e0 != null) {
            try {
                Long l4 = (Long) this.f9241e0.get(this.f9240d0);
                if (l4 != null) {
                    return l4.longValue();
                }
                return -1L;
            } catch (IllegalAccessException unused) {
                return -1L;
            }
        }
        return -1L;
    }

    public final String c(p pVar) {
        if (!this.f9237a0) {
            return null;
        }
        if (this.f9233Q == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9234X;
            autoClosableReentrantLock.a();
            try {
                if (this.f9233Q == null) {
                    HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
                    handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.n
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th) {
                            SentryFrameMetricsCollector.this.f9232M.E(SentryLevel.ERROR, "Error during frames measurements.", th);
                        }
                    });
                    handlerThread.start();
                    this.f9233Q = new Handler(handlerThread.getLooper());
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        String a6 = S6.a();
        this.f9236Z.put(a6, pVar);
        e();
        return a6;
    }

    public final void d(String str) {
        Window window;
        if (this.f9237a0) {
            ConcurrentHashMap concurrentHashMap = this.f9236Z;
            if (str != null) {
                concurrentHashMap.remove(str);
            }
            WeakReference weakReference = this.f9235Y;
            if (weakReference != null) {
                window = (Window) weakReference.get();
            } else {
                window = null;
            }
            if (window != null && concurrentHashMap.isEmpty()) {
                new Handler(Looper.getMainLooper()).post(new l(this, window, 1));
            }
        }
    }

    public final void e() {
        Window window;
        WeakReference weakReference = this.f9235Y;
        if (weakReference != null) {
            window = (Window) weakReference.get();
        } else {
            window = null;
        }
        if (window != null && this.f9237a0 && !this.f9236Z.isEmpty() && this.f9233Q != null) {
            new Handler(Looper.getMainLooper()).post(new l(this, window, 0));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Window window = activity.getWindow();
        WeakReference weakReference = this.f9235Y;
        if (weakReference != null && weakReference.get() == window) {
            return;
        }
        this.f9235Y = new WeakReference(window);
        e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        new Handler(Looper.getMainLooper()).post(new l(this, activity.getWindow(), 1));
        WeakReference weakReference = this.f9235Y;
        if (weakReference != null && weakReference.get() == activity.getWindow()) {
            this.f9235Y = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
