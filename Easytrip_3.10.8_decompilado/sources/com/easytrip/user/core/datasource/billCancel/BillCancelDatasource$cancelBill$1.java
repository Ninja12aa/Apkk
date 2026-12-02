package com.easytrip.user.core.datasource.billCancel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillCancelDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.billCancel.BillCancelDatasource", f = "BillCancelDatasource.kt", i = {}, l = {23, 32}, m = "cancelBill", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillCancelDatasource$cancelBill$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BillCancelDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillCancelDatasource$cancelBill$1(BillCancelDatasource billCancelDatasource, Continuation<? super BillCancelDatasource$cancelBill$1> continuation) {
        super(continuation);
        this.this$0 = billCancelDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cancelBill(null, null, null, this);
    }
}
