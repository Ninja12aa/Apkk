package com.dynatrace.agent;

import com.dynatrace.agent.events.enrichment.AttributeSupplier;
import com.dynatrace.agent.events.enrichment.AttributeSupplierKt;
import com.dynatrace.agent.events.enrichment.SessionInformationSupplier;
import com.dynatrace.agent.events.enrichment.TimeMetrics;
import com.dynatrace.agent.events.enrichment.TimeMetricsSupplier;
import com.dynatrace.agent.events.enrichment.sanitation.SanitationContext;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentEventDispatcher$dispatchEventWithStrategy$3 extends SuspendLambda implements Function1 {
    final /* synthetic */ long $recordTimestamp;
    final /* synthetic */ SanitationContext $sanitationContext;
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    final /* synthetic */ TimeMetrics $timeMetrics;
    int label;
    final /* synthetic */ OneAgentEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentEventDispatcher$dispatchEventWithStrategy$3(OneAgentEventDispatcher oneAgentEventDispatcher, SanitationContext sanitationContext, long j, TimeMetrics timeMetrics, SessionInformationMetrics sessionInformationMetrics, Continuation continuation) {
        super(1, continuation);
        this.this$0 = oneAgentEventDispatcher;
        this.$sanitationContext = sanitationContext;
        this.$recordTimestamp = j;
        this.$timeMetrics = timeMetrics;
        this.$sessionInformationMetrics = sessionInformationMetrics;
    }

    public final Continuation create(Continuation continuation) {
        return new OneAgentEventDispatcher$dispatchEventWithStrategy$3(this.this$0, this.$sanitationContext, this.$recordTimestamp, this.$timeMetrics, this.$sessionInformationMetrics, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((OneAgentEventDispatcher$dispatchEventWithStrategy$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OneAgentEventDispatcher.dispatchInternalEvent$default(this.this$0, this.$sanitationContext.getSanitizedJson(), this.$recordTimestamp, CollectionsKt.listOf((Object[]) new AttributeSupplier[]{new TimeMetricsSupplier(this.$timeMetrics), new AttributeSupplier() { // from class: com.dynatrace.agent.OneAgentEventDispatcher$dispatchEventWithStrategy$3$$ExternalSyntheticLambda0
            @Override // com.dynatrace.agent.events.enrichment.AttributeSupplier
            public final List supply() {
                List invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = OneAgentEventDispatcher$dispatchEventWithStrategy$3.invokeSuspend$lambda$1();
                return invokeSuspend$lambda$1;
            }
        }}), CollectionsKt.listOf(new SessionInformationSupplier(this.$sessionInformationMetrics)), null, null, 48, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$1() {
        List createListBuilder = CollectionsKt.createListBuilder();
        AttributeSupplierKt.addAttribute(createListBuilder, "characteristics.is_api_reported", Boolean.TRUE);
        return CollectionsKt.build(createListBuilder);
    }
}
