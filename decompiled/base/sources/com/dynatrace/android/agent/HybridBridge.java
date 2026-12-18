package com.dynatrace.android.agent;

import com.dynatrace.agent.di.CoreComponent;
import com.dynatrace.android.agent.conf.ConfigurationSubscriber;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.util.Utility;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class HybridBridge {
    private HybridBridge() {
    }

    static void forwardEvent(JSONObject jSONObject) {
        Utility.devLog("dtxEventGeneration", "forward a JSON event to the enrichment pipeline");
        CoreComponent holder = CoreComponent.Holder.getInstance();
        Session determineActiveSessionForInternalEvent = Session.determineActiveSessionForInternalEvent();
        if (isEventCanBeSent(jSONObject, holder, determineActiveSessionForInternalEvent)) {
            holder.getRumEventDispatcher().dispatchEvent(jSONObject, SessionInformationGenerator.generate(determineActiveSessionForInternalEvent));
        }
    }

    static void addConfigurationSubscriber(ConfigurationSubscriber configurationSubscriber) {
        if (configurationSubscriber != null) {
            Core.getConfigurationPublisher().register(configurationSubscriber);
        }
    }

    private static boolean isEventCanBeSent(JSONObject jSONObject, CoreComponent coreComponent, Session session) {
        if (jSONObject == null) {
            Utility.devLog("dtxEventGeneration", "cannot forward a hybrid JSON event that is 'null'");
            return false;
        }
        return isEventCanBeSent(coreComponent, session, isCrash(jSONObject) ? EventType.CRASH : EventType.EVENT_API);
    }

    private static boolean isEventCanBeSent(CoreComponent coreComponent, Session session, EventType eventType) {
        if (!Dynatrace.getCaptureStatus()) {
            Utility.devLog("dtxEventGeneration", "forward event not possible, capturing is disabled");
            return false;
        }
        if (coreComponent == null) {
            Utility.devLog("dtxEventGeneration", "cannot forward a hybrid JSON event because agent is not set up yet");
            return false;
        }
        if (session == null || !session.isActive() || !session.isGrailEventsShouldBeCaptured()) {
            Utility.devLog("dtxEventGeneration", "current session is 'null' or cannot accept Grail events");
            return false;
        }
        if (session.getPrivacyRules().shouldCollectEvent(eventType)) {
            return true;
        }
        Utility.devLog("dtxEventGeneration", "forward event not possible because of data collection level: " + eventType);
        return false;
    }

    private static boolean isCrash(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        Object opt = jSONObject.opt("characteristics.has_crash");
        if (opt instanceof Boolean) {
            return ((Boolean) opt).booleanValue();
        }
        return false;
    }
}
