package com.dynatrace.agent.lifecycle;

import com.dynatrace.agent.OneAgentEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.EventFlowGovernor;
import com.dynatrace.agent.lifecycle.model.VisibilityStatus;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.view.NavigationTracker;
import com.dynatrace.agent.view.ViewContextManagerApi;
import com.dynatrace.android.agent.util.Utility;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: VisibilityManagerImpl.kt */
/* loaded from: classes.dex */
public final class VisibilityManagerImpl implements VisibilityManager {
    private final Set appActivitiesIds;
    private boolean changingConfiguration;
    private final OneAgentEventDispatcher eventDispatcher;
    private final EventFlowGovernor flowGovernor;
    private final NavigationTracker navigationTracker;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;
    private final ViewContextManagerApi viewContextManager;
    private VisibilityStatus visibilityStatus;

    public VisibilityManagerImpl(TimeProvider timeProvider, OneAgentEventDispatcher eventDispatcher, SessionInformationProvider sessionInformationProvider, EventFlowGovernor flowGovernor, NavigationTracker navigationTracker, ViewContextManagerApi viewContextManager) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(flowGovernor, "flowGovernor");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        Intrinsics.checkNotNullParameter(viewContextManager, "viewContextManager");
        this.timeProvider = timeProvider;
        this.eventDispatcher = eventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.flowGovernor = flowGovernor;
        this.navigationTracker = navigationTracker;
        this.viewContextManager = viewContextManager;
        this.appActivitiesIds = new LinkedHashSet();
        this.visibilityStatus = VisibilityStatus.BACKGROUND;
    }

    @Override // com.dynatrace.agent.lifecycle.VisibilityManager
    public void onActivityStarted(int i) {
        this.appActivitiesIds.add(Integer.valueOf(i));
        if (this.appActivitiesIds.size() != 1 || this.changingConfiguration) {
            return;
        }
        this.visibilityStatus = VisibilityStatus.FOREGROUND;
    }

    @Override // com.dynatrace.agent.lifecycle.VisibilityManager
    public void onActivityPaused(int i) {
        this.appActivitiesIds.add(Integer.valueOf(i));
    }

    @Override // com.dynatrace.agent.lifecycle.VisibilityManager
    public void onActivityStopped(int i, boolean z) {
        this.changingConfiguration = z;
        this.appActivitiesIds.remove(Integer.valueOf(i));
        if (!this.appActivitiesIds.isEmpty() || this.changingConfiguration) {
            return;
        }
        this.visibilityStatus = VisibilityStatus.BACKGROUND;
        trackChangeToBackground();
    }

    @Override // com.dynatrace.agent.lifecycle.VisibilityManager
    public VisibilityStatus getVisibilityStatus() {
        return this.visibilityStatus;
    }

    private final void trackChangeToBackground() {
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isGrailEventsCanBeCaptured()) {
            Utility.devLog("dtxLifecycle", "visibility event cannot be tracked, isGrailEventsCanBeCaptured == false");
            return;
        }
        if (!collectSessionInfo.getSessionActive()) {
            Utility.devLog("dtxLifecycle", "visibility event cannot be tracked, session is disabled");
            return;
        }
        if (!collectSessionInfo.getEventReporting()) {
            Utility.devLog("dtxLifecycle", "visibility event shouldn't be collected, because of data collection is disabled");
            return;
        }
        if (this.viewContextManager.currentViewContext() != null) {
            this.viewContextManager.clearContext();
        }
        long millisSinceEpoch = this.timeProvider.millisSinceEpoch();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("characteristics.has_visibility_change", true);
        jSONObject.put("visibility.state", VisibilityStatus.BACKGROUND.getKeyValue());
        this.flowGovernor.enqueue(new VisibilityManagerImpl$trackChangeToBackground$1(this, jSONObject, collectSessionInfo, millisSinceEpoch, null));
    }
}
