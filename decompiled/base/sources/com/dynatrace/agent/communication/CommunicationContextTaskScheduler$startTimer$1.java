package com.dynatrace.agent.communication;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommunicationContextTaskScheduler.kt */
/* loaded from: classes.dex */
public final class CommunicationContextTaskScheduler$startTimer$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunicationContextTaskScheduler this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationContextTaskScheduler$startTimer$1(CommunicationContextTaskScheduler communicationContextTaskScheduler, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communicationContextTaskScheduler;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunicationContextTaskScheduler$startTimer$1 communicationContextTaskScheduler$startTimer$1 = new CommunicationContextTaskScheduler$startTimer$1(this.this$0, this.$block, continuation);
        communicationContextTaskScheduler$startTimer$1.L$0 = obj;
        return communicationContextTaskScheduler$startTimer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommunicationContextTaskScheduler$startTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r7.invoke(r6) != r0) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:6:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope2;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    j = this.this$0.schedulingTime;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.m497delayVtjQ1oo(j, this) != coroutine_suspended) {
                        coroutineScope2 = coroutineScope;
                        Function1 function1 = this.$block;
                        this.L$0 = coroutineScope2;
                        this.label = 2;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            Function1 function12 = this.$block;
            this.L$0 = coroutineScope2;
            this.label = 2;
        }
    }
}
