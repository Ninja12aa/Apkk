package com.dynatrace.agent.userinteraction.handler;

import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.userinteraction.handler.UserInteractionHandler;
import com.dynatrace.agent.userinteraction.model.TouchUserInteractionGenerator;
import com.dynatrace.agent.userinteraction.util.UserInteractionLogger;
import com.dynatrace.agent.userinteraction.util.UserInteractionTracker;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserInteractionHandlerFactoryImpl.kt */
/* loaded from: classes.dex */
public final class UserInteractionHandlerFactoryImpl implements UserInteractionHandlerFactory {
    private final CoroutineScope coroutineScope;
    private final Map handlerCreators;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private final TouchUserInteractionGenerator touchUserInteractionGenerator;
    private final Lazy touchUserInteractionHandler$delegate;
    private final UserInteractionLogger userInteractionLogger;
    private final UserInteractionTracker userInteractionTracker;

    public UserInteractionHandlerFactoryImpl(CoroutineScope coroutineScope, UserInteractionLogger userInteractionLogger, UserInteractionTracker userInteractionTracker, TouchUserInteractionGenerator touchUserInteractionGenerator, ServerConfigurationDataSource serverConfigurationDataSource) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(userInteractionLogger, "userInteractionLogger");
        Intrinsics.checkNotNullParameter(userInteractionTracker, "userInteractionTracker");
        Intrinsics.checkNotNullParameter(touchUserInteractionGenerator, "touchUserInteractionGenerator");
        Intrinsics.checkNotNullParameter(serverConfigurationDataSource, "serverConfigurationDataSource");
        this.coroutineScope = coroutineScope;
        this.userInteractionLogger = userInteractionLogger;
        this.userInteractionTracker = userInteractionTracker;
        this.touchUserInteractionGenerator = touchUserInteractionGenerator;
        this.serverConfigurationDataSource = serverConfigurationDataSource;
        this.touchUserInteractionHandler$delegate = LazyKt.lazy(new Function0() { // from class: com.dynatrace.agent.userinteraction.handler.UserInteractionHandlerFactoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TouchUserInteractionHandler touchUserInteractionHandler;
                touchUserInteractionHandler = UserInteractionHandlerFactoryImpl.touchUserInteractionHandler_delegate$lambda$0(UserInteractionHandlerFactoryImpl.this);
                return touchUserInteractionHandler;
            }
        });
        this.handlerCreators = MapsKt.mapOf(TuplesKt.to(UserInteractionHandler.Type.TOUCH, new Function0() { // from class: com.dynatrace.agent.userinteraction.handler.UserInteractionHandlerFactoryImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TouchUserInteractionHandler touchUserInteractionHandler;
                touchUserInteractionHandler = UserInteractionHandlerFactoryImpl.this.getTouchUserInteractionHandler();
                return touchUserInteractionHandler;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TouchUserInteractionHandler getTouchUserInteractionHandler() {
        return (TouchUserInteractionHandler) this.touchUserInteractionHandler$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TouchUserInteractionHandler touchUserInteractionHandler_delegate$lambda$0(UserInteractionHandlerFactoryImpl userInteractionHandlerFactoryImpl) {
        return new TouchUserInteractionHandler(userInteractionHandlerFactoryImpl.coroutineScope, userInteractionHandlerFactoryImpl.userInteractionLogger, userInteractionHandlerFactoryImpl.userInteractionTracker, userInteractionHandlerFactoryImpl.touchUserInteractionGenerator, userInteractionHandlerFactoryImpl.serverConfigurationDataSource);
    }

    @Override // com.dynatrace.agent.userinteraction.handler.UserInteractionHandlerFactory
    public UserInteractionHandler create(UserInteractionHandler.Type handlerType) {
        UserInteractionHandler userInteractionHandler;
        Intrinsics.checkNotNullParameter(handlerType, "handlerType");
        Function0 function0 = (Function0) this.handlerCreators.get(handlerType);
        if (function0 != null && (userInteractionHandler = (UserInteractionHandler) function0.invoke()) != null) {
            return userInteractionHandler;
        }
        throw new IllegalArgumentException("Unknown handler type: " + handlerType);
    }
}
