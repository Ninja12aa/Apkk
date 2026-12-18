package com.dynatrace.agent.communication.preprocessing;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DispatchableDataProvider.kt */
/* loaded from: classes.dex */
public final class DispatchableDataProvider$preSelectData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DispatchableDataProvider this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatchableDataProvider$preSelectData$1(DispatchableDataProvider dispatchableDataProvider, Continuation continuation) {
        super(continuation);
        this.this$0 = dispatchableDataProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.preSelectData$com_dynatrace_agent_release(null, 0, this);
    }
}
