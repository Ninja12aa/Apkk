package com.dynatrace.android.agent.mixed;

import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public final class SessionInformationGenerator {
    public static SessionInformationMetrics generate(Session session) {
        boolean z;
        boolean z2;
        if (session == null) {
            Utility.devLog("dtxStartStop", "SessionInformationGenerator.generate: session is null, returning NO_SESSION");
            return SessionInformationMetrics.NO_SESSION;
        }
        PrivacyRules privacyRules = session.getPrivacyRules();
        if (privacyRules == null) {
            Utility.devLog("dtxStartStop", "SessionInformationGenerator.generate: privacyRules is null, returning session with event and crash reporting turned off");
            z = false;
            z2 = false;
        } else {
            z = privacyRules.shouldCollectEvent(EventType.CRASH);
            z2 = privacyRules.shouldCollectEvent(EventType.EVENT_API);
        }
        return new SessionInformationMetrics(session.visitorId, session.sessionId, session.sequenceNumber, session.isGrailEventsShouldBeCaptured(), z, session.isActive(), z2);
    }
}
