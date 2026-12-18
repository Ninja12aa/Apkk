package com.dynatrace.agent;

import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.db.EventRecord;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OneAgentEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentEventDispatcher$storeEvent$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ EventRecord $eventRecord;
    int label;
    final /* synthetic */ OneAgentEventDispatcher this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentEventDispatcher$storeEvent$1(OneAgentEventDispatcher oneAgentEventDispatcher, EventRecord eventRecord, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oneAgentEventDispatcher;
        this.$eventRecord = eventRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OneAgentEventDispatcher$storeEvent$1(this.this$0, this.$eventRecord, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OneAgentEventDispatcher$storeEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EventDatabaseDataSource eventDatabaseDataSource;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            eventDatabaseDataSource = this.this$0.eventDatabase;
            EventRecord eventRecord = this.$eventRecord;
            Utility.devLog("dtxDispatchingEvents", "storing event: " + eventRecord);
            this.label = 1;
            if (eventDatabaseDataSource.put(eventRecord, this) == coroutine_suspended) {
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
}
