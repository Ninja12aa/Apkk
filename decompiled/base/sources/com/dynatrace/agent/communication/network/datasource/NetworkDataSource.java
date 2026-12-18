package com.dynatrace.agent.communication.network.datasource;

import kotlin.coroutines.Continuation;

/* compiled from: NetworkDataSource.kt */
/* loaded from: classes.dex */
public interface NetworkDataSource {
    Object executeConfigRequest(ConfigRequest configRequest, Continuation continuation);

    Object executeDataRequest(DataRequest dataRequest, Continuation continuation);
}
