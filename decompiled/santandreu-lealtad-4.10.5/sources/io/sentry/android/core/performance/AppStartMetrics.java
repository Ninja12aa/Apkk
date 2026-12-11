package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.content.ContentProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Log;
import io.sentry.IContinuousProfiler;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ITransactionProfiler;
import io.sentry.NoOpLogger;
import io.sentry.SentryDate;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.AppStartExtension;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.ContextUtils;
import io.sentry.android.core.CurrentActivityHolder;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class AppStartMetrics extends ActivityLifecycleCallbacksAdapter {
    private static volatile AppStartMetrics instance;
    private volatile Boolean appLaunchedInForeground;
    private String appStartBaggageHeader;
    private SentryDate appStartEndTime;
    private String appStartSentryTraceHeader;
    private SentryId appStartTraceId;
    private ApplicationStartInfo cachedStartInfo;
    private volatile HeadlessAppStartListener headlessAppStartListener;
    private static long CLASS_LOADED_UPTIME_MS = SystemClock.uptimeMillis();
    public static final AutoClosableReentrantLock staticLock = new AutoClosableReentrantLock();
    private AppStartType appStartType = AppStartType.UNKNOWN;
    private volatile long firstIdle = -1;
    private ITransactionProfiler appStartProfiler = null;
    private IContinuousProfiler appStartContinuousProfiler = null;
    private TracesSamplingDecision appStartSamplingDecision = null;
    private boolean isCallbackRegistered = false;
    private volatile boolean shouldSendStartMeasurements = true;
    private final AtomicInteger activeActivitiesCounter = new AtomicInteger();
    private final AtomicBoolean firstDrawDone = new AtomicBoolean(false);
    private final AtomicBoolean headlessAppStartCheckPending = new AtomicBoolean(false);
    private final AtomicBoolean headlessAppStartListenerInvoked = new AtomicBoolean(false);
    private final AppStartExtension appStartExtension = new AppStartExtension(this);
    private final TimeSpan appStartSpan = new TimeSpan();
    private final TimeSpan sdkInitTimeSpan = new TimeSpan();
    private final TimeSpan applicationOnCreate = new TimeSpan();
    private final Map<ContentProvider, TimeSpan> contentProviderOnCreates = new HashMap();
    private final List<ActivityLifecycleTimeSpan> activityLifecycles = new ArrayList();

    public enum AppStartType {
        UNKNOWN,
        COLD,
        WARM
    }

    public interface HeadlessAppStartListener {
        void onHeadlessAppStart();
    }

    public static AppStartMetrics getInstance() {
        if (instance == null) {
            ISentryLifecycleToken acquire = staticLock.acquire();
            try {
                if (instance == null) {
                    instance = new AppStartMetrics();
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
        return instance;
    }

    public TimeSpan getAppStartTimeSpan() {
        return this.appStartSpan;
    }

    public TimeSpan createProcessInitSpan() {
        TimeSpan timeSpan = new TimeSpan();
        timeSpan.setup("Process Initialization", this.appStartSpan.getStartTimestampMs(), this.appStartSpan.getStartUptimeMs(), CLASS_LOADED_UPTIME_MS);
        return timeSpan;
    }

    public TimeSpan getSdkInitTimeSpan() {
        return this.sdkInitTimeSpan;
    }

    public TimeSpan getApplicationOnCreateTimeSpan() {
        return this.applicationOnCreate;
    }

    public void setAppStartType(AppStartType appStartType) {
        this.appStartType = appStartType;
    }

    public AppStartType getAppStartType() {
        return this.appStartType;
    }

    public String getAppStartReason() {
        if (this.cachedStartInfo == null || Build.VERSION.SDK_INT < 35) {
            return null;
        }
        switch (this.cachedStartInfo.getReason()) {
        }
        return null;
    }

    private static Boolean isForegroundStartReason(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 10:
                return false;
            case 6:
            case 7:
            case 11:
                return true;
            case 8:
            default:
                return null;
        }
    }

    public boolean isAppLaunchedInForeground() {
        return Boolean.TRUE.equals(this.appLaunchedInForeground);
    }

    public void setAppLaunchedInForeground(boolean z) {
        this.appLaunchedInForeground = Boolean.valueOf(z);
    }

    public void setHeadlessAppStartListener(HeadlessAppStartListener headlessAppStartListener) {
        this.headlessAppStartListener = headlessAppStartListener;
        if (headlessAppStartListener == null || !this.isCallbackRegistered || this.activeActivitiesCounter.get() != 0 || this.firstDrawDone.get()) {
            return;
        }
        scheduleHeadlessAppStartCheckOnMain();
    }

    public SentryId getAppStartTraceId() {
        return this.appStartTraceId;
    }

    public void setAppStartTraceId(SentryId sentryId) {
        this.appStartTraceId = sentryId;
    }

    public String getAppStartSentryTraceHeader() {
        return this.appStartSentryTraceHeader;
    }

    public void setAppStartSentryTraceHeader(String str) {
        this.appStartSentryTraceHeader = str;
    }

    public String getAppStartBaggageHeader() {
        return this.appStartBaggageHeader;
    }

    public void setAppStartBaggageHeader(String str) {
        this.appStartBaggageHeader = str;
    }

    public SentryDate getAppStartEndTime() {
        return this.appStartEndTime;
    }

    public void setAppStartEndTime(SentryDate sentryDate) {
        this.appStartEndTime = sentryDate;
    }

    public List<TimeSpan> getContentProviderOnCreateTimeSpans() {
        ArrayList arrayList = new ArrayList(this.contentProviderOnCreates.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public List<ActivityLifecycleTimeSpan> getActivityLifecycleTimeSpans() {
        ArrayList arrayList = new ArrayList(this.activityLifecycles);
        Collections.sort(arrayList);
        return arrayList;
    }

    public void addActivityLifecycleTimeSpans(ActivityLifecycleTimeSpan activityLifecycleTimeSpan) {
        this.activityLifecycles.add(activityLifecycleTimeSpan);
    }

    public void onAppStartSpansSent() {
        this.shouldSendStartMeasurements = false;
        this.contentProviderOnCreates.clear();
        this.activityLifecycles.clear();
        this.appStartExtension.clear();
    }

    public boolean shouldSendStartMeasurements(boolean z) {
        if (this.shouldSendStartMeasurements) {
            return z || isAppLaunchedInForeground();
        }
        return false;
    }

    public boolean shouldSendStartMeasurements() {
        return shouldSendStartMeasurements(false);
    }

    public long getClassLoadedUptimeMs() {
        return CLASS_LOADED_UPTIME_MS;
    }

    public TimeSpan getAppStartTimeSpanForHeadless() {
        if (this.appStartSpan.hasStarted() && this.appStartSpan.hasStopped()) {
            return this.appStartSpan;
        }
        return this.sdkInitTimeSpan;
    }

    public TimeSpan getAppStartTimeSpanWithFallback(SentryAndroidOptions sentryAndroidOptions) {
        if (this.appStartType != AppStartType.UNKNOWN && isAppLaunchedInForeground()) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                TimeSpan appStartTimeSpan = getAppStartTimeSpan();
                if (appStartTimeSpan.hasStarted() && appStartTimeSpan.getDurationMs() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return appStartTimeSpan;
                }
            }
            TimeSpan sdkInitTimeSpan = getSdkInitTimeSpan();
            if (sdkInitTimeSpan.hasStarted() && sdkInitTimeSpan.getDurationMs() <= TimeUnit.MINUTES.toMillis(1L)) {
                return sdkInitTimeSpan;
            }
        }
        return new TimeSpan();
    }

    public AppStartExtension getAppStartExtension() {
        return this.appStartExtension;
    }

    public boolean canExtendAppStart() {
        return shouldSendStartMeasurements(true) && this.activeActivitiesCounter.get() == 0 && !this.firstDrawDone.get();
    }

    void setFirstIdle(long j) {
        this.firstIdle = j;
    }

    long getFirstIdle() {
        return this.firstIdle;
    }

    public void clear() {
        this.appStartType = AppStartType.UNKNOWN;
        this.appStartSpan.reset();
        this.sdkInitTimeSpan.reset();
        this.applicationOnCreate.reset();
        this.contentProviderOnCreates.clear();
        this.activityLifecycles.clear();
        ITransactionProfiler iTransactionProfiler = this.appStartProfiler;
        if (iTransactionProfiler != null) {
            iTransactionProfiler.close();
        }
        this.appStartProfiler = null;
        IContinuousProfiler iContinuousProfiler = this.appStartContinuousProfiler;
        if (iContinuousProfiler != null) {
            iContinuousProfiler.close(true);
        }
        this.appStartContinuousProfiler = null;
        this.appStartSamplingDecision = null;
        this.appLaunchedInForeground = null;
        this.isCallbackRegistered = false;
        this.shouldSendStartMeasurements = true;
        this.firstDrawDone.set(false);
        this.activeActivitiesCounter.set(0);
        this.firstIdle = -1L;
        this.headlessAppStartCheckPending.set(false);
        this.headlessAppStartListenerInvoked.set(false);
        this.headlessAppStartListener = null;
        this.appStartTraceId = null;
        this.appStartSentryTraceHeader = null;
        this.appStartBaggageHeader = null;
        this.appStartEndTime = null;
        this.cachedStartInfo = null;
        this.appStartExtension.clear();
    }

    public ITransactionProfiler getAppStartProfiler() {
        return this.appStartProfiler;
    }

    public void setAppStartProfiler(ITransactionProfiler iTransactionProfiler) {
        this.appStartProfiler = iTransactionProfiler;
    }

    public IContinuousProfiler getAppStartContinuousProfiler() {
        return this.appStartContinuousProfiler;
    }

    public void setAppStartContinuousProfiler(IContinuousProfiler iContinuousProfiler) {
        this.appStartContinuousProfiler = iContinuousProfiler;
    }

    public void setAppStartSamplingDecision(TracesSamplingDecision tracesSamplingDecision) {
        this.appStartSamplingDecision = tracesSamplingDecision;
    }

    public TracesSamplingDecision getAppStartSamplingDecision() {
        return this.appStartSamplingDecision;
    }

    public void setClassLoadedUptimeMs(long j) {
        CLASS_LOADED_UPTIME_MS = j;
    }

    public void setCachedStartInfo(ApplicationStartInfo applicationStartInfo) {
        this.cachedStartInfo = applicationStartInfo;
    }

    public static void onApplicationCreate(Application application) {
        long uptimeMillis = SystemClock.uptimeMillis();
        AppStartMetrics appStartMetrics = getInstance();
        if (appStartMetrics.applicationOnCreate.hasNotStarted()) {
            appStartMetrics.applicationOnCreate.setStartedAt(uptimeMillis);
            appStartMetrics.registerLifecycleCallbacks(application);
        }
    }

    public static void onApplicationPostCreate(Application application) {
        long uptimeMillis = SystemClock.uptimeMillis();
        AppStartMetrics appStartMetrics = getInstance();
        if (appStartMetrics.applicationOnCreate.hasNotStopped()) {
            appStartMetrics.applicationOnCreate.setDescription(application.getClass().getName() + ".onCreate");
            appStartMetrics.applicationOnCreate.setStoppedAt(uptimeMillis);
        }
    }

    public void registerLifecycleCallbacks(Application application) {
        ActivityManager activityManager;
        if (this.isCallbackRegistered) {
            return;
        }
        this.isCallbackRegistered = true;
        this.appLaunchedInForeground = null;
        application.registerActivityLifecycleCallbacks(instance);
        if (Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) application.getSystemService("activity")) != null) {
            try {
                List historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(1);
                if (!historicalProcessStartReasons.isEmpty()) {
                    ApplicationStartInfo applicationStartInfo = (ApplicationStartInfo) historicalProcessStartReasons.get(0);
                    this.cachedStartInfo = applicationStartInfo;
                    if (applicationStartInfo.getStartupState() == 0) {
                        if (applicationStartInfo.getStartType() == 1) {
                            this.appStartType = AppStartType.COLD;
                        } else {
                            this.appStartType = AppStartType.WARM;
                        }
                        this.appLaunchedInForeground = isForegroundStartReason(applicationStartInfo.getReason());
                    }
                }
            } catch (RuntimeException e) {
                Log.w("AppStartMetrics", e);
            }
        }
        if (this.appLaunchedInForeground == null) {
            this.appLaunchedInForeground = Boolean.valueOf(ContextUtils.isForegroundImportance());
        }
        if (this.appStartType == AppStartType.UNKNOWN || this.headlessAppStartListener != null) {
            scheduleHeadlessAppStartCheckOnMain();
        }
    }

    private void scheduleHeadlessAppStartCheckOnMain() {
        if (this.headlessAppStartCheckPending.compareAndSet(false, true)) {
            Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: io.sentry.android.core.performance.AppStartMetrics$$ExternalSyntheticLambda0
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    return AppStartMetrics.this.m1815xb0f05522();
                }
            });
        }
    }

    /* renamed from: lambda$scheduleHeadlessAppStartCheckOnMain$0$io-sentry-android-core-performance-AppStartMetrics, reason: not valid java name */
    /* synthetic */ boolean m1815xb0f05522() {
        this.firstIdle = SystemClock.uptimeMillis();
        this.headlessAppStartCheckPending.set(false);
        handleHeadlessAppStartIfNeededOnMain();
        return false;
    }

    /* renamed from: lambda$scheduleHeadlessAppStartCheckOnMain$2$io-sentry-android-core-performance-AppStartMetrics, reason: not valid java name */
    /* synthetic */ void m1817xca189e0(Handler handler) {
        this.firstIdle = SystemClock.uptimeMillis();
        handler.post(new Runnable() { // from class: io.sentry.android.core.performance.AppStartMetrics$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AppStartMetrics.this.m1816xdec8ef81();
            }
        });
    }

    /* renamed from: lambda$scheduleHeadlessAppStartCheckOnMain$1$io-sentry-android-core-performance-AppStartMetrics, reason: not valid java name */
    /* synthetic */ void m1816xdec8ef81() {
        this.headlessAppStartCheckPending.set(false);
        handleHeadlessAppStartIfNeededOnMain();
    }

    private void handleHeadlessAppStartIfNeededOnMain() {
        if (this.activeActivitiesCounter.get() == 0) {
            if (this.headlessAppStartListener == null || !ContextUtils.isForegroundImportance()) {
                this.appLaunchedInForeground = false;
                if (this.appStartType == AppStartType.UNKNOWN) {
                    this.appStartType = AppStartType.COLD;
                }
                ITransactionProfiler iTransactionProfiler = this.appStartProfiler;
                if (iTransactionProfiler != null && iTransactionProfiler.isRunning()) {
                    this.appStartProfiler.close();
                    this.appStartProfiler = null;
                }
                IContinuousProfiler iContinuousProfiler = this.appStartContinuousProfiler;
                if (iContinuousProfiler != null && iContinuousProfiler.isRunning()) {
                    this.appStartContinuousProfiler.close(true);
                    this.appStartContinuousProfiler = null;
                }
                HeadlessAppStartListener headlessAppStartListener = this.headlessAppStartListener;
                if (headlessAppStartListener == null || !this.headlessAppStartListenerInvoked.compareAndSet(false, true)) {
                    return;
                }
                resolveHeadlessAppStartEndTime();
                headlessAppStartListener.onHeadlessAppStart();
            }
        }
    }

    private void resolveHeadlessAppStartEndTime() {
        if (this.applicationOnCreate.hasStopped()) {
            stopHeadlessAppStartAt(this.applicationOnCreate.getStartUptimeMs() + this.applicationOnCreate.getDurationMs());
            return;
        }
        if (this.cachedStartInfo != null && Build.VERSION.SDK_INT >= 35) {
            try {
                Long l = (Long) this.cachedStartInfo.getStartupTimestamps().get(2);
                if (l != null) {
                    stopHeadlessAppStartAt(TimeUnit.NANOSECONDS.toMillis(l.longValue()));
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        stopHeadlessAppStartAt(CLASS_LOADED_UPTIME_MS);
    }

    private void stopHeadlessAppStartAt(long j) {
        if (this.appStartSpan.hasStarted()) {
            if (this.appStartSpan.hasNotStopped()) {
                this.appStartSpan.setStoppedAt(j);
            }
        } else if (this.sdkInitTimeSpan.hasStarted() && this.sdkInitTimeSpan.hasNotStopped()) {
            this.sdkInitTimeSpan.setStoppedAt(j);
        }
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        long uptimeMillis = SystemClock.uptimeMillis();
        CurrentActivityHolder.getInstance().setActivity(activity);
        if (this.activeActivitiesCounter.incrementAndGet() == 1 && !this.firstDrawDone.get()) {
            long uptimeMillis2 = SystemClock.uptimeMillis() - this.appStartSpan.getStartUptimeMs();
            if ((!isAppLaunchedInForeground() || uptimeMillis2 > TimeUnit.MINUTES.toMillis(1L)) && !this.appStartExtension.isActive()) {
                this.appStartType = AppStartType.WARM;
                this.shouldSendStartMeasurements = true;
                this.appStartSpan.reset();
                this.appStartSpan.setStartedAt(uptimeMillis);
                CLASS_LOADED_UPTIME_MS = uptimeMillis;
                this.contentProviderOnCreates.clear();
                this.applicationOnCreate.reset();
            } else if (this.appStartType == AppStartType.UNKNOWN) {
                if (bundle != null) {
                    this.appStartType = AppStartType.WARM;
                } else if (this.firstIdle != -1 && uptimeMillis > this.firstIdle) {
                    this.appStartType = AppStartType.WARM;
                } else {
                    this.appStartType = AppStartType.COLD;
                }
            }
        }
        this.appLaunchedInForeground = true;
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        CurrentActivityHolder.getInstance().setActivity(activity);
        if (this.firstDrawDone.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            FirstDrawDoneListener.registerForNextDraw(activity, new Runnable() { // from class: io.sentry.android.core.performance.AppStartMetrics$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AppStartMetrics.this.m1813x235311fb();
                }
            }, new BuildInfoProvider(NoOpLogger.getInstance()));
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.performance.AppStartMetrics$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    AppStartMetrics.this.m1814x512bac5a();
                }
            });
        }
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        CurrentActivityHolder.getInstance().setActivity(activity);
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        CurrentActivityHolder.getInstance().clearActivity(activity);
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        CurrentActivityHolder.getInstance().clearActivity(activity);
    }

    @Override // io.sentry.android.core.performance.ActivityLifecycleCallbacksAdapter, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        CurrentActivityHolder.getInstance().clearActivity(activity);
        int decrementAndGet = this.activeActivitiesCounter.decrementAndGet();
        if (decrementAndGet < 0) {
            this.activeActivitiesCounter.set(0);
            decrementAndGet = 0;
        }
        if (decrementAndGet != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.appStartType = AppStartType.WARM;
        this.appLaunchedInForeground = true;
        this.shouldSendStartMeasurements = true;
        this.firstDrawDone.set(false);
    }

    public static void onContentProviderCreate(ContentProvider contentProvider) {
        long uptimeMillis = SystemClock.uptimeMillis();
        TimeSpan timeSpan = new TimeSpan();
        timeSpan.setStartedAt(uptimeMillis);
        getInstance().contentProviderOnCreates.put(contentProvider, timeSpan);
    }

    public static void onContentProviderPostCreate(ContentProvider contentProvider) {
        long uptimeMillis = SystemClock.uptimeMillis();
        TimeSpan timeSpan = getInstance().contentProviderOnCreates.get(contentProvider);
        if (timeSpan == null || !timeSpan.hasNotStopped()) {
            return;
        }
        timeSpan.setDescription(contentProvider.getClass().getName() + ".onCreate");
        timeSpan.setStoppedAt(uptimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: onFirstFrameDrawn, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public synchronized void m1814x512bac5a() {
        if (!this.firstDrawDone.getAndSet(true)) {
            AppStartMetrics appStartMetrics = getInstance();
            appStartMetrics.getSdkInitTimeSpan().stop();
            appStartMetrics.getAppStartTimeSpan().stop();
        }
    }
}
