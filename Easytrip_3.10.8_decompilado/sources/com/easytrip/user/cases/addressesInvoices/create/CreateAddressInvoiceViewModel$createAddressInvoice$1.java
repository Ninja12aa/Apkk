package com.easytrip.user.cases.addressesInvoices.create;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.addressesInvoices.CreateAddressInvoiceDatasource;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CreateAddressInvoiceViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.addressesInvoices.create.CreateAddressInvoiceViewModel$createAddressInvoice$1", f = "CreateAddressInvoiceViewModel.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CreateAddressInvoiceViewModel$createAddressInvoice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreateAddressInvoiceViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAddressInvoiceViewModel$createAddressInvoice$1(CreateAddressInvoiceViewModel createAddressInvoiceViewModel, Continuation<? super CreateAddressInvoiceViewModel$createAddressInvoice$1> continuation) {
        super(2, continuation);
        this.this$0 = createAddressInvoiceViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateAddressInvoiceViewModel$createAddressInvoice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CreateAddressInvoiceViewModel$createAddressInvoice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CreateAddressInvoiceDatasource createAddressInvoiceDatasource;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object createAddressInvoice;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            createAddressInvoiceDatasource = this.this$0.createAdressInvoiceDatasource;
            str = this.this$0.businessName;
            str2 = this.this$0.rfc;
            str3 = this.this$0.fiscalRegimen;
            str4 = this.this$0.cfdi;
            str5 = this.this$0.address;
            str6 = this.this$0.postcode;
            str7 = this.this$0.state;
            str8 = this.this$0.city;
            str9 = this.this$0.suburb;
            str10 = this.this$0.references;
            this.label = 1;
            createAddressInvoice = createAddressInvoiceDatasource.createAddressInvoice(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, this);
            if (createAddressInvoice == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            createAddressInvoice = obj;
        }
        mutableLiveData = this.this$0._createAddressInvoiceResource;
        mutableLiveData.setValue(new Event((Resource) createAddressInvoice, null, 2, null));
        return Unit.INSTANCE;
    }
}
