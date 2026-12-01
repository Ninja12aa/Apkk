package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ProductRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.ProductRepository", f = "ProductRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_12, 69, MotionEventCompat.AXIS_GENERIC_16}, m = "getProductShots", n = {"key", "code", "key", "code", "response", "$this$body$iv", "$i$f$body", "key", "code", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class ProductRepository$getProductShots$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductRepository$getProductShots$1(ProductRepository productRepository, Continuation<? super ProductRepository$getProductShots$1> continuation) {
        super(continuation);
        this.this$0 = productRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getProductShots(null, null, this);
    }
}
