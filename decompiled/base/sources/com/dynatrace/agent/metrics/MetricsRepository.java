package com.dynatrace.agent.metrics;

import android.location.Location;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.storage.preference.MetricsData;
import com.dynatrace.agent.storage.preference.MetricsDiskDataSource;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: MetricsRepository.kt */
/* loaded from: classes.dex */
public final class MetricsRepository {
    private static final Companion Companion = new Companion(null);
    private volatile MetricsData cachedMetrics;
    private final CoroutineScope coroutineScope;
    private final long interval;
    private Job job;
    private final MetricsDiskDataSource metricsDataSource;
    private volatile MetricsData metricsFromPreviousSession;
    private final OneAgentMetricsProvider oneAgentMetricsProvider;
    private final SecondGenMetricsProvider secondGenMetricsProvider;
    private final SessionInformationProvider sessionProvider;

    public /* synthetic */ MetricsRepository(MetricsDiskDataSource metricsDiskDataSource, SessionInformationProvider sessionInformationProvider, OneAgentMetricsProvider oneAgentMetricsProvider, SecondGenMetricsProvider secondGenMetricsProvider, long j, CoroutineScope coroutineScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(metricsDiskDataSource, sessionInformationProvider, oneAgentMetricsProvider, secondGenMetricsProvider, j, coroutineScope);
    }

    private MetricsRepository(MetricsDiskDataSource metricsDataSource, SessionInformationProvider sessionProvider, OneAgentMetricsProvider oneAgentMetricsProvider, SecondGenMetricsProvider secondGenMetricsProvider, long j, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(metricsDataSource, "metricsDataSource");
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        Intrinsics.checkNotNullParameter(oneAgentMetricsProvider, "oneAgentMetricsProvider");
        Intrinsics.checkNotNullParameter(secondGenMetricsProvider, "secondGenMetricsProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.metricsDataSource = metricsDataSource;
        this.sessionProvider = sessionProvider;
        this.oneAgentMetricsProvider = oneAgentMetricsProvider;
        this.secondGenMetricsProvider = secondGenMetricsProvider;
        this.interval = j;
        this.coroutineScope = coroutineScope;
        this.cachedMetrics = initializeMetrics();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MetricsRepository(MetricsDiskDataSource metricsDiskDataSource, SessionInformationProvider sessionInformationProvider, OneAgentMetricsProvider oneAgentMetricsProvider, SecondGenMetricsProvider secondGenMetricsProvider, long j, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(metricsDiskDataSource, sessionInformationProvider, oneAgentMetricsProvider, secondGenMetricsProvider, r7, coroutineScope, null);
        long j2;
        if ((i & 16) != 0) {
            Duration.Companion companion = Duration.Companion;
            j2 = DurationKt.toDuration(5, DurationUnit.SECONDS);
        } else {
            j2 = j;
        }
    }

    public final MetricsData getCachedMetrics() {
        return this.cachedMetrics;
    }

    public final MetricsData getMetricsFromPreviousSession() {
        return this.metricsFromPreviousSession;
    }

    /* compiled from: MetricsRepository.kt */
    /* renamed from: com.dynatrace.agent.metrics.MetricsRepository$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MetricsRepository metricsRepository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRepository metricsRepository2 = MetricsRepository.this;
                MetricsDiskDataSource metricsDiskDataSource = metricsRepository2.metricsDataSource;
                this.L$0 = metricsRepository2;
                this.label = 1;
                Object metrics = metricsDiskDataSource.getMetrics(this);
                if (metrics == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = metrics;
                metricsRepository = metricsRepository2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                metricsRepository = (MetricsRepository) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            metricsRepository.metricsFromPreviousSession = (MetricsData) obj;
            return Unit.INSTANCE;
        }
    }

    public final void runPeriodicMetricsUpdate$com_dynatrace_agent_release() {
        Job launch$default;
        stop$com_dynatrace_agent_release();
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new MetricsRepository$runPeriodicMetricsUpdate$1(this, null), 3, null);
        this.job = launch$default;
    }

    public final void updateScreenMetrics(OneAgentScreenMetrics oneAgentScreenMetrics) {
        this.cachedMetrics = MetricsData.copy$default(this.cachedMetrics, oneAgentScreenMetrics != null ? oneAgentScreenMetrics.getScreenWidth() : -1, oneAgentScreenMetrics != null ? oneAgentScreenMetrics.getScreenHeight() : -1, 0, 0, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 262140, null);
    }

    public final void updateLocationMetrics(Location location) {
        this.cachedMetrics = MetricsData.copy$default(this.cachedMetrics, 0, 0, 0, 0, location != null ? Double.valueOf(location.getLatitude()) : null, location != null ? Double.valueOf(location.getLongitude()) : null, null, null, false, null, null, null, null, null, null, null, false, false, 262095, null);
    }

    public final void stop$com_dynatrace_agent_release() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.job = null;
    }

    private final MetricsData initializeMetrics() {
        int deviceOrientation = this.oneAgentMetricsProvider.deviceOrientation();
        String manufacturer = this.oneAgentMetricsProvider.getManufacturer();
        String model = this.oneAgentMetricsProvider.getModel();
        boolean isDeviceRooted = this.oneAgentMetricsProvider.isDeviceRooted();
        String osVersion = this.oneAgentMetricsProvider.getOsVersion();
        String packageName = this.oneAgentMetricsProvider.packageName();
        String networkState = this.oneAgentMetricsProvider.networkState();
        return new MetricsData(0, 0, deviceOrientation, this.secondGenMetricsProvider.batteryLevel(), null, null, manufacturer, model, isDeviceRooted, null, osVersion, packageName, this.secondGenMetricsProvider.appVersion(), null, null, networkState, false, false, 221747, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateMetrics(Continuation continuation) {
        SessionInformationMetrics collectSessionInfo = this.sessionProvider.collectSessionInfo();
        if (Intrinsics.areEqual(collectSessionInfo, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxStorage", "cannot update metrics without a session");
            return Unit.INSTANCE;
        }
        this.cachedMetrics = MetricsData.copy$default(this.cachedMetrics, 0, 0, this.oneAgentMetricsProvider.deviceOrientation(), this.secondGenMetricsProvider.batteryLevel(), null, null, null, null, false, null, null, null, null, collectSessionInfo.getInstanceId(), collectSessionInfo.getSessionId(), this.oneAgentMetricsProvider.networkState(), collectSessionInfo.getCrashReporting(), collectSessionInfo.getSessionActive(), 8179, null);
        Utility.devLog("dtxStorage", "updated and stored metrics");
        Object metrics = this.metricsDataSource.setMetrics(this.cachedMetrics, continuation);
        return metrics == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? metrics : Unit.INSTANCE;
    }

    /* compiled from: MetricsRepository.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
