package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import io.sentry.ILogger;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryUUID;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.ContextUtils;
import io.sentry.android.core.SentryFramesDelayResult;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.Objects;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class SentryFrameMetricsCollector implements Application.ActivityLifecycleCallbacks {
    private static final int MAX_FRAMES_COUNT = 3600;
    private static final long MAX_FRAME_AGE_NANOS = 300000000000L;
    private final BuildInfoProvider buildInfoProvider;
    private volatile Choreographer choreographer;
    private volatile Field choreographerLastFrameTimeField;
    private WeakReference<Window> currentWindow;
    private final ConcurrentSkipListSet<DelayedFrame> delayedFrames;
    private Window.OnFrameMetricsAvailableListener frameMetricsAvailableListener;
    private volatile Handler handler;
    private final AutoClosableReentrantLock handlerLock;
    private boolean isAvailable;
    private long lastFrameEndNanos;
    private long lastFrameStartNanos;
    private final Map<String, FrameMetricsCollectorListener> listenerMap;
    private final ILogger logger;
    private final Set<Window> trackedWindows;
    private final WindowFrameMetricsManager windowFrameMetricsManager;
    private static final long oneSecondInNanos = TimeUnit.SECONDS.toNanos(1);
    private static final long frozenFrameThresholdNanos = TimeUnit.MILLISECONDS.toNanos(700);

    public interface FrameMetricsCollectorListener {
        void onFrameMetricCollected(long j, long j2, long j3, long j4, boolean z, boolean z2, float f);
    }

    public static boolean isSlow(long j, long j2) {
        return j > j2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public SentryFrameMetricsCollector(Context context, SentryOptions sentryOptions, BuildInfoProvider buildInfoProvider) {
        this(context, sentryOptions, buildInfoProvider, new WindowFrameMetricsManager() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector.1
        });
    }

    public SentryFrameMetricsCollector(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this(context, iLogger, buildInfoProvider, new WindowFrameMetricsManager() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector.2
        });
    }

    public SentryFrameMetricsCollector(Context context, SentryOptions sentryOptions, BuildInfoProvider buildInfoProvider, WindowFrameMetricsManager windowFrameMetricsManager) {
        this(context, sentryOptions.getLogger(), buildInfoProvider, windowFrameMetricsManager);
    }

    public SentryFrameMetricsCollector(Context context, final ILogger iLogger, final BuildInfoProvider buildInfoProvider, WindowFrameMetricsManager windowFrameMetricsManager) {
        this.trackedWindows = new CopyOnWriteArraySet();
        this.handlerLock = new AutoClosableReentrantLock();
        this.listenerMap = new ConcurrentHashMap();
        this.isAvailable = false;
        this.lastFrameStartNanos = 0L;
        this.lastFrameEndNanos = 0L;
        this.delayedFrames = new ConcurrentSkipListSet<>();
        Context context2 = (Context) Objects.requireNonNull(ContextUtils.getApplicationContext(context), "The context is required");
        this.logger = (ILogger) Objects.requireNonNull(iLogger, "Logger is required");
        this.buildInfoProvider = (BuildInfoProvider) Objects.requireNonNull(buildInfoProvider, "BuildInfoProvider is required");
        this.windowFrameMetricsManager = (WindowFrameMetricsManager) Objects.requireNonNull(windowFrameMetricsManager, "WindowFrameMetricsManager is required");
        if ((context2 instanceof Application) && buildInfoProvider.getSdkInfoVersion() >= 24) {
            this.isAvailable = true;
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SentryFrameMetricsCollector.this.m1809xc0815249(iLogger);
                }
            });
            this.frameMetricsAvailableListener = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector$$ExternalSyntheticLambda3
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                    SentryFrameMetricsCollector.this.m1810x2ab0da68(buildInfoProvider, window, frameMetrics, i);
                }
            };
        }
    }

    /* renamed from: lambda$new$0$io-sentry-android-core-internal-util-SentryFrameMetricsCollector, reason: not valid java name */
    /* synthetic */ void m1809xc0815249(ILogger iLogger) {
        try {
            this.choreographer = Choreographer.getInstance();
        } catch (Throwable th) {
            iLogger.log(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
        }
        try {
            this.choreographerLastFrameTimeField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
            this.choreographerLastFrameTimeField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            iLogger.log(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab A[LOOP:0: B:20:0x00a5->B:22:0x00ab, LOOP_END] */
    /* renamed from: lambda$new$1$io-sentry-android-core-internal-util-SentryFrameMetricsCollector, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ void m1810x2ab0da68(io.sentry.android.core.BuildInfoProvider r25, android.view.Window r26, android.view.FrameMetrics r27, int r28) {
        /*
            r24 = this;
            r0 = r24
            r1 = r27
            long r2 = java.lang.System.nanoTime()
            int r4 = r25.getSdkInfoVersion()
            r5 = 30
            if (r4 < r5) goto L1d
            android.content.Context r4 = r26.getContext()
            android.view.Display r4 = r4.getDisplay()
            float r4 = r4.getRefreshRate()
            goto L29
        L1d:
            android.view.WindowManager r4 = r26.getWindowManager()
            android.view.Display r4 = r4.getDefaultDisplay()
            float r4 = r4.getRefreshRate()
        L29:
            r16 = r4
            long r4 = io.sentry.android.core.internal.util.SentryFrameMetricsCollector.oneSecondInNanos
            float r6 = (float) r4
            float r6 = r6 / r16
            long r6 = (long) r6
            long r10 = r0.getFrameCpuDuration(r1)
            long r6 = r10 - r6
            r8 = 0
            long r12 = java.lang.Math.max(r8, r6)
            long r6 = r0.getFrameStartTimestamp(r1)
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 >= 0) goto L47
            long r6 = r2 - r10
        L47:
            long r1 = r0.lastFrameEndNanos
            long r6 = java.lang.Math.max(r6, r1)
            long r1 = r0.lastFrameStartNanos
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L54
            goto Lba
        L54:
            r0.lastFrameStartNanos = r6
            long r1 = r6 + r10
            r0.lastFrameEndNanos = r1
            float r1 = (float) r4
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r16 - r2
            float r1 = r1 / r2
            long r1 = (long) r1
            boolean r14 = isSlow(r10, r1)
            if (r14 == 0) goto L6f
            boolean r1 = isFrozen(r10)
            if (r1 == 0) goto L6f
            r1 = 1
            goto L70
        L6f:
            r1 = 0
        L70:
            r15 = r1
            int r1 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r1 <= 0) goto L99
            long r1 = r0.lastFrameEndNanos
            r0.pruneOldFrames(r1)
            java.util.concurrent.ConcurrentSkipListSet<io.sentry.android.core.internal.util.SentryFrameMetricsCollector$DelayedFrame> r1 = r0.delayedFrames
            int r1 = r1.size()
            r2 = 3600(0xe10, float:5.045E-42)
            if (r1 >= r2) goto L99
            java.util.concurrent.ConcurrentSkipListSet<io.sentry.android.core.internal.util.SentryFrameMetricsCollector$DelayedFrame> r1 = r0.delayedFrames
            io.sentry.android.core.internal.util.SentryFrameMetricsCollector$DelayedFrame r17 = new io.sentry.android.core.internal.util.SentryFrameMetricsCollector$DelayedFrame
            long r2 = r0.lastFrameEndNanos
            r20 = r2
            r18 = r6
            r22 = r12
            r17.<init>(r18, r20, r22)
            r2 = r17
            r1.add(r2)
            goto L9b
        L99:
            r18 = r6
        L9b:
            java.util.Map<java.lang.String, io.sentry.android.core.internal.util.SentryFrameMetricsCollector$FrameMetricsCollectorListener> r1 = r0.listenerMap
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        La5:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lba
            java.lang.Object r2 = r1.next()
            r5 = r2
            io.sentry.android.core.internal.util.SentryFrameMetricsCollector$FrameMetricsCollectorListener r5 = (io.sentry.android.core.internal.util.SentryFrameMetricsCollector.FrameMetricsCollectorListener) r5
            long r8 = r0.lastFrameEndNanos
            r6 = r18
            r5.onFrameMetricCollected(r6, r8, r10, r12, r14, r15, r16)
            goto La5
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.SentryFrameMetricsCollector.m1810x2ab0da68(io.sentry.android.core.BuildInfoProvider, android.view.Window, android.view.FrameMetrics, int):void");
    }

    public static boolean isFrozen(long j) {
        return j > frozenFrameThresholdNanos;
    }

    private long getFrameStartTimestamp(FrameMetrics frameMetrics) {
        if (this.buildInfoProvider.getSdkInfoVersion() >= 26) {
            return frameMetrics.getMetric(10);
        }
        return getLastKnownFrameStartTimeNanos();
    }

    private long getFrameCpuDuration(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        setCurrentWindow(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        stopTrackingWindow(activity.getWindow());
        WeakReference<Window> weakReference = this.currentWindow;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.currentWindow = null;
    }

    public String startCollection(FrameMetricsCollectorListener frameMetricsCollectorListener) {
        if (!this.isAvailable) {
            return null;
        }
        ensureHandlerThreadStarted();
        String generateSentryId = SentryUUID.generateSentryId();
        this.listenerMap.put(generateSentryId, frameMetricsCollectorListener);
        trackCurrentWindow();
        return generateSentryId;
    }

    private void ensureHandlerThreadStarted() {
        if (this.handler != null) {
            return;
        }
        ISentryLifecycleToken acquire = this.handlerLock.acquire();
        try {
            if (this.handler == null) {
                HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
                handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector$$ExternalSyntheticLambda4
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        SentryFrameMetricsCollector.this.m1808x43b9db62(thread, th);
                    }
                });
                handlerThread.start();
                this.handler = new Handler(handlerThread.getLooper());
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: lambda$ensureHandlerThreadStarted$2$io-sentry-android-core-internal-util-SentryFrameMetricsCollector, reason: not valid java name */
    /* synthetic */ void m1808x43b9db62(Thread thread, Throwable th) {
        this.logger.log(SentryLevel.ERROR, "Error during frames measurements.", th);
    }

    public void stopCollection(String str) {
        if (this.isAvailable) {
            if (str != null) {
                this.listenerMap.remove(str);
            }
            WeakReference<Window> weakReference = this.currentWindow;
            Window window = weakReference != null ? weakReference.get() : null;
            if (window == null || !this.listenerMap.isEmpty()) {
                return;
            }
            stopTrackingWindow(window);
        }
    }

    private void stopTrackingWindow(final Window window) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SentryFrameMetricsCollector.this.m1811xa070f8e3(window);
            }
        });
    }

    /* renamed from: lambda$stopTrackingWindow$3$io-sentry-android-core-internal-util-SentryFrameMetricsCollector, reason: not valid java name */
    /* synthetic */ void m1811xa070f8e3(Window window) {
        try {
            if (this.trackedWindows.remove(window)) {
                this.windowFrameMetricsManager.removeOnFrameMetricsAvailableListener(window, this.frameMetricsAvailableListener);
            }
        } catch (Throwable th) {
            this.logger.log(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", th);
        }
    }

    private void setCurrentWindow(Window window) {
        WeakReference<Window> weakReference = this.currentWindow;
        if (weakReference == null || weakReference.get() != window) {
            this.currentWindow = new WeakReference<>(window);
            trackCurrentWindow();
        }
    }

    private void trackCurrentWindow() {
        WeakReference<Window> weakReference = this.currentWindow;
        final Window window = weakReference != null ? weakReference.get() : null;
        if (window == null || !this.isAvailable || this.listenerMap.isEmpty() || this.handler == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.SentryFrameMetricsCollector$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SentryFrameMetricsCollector.this.m1812x7147c7cd(window);
            }
        });
    }

    /* renamed from: lambda$trackCurrentWindow$4$io-sentry-android-core-internal-util-SentryFrameMetricsCollector, reason: not valid java name */
    /* synthetic */ void m1812x7147c7cd(Window window) {
        if (this.trackedWindows.add(window)) {
            try {
                this.windowFrameMetricsManager.addOnFrameMetricsAvailableListener(window, this.frameMetricsAvailableListener, this.handler);
            } catch (Throwable th) {
                this.logger.log(SentryLevel.ERROR, "Failed to add frameMetricsAvailableListener", th);
            }
        }
    }

    public long getLastKnownFrameStartTimeNanos() {
        if (this.choreographer == null || this.choreographerLastFrameTimeField == null) {
            return -1L;
        }
        try {
            Long l = (Long) this.choreographerLastFrameTimeField.get(this.choreographer);
            if (l != null) {
                return l.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    public SentryFramesDelayResult getFramesDelay(long j, long j2) {
        int i = 0;
        if (!this.isAvailable) {
            return new SentryFramesDelayResult(-1.0d, 0);
        }
        if (j2 <= j) {
            return new SentryFramesDelayResult(-1.0d, 0);
        }
        long j3 = 0;
        if (!this.delayedFrames.isEmpty()) {
            for (DelayedFrame delayedFrame : this.delayedFrames.tailSet((ConcurrentSkipListSet<DelayedFrame>) new DelayedFrame(j))) {
                if (delayedFrame.startNanos >= j2) {
                    break;
                }
                long j4 = delayedFrame.endNanos - delayedFrame.delayNanos;
                long j5 = delayedFrame.endNanos;
                long max = Math.max(j4, j);
                long min = Math.min(j5, j2);
                if (min > max) {
                    j3 += min - max;
                    i++;
                }
            }
        }
        return new SentryFramesDelayResult(j3 / 1.0E9d, i);
    }

    private void pruneOldFrames(long j) {
        this.delayedFrames.headSet((ConcurrentSkipListSet<DelayedFrame>) new DelayedFrame(j - MAX_FRAME_AGE_NANOS)).clear();
    }

    private static class DelayedFrame implements Comparable<DelayedFrame> {
        final long delayNanos;
        final long endNanos;
        final long startNanos;

        DelayedFrame(long j) {
            this(j, j, 0L);
        }

        DelayedFrame(long j, long j2, long j3) {
            this.startNanos = j;
            this.endNanos = j2;
            this.delayNanos = j3;
        }

        @Override // java.lang.Comparable
        public int compareTo(DelayedFrame delayedFrame) {
            int compare = Long.compare(this.endNanos, delayedFrame.endNanos);
            return compare != 0 ? compare : Long.compare(this.startNanos, delayedFrame.startNanos);
        }
    }

    public interface WindowFrameMetricsManager {
        default void addOnFrameMetricsAvailableListener(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
            if (onFrameMetricsAvailableListener == null) {
                return;
            }
            window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
        }

        default void removeOnFrameMetricsAvailableListener(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
            if (onFrameMetricsAvailableListener == null) {
                return;
            }
            window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
        }
    }
}
