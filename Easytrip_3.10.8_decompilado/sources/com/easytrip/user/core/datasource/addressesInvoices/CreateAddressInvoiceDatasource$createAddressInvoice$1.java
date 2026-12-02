package com.easytrip.user.core.datasource.addressesInvoices;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CreateAddressInvoiceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addressesInvoices.CreateAddressInvoiceDatasource", f = "CreateAddressInvoiceDatasource.kt", i = {0}, l = {31, 47}, m = "createAddressInvoice", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class CreateAddressInvoiceDatasource$createAddressInvoice$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreateAddressInvoiceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAddressInvoiceDatasource$createAddressInvoice$1(CreateAddressInvoiceDatasource createAddressInvoiceDatasource, Continuation<? super CreateAddressInvoiceDatasource$createAddressInvoice$1> continuation) {
        super(continuation);
        this.this$0 = createAddressInvoiceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createAddressInvoice(null, null, null, null, null, null, null, null, null, null, this);
    }
}
