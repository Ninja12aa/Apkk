package com.dynatrace.agent.lifecycle.callback;

import android.app.Activity;
import android.os.Bundle;
import com.dynatrace.agent.lifecycle.AppStartupManager;
import com.dynatrace.agent.lifecycle.VisibilityManager;
import com.dynatrace.agent.lifecycle.VisibilityManagerKt;
import com.dynatrace.agent.lifecycle.model.AppStartupInstantType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityLifecycleListener.kt */
/* loaded from: classes.dex */
public final class ActivityLifecycleListener extends BaseActivityLifecycleCallbacks {
    private final AppStartupManager appStartupManager;
    private final CurrentViewTracker currentViewTracker;
    private final VisibilityManager visibilityManager;

    public ActivityLifecycleListener(AppStartupManager appStartupManager, VisibilityManager visibilityManager, CurrentViewTracker currentViewTracker) {
        Intrinsics.checkNotNullParameter(appStartupManager, "appStartupManager");
        Intrinsics.checkNotNullParameter(visibilityManager, "visibilityManager");
        Intrinsics.checkNotNullParameter(currentViewTracker, "currentViewTracker");
        this.appStartupManager = appStartupManager;
        this.visibilityManager = visibilityManager;
        this.currentViewTracker = currentViewTracker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_CREATE_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_CREATE_END);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_START_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_START_END);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.visibilityManager.onActivityStarted(VisibilityManagerKt.toIdHash(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_RESUME_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.appStartupManager.onInstant(AppStartupInstantType.ACTIVITY_RESUME_END);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.currentViewTracker.startViewOnActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.currentViewTracker.stopView();
        this.visibilityManager.onActivityPaused(VisibilityManagerKt.toIdHash(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.visibilityManager.onActivityStopped(VisibilityManagerKt.toIdHash(activity), activity.isChangingConfigurations());
    }
}
