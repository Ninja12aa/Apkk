package com.dynatrace.agent.di;

import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.compose.userinteraction.ComposeEventObserver;
import com.dynatrace.agent.compose.userinteraction.ComposeEventObserverHandler;
import com.dynatrace.agent.compose.userinteraction.model.ComposeTouchEvent;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.userinteraction.OneAgentUserInteractionManager;
import com.dynatrace.agent.userinteraction.OneAgentUserInteractionManagerImpl;
import com.dynatrace.agent.userinteraction.handler.UserInteractionHandlerFactoryImpl;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionComposeGenerator;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionGeneratorImpl;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionNativeGenerator;
import com.dynatrace.agent.userinteraction.util.RectHelperImpl;
import com.dynatrace.agent.userinteraction.util.UserInteractionLogger;
import com.dynatrace.agent.userinteraction.util.UserInteractionMaskingValidator;
import com.dynatrace.agent.userinteraction.util.UserInteractionTracker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserInteractionModule.kt */
/* loaded from: classes.dex */
public final class UserInteractionModule {
    private final CoroutineScope coroutineScope;
    private final RumEventDispatcher rumEventDispatcher;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;

    public UserInteractionModule(CoroutineScope coroutineScope, TimeProvider timeProvider, RumEventDispatcher rumEventDispatcher, SessionInformationProvider sessionInformationProvider, ServerConfigurationDataSource serverConfigurationDataSource) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(rumEventDispatcher, "rumEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(serverConfigurationDataSource, "serverConfigurationDataSource");
        this.coroutineScope = coroutineScope;
        this.timeProvider = timeProvider;
        this.rumEventDispatcher = rumEventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.serverConfigurationDataSource = serverConfigurationDataSource;
    }

    public final OneAgentUserInteractionManager provideUserInteractionManager() {
        final OneAgentUserInteractionManagerImpl oneAgentUserInteractionManagerImpl = new OneAgentUserInteractionManagerImpl(new UserInteractionHandlerFactoryImpl(this.coroutineScope, new UserInteractionLogger(), new UserInteractionTracker(this.rumEventDispatcher, this.sessionInformationProvider, this.timeProvider), new TouchUserInteractionGeneratorImpl(new TouchUserInteractionNativeGenerator(new UserInteractionMaskingValidator()), new TouchUserInteractionComposeGenerator(new RectHelperImpl())), this.serverConfigurationDataSource));
        ComposeEventObserverHandler.INSTANCE.subscribe(new ComposeEventObserver() { // from class: com.dynatrace.agent.di.UserInteractionModule$provideUserInteractionManager$1
            @Override // com.dynatrace.agent.compose.userinteraction.ComposeEventObserver
            public void onTouch(ComposeTouchEvent composeTouchEvent) {
                Intrinsics.checkNotNullParameter(composeTouchEvent, "composeTouchEvent");
                OneAgentUserInteractionManagerImpl.this.onComposeTouch(composeTouchEvent);
            }
        });
        return oneAgentUserInteractionManagerImpl;
    }
}
