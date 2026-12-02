package com.easytrip.user.core.datasource.deleteCard;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeleteCardDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.deleteCard.DeleteCardDatasource", f = "DeleteCardDatasource.kt", i = {}, l = {20, 27}, m = "deleteCard", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DeleteCardDatasource$deleteCard$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeleteCardDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteCardDatasource$deleteCard$1(DeleteCardDatasource deleteCardDatasource, Continuation<? super DeleteCardDatasource$deleteCard$1> continuation) {
        super(continuation);
        this.this$0 = deleteCardDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteCard(null, this);
    }
}
