package com.dynatrace.agent.communication;

import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
final class CommunicationManagerImpl$updateV3Config$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ServerConfiguration $config;
    int label;
    final /* synthetic */ CommunicationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationManagerImpl$updateV3Config$1(CommunicationManagerImpl communicationManagerImpl, ServerConfiguration serverConfiguration, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communicationManagerImpl;
        this.$config = serverConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunicationManagerImpl$updateV3Config$1(this.this$0, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommunicationManagerImpl$updateV3Config$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ServerDataMaintainer serverDataMaintainer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            serverDataMaintainer = this.this$0.serverDataMaintainer;
            if (serverDataMaintainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("serverDataMaintainer");
                serverDataMaintainer = null;
            }
            ServerConfiguration serverConfiguration = this.$config;
            this.label = 1;
            if (serverDataMaintainer.updateV3Config$com_dynatrace_agent_release(serverConfiguration, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Utility.devLog("dtxCommunication", "received external config v3 update: " + this.$config);
        return Unit.INSTANCE;
    }
}
