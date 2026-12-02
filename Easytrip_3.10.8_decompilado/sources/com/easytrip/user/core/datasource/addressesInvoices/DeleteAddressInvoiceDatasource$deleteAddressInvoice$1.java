package com.easytrip.user.core.datasource.addressesInvoices;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeleteAddressInvoiceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addressesInvoices.DeleteAddressInvoiceDatasource", f = "DeleteAddressInvoiceDatasource.kt", i = {}, l = {21, 28}, m = "deleteAddressInvoice", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DeleteAddressInvoiceDatasource$deleteAddressInvoice$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeleteAddressInvoiceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAddressInvoiceDatasource$deleteAddressInvoice$1(DeleteAddressInvoiceDatasource deleteAddressInvoiceDatasource, Continuation<? super DeleteAddressInvoiceDatasource$deleteAddressInvoice$1> continuation) {
        super(continuation);
        this.this$0 = deleteAddressInvoiceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteAddressInvoice(null, this);
    }
}
