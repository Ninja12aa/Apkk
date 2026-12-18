package com.dynatrace.agent.view;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewContextManager.kt */
/* loaded from: classes.dex */
public final class ViewContextManager$storeContext$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ JSONObject $fields;
    int label;
    final /* synthetic */ ViewContextManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewContextManager$storeContext$2(ViewContextManager viewContextManager, JSONObject jSONObject, Continuation continuation) {
        super(1, continuation);
        this.this$0 = viewContextManager;
        this.$fields = jSONObject;
    }

    public final Continuation create(Continuation continuation) {
        return new ViewContextManager$storeContext$2(this.this$0, this.$fields, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((ViewContextManager$storeContext$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.startNavigationFromCurrentView();
            this.this$0.summarizeAndResetViewContext();
            this.this$0.createViewContext(this.$fields);
            this.this$0.finalizeNavigation();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
