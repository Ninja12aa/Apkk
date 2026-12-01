package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CollectionRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.CollectionRepository", f = "CollectionRepository.kt", i = {1, 1, 1, 2}, l = {22, 39, 26}, m = "getCategoriesMenu", n = {"response", "$this$body$iv", "$i$f$body", "response"}, s = {"L$0", "L$1", "I$0", "L$0"})
/* loaded from: classes3.dex */
final class CollectionRepository$getCategoriesMenu$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CollectionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CollectionRepository$getCategoriesMenu$1(CollectionRepository collectionRepository, Continuation<? super CollectionRepository$getCategoriesMenu$1> continuation) {
        super(continuation);
        this.this$0 = collectionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCategoriesMenu(this);
    }
}
