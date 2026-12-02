package com.easytrip.user.core.datasource.addressesInvoices;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateAddressInvoiceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addressesInvoices.UpdateAddressInvoiceDatasource", f = "UpdateAddressInvoiceDatasource.kt", i = {0}, l = {32, 49}, m = "updateAddressInvoice", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class UpdateAddressInvoiceDatasource$updateAddressInvoice$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateAddressInvoiceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressInvoiceDatasource$updateAddressInvoice$1(UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource, Continuation<? super UpdateAddressInvoiceDatasource$updateAddressInvoice$1> continuation) {
        super(continuation);
        this.this$0 = updateAddressInvoiceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateAddressInvoice(null, null, null, null, null, null, null, null, null, null, null, this);
    }
}
