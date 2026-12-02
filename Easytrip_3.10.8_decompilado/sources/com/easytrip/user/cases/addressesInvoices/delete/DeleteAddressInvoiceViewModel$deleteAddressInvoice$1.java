package com.easytrip.user.cases.addressesInvoices.delete;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.addressesInvoices.DeleteAddressInvoiceDatasource;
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
/* compiled from: DeleteAddressInvoiceViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.addressesInvoices.delete.DeleteAddressInvoiceViewModel$deleteAddressInvoice$1", f = "DeleteAddressInvoiceViewModel.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DeleteAddressInvoiceViewModel$deleteAddressInvoice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $rfcId;
    int label;
    final /* synthetic */ DeleteAddressInvoiceViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAddressInvoiceViewModel$deleteAddressInvoice$1(DeleteAddressInvoiceViewModel deleteAddressInvoiceViewModel, String str, Continuation<? super DeleteAddressInvoiceViewModel$deleteAddressInvoice$1> continuation) {
        super(2, continuation);
        this.this$0 = deleteAddressInvoiceViewModel;
        this.$rfcId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteAddressInvoiceViewModel$deleteAddressInvoice$1(this.this$0, this.$rfcId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DeleteAddressInvoiceViewModel$deleteAddressInvoice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DeleteAddressInvoiceDatasource deleteAddressInvoiceDatasource;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            deleteAddressInvoiceDatasource = this.this$0.deleteAddressInvoiceDatasource;
            this.label = 1;
            obj = deleteAddressInvoiceDatasource.deleteAddressInvoice(this.$rfcId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._deleteAddressInvoiceResource;
        mutableLiveData.setValue(new Event((Resource) obj, null, 2, null));
        return Unit.INSTANCE;
    }
}
