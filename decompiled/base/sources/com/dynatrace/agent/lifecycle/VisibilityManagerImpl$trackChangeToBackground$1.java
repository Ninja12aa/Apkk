package com.dynatrace.agent.lifecycle;

import com.dynatrace.agent.OneAgentEventDispatcher;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.view.NavigationEvent;
import com.dynatrace.agent.view.NavigationTracker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VisibilityManagerImpl.kt */
/* loaded from: classes.dex */
public final class VisibilityManagerImpl$trackChangeToBackground$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    final /* synthetic */ long $startTime;
    final /* synthetic */ JSONObject $visibilityChangeEvent;
    int label;
    final /* synthetic */ VisibilityManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityManagerImpl$trackChangeToBackground$1(VisibilityManagerImpl visibilityManagerImpl, JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics, long j, Continuation continuation) {
        super(1, continuation);
        this.this$0 = visibilityManagerImpl;
        this.$visibilityChangeEvent = jSONObject;
        this.$sessionInformationMetrics = sessionInformationMetrics;
        this.$startTime = j;
    }

    public final Continuation create(Continuation continuation) {
        return new VisibilityManagerImpl$trackChangeToBackground$1(this.this$0, this.$visibilityChangeEvent, this.$sessionInformationMetrics, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((VisibilityManagerImpl$trackChangeToBackground$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NavigationTracker navigationTracker;
        JSONObject jSONObject;
        OneAgentEventDispatcher oneAgentEventDispatcher;
        NavigationEvent close;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            navigationTracker = this.this$0.navigationTracker;
            NavigationEvent activeNavigation = navigationTracker.getActiveNavigation();
            JSONObject json = (activeNavigation == null || (close = activeNavigation.close()) == null) ? null : close.toJson();
            if (json != null) {
                jSONObject = JsonObjectExtensionsKt.putAllAttributesOf$default(this.$visibilityChangeEvent, json, null, 2, null);
            } else {
                jSONObject = this.$visibilityChangeEvent;
                jSONObject.put("start_time", this.$startTime);
                jSONObject.put("duration", 0);
            }
            oneAgentEventDispatcher = this.this$0.eventDispatcher;
            oneAgentEventDispatcher.dispatchInternalEvent$com_dynatrace_agent_release(jSONObject, this.$sessionInformationMetrics);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
