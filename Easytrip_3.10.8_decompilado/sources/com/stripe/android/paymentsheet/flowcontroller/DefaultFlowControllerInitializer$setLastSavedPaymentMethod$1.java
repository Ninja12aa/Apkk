package com.stripe.android.paymentsheet.flowcontroller;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DefaultFlowControllerInitializer.kt */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.flowcontroller.DefaultFlowControllerInitializer", f = "DefaultFlowControllerInitializer.kt", i = {0, 0, 0}, l = {155}, m = "setLastSavedPaymentMethod", n = {"prefsRepository", "paymentMethods", "isGooglePayReady"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes5.dex */
public final class DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultFlowControllerInitializer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1(DefaultFlowControllerInitializer defaultFlowControllerInitializer, Continuation<? super DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1> continuation) {
        super(continuation);
        this.this$0 = defaultFlowControllerInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object lastSavedPaymentMethod;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        lastSavedPaymentMethod = this.this$0.setLastSavedPaymentMethod(null, false, null, this);
        return lastSavedPaymentMethod;
    }
}
