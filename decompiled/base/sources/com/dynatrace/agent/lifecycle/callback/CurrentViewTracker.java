package com.dynatrace.agent.lifecycle.callback;

import android.app.Activity;
import com.dynatrace.agent.OneAgentConfiguration;
import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.view.ViewContextManagerApi;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentViewTracker.kt */
/* loaded from: classes.dex */
public final class CurrentViewTracker {
    private final OneAgentConfiguration oneAgentConfiguration;
    private final SessionInformationProvider sessionInformationProvider;
    private final ViewContextManagerApi viewContextManager;
    private final boolean viewTrackingAllowed;

    public CurrentViewTracker(SessionInformationProvider sessionInformationProvider, ViewContextManagerApi viewContextManager, OneAgentConfiguration oneAgentConfiguration) {
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(viewContextManager, "viewContextManager");
        Intrinsics.checkNotNullParameter(oneAgentConfiguration, "oneAgentConfiguration");
        this.sessionInformationProvider = sessionInformationProvider;
        this.viewContextManager = viewContextManager;
        this.oneAgentConfiguration = oneAgentConfiguration;
        this.viewTrackingAllowed = (!oneAgentConfiguration.getActivityMonitoring() || oneAgentConfiguration.getInstrumentationFlavor() == InstrumentationFlavor.FLUTTER || oneAgentConfiguration.getInstrumentationFlavor() == InstrumentationFlavor.REACT_NATIVE || oneAgentConfiguration.getInstrumentationFlavor() == InstrumentationFlavor.MAUI) ? false : true;
    }

    public final void startViewOnActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.viewTrackingAllowed) {
            SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
            String className = activity.getComponentName().getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (collectSessionInfo.isActiveGrailSession() && className.length() > 0 && collectSessionInfo.getEventReporting()) {
                ViewContextManagerApi.DefaultImpls.storeContext$default(this.viewContextManager, null, className, 1, null);
                return;
            }
            Utility.devLog("dtxViewContext", "start view can't be executed, sessionInfo: " + collectSessionInfo + " name: " + className);
        }
    }

    public final void stopView() {
        if (this.viewTrackingAllowed) {
            SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
            if (collectSessionInfo.isActiveGrailSession() && collectSessionInfo.getEventReporting()) {
                this.viewContextManager.clearContext();
                return;
            }
            Utility.devLog("dtxViewContext", "stop view can't be executed, sessionInfo: " + collectSessionInfo);
        }
    }
}
