package com.dynatrace.agent.metrics.di;

import android.content.Context;
import com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl;
import com.dynatrace.agent.di.SecondGenServiceLocator;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.agent.metrics.OneAgentMetricsProvider;
import com.dynatrace.agent.storage.preference.MetricsDiskDataSource;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MetricsModule.kt */
/* loaded from: classes.dex */
public final class MetricsModule {
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final MetricsDiskDataSource metricsDataSource;
    private final SecondGenServiceLocator secondGenServiceLocator;

    public MetricsModule(Context context, SecondGenServiceLocator secondGenServiceLocator, MetricsDiskDataSource metricsDataSource, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secondGenServiceLocator, "secondGenServiceLocator");
        Intrinsics.checkNotNullParameter(metricsDataSource, "metricsDataSource");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.context = context;
        this.secondGenServiceLocator = secondGenServiceLocator;
        this.metricsDataSource = metricsDataSource;
        this.coroutineScope = coroutineScope;
    }

    public final MetricsRepository provideMetricsRepository$com_dynatrace_agent_release() {
        return new MetricsRepository(this.metricsDataSource, this.secondGenServiceLocator.locateSessionInformationProvider(), new OneAgentMetricsProvider(new NetworkConnectivityCheckerImpl(this.context, this.coroutineScope), this.context, null, 4, null), this.secondGenServiceLocator.locateMetricsProvider(), 0L, this.coroutineScope, 16, null);
    }
}
