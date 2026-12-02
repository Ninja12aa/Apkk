package com.easytrip.user.cases.addressesInvoices.update;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.addressesInvoices.UpdateAddressInvoiceDatasource;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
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
/* compiled from: UpdateAddressInvoiceViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.addressesInvoices.update.UpdateAddressInvoiceViewModel$updateAddressInvoice$1", f = "UpdateAddressInvoiceViewModel.kt", i = {}, l = {Opcodes.I2D}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class UpdateAddressInvoiceViewModel$updateAddressInvoice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ UpdateAddressInvoiceViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressInvoiceViewModel$updateAddressInvoice$1(UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel, Continuation<? super UpdateAddressInvoiceViewModel$updateAddressInvoice$1> continuation) {
        super(2, continuation);
        this.this$0 = updateAddressInvoiceViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateAddressInvoiceViewModel$updateAddressInvoice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateAddressInvoiceViewModel$updateAddressInvoice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource;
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
        String str11;
        Object updateAddressInvoice;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            updateAddressInvoiceDatasource = this.this$0.updateAddressInvoiceDatasource;
            str = this.this$0.rfcId;
            str2 = this.this$0.businessName;
            str3 = this.this$0.newRfc;
            str4 = this.this$0.fiscalRegimen;
            str5 = this.this$0.cfdi;
            str6 = this.this$0.address;
            str7 = this.this$0.postcode;
            str8 = this.this$0.state;
            str9 = this.this$0.city;
            str10 = this.this$0.suburb;
            str11 = this.this$0.references;
            this.label = 1;
            updateAddressInvoice = updateAddressInvoiceDatasource.updateAddressInvoice(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, this);
            if (updateAddressInvoice == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            updateAddressInvoice = obj;
        }
        mutableLiveData = this.this$0._updateAddressInvoiceResource;
        mutableLiveData.setValue(new Event((Resource) updateAddressInvoice, null, 2, null));
        return Unit.INSTANCE;
    }
}
