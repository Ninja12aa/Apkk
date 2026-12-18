package com.dynatrace.agent.view;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewContextManager.kt */
/* loaded from: classes.dex */
public final class ViewContextManager$clearContext$1 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ ViewContextManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewContextManager$clearContext$1(ViewContextManager viewContextManager, Continuation continuation) {
        super(1, continuation);
        this.this$0 = viewContextManager;
    }

    public final Continuation create(Continuation continuation) {
        return new ViewContextManager$clearContext$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ViewContextManager$clearContext$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.startNavigationFromCurrentView();
            this.this$0.summarizeAndResetViewContext();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
