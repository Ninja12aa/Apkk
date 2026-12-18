package com.dynatrace.agent;

import com.dynatrace.agent.api.EventModifier;
import com.dynatrace.agent.events.enrichment.EnrichmentContext;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.preference.MetricsData;
import org.json.JSONObject;

/* compiled from: RumEventDispatcher.kt */
/* loaded from: classes.dex */
public interface RumEventDispatcher {

    /* compiled from: RumEventDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
    }

    boolean addEventModifier(EventModifier eventModifier);

    void dispatchEvent(JSONObject jSONObject, long j, long j2, SessionInformationMetrics sessionInformationMetrics, EnrichmentContext enrichmentContext);

    void dispatchEvent(JSONObject jSONObject, long j, long j2, SessionInformationMetrics sessionInformationMetrics, boolean z);

    void dispatchEvent(JSONObject jSONObject, long j, SessionInformationMetrics sessionInformationMetrics, MetricsData metricsData);

    void dispatchEvent(JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics);

    void dispatchEventWithRestrictions(JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics);

    void dispatchEventWithRestrictions(JSONObject jSONObject, JSONObject jSONObject2, SessionInformationMetrics sessionInformationMetrics);

    void dispatchSessionPropertiesWithRestrictions(JSONObject jSONObject, JSONObject jSONObject2, SessionInformationMetrics sessionInformationMetrics);

    boolean removeEventModifier(EventModifier eventModifier);
}
