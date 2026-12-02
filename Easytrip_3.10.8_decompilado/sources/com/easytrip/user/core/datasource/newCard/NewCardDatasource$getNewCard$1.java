package com.easytrip.user.core.datasource.newCard;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NewCardDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.newCard.NewCardDatasource", f = "NewCardDatasource.kt", i = {}, l = {18, 24}, m = "getNewCard", n = {}, s = {})
/* loaded from: classes3.dex */
public final class NewCardDatasource$getNewCard$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NewCardDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCardDatasource$getNewCard$1(NewCardDatasource newCardDatasource, Continuation<? super NewCardDatasource$getNewCard$1> continuation) {
        super(continuation);
        this.this$0 = newCardDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getNewCard(this);
    }
}
