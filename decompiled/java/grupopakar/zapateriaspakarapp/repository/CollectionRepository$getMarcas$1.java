package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CollectionRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.CollectionRepository", f = "CollectionRepository.kt", i = {0, 1, 1, 1, 1, 2, 2}, l = {31, 39, 35}, m = "getMarcas", n = {"idCollection", "response", "$this$body$iv", "idCollection", "$i$f$body", "response", "idCollection"}, s = {"I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "I$0"})
/* loaded from: classes3.dex */
final class CollectionRepository$getMarcas$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CollectionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CollectionRepository$getMarcas$1(CollectionRepository collectionRepository, Continuation<? super CollectionRepository$getMarcas$1> continuation) {
        super(continuation);
        this.this$0 = collectionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getMarcas(0, this);
    }
}
