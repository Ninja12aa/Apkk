package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BagRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.BagRepository", f = "BagRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {164, 235, 168}, m = "getLinkKueski", n = {"idOrder", "new", "idAddress", "idOrder", "response", "$this$body$iv", "new", "idAddress", "$i$f$body", "idOrder", "response", "new", "idAddress"}, s = {"L$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0"})
/* loaded from: classes3.dex */
final class BagRepository$getLinkKueski$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BagRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagRepository$getLinkKueski$1(BagRepository bagRepository, Continuation<? super BagRepository$getLinkKueski$1> continuation) {
        super(continuation);
        this.this$0 = bagRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getLinkKueski(null, false, 0, this);
    }
}
