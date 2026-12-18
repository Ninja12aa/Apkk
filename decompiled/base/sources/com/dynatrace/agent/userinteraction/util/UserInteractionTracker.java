package com.dynatrace.agent.userinteraction.util;

import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: UserInteractionTracker.kt */
/* loaded from: classes.dex */
public final class UserInteractionTracker {
    private final RumEventDispatcher rumEventDispatcher;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;

    public UserInteractionTracker(RumEventDispatcher rumEventDispatcher, SessionInformationProvider sessionInformationProvider, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(rumEventDispatcher, "rumEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.rumEventDispatcher = rumEventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.timeProvider = timeProvider;
    }

    public final void track$com_dynatrace_agent_release(JSONObject userInteractionJson) {
        Intrinsics.checkNotNullParameter(userInteractionJson, "userInteractionJson");
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isGrailEventsCanBeCaptured()) {
            Utility.devLog("dtxUserInteraction", "User Interaction cannot be tracked, isGrailEventsCanBeCaptured == false");
            return;
        }
        if (!collectSessionInfo.getSessionActive()) {
            Utility.devLog("dtxUserInteraction", "User Interaction cannot be tracked, session is disabled");
        } else if (collectSessionInfo.getEventReporting()) {
            this.rumEventDispatcher.dispatchEvent(userInteractionJson, this.timeProvider.millisSinceEpoch(), 0L, collectSessionInfo, false);
        } else {
            Utility.devLog("dtxUserInteraction", "User Interaction event shouldn't be collected, because of data collection is disabled");
        }
    }
}
