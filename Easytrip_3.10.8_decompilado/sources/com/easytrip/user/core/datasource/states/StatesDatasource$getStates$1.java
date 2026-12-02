package com.easytrip.user.core.datasource.states;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StatesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.states.StatesDatasource", f = "StatesDatasource.kt", i = {}, l = {20, 26}, m = "getStates", n = {}, s = {})
/* loaded from: classes3.dex */
public final class StatesDatasource$getStates$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StatesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatesDatasource$getStates$1(StatesDatasource statesDatasource, Continuation<? super StatesDatasource$getStates$1> continuation) {
        super(continuation);
        this.this$0 = statesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getStates(this);
    }
}
