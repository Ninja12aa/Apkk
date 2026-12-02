package com.easytrip.user.cases.billingRFC;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.billingRFC.BillingRFCDatasource;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.models.billingRFC.BillingRFCResponse;
import com.easytrip.user.core.models.billingRFC.DataBillingRFC;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillingRFCViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.billingRFC.BillingRFCViewModel$getBillingRFC$1", f = "BillingRFCViewModel.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillingRFCViewModel$getBillingRFC$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BillingRFCViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingRFCViewModel$getBillingRFC$1(BillingRFCViewModel billingRFCViewModel, Continuation<? super BillingRFCViewModel$getBillingRFC$1> continuation) {
        super(2, continuation);
        this.this$0 = billingRFCViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingRFCViewModel$getBillingRFC$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillingRFCViewModel$getBillingRFC$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BillingRFCDatasource billingRFCDatasource;
        MutableLiveData mutableLiveData;
        BillingRFCResponse billingRFCResponse;
        DataBillingRFC data;
        List<AccountRFCList> accountRFCList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            billingRFCDatasource = this.this$0.billingRFCDatasource;
            this.label = 1;
            obj = billingRFCDatasource.getBillingRFC(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Resource resource = (Resource) obj;
        mutableLiveData = this.this$0._billingRFCResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (billingRFCResponse = (BillingRFCResponse) resource.getData()) != null && (data = billingRFCResponse.getData()) != null && (accountRFCList = data.getAccountRFCList()) != null) {
            BillingRFCViewModel billingRFCViewModel = this.this$0;
            billingRFCViewModel.accountRFCList = CollectionsKt.toMutableList((Collection) accountRFCList);
            List<AccountRFCList> list = accountRFCList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AccountRFCList) it.next()).getRfcNumber());
            }
            billingRFCViewModel.numberRfcList = CollectionsKt.toMutableList((Collection) arrayList);
        }
        return Unit.INSTANCE;
    }
}
