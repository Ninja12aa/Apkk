package com.dynatrace.agent.view;

import com.dynatrace.agent.OneAgentEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.events.EventFlowGovernor;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ViewContextManager.kt */
/* loaded from: classes.dex */
public final class ViewContextManager implements ViewContextManagerApi {
    private final OneAgentEventDispatcher eventDispatcher;
    private final EventFlowGovernor flowGovernor;
    private final NavigationTracker navigationTracker;
    private final TimeProvider timeProvider;
    private final ViewSummarizer viewSummarizer;

    public ViewContextManager(EventFlowGovernor flowGovernor, TimeProvider timeProvider, ViewSummarizer viewSummarizer, OneAgentEventDispatcher eventDispatcher, NavigationTracker navigationTracker) {
        Intrinsics.checkNotNullParameter(flowGovernor, "flowGovernor");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(viewSummarizer, "viewSummarizer");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        this.flowGovernor = flowGovernor;
        this.timeProvider = timeProvider;
        this.viewSummarizer = viewSummarizer;
        this.eventDispatcher = eventDispatcher;
        this.navigationTracker = navigationTracker;
    }

    @Override // com.dynatrace.agent.view.ViewContextManagerApi
    public void storeContext(String str, String str2) {
        this.flowGovernor.enqueue(new ViewContextManager$storeContext$1(this, str, str2, null));
    }

    public void storeContext(JSONObject fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.flowGovernor.enqueue(new ViewContextManager$storeContext$2(this, fields, null));
    }

    @Override // com.dynatrace.agent.view.ViewContextManagerApi
    public void clearContext() {
        this.flowGovernor.enqueue(new ViewContextManager$clearContext$1(this, null));
    }

    @Override // com.dynatrace.agent.view.ViewContextManagerApi
    public ViewContext currentViewContext() {
        return this.viewSummarizer.obtainViewContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalizeNavigation() {
        NavigationEvent activeNavigation = this.navigationTracker.getActiveNavigation();
        if (activeNavigation == null || activeNavigation.isClosed()) {
            return;
        }
        activeNavigation.enrichWithViewContext(this.viewSummarizer.obtainViewContext());
        if (activeNavigation.isAutoSendable()) {
            JSONObject json = activeNavigation.close().toJson();
            if (json == null) {
                Utility.devLog("dtxNavigation", "NavigationEvent could not be converted to JSON");
                return;
            }
            OneAgentEventDispatcher.dispatchInternalEvent$com_dynatrace_agent_release$default(this.eventDispatcher, json, null, 2, null);
            this.navigationTracker.clearActiveNavigation();
            Utility.devLog("dtxNavigation", "Navigation event dispatched");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createViewContext(String str, String str2) {
        this.viewSummarizer.openViewSummary(str, str2, this.timeProvider.millisSinceEpoch());
        Utility.devLog("dtxViewContext", "view context for view name=" + str + " detectedName=" + str2 + " is created");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createViewContext(JSONObject jSONObject) {
        this.viewSummarizer.openViewSummary(jSONObject, this.timeProvider.millisSinceEpoch());
        Utility.devLog("dtxViewContext", "view context for view " + jSONObject + " is created");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startNavigationFromCurrentView() {
        ViewContext obtainViewContext = this.viewSummarizer.obtainViewContext();
        if (obtainViewContext != null) {
            this.navigationTracker.startNavigation(obtainViewContext.getName(), obtainViewContext.getDetectedName(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void summarizeAndResetViewContext() {
        if (this.viewSummarizer.obtainViewContext() != null) {
            OneAgentEventDispatcher.dispatchInternalEvent$com_dynatrace_agent_release$default(this.eventDispatcher, this.viewSummarizer.generateViewSummary(this.timeProvider.millisSinceEpoch()).toJson(), null, 2, null);
            this.viewSummarizer.resetViewSummary();
            Utility.devLog("dtxViewContext", "created a view summary and closed the current view context");
        }
    }
}
