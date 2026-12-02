package com.easytrip.user.cases.operationsStatus;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.operationsStatus.OperationsStatusDatasource;
import com.easytrip.user.core.models.operationsStatus.OperationsStatusResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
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
/* compiled from: OperationsStatusViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.operationsStatus.OperationsStatusViewModel$getOperationsStatus$1", f = "OperationsStatusViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class OperationsStatusViewModel$getOperationsStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OperationsStatusViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationsStatusViewModel$getOperationsStatus$1(OperationsStatusViewModel operationsStatusViewModel, Continuation<? super OperationsStatusViewModel$getOperationsStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = operationsStatusViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OperationsStatusViewModel$getOperationsStatus$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OperationsStatusViewModel$getOperationsStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OperationsStatusDatasource operationsStatusDatasource;
        MutableLiveData mutableLiveData;
        OperationsStatusResponse operationsStatusResponse;
        Map<String, String> data;
        Set<String> keySet;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            operationsStatusDatasource = this.this$0.operationsStatusDatasource;
            this.label = 1;
            obj = operationsStatusDatasource.getOperationsStatus(this);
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
        mutableLiveData = this.this$0._operationsStatusResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (operationsStatusResponse = (OperationsStatusResponse) resource.getData()) != null && (data = operationsStatusResponse.getData()) != null && (keySet = data.keySet()) != null) {
            this.this$0.operationsStatusKeysList = CollectionsKt.toMutableList((Collection) keySet);
        }
        return Unit.INSTANCE;
    }
}
