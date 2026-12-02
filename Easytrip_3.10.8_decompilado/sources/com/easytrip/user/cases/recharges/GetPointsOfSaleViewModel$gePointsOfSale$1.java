package com.easytrip.user.cases.recharges;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.recharges.GetPointsOfSaleDatasource;
import com.easytrip.user.core.models.recharges.PointsOfRechargeObject;
import com.easytrip.user.core.models.recharges.PointsOfSaleData;
import com.easytrip.user.core.models.recharges.PointsOfSaleResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Map;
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
/* compiled from: GetPointsOfSaleViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.recharges.GetPointsOfSaleViewModel$gePointsOfSale$1", f = "GetPointsOfSaleViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class GetPointsOfSaleViewModel$gePointsOfSale$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GetPointsOfSaleViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPointsOfSaleViewModel$gePointsOfSale$1(GetPointsOfSaleViewModel getPointsOfSaleViewModel, Continuation<? super GetPointsOfSaleViewModel$gePointsOfSale$1> continuation) {
        super(2, continuation);
        this.this$0 = getPointsOfSaleViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetPointsOfSaleViewModel$gePointsOfSale$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GetPointsOfSaleViewModel$gePointsOfSale$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetPointsOfSaleDatasource getPointsOfSaleDatasource;
        MutableLiveData mutableLiveData;
        PointsOfSaleResponse pointsOfSaleResponse;
        PointsOfSaleData data;
        Map<String, PointsOfRechargeObject> pointsOfRecharge;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getPointsOfSaleDatasource = this.this$0.getPointsOfSaleDatasource;
            this.label = 1;
            obj = getPointsOfSaleDatasource.getPointsOfSale(this);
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
        mutableLiveData = this.this$0._getPointsOfSaleResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (pointsOfSaleResponse = (PointsOfSaleResponse) resource.getData()) != null && (data = pointsOfSaleResponse.getData()) != null && (pointsOfRecharge = data.getPointsOfRecharge()) != null) {
            this.this$0.pointsOfRechargeMap = pointsOfRecharge;
        }
        return Unit.INSTANCE;
    }
}
