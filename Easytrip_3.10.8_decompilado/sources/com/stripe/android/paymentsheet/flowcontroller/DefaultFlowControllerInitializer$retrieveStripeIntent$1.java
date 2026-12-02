package com.stripe.android.paymentsheet.flowcontroller;

import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DefaultFlowControllerInitializer.kt */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.flowcontroller.DefaultFlowControllerInitializer", f = "DefaultFlowControllerInitializer.kt", i = {}, l = {Opcodes.ARETURN}, m = "retrieveStripeIntent", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DefaultFlowControllerInitializer$retrieveStripeIntent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultFlowControllerInitializer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlowControllerInitializer$retrieveStripeIntent$1(DefaultFlowControllerInitializer defaultFlowControllerInitializer, Continuation<? super DefaultFlowControllerInitializer$retrieveStripeIntent$1> continuation) {
        super(continuation);
        this.this$0 = defaultFlowControllerInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object retrieveStripeIntent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        retrieveStripeIntent = this.this$0.retrieveStripeIntent(null, this);
        return retrieveStripeIntent;
    }
}
