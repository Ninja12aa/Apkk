package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ListProductsRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository", f = "ListProductsRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {33, 131, 37}, m = "getProductsSearch", n = {"idUser", "tag", "page", "idUser", "tag", "response", "$this$body$iv", "page", "$i$f$body", "idUser", "tag", "response", "page"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes3.dex */
final class ListProductsRepository$getProductsSearch$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ListProductsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductsRepository$getProductsSearch$1(ListProductsRepository listProductsRepository, Continuation<? super ListProductsRepository$getProductsSearch$1> continuation) {
        super(continuation);
        this.this$0 = listProductsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getProductsSearch(null, null, 0, this);
    }
}
