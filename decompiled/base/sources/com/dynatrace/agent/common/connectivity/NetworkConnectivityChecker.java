package com.dynatrace.agent.common.connectivity;

import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: NetworkConnectivityCheckerImpl.kt */
/* loaded from: classes.dex */
public interface NetworkConnectivityChecker {
    NetworkState currentNetworkState();

    SharedFlow getNetworkState();
}
