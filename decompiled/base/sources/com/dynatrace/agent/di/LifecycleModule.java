package com.dynatrace.agent.di;

import android.app.Application;
import com.dynatrace.agent.OneAgentStartupEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.lifecycle.AppStartupManagerImpl;
import com.dynatrace.agent.lifecycle.OneAgentLifecycleManager;
import com.dynatrace.agent.lifecycle.VisibilityManager;
import com.dynatrace.agent.lifecycle.callback.CurrentViewTracker;
import com.dynatrace.agent.lifecycle.model.VisibilityStatus;
import com.dynatrace.agent.lifecycle.util.AppStartupLogger;
import com.dynatrace.agent.view.NavigationTracker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifecycleModule.kt */
/* loaded from: classes.dex */
public final class LifecycleModule {
    private final Application application;
    private final CurrentViewTracker currentViewTracker;
    private final NavigationTracker navigationTracker;
    private final OneAgentStartupEventDispatcher rumStartupEventDispatcher;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;
    private final VisibilityManager visibilityManager;

    public LifecycleModule(TimeProvider timeProvider, Application application, OneAgentStartupEventDispatcher rumStartupEventDispatcher, SessionInformationProvider sessionInformationProvider, NavigationTracker navigationTracker, CurrentViewTracker currentViewTracker, VisibilityManager visibilityManager) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(rumStartupEventDispatcher, "rumStartupEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        Intrinsics.checkNotNullParameter(currentViewTracker, "currentViewTracker");
        Intrinsics.checkNotNullParameter(visibilityManager, "visibilityManager");
        this.timeProvider = timeProvider;
        this.application = application;
        this.rumStartupEventDispatcher = rumStartupEventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.navigationTracker = navigationTracker;
        this.currentViewTracker = currentViewTracker;
        this.visibilityManager = visibilityManager;
    }

    public final OneAgentLifecycleManager provideLifecycleManager() {
        return new OneAgentLifecycleManager(new AppStartupManagerImpl(this.timeProvider, new AppStartupLogger(), this.rumStartupEventDispatcher, this.sessionInformationProvider, this.navigationTracker, new Function0() { // from class: com.dynatrace.agent.di.LifecycleModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VisibilityStatus provideLifecycleManager$lambda$0;
                provideLifecycleManager$lambda$0 = LifecycleModule.provideLifecycleManager$lambda$0(LifecycleModule.this);
                return provideLifecycleManager$lambda$0;
            }
        }), this.visibilityManager, this.currentViewTracker, this.application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VisibilityStatus provideLifecycleManager$lambda$0(LifecycleModule lifecycleModule) {
        return lifecycleModule.visibilityManager.getVisibilityStatus();
    }
}
