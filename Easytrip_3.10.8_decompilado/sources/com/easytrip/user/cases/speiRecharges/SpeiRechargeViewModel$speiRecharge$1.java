package com.easytrip.user.cases.speiRecharges;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.speiRecharge.SpeiRechargeDatasource;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeRequest;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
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
/* compiled from: SpeiRechargeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.speiRecharges.SpeiRechargeViewModel$speiRecharge$1", f = "SpeiRechargeViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SpeiRechargeViewModel$speiRecharge$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SpeiRechargeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeiRechargeViewModel$speiRecharge$1(SpeiRechargeViewModel speiRechargeViewModel, Continuation<? super SpeiRechargeViewModel$speiRecharge$1> continuation) {
        super(2, continuation);
        this.this$0 = speiRechargeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeiRechargeViewModel$speiRecharge$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeiRechargeViewModel$speiRecharge$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SpeiRechargeDatasource speiRechargeDatasource;
        String str;
        String convertToDoubleSpeiRecharge;
        String str2;
        boolean z;
        MutableLiveData mutableLiveData;
        ReviewAppManager reviewAppManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            speiRechargeDatasource = this.this$0.speiRechargeDatasource;
            SpeiRechargeViewModel speiRechargeViewModel = this.this$0;
            str = speiRechargeViewModel.amount;
            convertToDoubleSpeiRecharge = speiRechargeViewModel.convertToDoubleSpeiRecharge(str);
            str2 = this.this$0.extraCharge;
            z = this.this$0.reqCancelPreviousBK;
            this.label = 1;
            obj = speiRechargeDatasource.speiRecharge(new SpeiRechargeRequest(convertToDoubleSpeiRecharge, str2, z), this);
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
        mutableLiveData = this.this$0._speiRecharge;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS) {
            reviewAppManager = this.this$0.reviewAppManager;
            reviewAppManager.persistCounteReview(1);
        }
        return Unit.INSTANCE;
    }
}
