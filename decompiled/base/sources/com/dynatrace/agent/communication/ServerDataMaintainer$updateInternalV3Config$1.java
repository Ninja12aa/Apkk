package com.dynatrace.agent.communication;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ServerDataMaintainer.kt */
/* loaded from: classes.dex */
public final class ServerDataMaintainer$updateInternalV3Config$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ServerDataMaintainer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerDataMaintainer$updateInternalV3Config$1(ServerDataMaintainer serverDataMaintainer, Continuation continuation) {
        super(continuation);
        this.this$0 = serverDataMaintainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateInternalV3Config;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateInternalV3Config = this.this$0.updateInternalV3Config(null, false, this);
        return updateInternalV3Config;
    }
}
