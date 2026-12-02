package com.easytrip.user.cases.mytrips;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.mytrips.DisputeReasonsDatasource;
import com.easytrip.user.core.models.mytrips.DisputeReasonsResponse;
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
/* compiled from: DisputeReasonsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.mytrips.DisputeReasonsViewModel$getDisputeReasons$1", f = "DisputeReasonsViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DisputeReasonsViewModel$getDisputeReasons$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DisputeReasonsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisputeReasonsViewModel$getDisputeReasons$1(DisputeReasonsViewModel disputeReasonsViewModel, Continuation<? super DisputeReasonsViewModel$getDisputeReasons$1> continuation) {
        super(2, continuation);
        this.this$0 = disputeReasonsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisputeReasonsViewModel$getDisputeReasons$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisputeReasonsViewModel$getDisputeReasons$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisputeReasonsDatasource disputeReasonsDatasource;
        MutableLiveData mutableLiveData;
        DisputeReasonsResponse disputeReasonsResponse;
        Map<String, String> data;
        Set<String> keySet;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            disputeReasonsDatasource = this.this$0.disputeReasonsDatasource;
            this.label = 1;
            obj = disputeReasonsDatasource.getDisputeReasons(this);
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
        mutableLiveData = this.this$0._disputeReasonsResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS && (disputeReasonsResponse = (DisputeReasonsResponse) resource.getData()) != null && (data = disputeReasonsResponse.getData()) != null && (keySet = data.keySet()) != null) {
            this.this$0.disputeReasonsKeysList = CollectionsKt.toMutableList((Collection) keySet);
        }
        return Unit.INSTANCE;
    }
}
