package com.dynatrace.agent;

import com.dynatrace.agent.metrics.SessionInformationMetrics;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OneAgentStartupEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentStartupEventDispatcher$verifyDataPrivacyAndSendEvent$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ JSONObject $jsonObject;
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    int label;
    final /* synthetic */ OneAgentStartupEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentStartupEventDispatcher$verifyDataPrivacyAndSendEvent$1(OneAgentStartupEventDispatcher oneAgentStartupEventDispatcher, JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oneAgentStartupEventDispatcher;
        this.$jsonObject = jSONObject;
        this.$sessionInformationMetrics = sessionInformationMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OneAgentStartupEventDispatcher$verifyDataPrivacyAndSendEvent$1(this.this$0, this.$jsonObject, this.$sessionInformationMetrics, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OneAgentStartupEventDispatcher$verifyDataPrivacyAndSendEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RumEventDispatcher rumEventDispatcher;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            rumEventDispatcher = this.this$0.dispatcher;
            rumEventDispatcher.dispatchEvent(this.$jsonObject, this.$sessionInformationMetrics);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
