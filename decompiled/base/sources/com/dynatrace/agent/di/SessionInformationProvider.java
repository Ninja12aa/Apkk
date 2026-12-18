package com.dynatrace.agent.di;

import com.dynatrace.agent.metrics.SessionInformationMetrics;

/* compiled from: SessionInformationProvider.kt */
/* loaded from: classes.dex */
public interface SessionInformationProvider {
    SessionInformationMetrics collectSessionInfo();
}
