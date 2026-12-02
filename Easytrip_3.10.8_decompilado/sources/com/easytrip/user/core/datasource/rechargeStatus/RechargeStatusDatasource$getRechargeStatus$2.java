package com.easytrip.user.core.datasource.rechargeStatus;

import com.easytrip.user.core.models.rechargeStatus.RechargeStatusResponse;
import com.easytrip.user.core.util.Resource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RechargeStatusDatasource.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.rechargeStatus.RechargeStatusDatasource$getRechargeStatus$2", f = "RechargeStatusDatasource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RechargeStatusDatasource$getRechargeStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends RechargeStatusResponse>>, Object> {
    final /* synthetic */ Response<RechargeStatusResponse> $response;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeStatusDatasource$getRechargeStatus$2(Response<RechargeStatusResponse> response, Continuation<? super RechargeStatusDatasource$getRechargeStatus$2> continuation) {
        super(2, continuation);
        this.$response = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RechargeStatusDatasource$getRechargeStatus$2(this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<? extends RechargeStatusResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Resource<RechargeStatusResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Resource<RechargeStatusResponse>> continuation) {
        return ((RechargeStatusDatasource$getRechargeStatus$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ResponseBody errorBody = this.$response.errorBody();
        String string = errorBody != null ? errorBody.string() : null;
        if (string != null) {
            ?? string2 = new JSONObject(string).getString("message");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            objectRef.element = string2;
        }
        return Resource.Companion.error$default(Resource.INSTANCE, (String) objectRef.element, null, null, this.$response.code(), 6, null);
    }
}
