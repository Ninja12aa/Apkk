package com.grupopakar.zapateriaspakarapp.repository;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BagRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.BagRepository", f = "BagRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {MlKitException.NOT_ENOUGH_SPACE, 235, 105}, m = "deleteProductBagStore", n = {"codeVariant", "idUser", "idLine", "codeVariant", "idUser", "response", "$this$body$iv", "idLine", "$i$f$body", "codeVariant", "idUser", "response", "idLine"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes3.dex */
final class BagRepository$deleteProductBagStore$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BagRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagRepository$deleteProductBagStore$1(BagRepository bagRepository, Continuation<? super BagRepository$deleteProductBagStore$1> continuation) {
        super(continuation);
        this.this$0 = bagRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteProductBagStore(null, 0, null, this);
    }
}
