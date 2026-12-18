package com.dynatrace.agent.common.connectivity;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NetworkConnectivityCheckerImpl.kt */
/* loaded from: classes.dex */
public final class NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NetworkConnectivityCheckerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1(NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = networkConnectivityCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1 networkConnectivityCheckerImpl$registerNetworkCallbackFlow$1 = new NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1(this.this$0, continuation);
        networkConnectivityCheckerImpl$registerNetworkCallbackFlow$1.L$0 = obj;
        return networkConnectivityCheckerImpl$registerNetworkCallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.net.ConnectivityManager$NetworkCallback, com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$networkCallback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConnectivityManager connectivityManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final ?? r1 = new ConnectivityManager.NetworkCallback() { // from class: com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$networkCallback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    NetworkType networkType;
                    Intrinsics.checkNotNullParameter(network, "network");
                    Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                    boolean hasCapability = networkCapabilities.hasCapability(16);
                    if (networkCapabilities.hasTransport(1)) {
                        networkType = NetworkType.WIFI;
                    } else if (networkCapabilities.hasTransport(0)) {
                        networkType = NetworkType.CELLULAR;
                    } else {
                        networkType = networkCapabilities.hasTransport(3) ? NetworkType.ETHERNET : NetworkType.OTHER;
                    }
                    ProducerScope.this.mo502trySendJP2dKIU(new NetworkState(hasCapability, networkType));
                }
            };
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addCapability(16).build();
            connectivityManager = this.this$0.connectivityManager;
            if (connectivityManager != 0) {
                connectivityManager.registerNetworkCallback(build, (ConnectivityManager.NetworkCallback) r1);
            }
            final NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl = this.this$0;
            Function0 function0 = new Function0() { // from class: com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1.invokeSuspend$lambda$0(NetworkConnectivityCheckerImpl.this, r1);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl, NetworkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$networkCallback$1 networkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$networkCallback$1) {
        ConnectivityManager connectivityManager;
        connectivityManager = networkConnectivityCheckerImpl.connectivityManager;
        if (connectivityManager != null) {
            connectivityManager.unregisterNetworkCallback(networkConnectivityCheckerImpl$registerNetworkCallbackFlow$1$networkCallback$1);
        }
        return Unit.INSTANCE;
    }
}
