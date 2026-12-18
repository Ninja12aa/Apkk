package com.dynatrace.agent.di;

import com.dynatrace.agent.metrics.SecondGenMetricsProvider;

/* compiled from: SecondGenServiceLocator.kt */
/* loaded from: classes.dex */
public interface SecondGenServiceLocator {
    SecondGenMetricsProvider locateMetricsProvider();

    SelfMonitoringComponent locateSelfMonitoring();

    SessionInformationProvider locateSessionInformationProvider();
}
