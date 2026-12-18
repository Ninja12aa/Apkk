package com.dynatrace.agent.common.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: NetworkConnectivityCheckerImpl.kt */
/* loaded from: classes.dex */
public final class NetworkConnectivityCheckerImpl implements NetworkConnectivityChecker {
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final SharedFlow networkState;

    public NetworkConnectivityCheckerImpl(Context context, CoroutineScope coroutineScope) {
        SharedFlow registerBroadcastReceiverFlow;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.context = context;
        this.coroutineScope = coroutineScope;
        Object systemService = context.getSystemService("connectivity");
        this.connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (LocalBuild.INSTANCE.getVersionSdk() >= 26) {
            registerBroadcastReceiverFlow = registerNetworkCallbackFlow();
        } else {
            registerBroadcastReceiverFlow = registerBroadcastReceiverFlow();
        }
        this.networkState = registerBroadcastReceiverFlow;
    }

    @Override // com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker
    public SharedFlow getNetworkState() {
        return this.networkState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        if (r0 == null) goto L26;
     */
    @Override // com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NetworkState currentNetworkState() {
        NetworkType networkType;
        NetworkType networkType2;
        boolean z = false;
        if (LocalBuild.INSTANCE.getVersionSdk() >= 23) {
            ConnectivityManager connectivityManager = this.connectivityManager;
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            ConnectivityManager connectivityManager2 = this.connectivityManager;
            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
            boolean hasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(16) : false;
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    networkType2 = NetworkType.WIFI;
                } else if (networkCapabilities.hasTransport(0)) {
                    networkType2 = NetworkType.CELLULAR;
                } else {
                    networkType2 = networkCapabilities.hasTransport(3) ? NetworkType.ETHERNET : NetworkType.OTHER;
                }
            }
            networkType2 = NetworkType.NONE;
            return new NetworkState(hasCapability, networkType2);
        }
        ConnectivityManager connectivityManager3 = this.connectivityManager;
        NetworkInfo activeNetworkInfo = connectivityManager3 != null ? connectivityManager3.getActiveNetworkInfo() : null;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            z = true;
        }
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                networkType = NetworkType.CELLULAR;
            } else if (type == 1) {
                networkType = NetworkType.WIFI;
            } else if (type == 9) {
                networkType = NetworkType.ETHERNET;
            } else {
                networkType = NetworkType.OTHER;
            }
        } else {
            networkType = NetworkType.NONE;
        }
        return new NetworkState(z, networkType);
    }

    private final SharedFlow registerNetworkCallbackFlow() {
        SharedFlow shareIn$default;
        shareIn$default = FlowKt__ShareKt.shareIn$default(FlowKt.callbackFlow(new NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1(this, null)), this.coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, null), 0, 4, null);
        return shareIn$default;
    }

    private final SharedFlow registerBroadcastReceiverFlow() {
        SharedFlow shareIn$default;
        shareIn$default = FlowKt__ShareKt.shareIn$default(FlowKt.callbackFlow(new NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1(this, null)), this.coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, null), 0, 4, null);
        return shareIn$default;
    }
}
