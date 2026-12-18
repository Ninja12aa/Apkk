package com.dynatrace.agent.view;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: ViewContextManager.kt */
/* loaded from: classes.dex */
final class ViewContextManager$storeContext$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $detectedName;
    final /* synthetic */ String $viewName;
    int label;
    final /* synthetic */ ViewContextManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewContextManager$storeContext$1(ViewContextManager viewContextManager, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.this$0 = viewContextManager;
        this.$viewName = str;
        this.$detectedName = str2;
    }

    public final Continuation create(Continuation continuation) {
        return new ViewContextManager$storeContext$1(this.this$0, this.$viewName, this.$detectedName, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ViewContextManager$storeContext$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.startNavigationFromCurrentView();
            this.this$0.summarizeAndResetViewContext();
            this.this$0.createViewContext(this.$viewName, this.$detectedName);
            this.this$0.finalizeNavigation();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
