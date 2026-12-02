package com.easytrip.user.core.datasource.billAutomatic;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillAutomaticDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.billAutomatic.BillAutomaticDatasource", f = "BillAutomaticDatasource.kt", i = {0}, l = {50, 58}, m = "billAutomatic", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class BillAutomaticDatasource$billAutomatic$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BillAutomaticDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillAutomaticDatasource$billAutomatic$1(BillAutomaticDatasource billAutomaticDatasource, Continuation<? super BillAutomaticDatasource$billAutomatic$1> continuation) {
        super(continuation);
        this.this$0 = billAutomaticDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.billAutomatic(null, null, this);
    }
}
