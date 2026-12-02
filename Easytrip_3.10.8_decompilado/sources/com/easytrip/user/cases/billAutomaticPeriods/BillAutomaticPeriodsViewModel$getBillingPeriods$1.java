package com.easytrip.user.cases.billAutomaticPeriods;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.billAutomaticPeriods.BillAutomaticPeriodsDatasource;
import com.easytrip.user.core.models.billAutomaticPeriods.BillAutomaticPeriodsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillAutomaticPeriodsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.billAutomaticPeriods.BillAutomaticPeriodsViewModel$getBillingPeriods$1", f = "BillAutomaticPeriodsViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillAutomaticPeriodsViewModel$getBillingPeriods$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BillAutomaticPeriodsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillAutomaticPeriodsViewModel$getBillingPeriods$1(BillAutomaticPeriodsViewModel billAutomaticPeriodsViewModel, Continuation<? super BillAutomaticPeriodsViewModel$getBillingPeriods$1> continuation) {
        super(2, continuation);
        this.this$0 = billAutomaticPeriodsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillAutomaticPeriodsViewModel$getBillingPeriods$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillAutomaticPeriodsViewModel$getBillingPeriods$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BillAutomaticPeriodsDatasource billAutomaticPeriodsDatasource;
        MutableLiveData mutableLiveData;
        BillAutomaticPeriodsResponse billAutomaticPeriodsResponse;
        Map<String, String> data;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            billAutomaticPeriodsDatasource = this.this$0.billAutomaticPeriodsDatasource;
            this.label = 1;
            obj = billAutomaticPeriodsDatasource.getBillAutomaticRechargePeriods(this);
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
        mutableLiveData = this.this$0._billingPeriodsResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (billAutomaticPeriodsResponse = (BillAutomaticPeriodsResponse) resource.getData()) != null && (data = billAutomaticPeriodsResponse.getData()) != null) {
            this.this$0.periodsObjMap = MapsKt.toMutableMap(data);
        }
        return Unit.INSTANCE;
    }
}
