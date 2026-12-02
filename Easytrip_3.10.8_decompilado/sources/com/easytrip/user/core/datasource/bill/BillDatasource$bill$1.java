package com.easytrip.user.core.datasource.bill;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.bill.BillDatasource", f = "BillDatasource.kt", i = {}, l = {22, 29}, m = "bill", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillDatasource$bill$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BillDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillDatasource$bill$1(BillDatasource billDatasource, Continuation<? super BillDatasource$bill$1> continuation) {
        super(continuation);
        this.this$0 = billDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bill(null, this);
    }
}
