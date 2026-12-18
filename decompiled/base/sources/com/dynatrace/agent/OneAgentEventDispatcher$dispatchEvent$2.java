package com.dynatrace.agent;

import com.dynatrace.agent.events.enrichment.EnrichmentContext;
import com.dynatrace.agent.events.enrichment.SessionInformationSupplier;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
final class OneAgentEventDispatcher$dispatchEvent$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ JSONObject $completedJsonObject;
    final /* synthetic */ EnrichmentContext $enrichmentContext;
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    final /* synthetic */ long $startTimestamp;
    int label;
    final /* synthetic */ OneAgentEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentEventDispatcher$dispatchEvent$2(OneAgentEventDispatcher oneAgentEventDispatcher, JSONObject jSONObject, long j, SessionInformationMetrics sessionInformationMetrics, EnrichmentContext enrichmentContext, Continuation continuation) {
        super(1, continuation);
        this.this$0 = oneAgentEventDispatcher;
        this.$completedJsonObject = jSONObject;
        this.$startTimestamp = j;
        this.$sessionInformationMetrics = sessionInformationMetrics;
        this.$enrichmentContext = enrichmentContext;
    }

    public final Continuation create(Continuation continuation) {
        return new OneAgentEventDispatcher$dispatchEvent$2(this.this$0, this.$completedJsonObject, this.$startTimestamp, this.$sessionInformationMetrics, this.$enrichmentContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((OneAgentEventDispatcher$dispatchEvent$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OneAgentEventDispatcher.dispatchInternalEvent$default(this.this$0, this.$completedJsonObject, this.$startTimestamp, CollectionsKt.emptyList(), CollectionsKt.listOf(new SessionInformationSupplier(this.$sessionInformationMetrics)), null, this.$enrichmentContext, 16, null);
        return Unit.INSTANCE;
    }
}
