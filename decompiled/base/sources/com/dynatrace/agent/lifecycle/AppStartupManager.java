package com.dynatrace.agent.lifecycle;

import com.dynatrace.agent.OneAgentStartupEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.lifecycle.model.AppStartupInstant;
import com.dynatrace.agent.lifecycle.model.AppStartupInstantType;
import com.dynatrace.agent.lifecycle.model.AppStartupType;
import com.dynatrace.agent.lifecycle.model.VisibilityStatus;
import com.dynatrace.agent.lifecycle.util.AppStartupLogger;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.view.NavigationEvent;
import com.dynatrace.agent.view.NavigationTracker;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AppStartupManager.kt */
/* loaded from: classes.dex */
public abstract class AppStartupManager {
    private NavigationEvent appStartNavigation;
    private final AppStartupLogger appStartupLogger;
    private final List instants;
    private boolean isProcessingStartup;
    private final NavigationTracker navigationTracker;
    private final OneAgentStartupEventDispatcher rumEventDispatcher;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;
    private final Function0 visibilityStatusProvider;

    /* compiled from: AppStartupManager.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppStartupInstantType.values().length];
            try {
                iArr[AppStartupInstantType.APPLICATION_CREATE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_CREATE_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_START_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract void onInstant(AppStartupInstantType appStartupInstantType);

    public AppStartupManager(TimeProvider timeProvider, AppStartupLogger appStartupLogger, OneAgentStartupEventDispatcher rumEventDispatcher, SessionInformationProvider sessionInformationProvider, NavigationTracker navigationTracker, Function0 visibilityStatusProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(appStartupLogger, "appStartupLogger");
        Intrinsics.checkNotNullParameter(rumEventDispatcher, "rumEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        Intrinsics.checkNotNullParameter(visibilityStatusProvider, "visibilityStatusProvider");
        this.timeProvider = timeProvider;
        this.appStartupLogger = appStartupLogger;
        this.rumEventDispatcher = rumEventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.navigationTracker = navigationTracker;
        this.visibilityStatusProvider = visibilityStatusProvider;
        this.instants = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final TimeProvider getTimeProvider() {
        return this.timeProvider;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final List getInstants() {
        return this.instants;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addInstant(AppStartupInstant appStartupInstant) {
        Intrinsics.checkNotNullParameter(appStartupInstant, "appStartupInstant");
        if (!this.instants.isEmpty() && ((AppStartupInstant) CollectionsKt.last(this.instants)).getType().ordinal() + 1 != appStartupInstant.getType().ordinal()) {
            startupCancelled();
        }
        this.instants.add(appStartupInstant);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean canProcessPhase() {
        if (this.visibilityStatusProvider.invoke() == VisibilityStatus.BACKGROUND) {
            this.isProcessingStartup = true;
        }
        return this.isProcessingStartup;
    }

    protected final void startupCancelled() {
        AppStartupType startupType = getStartupType();
        if (startupType != null) {
            this.appStartupLogger.logApplicationStartupCancel(startupType);
        }
        this.instants.clear();
        this.appStartNavigation = null;
    }

    protected final void logStartupBegin() {
        AppStartupType startupType = getStartupType();
        if (startupType != null) {
            this.appStartupLogger.logApplicationStartupBegin(startupType, ((AppStartupInstant) CollectionsKt.first(this.instants)).getTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void logEndPhase() {
        AppStartupType startupType = getStartupType();
        if (startupType == null) {
            return;
        }
        this.appStartupLogger.logPhase(startupType, (AppStartupInstant) this.instants.get(r2.size() - 2), (AppStartupInstant) CollectionsKt.last(this.instants));
    }

    protected final AppStartupType getStartupType() {
        int i = WhenMappings.$EnumSwitchMapping$0[((AppStartupInstant) CollectionsKt.first(this.instants)).getType().ordinal()];
        if (i == 1) {
            return AppStartupType.COLD;
        }
        if (i == 2) {
            return AppStartupType.WARM;
        }
        if (i != 3) {
            return null;
        }
        return AppStartupType.HOT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onStartupBegin() {
        this.appStartNavigation = this.navigationTracker.startNavigation(null, null, false);
        logStartupBegin();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onStartupEnd() {
        this.isProcessingStartup = false;
        SessionInformationMetrics collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
        if (!collectSessionInfo.isGrailEventsCanBeCaptured()) {
            Utility.devLog("dtxLifecycle", "startup event cannot be tracked, isGrailEventsCanBeCaptured == false");
            this.appStartNavigation = null;
            this.instants.clear();
            return;
        }
        if (!collectSessionInfo.getSessionActive()) {
            Utility.devLog("dtxLifecycle", "startup event cannot be tracked, session is disabled");
            this.appStartNavigation = null;
            this.instants.clear();
            return;
        }
        AppStartupType startupType = getStartupType();
        if (startupType != null) {
            long time = ((AppStartupInstant) CollectionsKt.first(this.instants)).getTime();
            long time2 = ((AppStartupInstant) CollectionsKt.last(this.instants)).getTime();
            this.appStartupLogger.logApplicationStartup(startupType, time, time2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("characteristics.has_app_start", true);
            jSONObject.put("app_start.type", startupType.getValue());
            for (AppStartupInstant appStartupInstant : this.instants) {
                jSONObject.put("app_start." + appStartupInstant.getType().getValue(), appStartupInstant.getTime() - time);
            }
            jSONObject.put("app_start.start_time", 0);
            long j = time2 - time;
            jSONObject.put("app_start.end_time", j);
            jSONObject.put("characteristics.has_visibility_change", true);
            jSONObject.put("visibility.state", VisibilityStatus.FOREGROUND.getKeyValue());
            this.rumEventDispatcher.dispatchNativeEvent(JsonObjectExtensionsKt.putAllAttributesOf(jSONObject, getAndResetFinishedNavigationEvent(), CollectionsKt.listOf((Object[]) new String[]{"start_time", "duration"})), time, j, collectSessionInfo);
        }
        this.instants.clear();
    }

    private final JSONObject getAndResetFinishedNavigationEvent() {
        JSONObject jSONObject;
        NavigationEvent close;
        NavigationEvent navigationEvent = this.appStartNavigation;
        if (navigationEvent == null || (close = navigationEvent.close()) == null || (jSONObject = close.toJson()) == null) {
            jSONObject = new JSONObject();
        }
        this.appStartNavigation = null;
        return jSONObject;
    }
}
