package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ListProductsRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository", f = "ListProductsRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {96, 131, 100}, m = "deleteFavorite", n = {"key", "idUser", "key", "idUser", "response", "$this$body$iv", "$i$f$body", "key", "idUser", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class ListProductsRepository$deleteFavorite$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ListProductsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductsRepository$deleteFavorite$1(ListProductsRepository listProductsRepository, Continuation<? super ListProductsRepository$deleteFavorite$1> continuation) {
        super(continuation);
        this.this$0 = listProductsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteFavorite(null, null, this);
    }
}
