package com.grupopakar.zapateriaspakarapp.repository;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: ProductRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.ProductRepository", f = "ProductRepository.kt", i = {0, 1, 1, 1, 1, 2, 2}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 69, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m = "savePreferences", n = {"preferencesDTO", "preferencesDTO", "response", "$this$body$iv", "$i$f$body", "preferencesDTO", "response"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1"})
/* loaded from: classes3.dex */
final class ProductRepository$savePreferences$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProductRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductRepository$savePreferences$1(ProductRepository productRepository, Continuation<? super ProductRepository$savePreferences$1> continuation) {
        super(continuation);
        this.this$0 = productRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.savePreferences(null, this);
    }
}
