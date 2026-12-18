package com.dynatrace.agent.common.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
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
public final class NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NetworkConnectivityCheckerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1(NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = networkConnectivityCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1 networkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1 = new NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1(this.this$0, continuation);
        networkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1.L$0 = obj;
        return networkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$receiver$1, android.content.BroadcastReceiver] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl = this.this$0;
            final ?? r1 = new BroadcastReceiver() { // from class: com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    ConnectivityManager connectivityManager;
                    NetworkType networkType;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    connectivityManager = NetworkConnectivityCheckerImpl.this.connectivityManager;
                    NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                    boolean z = false;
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
                    producerScope.mo502trySendJP2dKIU(new NetworkState(z, networkType));
                }
            };
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            context = this.this$0.context;
            context.registerReceiver(r1, intentFilter);
            final NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl2 = this.this$0;
            Function0 function0 = new Function0() { // from class: com.dynatrace.agent.common.connectivity.NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1.invokeSuspend$lambda$0(NetworkConnectivityCheckerImpl.this, r1);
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
    public static final Unit invokeSuspend$lambda$0(NetworkConnectivityCheckerImpl networkConnectivityCheckerImpl, NetworkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$receiver$1 networkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$receiver$1) {
        Context context;
        context = networkConnectivityCheckerImpl.context;
        context.unregisterReceiver(networkConnectivityCheckerImpl$registerBroadcastReceiverFlow$1$receiver$1);
        return Unit.INSTANCE;
    }
}
