package com.dynatrace.agent;

import com.dynatrace.agent.events.enrichment.SessionInformationSupplier;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentEventDispatcher$dispatchEvent$3 extends SuspendLambda implements Function1 {
    final /* synthetic */ JSONObject $jsonObject;
    final /* synthetic */ Object $recordTimestamp;
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    int label;
    final /* synthetic */ OneAgentEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentEventDispatcher$dispatchEvent$3(OneAgentEventDispatcher oneAgentEventDispatcher, JSONObject jSONObject, Object obj, SessionInformationMetrics sessionInformationMetrics, Continuation continuation) {
        super(1, continuation);
        this.this$0 = oneAgentEventDispatcher;
        this.$jsonObject = jSONObject;
        this.$recordTimestamp = obj;
        this.$sessionInformationMetrics = sessionInformationMetrics;
    }

    public final Continuation create(Continuation continuation) {
        return new OneAgentEventDispatcher$dispatchEvent$3(this.this$0, this.$jsonObject, this.$recordTimestamp, this.$sessionInformationMetrics, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((OneAgentEventDispatcher$dispatchEvent$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OneAgentEventDispatcher oneAgentEventDispatcher = this.this$0;
        JSONObject jSONObject = this.$jsonObject;
        Object obj2 = this.$recordTimestamp;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
        OneAgentEventDispatcher.dispatchInternalEvent$default(oneAgentEventDispatcher, jSONObject, ((Number) obj2).longValue(), CollectionsKt.emptyList(), CollectionsKt.listOf(new SessionInformationSupplier(this.$sessionInformationMetrics)), null, null, 48, null);
        return Unit.INSTANCE;
    }
}
