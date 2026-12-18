package com.dynatrace.agent;

import com.dynatrace.agent.api.EventData;
import com.dynatrace.agent.api.ExceptionEventData;
import com.dynatrace.agent.api.HttpRequestEventData;
import com.dynatrace.agent.api.InternalAccess;
import com.dynatrace.agent.api.OkHttpEventModifier;
import com.dynatrace.agent.api.SessionPropertyEventData;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.EventContent;
import com.dynatrace.agent.events.enrichment.OkHttpModifierRegistry;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.view.ViewContextManager;
import com.dynatrace.agent.view.ViewContextManagerApi;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: OneAgentFacade.kt */
/* loaded from: classes.dex */
public final class OneAgentFacade implements ViewContextApi {
    private final OneAgentEventDispatcher eventDispatcher;
    private final SessionInformationProvider sessionInformationProvider;
    private final ViewContextManager viewContextManager;

    public OneAgentFacade(SessionInformationProvider sessionInformationProvider, ViewContextManager viewContextManager, OneAgentEventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(viewContextManager, "viewContextManager");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.sessionInformationProvider = sessionInformationProvider;
        this.viewContextManager = viewContextManager;
        this.eventDispatcher = eventDispatcher;
    }

    @Override // com.dynatrace.agent.ViewContextApi
    public void startView(String str) {
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (collectSessionInfo.isActiveGrailSession() && str != null && str.length() != 0 && collectSessionInfo.getEventReporting()) {
            ViewContextManagerApi.DefaultImpls.storeContext$default(this.viewContextManager, str, null, 2, null);
            return;
        }
        Utility.devLog("dtxViewContext", "start view can't be executed, sessionInfo: " + collectSessionInfo + " name: " + str);
    }

    @Override // com.dynatrace.agent.ViewContextApi
    public void startView(JSONObject fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        boolean z = (fields.opt("view.name") == null && fields.opt("view.detected_name") == null) ? false : true;
        if (collectSessionInfo.isActiveGrailSession() && z && collectSessionInfo.getEventReporting()) {
            this.viewContextManager.storeContext(fields);
            return;
        }
        Utility.devLog("dtxViewContext", "start view can't be executed, sessionInfo: " + collectSessionInfo + " fields: " + fields);
    }

    @Override // com.dynatrace.agent.ViewContextApi
    public void stopView() {
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (collectSessionInfo.isActiveGrailSession() && collectSessionInfo.getEventReporting()) {
            this.viewContextManager.clearContext();
            return;
        }
        Utility.devLog("dtxViewContext", "stop view can't be executed, sessionInfo: " + collectSessionInfo);
    }

    public final void sendHttpRequestEvent(HttpRequestEventData httpRequestEventData) {
        if (httpRequestEventData == null) {
            Utility.devLog("dtxEventGeneration", "sendHttpRequestEvent: cannot send event with null event data");
            return;
        }
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isActiveGrailSession() || !collectSessionInfo.getEventReporting()) {
            Utility.devLog("dtxEventGeneration", "sendHttpRequestEvent: event cannot be sent on this session, sessionInfo: " + collectSessionInfo);
            return;
        }
        EventContent content = InternalAccess.getContent(httpRequestEventData);
        if (content != null) {
            this.eventDispatcher.dispatchEventWithRestrictions(content.getCustomProperties(), content.getAgentProperties(), collectSessionInfo);
        }
    }

    public final void sendExceptionEvent(ExceptionEventData exceptionEventData) {
        if (exceptionEventData == null) {
            Utility.devLog("dtxEventGeneration", "sendExceptionEvent: cannot send event with null event data");
            return;
        }
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isActiveGrailSession() || !collectSessionInfo.getEventReporting()) {
            Utility.devLog("dtxEventGeneration", "sendExceptionEvent: event cannot be sent on this session, sessionInfo: " + collectSessionInfo);
            return;
        }
        EventContent content = InternalAccess.getContent(exceptionEventData);
        if (content != null) {
            this.eventDispatcher.dispatchEventWithRestrictions(content.getCustomProperties(), content.getAgentProperties(), collectSessionInfo);
        }
    }

    public final void sendEvent(EventData eventData) {
        if (eventData == null) {
            Utility.devLog("dtxEventGeneration", "sendEvent: cannot send event with null event data");
            return;
        }
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isActiveGrailSession() || !collectSessionInfo.getEventReporting()) {
            Utility.devLog("dtxEventGeneration", "sendEvent: event cannot be sent on this session, sessionInfo: " + collectSessionInfo);
            return;
        }
        EventContent content = InternalAccess.getContent(eventData);
        if (content != null) {
            this.eventDispatcher.dispatchEventWithRestrictions(content.getCustomProperties(), content.getAgentProperties(), collectSessionInfo);
        }
    }

    public final void sendSessionPropertyEvent(SessionPropertyEventData sessionPropertyEventData) {
        if (sessionPropertyEventData == null) {
            Utility.devLog("dtxEventGeneration", "sendSessionPropertyEvent: cannot send event with null event data");
            return;
        }
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isActiveGrailSession() || !collectSessionInfo.getEventReporting()) {
            Utility.devLog("dtxEventGeneration", "sendSessionPropertyEvent: event cannot be sent on this session, sessionInfo: " + collectSessionInfo);
            return;
        }
        EventContent content = InternalAccess.getContent(sessionPropertyEventData);
        if (content != null) {
            this.eventDispatcher.dispatchSessionPropertiesWithRestrictions(content.getCustomProperties(), content.getAgentProperties(), collectSessionInfo);
        }
    }

    public final boolean addHttpEventModifier(OkHttpEventModifier okHttpEventModifier) {
        Intrinsics.checkNotNullParameter(okHttpEventModifier, "okHttpEventModifier");
        OkHttpModifierRegistry.INSTANCE.registerModifier(okHttpEventModifier);
        return true;
    }

    public final boolean removeHttpEventModifier(OkHttpEventModifier okHttpEventModifier) {
        Intrinsics.checkNotNullParameter(okHttpEventModifier, "okHttpEventModifier");
        OkHttpModifierRegistry.INSTANCE.unregisterModifier(okHttpEventModifier);
        return true;
    }
}
