package com.dynatrace.agent.storage.preference;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: ServerConfigurationDataSource.kt */
/* loaded from: classes.dex */
public interface ServerConfigurationDataSource {
    ServerConfigurationV4 getServerConfiguration();

    Object preloadServerConfiguration(Continuation<? super Unit> continuation);

    Object resetServerConfiguration(Continuation<? super Unit> continuation);

    Object setServerConfiguration(ServerConfigurationV4 serverConfigurationV4, Continuation<? super Unit> continuation);
}
