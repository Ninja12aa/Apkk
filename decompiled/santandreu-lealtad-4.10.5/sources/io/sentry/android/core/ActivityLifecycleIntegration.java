package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import io.sentry.Baggage;
import io.sentry.BaggageHeader;
import io.sentry.FullyDisplayedReporter;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.Integration;
import io.sentry.MeasurementUnit;
import io.sentry.NoOpTransaction;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryDate;
import io.sentry.SentryLevel;
import io.sentry.SentryNanotimeDate;
import io.sentry.SentryOptions;
import io.sentry.SpanOptions;
import io.sentry.SpanStatus;
import io.sentry.TracesSamplingDecision;
import io.sentry.TransactionContext;
import io.sentry.TransactionFinishedCallback;
import io.sentry.TransactionOptions;
import io.sentry.android.core.AppStartExtension;
import io.sentry.android.core.internal.util.ClassUtil;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import io.sentry.android.core.performance.ActivityLifecycleSpanHelper;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import io.sentry.util.TracingUtils;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {
    static final String APP_START_COLD = "app.start.cold";
    static final String APP_START_EXTENDED_DESC = "Extended App Start";
    static final String APP_START_EXTENDED_OP = "app.start.extended";
    static final String APP_START_REASON_DATA = "app.vitals.start.reason";
    static final String APP_START_SCREEN_DATA = "app.vitals.start.screen";
    static final long APP_START_TO_UI_LOAD_CONTINUATION_MAX_GAP_NANOS = TimeUnit.MINUTES.toNanos(1);
    static final String APP_START_TRACE_ORIGIN = "auto.app.start";
    static final String APP_START_TYPE_DATA = "app.vitals.start.type";
    static final String APP_START_WARM = "app.start.warm";
    private static final String STANDALONE_APP_START_NAME = "App Start";
    static final String STANDALONE_APP_START_OP = "app.start";
    private static final String TRACE_ORIGIN = "auto.ui.activity";
    static final String TTFD_OP = "ui.load.full_display";
    static final long TTFD_TIMEOUT_MILLIS = 25000;
    static final String TTID_OP = "ui.load.initial_display";
    static final String UI_LOAD_OP = "ui.load";
    private final ActivityFramesTracker activityFramesTracker;
    private ISpan appStartSpan;
    private ITransaction appStartTransaction;
    private final Application application;
    private final BuildInfoProvider buildInfoProvider;
    private boolean isAllActivityCallbacksAvailable;
    private SentryAndroidOptions options;
    private IScopes scopes;
    private boolean performanceEnabled = false;
    private boolean timeToFullDisplaySpanEnabled = false;
    private boolean firstActivityCreated = false;
    private FullyDisplayedReporter fullyDisplayedReporter = null;
    private final WeakHashMap<Activity, ISpan> ttidSpanMap = new WeakHashMap<>();
    private final WeakHashMap<Activity, ISpan> ttfdSpanMap = new WeakHashMap<>();
    private final WeakHashMap<Activity, ActivityLifecycleSpanHelper> activitySpanHelpers = new WeakHashMap<>();
    private SentryDate lastPausedTime = new SentryNanotimeDate(0, 0);
    private Future<?> ttfdAutoCloseFuture = null;
    private final WeakHashMap<Activity, ITransaction> activitiesWithOngoingTransactions = new WeakHashMap<>();
    private final AutoClosableReentrantLock lock = new AutoClosableReentrantLock();
    private boolean fullyDisplayedCalled = false;
    private final AutoClosableReentrantLock fullyDisplayedLock = new AutoClosableReentrantLock();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public ActivityLifecycleIntegration(Application application, BuildInfoProvider buildInfoProvider, ActivityFramesTracker activityFramesTracker) {
        this.application = (Application) Objects.requireNonNull(application, "Application is required");
        this.buildInfoProvider = (BuildInfoProvider) Objects.requireNonNull(buildInfoProvider, "BuildInfoProvider is required");
        this.activityFramesTracker = (ActivityFramesTracker) Objects.requireNonNull(activityFramesTracker, "ActivityFramesTracker is required");
        if (buildInfoProvider.getSdkInfoVersion() >= 29) {
            this.isAllActivityCallbacksAvailable = true;
        }
    }

    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        this.options = (SentryAndroidOptions) Objects.requireNonNull(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.scopes = (IScopes) Objects.requireNonNull(iScopes, "Scopes are required");
        this.performanceEnabled = isPerformanceEnabled(this.options);
        this.fullyDisplayedReporter = this.options.getFullyDisplayedReporter();
        this.timeToFullDisplaySpanEnabled = this.options.isEnableTimeToFullDisplayTracing();
        this.application.registerActivityLifecycleCallbacks(this);
        if (this.performanceEnabled && this.options.isEnableStandaloneAppStartTracing()) {
            AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
            appStartMetrics.setHeadlessAppStartListener(new AppStartMetrics.HeadlessAppStartListener() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda4
                @Override // io.sentry.android.core.performance.AppStartMetrics.HeadlessAppStartListener
                public final void onHeadlessAppStart() {
                    ActivityLifecycleIntegration.this.onHeadlessAppStart();
                }
            });
            appStartMetrics.getAppStartExtension().setExtendAppStartListener(new AppStartExtension.ExtendAppStartListener() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda5
                @Override // io.sentry.android.core.AppStartExtension.ExtendAppStartListener
                public final AppStartExtension.ExtendedAppStart onExtendAppStartRequested() {
                    AppStartExtension.ExtendedAppStart onExtendAppStartRequested;
                    onExtendAppStartRequested = ActivityLifecycleIntegration.this.onExtendAppStartRequested();
                    return onExtendAppStartRequested;
                }
            });
            IntegrationUtils.addIntegrationToSdkVersion("StandaloneAppStart");
        }
        this.options.getLogger().log(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        IntegrationUtils.addIntegrationToSdkVersion("ActivityLifecycle");
    }

    private boolean isPerformanceEnabled(SentryAndroidOptions sentryAndroidOptions) {
        return sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.application.unregisterActivityLifecycleCallbacks(this);
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        appStartMetrics.setHeadlessAppStartListener(null);
        appStartMetrics.getAppStartExtension().setExtendAppStartListener(null);
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        this.activityFramesTracker.stop();
    }

    private String getActivityName(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    private void stopPreviousTransactions() {
        for (Map.Entry<Activity, ITransaction> entry : this.activitiesWithOngoingTransactions.entrySet()) {
            finishTransaction(entry.getValue(), this.ttidSpanMap.get(entry.getKey()), this.ttfdSpanMap.get(entry.getKey()));
        }
    }

    private void startTracing(Activity activity) {
        Boolean bool;
        SentryDate sentryDate;
        SentryDate sentryDate2;
        TracesSamplingDecision tracesSamplingDecision;
        Boolean bool2;
        boolean z;
        boolean z2;
        String appStartSentryTraceHeader;
        String appStartBaggageHeader;
        ITransaction startTransaction;
        final ITransaction iTransaction;
        SpanOptions spanOptions;
        final WeakReference weakReference = new WeakReference(activity);
        if (this.scopes == null || isRunningTransactionOrTrace(activity)) {
            return;
        }
        if (!this.performanceEnabled) {
            this.activitiesWithOngoingTransactions.put(activity, NoOpTransaction.getInstance());
            if (this.options.isEnableAutoTraceIdGeneration()) {
                TracingUtils.startNewTrace(this.scopes);
                return;
            }
            return;
        }
        stopPreviousTransactions();
        final String activityName = getActivityName(activity);
        TimeSpan appStartTimeSpanWithFallback = AppStartMetrics.getInstance().getAppStartTimeSpanWithFallback(this.options);
        if (ContextUtils.isForegroundImportance() && appStartTimeSpanWithFallback.hasStarted()) {
            SentryDate startTimestamp = appStartTimeSpanWithFallback.getStartTimestamp();
            bool = Boolean.valueOf(AppStartMetrics.getInstance().getAppStartType() == AppStartMetrics.AppStartType.COLD);
            sentryDate = startTimestamp;
        } else {
            bool = null;
            sentryDate = null;
        }
        TransactionOptions transactionOptions = new TransactionOptions();
        long deadlineTimeout = this.options.getDeadlineTimeout();
        transactionOptions.setDeadlineTimeout(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
        if (this.options.isEnableActivityLifecycleTracingAutoFinish()) {
            transactionOptions.setIdleTimeout(this.options.getIdleTimeout());
            transactionOptions.setTrimEnd(true);
        }
        transactionOptions.setWaitForChildren(true);
        transactionOptions.setTransactionFinishedCallback(new TransactionFinishedCallback() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda6
            @Override // io.sentry.TransactionFinishedCallback
            public final void execute(ITransaction iTransaction2) {
                ActivityLifecycleIntegration.this.m1758x4339eaa7(weakReference, activityName, iTransaction2);
            }
        });
        if (!this.firstActivityCreated && sentryDate != null && bool != null) {
            TracesSamplingDecision appStartSamplingDecision = AppStartMetrics.getInstance().getAppStartSamplingDecision();
            AppStartMetrics.getInstance().setAppStartSamplingDecision(null);
            tracesSamplingDecision = appStartSamplingDecision;
            sentryDate2 = sentryDate;
        } else {
            sentryDate2 = this.lastPausedTime;
            tracesSamplingDecision = null;
        }
        transactionOptions.setStartTimestamp(sentryDate2);
        transactionOptions.setAppStartTransaction(tracesSamplingDecision != null);
        setSpanOrigin(transactionOptions);
        boolean isActive = AppStartMetrics.getInstance().getAppStartExtension().isActive();
        boolean z3 = (isActive || AppStartMetrics.getInstance().getAppStartTraceId() == null) ? false : true;
        boolean z4 = (this.firstActivityCreated || sentryDate == null || bool == null) ? false : true;
        boolean z5 = z4 && this.options.isEnableStandaloneAppStartTracing() && !z3 && !isActive;
        if (z5) {
            TransactionOptions transactionOptions2 = new TransactionOptions();
            transactionOptions2.setBindToScope(false);
            transactionOptions2.setStartTimestamp(sentryDate);
            transactionOptions2.setAppStartTransaction(tracesSamplingDecision != null);
            transactionOptions2.setOrigin(APP_START_TRACE_ORIGIN);
            bool2 = bool;
            z = isActive;
            z2 = z3;
            ITransaction startTransaction2 = this.scopes.startTransaction(new TransactionContext(STANDALONE_APP_START_NAME, TransactionNameSource.COMPONENT, STANDALONE_APP_START_OP, tracesSamplingDecision), transactionOptions2);
            this.appStartTransaction = startTransaction2;
            startTransaction2.setData(APP_START_SCREEN_DATA, activityName);
            String appStartReason = AppStartMetrics.getInstance().getAppStartReason();
            if (appStartReason != null) {
                this.appStartTransaction.setData(APP_START_REASON_DATA, appStartReason);
            }
        } else {
            bool2 = bool;
            z = isActive;
            z2 = z3;
        }
        if (z5) {
            appStartSentryTraceHeader = this.appStartTransaction.toSentryTrace().getValue();
            BaggageHeader baggageHeader = this.appStartTransaction.toBaggageHeader(null);
            if (baggageHeader != null) {
                appStartBaggageHeader = baggageHeader.getValue();
            }
            appStartBaggageHeader = null;
        } else if (z || (z2 && isWithinAppStartContinuationWindow(sentryDate2))) {
            appStartSentryTraceHeader = AppStartMetrics.getInstance().getAppStartSentryTraceHeader();
            appStartBaggageHeader = AppStartMetrics.getInstance().getAppStartBaggageHeader();
        } else {
            appStartSentryTraceHeader = null;
            appStartBaggageHeader = null;
        }
        if (z && z4) {
            AppStartMetrics.getInstance().getAppStartExtension().setData(APP_START_SCREEN_DATA, activityName);
        }
        TransactionContext continueUiLoadTrace = appStartSentryTraceHeader == null ? null : continueUiLoadTrace(appStartSentryTraceHeader, appStartBaggageHeader, activityName);
        if (continueUiLoadTrace != null) {
            startTransaction = this.scopes.startTransaction(continueUiLoadTrace, transactionOptions);
        } else {
            startTransaction = this.scopes.startTransaction(new TransactionContext(activityName, TransactionNameSource.COMPONENT, UI_LOAD_OP, tracesSamplingDecision), transactionOptions);
        }
        ITransaction iTransaction2 = startTransaction;
        if (z2 || z) {
            AppStartMetrics.getInstance().setAppStartTraceId(null);
            AppStartMetrics.getInstance().setAppStartSentryTraceHeader(null);
            AppStartMetrics.getInstance().setAppStartBaggageHeader(null);
        }
        boolean z6 = z5;
        SpanOptions spanOptions2 = new SpanOptions();
        setSpanOrigin(spanOptions2);
        if (!z4 || z6 || this.options.isEnableStandaloneAppStartTracing()) {
            iTransaction = iTransaction2;
            spanOptions = spanOptions2;
        } else {
            iTransaction = iTransaction2;
            spanOptions = spanOptions2;
            this.appStartSpan = iTransaction2.startChild(getAppStartOp(bool2.booleanValue()), getAppStartDesc(bool2.booleanValue()), sentryDate, Instrumenter.SENTRY, spanOptions2);
            finishAppStartSpan();
        }
        SentryDate sentryDate3 = sentryDate2;
        final ISpan startChild = iTransaction.startChild(TTID_OP, getTtidDesc(activityName), sentryDate3, Instrumenter.SENTRY, spanOptions);
        this.ttidSpanMap.put(activity, startChild);
        if (this.timeToFullDisplaySpanEnabled && this.fullyDisplayedReporter != null && this.options != null) {
            final ISpan startChild2 = iTransaction.startChild(TTFD_OP, getTtfdDesc(activityName), sentryDate3, Instrumenter.SENTRY, spanOptions);
            try {
                this.ttfdSpanMap.put(activity, startChild2);
                this.ttfdAutoCloseFuture = this.options.getExecutorService().schedule(new Runnable() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityLifecycleIntegration.this.m1759xd0749c28(startChild2, startChild);
                    }
                }, TTFD_TIMEOUT_MILLIS);
            } catch (RejectedExecutionException e) {
                this.options.getLogger().log(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e);
            }
        }
        this.scopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda8
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                ActivityLifecycleIntegration.this.m1760x5daf4da9(iTransaction, iScope);
            }
        });
        this.activitiesWithOngoingTransactions.put(activity, iTransaction);
    }

    /* renamed from: lambda$startTracing$0$io-sentry-android-core-ActivityLifecycleIntegration, reason: not valid java name */
    /* synthetic */ void m1758x4339eaa7(WeakReference weakReference, String str, ITransaction iTransaction) {
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            this.activityFramesTracker.setMetrics(activity, iTransaction.getEventId());
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().log(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    private void setSpanOrigin(SpanOptions spanOptions) {
        spanOptions.setOrigin(TRACE_ORIGIN);
    }

    private boolean isWithinAppStartContinuationWindow(SentryDate sentryDate) {
        SentryDate appStartEndTime = AppStartMetrics.getInstance().getAppStartEndTime();
        return appStartEndTime == null || sentryDate.diff(appStartEndTime) <= APP_START_TO_UI_LOAD_CONTINUATION_MAX_GAP_NANOS;
    }

    private TransactionContext continueUiLoadTrace(String str, String str2, String str3) {
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isTracingEnabled()) {
            return null;
        }
        PropagationContext fromHeaders = PropagationContext.fromHeaders(this.options.getLogger(), str, (List<String>) (str2 == null ? null : Collections.singletonList(str2)), this.options);
        Boolean isSampled = fromHeaders.isSampled();
        Baggage baggage = fromHeaders.getBaggage();
        TransactionContext transactionContext = new TransactionContext(fromHeaders.getTraceId(), fromHeaders.getSpanId(), null, isSampled != null ? new TracesSamplingDecision(isSampled, baggage.getSampleRate(), fromHeaders.getSampleRand()) : null, baggage);
        transactionContext.setName(str3);
        transactionContext.setTransactionNameSource(TransactionNameSource.COMPONENT);
        transactionContext.setOperation(UI_LOAD_OP);
        return transactionContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: applyScope, reason: merged with bridge method [inline-methods] */
    public void m1760x5daf4da9(final IScope iScope, final ITransaction iTransaction) {
        iScope.withTransaction(new Scope.IWithTransaction() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda3
            @Override // io.sentry.Scope.IWithTransaction
            public final void accept(ITransaction iTransaction2) {
                ActivityLifecycleIntegration.this.m1753xd15ba770(iScope, iTransaction, iTransaction2);
            }
        });
    }

    /* renamed from: lambda$applyScope$3$io-sentry-android-core-ActivityLifecycleIntegration, reason: not valid java name */
    /* synthetic */ void m1753xd15ba770(IScope iScope, ITransaction iTransaction, ITransaction iTransaction2) {
        if (iTransaction2 == null) {
            iScope.setTransaction(iTransaction);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: clearScope, reason: merged with bridge method [inline-methods] */
    public void m1754x44f2e05d(final IScope iScope, final ITransaction iTransaction) {
        iScope.withTransaction(new Scope.IWithTransaction() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda0
            @Override // io.sentry.Scope.IWithTransaction
            public final void accept(ITransaction iTransaction2) {
                ActivityLifecycleIntegration.lambda$clearScope$4(ITransaction.this, iScope, iTransaction2);
            }
        });
    }

    static /* synthetic */ void lambda$clearScope$4(ITransaction iTransaction, IScope iScope, ITransaction iTransaction2) {
        if (iTransaction2 == iTransaction) {
            iScope.clearTransaction();
        }
    }

    private boolean isRunningTransactionOrTrace(Activity activity) {
        return this.activitiesWithOngoingTransactions.containsKey(activity);
    }

    private void stopTracing(Activity activity, boolean z) {
        if (this.performanceEnabled && z) {
            finishTransaction(this.activitiesWithOngoingTransactions.get(activity), null, null);
        }
    }

    private void finishTransaction(final ITransaction iTransaction, ISpan iSpan, ISpan iSpan2) {
        if (iTransaction == null || iTransaction.isFinished()) {
            return;
        }
        finishSpan(iSpan, SpanStatus.DEADLINE_EXCEEDED);
        m1759xd0749c28(iSpan2, iSpan);
        cancelTtfdAutoClose();
        SpanStatus status = iTransaction.getStatus();
        if (status == null) {
            status = SpanStatus.OK;
        }
        iTransaction.finish(status);
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda2
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    ActivityLifecycleIntegration.this.m1754x44f2e05d(iTransaction, iScope);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        SentryDate currentSentryDateTime;
        ActivityLifecycleSpanHelper activityLifecycleSpanHelper = new ActivityLifecycleSpanHelper(activity.getClass().getName());
        this.activitySpanHelpers.put(activity, activityLifecycleSpanHelper);
        if (this.firstActivityCreated) {
            return;
        }
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            currentSentryDateTime = iScopes.getOptions().getDateProvider().now();
        } else {
            currentSentryDateTime = AndroidDateUtils.getCurrentSentryDateTime();
        }
        this.lastPausedTime = currentSentryDateTime;
        activityLifecycleSpanHelper.setOnCreateStartTimestamp(currentSentryDateTime);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        FullyDisplayedReporter fullyDisplayedReporter;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.isAllActivityCallbacksAvailable) {
            onActivityPreCreated(activity, bundle);
        }
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (this.scopes != null && (sentryAndroidOptions = this.options) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                final String className = ClassUtil.getClassName(activity);
                this.scopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda10
                    @Override // io.sentry.ScopeCallback
                    public final void run(IScope iScope) {
                        iScope.setScreen(className);
                    }
                });
            }
            startTracing(activity);
            final ISpan iSpan = this.ttidSpanMap.get(activity);
            final ISpan iSpan2 = this.ttfdSpanMap.get(activity);
            this.firstActivityCreated = true;
            if (this.performanceEnabled && iSpan != null && iSpan2 != null && (fullyDisplayedReporter = this.fullyDisplayedReporter) != null) {
                fullyDisplayedReporter.registerFullyDrawnListener(new FullyDisplayedReporter.FullyDisplayedReporterListener() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda11
                    @Override // io.sentry.FullyDisplayedReporter.FullyDisplayedReporterListener
                    public final void onFullyDrawn() {
                        ActivityLifecycleIntegration.this.m1755xcabdace(iSpan, iSpan2);
                    }
                });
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        ActivityLifecycleSpanHelper activityLifecycleSpanHelper = this.activitySpanHelpers.get(activity);
        if (activityLifecycleSpanHelper != null) {
            activityLifecycleSpanHelper.createAndStopOnCreateSpan(getAppStartParent(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        SentryDate currentSentryDateTime;
        ActivityLifecycleSpanHelper activityLifecycleSpanHelper = this.activitySpanHelpers.get(activity);
        if (activityLifecycleSpanHelper != null) {
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                currentSentryDateTime = sentryAndroidOptions.getDateProvider().now();
            } else {
                currentSentryDateTime = AndroidDateUtils.getCurrentSentryDateTime();
            }
            activityLifecycleSpanHelper.setOnStartStartTimestamp(currentSentryDateTime);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (!this.isAllActivityCallbacksAvailable) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.performanceEnabled) {
                this.activityFramesTracker.addActivity(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        ActivityLifecycleSpanHelper activityLifecycleSpanHelper = this.activitySpanHelpers.get(activity);
        if (activityLifecycleSpanHelper != null) {
            activityLifecycleSpanHelper.createAndStopOnStartSpan(getAppStartParent(activity));
            activityLifecycleSpanHelper.saveSpanToAppStartMetrics();
        }
        finishAppStartSpan();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (!this.isAllActivityCallbacksAvailable) {
                onActivityPostStarted(activity);
            }
            if (this.performanceEnabled) {
                final ISpan iSpan = this.ttidSpanMap.get(activity);
                final ISpan iSpan2 = this.ttfdSpanMap.get(activity);
                if (activity.getWindow() != null) {
                    FirstDrawDoneListener.registerForNextDraw(activity, new Runnable() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda12
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityLifecycleIntegration.this.m1756x1e0461fe(iSpan2, iSpan);
                        }
                    }, this.buildInfoProvider);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityLifecycleIntegration.this.m1757xab3f137f(iSpan2, iSpan);
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        SentryDate currentSentryDateTime;
        this.firstActivityCreated = true;
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            currentSentryDateTime = iScopes.getOptions().getDateProvider().now();
        } else {
            currentSentryDateTime = AndroidDateUtils.getCurrentSentryDateTime();
        }
        this.lastPausedTime = currentSentryDateTime;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (!this.isAllActivityCallbacksAvailable) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            ActivityLifecycleSpanHelper remove = this.activitySpanHelpers.remove(activity);
            if (remove != null) {
                remove.clear();
            }
            if (this.performanceEnabled) {
                finishSpan(this.appStartSpan, SpanStatus.CANCELLED);
                ITransaction iTransaction = this.appStartTransaction;
                if (iTransaction != null && !iTransaction.isFinished()) {
                    this.appStartTransaction.finish(SpanStatus.CANCELLED);
                }
                ISpan iSpan = this.ttidSpanMap.get(activity);
                ISpan iSpan2 = this.ttfdSpanMap.get(activity);
                finishSpan(iSpan, SpanStatus.DEADLINE_EXCEEDED);
                m1759xd0749c28(iSpan2, iSpan);
                cancelTtfdAutoClose();
                stopTracing(activity, true);
                this.appStartSpan = null;
                this.appStartTransaction = null;
                this.ttidSpanMap.remove(activity);
                this.ttfdSpanMap.remove(activity);
            }
            this.activitiesWithOngoingTransactions.remove(activity);
            if (this.activitiesWithOngoingTransactions.isEmpty() && !activity.isChangingConfigurations()) {
                clear();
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

    private void clear() {
        this.firstActivityCreated = false;
        this.lastPausedTime = new SentryNanotimeDate(0L, 0L);
        this.activitySpanHelpers.clear();
    }

    private void finishSpan(ISpan iSpan) {
        if (iSpan == null || iSpan.isFinished()) {
            return;
        }
        iSpan.finish();
    }

    private void finishSpan(ISpan iSpan, SentryDate sentryDate) {
        finishSpan(iSpan, sentryDate, null);
    }

    private void finishSpan(ISpan iSpan, SentryDate sentryDate, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.isFinished()) {
            return;
        }
        if (spanStatus == null) {
            spanStatus = iSpan.getStatus() != null ? iSpan.getStatus() : SpanStatus.OK;
        }
        iSpan.finish(spanStatus, sentryDate);
    }

    private void finishSpan(ISpan iSpan, SpanStatus spanStatus) {
        if (iSpan == null || iSpan.isFinished()) {
            return;
        }
        iSpan.finish(spanStatus);
    }

    private void cancelTtfdAutoClose() {
        Future<?> future = this.ttfdAutoCloseFuture;
        if (future != null) {
            future.cancel(false);
            this.ttfdAutoCloseFuture = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onFirstFrameDrawn, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m1757xab3f137f(ISpan iSpan, ISpan iSpan2) {
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        TimeSpan appStartTimeSpan = appStartMetrics.getAppStartTimeSpan();
        TimeSpan sdkInitTimeSpan = appStartMetrics.getSdkInitTimeSpan();
        SentryAndroidOptions sentryAndroidOptions = this.options;
        SentryDate now = sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().now() : null;
        if (appStartTimeSpan.hasStarted() && appStartTimeSpan.hasNotStopped()) {
            stopTimeSpanAtDate(appStartTimeSpan, now);
        }
        if (sdkInitTimeSpan.hasStarted() && sdkInitTimeSpan.hasNotStopped()) {
            stopTimeSpanAtDate(sdkInitTimeSpan, now);
        }
        finishAppStartSpan(now);
        ISentryLifecycleToken acquire = this.fullyDisplayedLock.acquire();
        try {
            if (this.options != null && iSpan2 != null && now != null) {
                long millis = TimeUnit.NANOSECONDS.toMillis(now.diff(iSpan2.getStartDate()));
                iSpan2.setMeasurement(MeasurementValue.KEY_TIME_TO_INITIAL_DISPLAY, Long.valueOf(millis), MeasurementUnit.Duration.MILLISECOND);
                if (iSpan != null && this.fullyDisplayedCalled) {
                    this.fullyDisplayedCalled = false;
                    iSpan2.setMeasurement(MeasurementValue.KEY_TIME_TO_FULL_DISPLAY, Long.valueOf(millis), MeasurementUnit.Duration.MILLISECOND);
                    iSpan.setMeasurement(MeasurementValue.KEY_TIME_TO_FULL_DISPLAY, Long.valueOf(millis), MeasurementUnit.Duration.MILLISECOND);
                    finishSpan(iSpan, now);
                }
                finishSpan(iSpan2, now);
            } else {
                finishSpan(iSpan2);
                if (this.fullyDisplayedCalled) {
                    finishSpan(iSpan);
                }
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

    private void stopTimeSpanAtDate(TimeSpan timeSpan, SentryDate sentryDate) {
        SentryDate startTimestamp = timeSpan.getStartTimestamp();
        if (sentryDate != null && startTimestamp != null) {
            timeSpan.setStoppedAt(timeSpan.getStartUptimeMs() + TimeUnit.NANOSECONDS.toMillis(sentryDate.diff(startTimestamp)));
        } else {
            timeSpan.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onFullFrameDrawn, reason: merged with bridge method [inline-methods] */
    public void m1755xcabdace(ISpan iSpan, ISpan iSpan2) {
        cancelTtfdAutoClose();
        ISentryLifecycleToken acquire = this.fullyDisplayedLock.acquire();
        try {
            if (!iSpan.isFinished()) {
                this.fullyDisplayedCalled = true;
                if (acquire != null) {
                    acquire.close();
                    return;
                }
                return;
            }
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                SentryDate now = sentryAndroidOptions.getDateProvider().now();
                iSpan2.setMeasurement(MeasurementValue.KEY_TIME_TO_FULL_DISPLAY, Long.valueOf(TimeUnit.NANOSECONDS.toMillis(now.diff(iSpan2.getStartDate()))), MeasurementUnit.Duration.MILLISECOND);
                finishSpan(iSpan2, now);
            } else {
                finishSpan(iSpan2);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: finishExceededTtfdSpan, reason: merged with bridge method [inline-methods] */
    public void m1759xd0749c28(ISpan iSpan, ISpan iSpan2) {
        if (iSpan == null || iSpan.isFinished()) {
            return;
        }
        iSpan.setDescription(getExceededTtfdDesc(iSpan));
        SentryDate finishDate = iSpan2 != null ? iSpan2.getFinishDate() : null;
        if (finishDate == null) {
            finishDate = iSpan.getStartDate();
        }
        finishSpan(iSpan, finishDate, SpanStatus.DEADLINE_EXCEEDED);
    }

    WeakHashMap<Activity, ITransaction> getActivitiesWithOngoingTransactions() {
        return this.activitiesWithOngoingTransactions;
    }

    WeakHashMap<Activity, ActivityLifecycleSpanHelper> getActivitySpanHelpers() {
        return this.activitySpanHelpers;
    }

    void setFirstActivityCreated(boolean z) {
        this.firstActivityCreated = z;
    }

    ActivityFramesTracker getActivityFramesTracker() {
        return this.activityFramesTracker;
    }

    ISpan getAppStartSpan() {
        return this.appStartSpan;
    }

    WeakHashMap<Activity, ISpan> getTtidSpanMap() {
        return this.ttidSpanMap;
    }

    WeakHashMap<Activity, ISpan> getTtfdSpanMap() {
        return this.ttfdSpanMap;
    }

    private String getTtidDesc(String str) {
        return str + " initial display";
    }

    private String getTtfdDesc(String str) {
        return str + " full display";
    }

    private String getExceededTtfdDesc(ISpan iSpan) {
        String description = iSpan.getDescription();
        return (description == null || !description.endsWith(" - Deadline Exceeded")) ? iSpan.getDescription() + " - Deadline Exceeded" : description;
    }

    private String getAppStartDesc(boolean z) {
        if (z) {
            return "Cold Start";
        }
        return "Warm Start";
    }

    private ISpan getAppStartParent(Activity activity) {
        ITransaction iTransaction = this.appStartTransaction;
        if (iTransaction != null) {
            return iTransaction;
        }
        ISpan iSpan = this.appStartSpan;
        return iSpan != null ? iSpan : this.activitiesWithOngoingTransactions.get(activity);
    }

    private String getAppStartOp(boolean z) {
        if (z) {
            return APP_START_COLD;
        }
        return APP_START_WARM;
    }

    private void finishAppStartSpan() {
        finishAppStartSpan(null);
    }

    private void finishAppStartSpan(SentryDate sentryDate) {
        if (sentryDate == null) {
            sentryDate = AppStartMetrics.getInstance().getAppStartTimeSpanWithFallback(this.options).getProjectedStopTimestamp();
        }
        if (!this.performanceEnabled || sentryDate == null) {
            return;
        }
        finishSpan(this.appStartSpan, sentryDate);
        ITransaction iTransaction = this.appStartTransaction;
        if (iTransaction != null && !iTransaction.isFinished()) {
            this.appStartTransaction.finish(SpanStatus.OK, sentryDate);
        }
        AppStartMetrics.getInstance().getAppStartExtension().finishTransaction(sentryDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHeadlessAppStart() {
        if (this.scopes == null || this.options == null || !this.performanceEnabled) {
            return;
        }
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        appStartMetrics.setAppStartSamplingDecision(null);
        TimeSpan appStartTimeSpanForHeadless = appStartMetrics.getAppStartTimeSpanForHeadless();
        if (appStartTimeSpanForHeadless.hasStarted() && appStartTimeSpanForHeadless.hasStopped()) {
            SentryDate startTimestamp = appStartTimeSpanForHeadless.getStartTimestamp();
            SentryDate projectedStopTimestamp = appStartTimeSpanForHeadless.getProjectedStopTimestamp();
            if (startTimestamp == null || projectedStopTimestamp == null) {
                return;
            }
            appStartMetrics.setAppStartEndTime(projectedStopTimestamp);
            AppStartExtension appStartExtension = appStartMetrics.getAppStartExtension();
            if (appStartExtension.isActive()) {
                appStartExtension.finishTransaction(projectedStopTimestamp);
            } else if (appStartMetrics.shouldSendStartMeasurements(true)) {
                createStandaloneAppStartTransaction(startTimestamp, null, false).finish(SpanStatus.OK, projectedStopTimestamp);
            }
        }
    }

    private ITransaction createStandaloneAppStartTransaction(SentryDate sentryDate, TracesSamplingDecision tracesSamplingDecision, boolean z) {
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.setBindToScope(false);
        transactionOptions.setStartTimestamp(sentryDate);
        transactionOptions.setOrigin(APP_START_TRACE_ORIGIN);
        transactionOptions.setAppStartTransaction(tracesSamplingDecision != null);
        if (z) {
            transactionOptions.setWaitForChildren(true);
            long deadlineTimeout = this.options.getDeadlineTimeout();
            transactionOptions.setDeadlineTimeout(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
            transactionOptions.setTransactionFinishedCallback(new TransactionFinishedCallback() { // from class: io.sentry.android.core.ActivityLifecycleIntegration$$ExternalSyntheticLambda9
                @Override // io.sentry.TransactionFinishedCallback
                public final void execute(ITransaction iTransaction) {
                    AppStartMetrics.getInstance().setAppStartEndTime(iTransaction.getFinishDate());
                }
            });
        }
        ITransaction startTransaction = this.scopes.startTransaction(new TransactionContext(STANDALONE_APP_START_NAME, TransactionNameSource.COMPONENT, STANDALONE_APP_START_OP, tracesSamplingDecision), transactionOptions);
        String appStartReason = appStartMetrics.getAppStartReason();
        if (appStartReason != null) {
            startTransaction.setData(APP_START_REASON_DATA, appStartReason);
        }
        appStartMetrics.setAppStartTraceId(startTransaction.getSpanContext().getTraceId());
        appStartMetrics.setAppStartSentryTraceHeader(startTransaction.toSentryTrace().getValue());
        BaggageHeader baggageHeader = startTransaction.toBaggageHeader(null);
        appStartMetrics.setAppStartBaggageHeader(baggageHeader != null ? baggageHeader.getValue() : null);
        return startTransaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AppStartExtension.ExtendedAppStart onExtendAppStartRequested() {
        SentryAndroidOptions sentryAndroidOptions;
        TimeSpan sdkInitTimeSpan;
        if (this.scopes == null || (sentryAndroidOptions = this.options) == null || !this.performanceEnabled || !sentryAndroidOptions.isEnableStandaloneAppStartTracing()) {
            return null;
        }
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        if (appStartMetrics.getAppStartTimeSpan().hasStarted()) {
            sdkInitTimeSpan = appStartMetrics.getAppStartTimeSpan();
        } else {
            sdkInitTimeSpan = appStartMetrics.getSdkInitTimeSpan();
        }
        SentryDate startTimestamp = sdkInitTimeSpan.getStartTimestamp();
        if (startTimestamp == null) {
            return null;
        }
        TracesSamplingDecision appStartSamplingDecision = appStartMetrics.getAppStartSamplingDecision();
        appStartMetrics.setAppStartSamplingDecision(null);
        ITransaction createStandaloneAppStartTransaction = createStandaloneAppStartTransaction(startTimestamp, appStartSamplingDecision, true);
        SpanOptions spanOptions = new SpanOptions();
        setSpanOrigin(spanOptions);
        return new AppStartExtension.ExtendedAppStart(createStandaloneAppStartTransaction, createStandaloneAppStartTransaction.startChild(APP_START_EXTENDED_OP, APP_START_EXTENDED_DESC, AndroidDateUtils.getCurrentSentryDateTime(), Instrumenter.SENTRY, spanOptions));
    }
}
