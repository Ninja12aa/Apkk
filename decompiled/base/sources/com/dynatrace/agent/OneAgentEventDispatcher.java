package com.dynatrace.agent;

import com.dynatrace.agent.api.EventModifier;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.EventFlowGovernor;
import com.dynatrace.agent.events.EventThrottler;
import com.dynatrace.agent.events.enrichment.AttributeAggregator;
import com.dynatrace.agent.events.enrichment.EnrichmentContext;
import com.dynatrace.agent.events.enrichment.EnrichmentPipelineKt;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.events.enrichment.ProtectedAttributesSupplier;
import com.dynatrace.agent.events.enrichment.SessionInformationSupplier;
import com.dynatrace.agent.events.enrichment.TimeMetrics;
import com.dynatrace.agent.events.enrichment.TimeMetricsSupplierKt;
import com.dynatrace.agent.events.enrichment.ViewContextSupplier;
import com.dynatrace.agent.events.enrichment.sanitation.EventSizeSanitizerKt;
import com.dynatrace.agent.events.enrichment.sanitation.SanitationContext;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.db.EventRecord;
import com.dynatrace.agent.storage.memory.DynamicConfigDataSource;
import com.dynatrace.agent.storage.preference.MetricsData;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.agent.view.ViewContext;
import com.dynatrace.agent.view.ViewSummarizer;
import com.dynatrace.android.agent.util.Utility;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentEventDispatcher implements RumEventDispatcher {
    private final CoroutineScope coroutineScope;
    private final DynamicConfigDataSource dynamicConfigDataSource;
    private final EventDatabaseDataSource eventDatabase;
    private final EventFlowGovernor eventFlowGovernor;
    private final EventThrottler eventThrottler;
    private final MetricsRepository metricsRepository;
    private final ConcurrentLinkedQueue modifiers;
    private final OneAgentConfiguration oneAgentConfiguration;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;
    private final ViewSummarizer viewSummarizer;

    public OneAgentEventDispatcher(OneAgentConfiguration oneAgentConfiguration, TimeProvider timeProvider, EventDatabaseDataSource eventDatabase, MetricsRepository metricsRepository, CoroutineScope coroutineScope, ViewSummarizer viewSummarizer, ServerConfigurationDataSource serverConfigurationDataSource, DynamicConfigDataSource dynamicConfigDataSource, EventThrottler eventThrottler, EventFlowGovernor eventFlowGovernor, SessionInformationProvider sessionInformationProvider) {
        Intrinsics.checkNotNullParameter(oneAgentConfiguration, "oneAgentConfiguration");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(eventDatabase, "eventDatabase");
        Intrinsics.checkNotNullParameter(metricsRepository, "metricsRepository");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(viewSummarizer, "viewSummarizer");
        Intrinsics.checkNotNullParameter(serverConfigurationDataSource, "serverConfigurationDataSource");
        Intrinsics.checkNotNullParameter(dynamicConfigDataSource, "dynamicConfigDataSource");
        Intrinsics.checkNotNullParameter(eventThrottler, "eventThrottler");
        Intrinsics.checkNotNullParameter(eventFlowGovernor, "eventFlowGovernor");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        this.oneAgentConfiguration = oneAgentConfiguration;
        this.timeProvider = timeProvider;
        this.eventDatabase = eventDatabase;
        this.metricsRepository = metricsRepository;
        this.coroutineScope = coroutineScope;
        this.viewSummarizer = viewSummarizer;
        this.serverConfigurationDataSource = serverConfigurationDataSource;
        this.dynamicConfigDataSource = dynamicConfigDataSource;
        this.eventThrottler = eventThrottler;
        this.eventFlowGovernor = eventFlowGovernor;
        this.sessionInformationProvider = sessionInformationProvider;
        this.modifiers = new ConcurrentLinkedQueue();
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public boolean addEventModifier(EventModifier eventModifier) {
        Intrinsics.checkNotNullParameter(eventModifier, "eventModifier");
        Utility.devLog("dtxDispatchingEvents", "add event modifier: " + eventModifier);
        return this.modifiers.add(eventModifier);
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public boolean removeEventModifier(EventModifier eventModifier) {
        Intrinsics.checkNotNullParameter(eventModifier, "eventModifier");
        Utility.devLog("dtxDispatchingEvents", "remove event modifier: " + eventModifier);
        return this.modifiers.remove(eventModifier);
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchSessionPropertiesWithRestrictions(JSONObject customProperties, final JSONObject agentProperties, SessionInformationMetrics sessionInformationMetrics) {
        Intrinsics.checkNotNullParameter(customProperties, "customProperties");
        Intrinsics.checkNotNullParameter(agentProperties, "agentProperties");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        dispatchEventWithStrategy(customProperties, sessionInformationMetrics, OneAgentEventDispatcher$dispatchSessionPropertiesWithRestrictions$1.INSTANCE, new Function1() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit dispatchSessionPropertiesWithRestrictions$lambda$0;
                dispatchSessionPropertiesWithRestrictions$lambda$0 = OneAgentEventDispatcher.dispatchSessionPropertiesWithRestrictions$lambda$0(agentProperties, (JSONObject) obj);
                return dispatchSessionPropertiesWithRestrictions$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchSessionPropertiesWithRestrictions$lambda$0(JSONObject jSONObject, JSONObject sanitizedJson) {
        Intrinsics.checkNotNullParameter(sanitizedJson, "sanitizedJson");
        sanitizedJson.put("characteristics.has_session_properties", true);
        JsonObjectExtensionsKt.putAllAttributesOf$default(sanitizedJson, jSONObject, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEventWithRestrictions(JSONObject jsonObject, SessionInformationMetrics sessionInformationMetrics) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        dispatchEventWithStrategy(jsonObject, sessionInformationMetrics, OneAgentEventDispatcher$dispatchEventWithRestrictions$1.INSTANCE, new Function1() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit dispatchEventWithRestrictions$lambda$1;
                dispatchEventWithRestrictions$lambda$1 = OneAgentEventDispatcher.dispatchEventWithRestrictions$lambda$1((JSONObject) obj);
                return dispatchEventWithRestrictions$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchEventWithRestrictions$lambda$1(JSONObject sanitizedJson) {
        Intrinsics.checkNotNullParameter(sanitizedJson, "sanitizedJson");
        if (JsonObjectExtensionsKt.hasKeyIn(sanitizedJson, "event_properties.")) {
            sanitizedJson.put("characteristics.has_event_properties", true);
        }
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEventWithRestrictions(JSONObject jsonObject, final JSONObject agentJson, SessionInformationMetrics sessionInformationMetrics) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(agentJson, "agentJson");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        dispatchEventWithStrategy(jsonObject, sessionInformationMetrics, OneAgentEventDispatcher$dispatchEventWithRestrictions$3.INSTANCE, new Function1() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit dispatchEventWithRestrictions$lambda$2;
                dispatchEventWithRestrictions$lambda$2 = OneAgentEventDispatcher.dispatchEventWithRestrictions$lambda$2(agentJson, (JSONObject) obj);
                return dispatchEventWithRestrictions$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchEventWithRestrictions$lambda$2(JSONObject jSONObject, JSONObject sanitizedJson) {
        Intrinsics.checkNotNullParameter(sanitizedJson, "sanitizedJson");
        if (JsonObjectExtensionsKt.hasKeyIn(sanitizedJson, "event_properties.")) {
            sanitizedJson.put("characteristics.has_event_properties", true);
        }
        JsonObjectExtensionsKt.putAllAttributesOf$default(sanitizedJson, jSONObject, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEvent(JSONObject jsonObject, long j, long j2, SessionInformationMetrics sessionInformationMetrics, boolean z) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        if (Intrinsics.areEqual(sessionInformationMetrics, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxDispatchingEvents", "session is null, discarding event");
            return;
        }
        jsonObject.put("start_time", j);
        jsonObject.put("duration", j2);
        if (z) {
            jsonObject.put("characteristics.is_api_reported", true);
        } else {
            jsonObject.remove("characteristics.is_api_reported");
        }
        this.eventFlowGovernor.enqueue(new OneAgentEventDispatcher$dispatchEvent$1(this, jsonObject, j, sessionInformationMetrics, null));
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEvent(JSONObject jsonObject, long j, long j2, SessionInformationMetrics sessionInformationMetrics, EnrichmentContext enrichmentContext) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        jsonObject.put("start_time", j);
        jsonObject.put("duration", j2);
        this.eventFlowGovernor.enqueue(new OneAgentEventDispatcher$dispatchEvent$2(this, jsonObject, j, sessionInformationMetrics, enrichmentContext, null));
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEvent(JSONObject jsonObject, SessionInformationMetrics sessionInformationMetrics) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        if (Intrinsics.areEqual(sessionInformationMetrics, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxDispatchingEvents", "session is null, discarding event");
            return;
        }
        Object opt = jsonObject.opt("start_time");
        Object opt2 = jsonObject.opt("duration");
        if (!(opt instanceof Long) && !(opt instanceof Integer)) {
            Utility.devLog("dtxDispatchingEvents", "The given JSON event must have a valid start_time! json: " + jsonObject);
            return;
        }
        if (!(opt2 instanceof Long) && !(opt2 instanceof Integer)) {
            Utility.devLog("dtxDispatchingEvents", "The given JSON event must have a valid duration! json: " + jsonObject);
            return;
        }
        this.eventFlowGovernor.enqueue(new OneAgentEventDispatcher$dispatchEvent$3(this, jsonObject, opt, sessionInformationMetrics, null));
    }

    @Override // com.dynatrace.agent.RumEventDispatcher
    public void dispatchEvent(JSONObject jsonObject, long j, SessionInformationMetrics sessionInformationMetrics, MetricsData metricsData) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        Intrinsics.checkNotNullParameter(metricsData, "metricsData");
        if (Intrinsics.areEqual(sessionInformationMetrics, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxDispatchingEvents", "session is null, discarding event");
            return;
        }
        jsonObject.put("start_time", j);
        jsonObject.put("duration", 0);
        jsonObject.remove("characteristics.is_api_reported");
        this.eventFlowGovernor.enqueue(new OneAgentEventDispatcher$dispatchEvent$4(this, jsonObject, j, sessionInformationMetrics, metricsData, null));
    }

    private final void dispatchEventWithStrategy(JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics, Function1 function1, Function1 function12) {
        if (Intrinsics.areEqual(sessionInformationMetrics, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxDispatchingEvents", "session is null, discarding event");
            return;
        }
        TimeMetrics timeMetrics = new TimeMetrics(this.timeProvider.millisSinceEpoch(), Duration.Companion.m492getZEROUwyO8pc(), null);
        SanitationContext sanitationContext = (SanitationContext) function1.invoke(jSONObject);
        function12.invoke(sanitationContext.getSanitizedJson());
        if (TimeMetricsSupplierKt.hasInvalidNumber(sanitationContext.getSanitizedJson(), "duration")) {
            sanitationContext.getSanitizedJson().put("duration", 0L);
            sanitationContext.getSanitizedJson().put("dt.support.api.has_dropped_properties", true);
        }
        long startTime = timeMetrics.getStartTime();
        JSONObject sanitizedJson = sanitationContext.getSanitizedJson();
        if (sanitizedJson.has("duration")) {
            sanitizedJson.put("start_time", startTime - sanitizedJson.getLong("duration"));
        }
        if (TimeMetricsSupplierKt.hasInvalidNumber(sanitationContext.getSanitizedJson(), "start_time")) {
            Utility.devLog("dtxDispatchingEvents", "event is dropped because 'start_time' has invalid type or value");
        } else {
            this.eventFlowGovernor.enqueue(new OneAgentEventDispatcher$dispatchEventWithStrategy$3(this, sanitationContext, startTime, timeMetrics, sessionInformationMetrics, null));
        }
    }

    public static /* synthetic */ void dispatchInternalEvent$com_dynatrace_agent_release$default(OneAgentEventDispatcher oneAgentEventDispatcher, JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionInformationMetrics = null;
        }
        oneAgentEventDispatcher.dispatchInternalEvent$com_dynatrace_agent_release(jSONObject, sessionInformationMetrics);
    }

    public final void dispatchInternalEvent$com_dynatrace_agent_release(JSONObject verifiedJsonObject, SessionInformationMetrics sessionInformationMetrics) {
        Intrinsics.checkNotNullParameter(verifiedJsonObject, "verifiedJsonObject");
        if (sessionInformationMetrics == null) {
            sessionInformationMetrics = this.sessionInformationProvider.collectSessionInfo();
        }
        if (Intrinsics.areEqual(sessionInformationMetrics, SessionInformationMetrics.NO_SESSION)) {
            Utility.devLog("dtxDispatchingEvents", "session is null, discarding event");
        } else {
            dispatchInternalEvent$default(this, verifiedJsonObject, verifiedJsonObject.getLong("start_time"), CollectionsKt.emptyList(), CollectionsKt.listOf(new SessionInformationSupplier(sessionInformationMetrics)), null, null, 48, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void dispatchInternalEvent$default(final OneAgentEventDispatcher oneAgentEventDispatcher, JSONObject jSONObject, long j, List list, List list2, Function0 function0, EnrichmentContext enrichmentContext, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List dispatchInternalEvent$lambda$8;
                    dispatchInternalEvent$lambda$8 = OneAgentEventDispatcher.dispatchInternalEvent$lambda$8(OneAgentEventDispatcher.this);
                    return dispatchInternalEvent$lambda$8;
                }
            };
        }
        oneAgentEventDispatcher.dispatchInternalEvent(jSONObject, j, list, list2, function0, (i & 32) != 0 ? null : enrichmentContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dispatchInternalEvent$lambda$8(OneAgentEventDispatcher oneAgentEventDispatcher) {
        return EnrichmentPipelineKt.collectCachedMetricsSuppliers(oneAgentEventDispatcher.metricsRepository.getCachedMetrics());
    }

    private final void dispatchInternalEvent(JSONObject jSONObject, final long j, List list, List list2, Function0 function0, EnrichmentContext enrichmentContext) {
        ServerConfigurationV4 serverConfiguration = this.serverConfigurationDataSource.getServerConfiguration();
        AgentState agentState = this.dynamicConfigDataSource.getAgentState();
        if (serverConfiguration.getCapture() && (agentState instanceof AgentState.Enabled) && !((AgentState.Enabled) agentState).getOnlyHighPriorityEvents()) {
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.addAll((Collection) function0.invoke());
            createListBuilder.addAll(list);
            ViewContext obtainViewContext = this.viewSummarizer.obtainViewContext();
            if (obtainViewContext != null) {
                createListBuilder.add(new ViewContextSupplier(obtainViewContext));
            }
            AttributeAggregator attributeAggregator = new AttributeAggregator(CollectionsKt.build(createListBuilder));
            List createListBuilder2 = CollectionsKt.createListBuilder();
            createListBuilder2.add(new ProtectedAttributesSupplier(this.oneAgentConfiguration.getApplicationId(), this.oneAgentConfiguration.getVersion()));
            createListBuilder2.addAll(list2);
            JSONObject enrichRumEvent = EnrichmentPipelineKt.enrichRumEvent(jSONObject, attributeAggregator, new AttributeAggregator(CollectionsKt.build(createListBuilder2)), this.modifiers, enrichmentContext);
            if (enrichRumEvent == null) {
                Utility.devLog("dtxDispatchingEvents", "event has been dropped during enrichment");
                return;
            } else if (!this.eventThrottler.acceptEvent(enrichRumEvent)) {
                Utility.devLog("dtxDispatchingEvents", "event is dropped by throttling");
                return;
            } else {
                this.viewSummarizer.incorporateEvent(enrichRumEvent);
                EventSizeSanitizerKt.performSizeSanitation(enrichRumEvent, serverConfiguration, new Function2() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit dispatchInternalEvent$lambda$12;
                        dispatchInternalEvent$lambda$12 = OneAgentEventDispatcher.dispatchInternalEvent$lambda$12(OneAgentEventDispatcher.this, j, ((Integer) obj).intValue(), (String) obj2);
                        return dispatchInternalEvent$lambda$12;
                    }
                });
                return;
            }
        }
        Utility.devLog("dtxDispatchingEvents", "event not dispatched because capture is off: " + serverConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchInternalEvent$lambda$12(OneAgentEventDispatcher oneAgentEventDispatcher, long j, int i, String sanitizedJsonString) {
        Intrinsics.checkNotNullParameter(sanitizedJsonString, "sanitizedJsonString");
        Utility.devLog("dtxDispatchingEvents", "event is accepted with size " + i + " bytes");
        oneAgentEventDispatcher.storeEvent(new EventRecord(0L, sanitizedJsonString, j, false, i, 1, null));
        return Unit.INSTANCE;
    }

    private final Job storeEvent(EventRecord eventRecord) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new OneAgentEventDispatcher$storeEvent$1(this, eventRecord, null), 3, null);
        return launch$default;
    }
}
