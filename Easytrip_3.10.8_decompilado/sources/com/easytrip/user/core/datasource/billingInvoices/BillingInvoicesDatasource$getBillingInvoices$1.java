package com.easytrip.user.core.datasource.billingInvoices;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillingInvoicesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.billingInvoices.BillingInvoicesDatasource", f = "BillingInvoicesDatasource.kt", i = {}, l = {23, 31}, m = "getBillingInvoices", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillingInvoicesDatasource$getBillingInvoices$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BillingInvoicesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingInvoicesDatasource$getBillingInvoices$1(BillingInvoicesDatasource billingInvoicesDatasource, Continuation<? super BillingInvoicesDatasource$getBillingInvoices$1> continuation) {
        super(continuation);
        this.this$0 = billingInvoicesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getBillingInvoices(null, null, this);
    }
}
