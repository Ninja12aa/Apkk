package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ListProductViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel", f = "ListProductViewModel.kt", i = {0, 0}, l = {250}, m = "deleteHistorySearch", n = {"dataStoreManager", "word"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class ListProductViewModel$deleteHistorySearch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$deleteHistorySearch$1(ListProductViewModel listProductViewModel, Continuation<? super ListProductViewModel$deleteHistorySearch$1> continuation) {
        super(continuation);
        this.this$0 = listProductViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteHistorySearch(null, null, this);
    }
}
