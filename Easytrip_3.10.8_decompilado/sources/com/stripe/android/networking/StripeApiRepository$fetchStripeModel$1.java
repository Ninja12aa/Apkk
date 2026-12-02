package com.stripe.android.networking;

import com.stripe.android.core.model.StripeModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StripeApiRepository.kt */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.networking.StripeApiRepository", f = "StripeApiRepository.kt", i = {}, l = {1250}, m = "fetchStripeModel", n = {}, s = {})
/* loaded from: classes5.dex */
public final class StripeApiRepository$fetchStripeModel$1<ModelType extends StripeModel> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StripeApiRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StripeApiRepository$fetchStripeModel$1(StripeApiRepository stripeApiRepository, Continuation<? super StripeApiRepository$fetchStripeModel$1> continuation) {
        super(continuation);
        this.this$0 = stripeApiRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchStripeModel;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchStripeModel = this.this$0.fetchStripeModel(null, null, null, this);
        return fetchStripeModel;
    }
}
