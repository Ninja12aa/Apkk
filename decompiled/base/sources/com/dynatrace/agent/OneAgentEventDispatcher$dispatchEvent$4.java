package com.dynatrace.agent;

import com.dynatrace.agent.events.enrichment.EnrichmentPipelineKt;
import com.dynatrace.agent.events.enrichment.SessionInformationSupplier;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.preference.MetricsData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
final class OneAgentEventDispatcher$dispatchEvent$4 extends SuspendLambda implements Function1 {
    final /* synthetic */ JSONObject $completedJsonObject;
    final /* synthetic */ MetricsData $metricsData;
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    final /* synthetic */ long $startTimestamp;
    int label;
    final /* synthetic */ OneAgentEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentEventDispatcher$dispatchEvent$4(OneAgentEventDispatcher oneAgentEventDispatcher, JSONObject jSONObject, long j, SessionInformationMetrics sessionInformationMetrics, MetricsData metricsData, Continuation continuation) {
        super(1, continuation);
        this.this$0 = oneAgentEventDispatcher;
        this.$completedJsonObject = jSONObject;
        this.$startTimestamp = j;
        this.$sessionInformationMetrics = sessionInformationMetrics;
        this.$metricsData = metricsData;
    }

    public final Continuation create(Continuation continuation) {
        return new OneAgentEventDispatcher$dispatchEvent$4(this.this$0, this.$completedJsonObject, this.$startTimestamp, this.$sessionInformationMetrics, this.$metricsData, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((OneAgentEventDispatcher$dispatchEvent$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OneAgentEventDispatcher oneAgentEventDispatcher = this.this$0;
        JSONObject jSONObject = this.$completedJsonObject;
        long j = this.$startTimestamp;
        List emptyList = CollectionsKt.emptyList();
        List listOf = CollectionsKt.listOf(new SessionInformationSupplier(this.$sessionInformationMetrics));
        final MetricsData metricsData = this.$metricsData;
        OneAgentEventDispatcher.dispatchInternalEvent$default(oneAgentEventDispatcher, jSONObject, j, emptyList, listOf, new Function0() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$dispatchEvent$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List collectStoredMetricsSuppliers;
                collectStoredMetricsSuppliers = EnrichmentPipelineKt.collectStoredMetricsSuppliers(MetricsData.this);
                return collectStoredMetricsSuppliers;
            }
        }, null, 32, null);
        return Unit.INSTANCE;
    }
}
