package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ProductViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel", f = "ProductViewModel.kt", i = {}, l = {113}, m = "clearSuccess", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductViewModel$clearSuccess$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductViewModel$clearSuccess$1(ProductViewModel productViewModel, Continuation<? super ProductViewModel$clearSuccess$1> continuation) {
        super(continuation);
        this.this$0 = productViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object clearSuccess;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        clearSuccess = this.this$0.clearSuccess(this);
        return clearSuccess;
    }
}
