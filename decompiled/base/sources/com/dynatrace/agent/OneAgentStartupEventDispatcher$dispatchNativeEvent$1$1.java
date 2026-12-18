package com.dynatrace.agent;

import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OneAgentStartupEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SessionInformationMetrics $sessionInformationMetrics;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OneAgentStartupEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1(OneAgentStartupEventDispatcher oneAgentStartupEventDispatcher, SessionInformationMetrics sessionInformationMetrics, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oneAgentStartupEventDispatcher;
        this.$sessionInformationMetrics = sessionInformationMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1 oneAgentStartupEventDispatcher$dispatchNativeEvent$1$1 = new OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1(this.this$0, this.$sessionInformationMetrics, continuation);
        oneAgentStartupEventDispatcher$dispatchNativeEvent$1$1.L$0 = obj;
        return oneAgentStartupEventDispatcher$dispatchNativeEvent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        CoroutineScope coroutineScope;
        JSONObject jSONObject;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                j = this.this$0.cacheTimeMillis;
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            OneAgentStartupEventDispatcher oneAgentStartupEventDispatcher = this.this$0;
            SessionInformationMetrics sessionInformationMetrics = this.$sessionInformationMetrics;
            synchronized (oneAgentStartupEventDispatcher) {
                try {
                    jSONObject = oneAgentStartupEventDispatcher.pendingEvent;
                    if (jSONObject != null && CoroutineScopeKt.isActive(coroutineScope)) {
                        oneAgentStartupEventDispatcher.verifyDataPrivacyAndSendEvent(jSONObject, sessionInformationMetrics);
                    }
                    oneAgentStartupEventDispatcher.resetPendingEvent();
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (Exception e) {
            Utility.devLog("dtxDispatchingEvents", "Native startupEvent is stopped to be processed", e);
        }
        return Unit.INSTANCE;
    }
}
