package com.grupopakar.zapateriaspakarapp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$ConnectivityMonitor$1", f = "SharedConfiguration.android.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {329}, m = "invokeSuspend", n = {"$this$callbackFlow", "ctx", "connectivityManager", "callback", "request", "active", "capabilities"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes3.dex */
final class SharedConfiguration_androidKt$ConnectivityMonitor$1 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedConfiguration_androidKt$ConnectivityMonitor$1(Object obj, Continuation<? super SharedConfiguration_androidKt$ConnectivityMonitor$1> continuation) {
        super(2, continuation);
        this.$context = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SharedConfiguration_androidKt$ConnectivityMonitor$1 sharedConfiguration_androidKt$ConnectivityMonitor$1 = new SharedConfiguration_androidKt$ConnectivityMonitor$1(this.$context, continuation);
        sharedConfiguration_androidKt$ConnectivityMonitor$1.L$0 = obj;
        return sharedConfiguration_androidKt$ConnectivityMonitor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((SharedConfiguration_androidKt$ConnectivityMonitor$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$ConnectivityMonitor$1$callback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$context;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) obj2;
            Object systemService = ContextCompat.getSystemService(context, ConnectivityManager.class);
            Intrinsics.checkNotNull(systemService);
            final ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            final ?? r4 = new ConnectivityManager.NetworkCallback() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$ConnectivityMonitor$1$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network2) {
                    Intrinsics.checkNotNullParameter(network2, "network");
                    producerScope.mo10273trySendJP2dKIU(true);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network2) {
                    Intrinsics.checkNotNullParameter(network2, "network");
                    producerScope.mo10273trySendJP2dKIU(false);
                }
            };
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            connectivityManager.registerNetworkCallback(build, (ConnectivityManager.NetworkCallback) r4);
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            boolean z = false;
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                z = true;
            }
            producerScope.mo10273trySendJP2dKIU(Boxing.boxBoolean(z));
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(context);
            this.L$2 = SpillingKt.nullOutSpilledVariable(connectivityManager);
            this.L$3 = SpillingKt.nullOutSpilledVariable(r4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(build);
            this.L$5 = SpillingKt.nullOutSpilledVariable(activeNetwork);
            this.L$6 = SpillingKt.nullOutSpilledVariable(networkCapabilities);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$ConnectivityMonitor$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = SharedConfiguration_androidKt$ConnectivityMonitor$1.invokeSuspend$lambda$0(connectivityManager, r4);
                    return invokeSuspend$lambda$0;
                }
            }, this) == coroutine_suspended) {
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
    public static final Unit invokeSuspend$lambda$0(ConnectivityManager connectivityManager, SharedConfiguration_androidKt$ConnectivityMonitor$1$callback$1 sharedConfiguration_androidKt$ConnectivityMonitor$1$callback$1) {
        connectivityManager.unregisterNetworkCallback(sharedConfiguration_androidKt$ConnectivityMonitor$1$callback$1);
        return Unit.INSTANCE;
    }
}
