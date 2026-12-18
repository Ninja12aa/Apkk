package com.dynatrace.agent.lifecycle;

import android.app.Application;
import com.dynatrace.agent.lifecycle.callback.ActivityLifecycleListener;
import com.dynatrace.agent.lifecycle.callback.CurrentViewTracker;
import com.dynatrace.agent.lifecycle.model.AppStartupInstantType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneAgentLifecycleManager.kt */
/* loaded from: classes.dex */
public final class OneAgentLifecycleManager {
    private final Application.ActivityLifecycleCallbacks activityLifecycleListener;
    private final AppStartupManager appStartupManager;
    private final Application application;
    private boolean isAppStarted;

    public OneAgentLifecycleManager(AppStartupManager appStartupManager, VisibilityManager visibilityManager, CurrentViewTracker currentViewTracker, Application application) {
        Intrinsics.checkNotNullParameter(appStartupManager, "appStartupManager");
        Intrinsics.checkNotNullParameter(visibilityManager, "visibilityManager");
        Intrinsics.checkNotNullParameter(currentViewTracker, "currentViewTracker");
        Intrinsics.checkNotNullParameter(application, "application");
        this.appStartupManager = appStartupManager;
        this.application = application;
        this.activityLifecycleListener = new ActivityLifecycleListener(appStartupManager, visibilityManager, currentViewTracker);
    }

    public final void onAppStart() {
        if (this.isAppStarted) {
            return;
        }
        this.isAppStarted = true;
        this.appStartupManager.onInstant(AppStartupInstantType.APPLICATION_CREATE_START);
        this.application.registerActivityLifecycleCallbacks(this.activityLifecycleListener);
    }

    public final void onAgentShutdown() {
        this.isAppStarted = false;
        this.application.unregisterActivityLifecycleCallbacks(this.activityLifecycleListener);
    }
}
