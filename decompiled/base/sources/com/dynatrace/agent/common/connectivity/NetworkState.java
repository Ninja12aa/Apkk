package com.dynatrace.agent.common.connectivity;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkConnectivityCheckerImpl.kt */
/* loaded from: classes.dex */
public final class NetworkState {
    private final boolean isConnected;
    private final NetworkType networkType;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkState)) {
            return false;
        }
        NetworkState networkState = (NetworkState) obj;
        return this.isConnected == networkState.isConnected && this.networkType == networkState.networkType;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isConnected) * 31) + this.networkType.hashCode();
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.isConnected + ", networkType=" + this.networkType + ')';
    }

    public NetworkState(boolean z, NetworkType networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.isConnected = z;
        this.networkType = networkType;
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    public final NetworkType getNetworkType() {
        return this.networkType;
    }
}
