package com.easytrip.user.core.datasource.invoicesCancelReasons;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvoicesCancelReasonsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.invoicesCancelReasons.InvoicesCancelReasonsDatasource", f = "InvoicesCancelReasonsDatasource.kt", i = {}, l = {19, 25}, m = "getInvoicesCancelReasons", n = {}, s = {})
/* loaded from: classes3.dex */
public final class InvoicesCancelReasonsDatasource$getInvoicesCancelReasons$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InvoicesCancelReasonsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoicesCancelReasonsDatasource$getInvoicesCancelReasons$1(InvoicesCancelReasonsDatasource invoicesCancelReasonsDatasource, Continuation<? super InvoicesCancelReasonsDatasource$getInvoicesCancelReasons$1> continuation) {
        super(continuation);
        this.this$0 = invoicesCancelReasonsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getInvoicesCancelReasons(this);
    }
}
