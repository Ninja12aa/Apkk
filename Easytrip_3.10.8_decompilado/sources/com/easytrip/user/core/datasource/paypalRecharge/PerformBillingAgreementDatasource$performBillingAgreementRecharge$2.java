package com.easytrip.user.core.datasource.paypalRecharge;

import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementResponse;
import com.easytrip.user.core.util.Resource;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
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
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PerformBillingAgreementDatasource.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.paypalRecharge.PerformBillingAgreementDatasource$performBillingAgreementRecharge$2", f = "PerformBillingAgreementDatasource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class PerformBillingAgreementDatasource$performBillingAgreementRecharge$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends PerformBillingAgreementResponse>>, Object> {
    final /* synthetic */ Response<PerformBillingAgreementResponse> $response;
    int label;
    final /* synthetic */ PerformBillingAgreementDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformBillingAgreementDatasource$performBillingAgreementRecharge$2(Response<PerformBillingAgreementResponse> response, PerformBillingAgreementDatasource performBillingAgreementDatasource, Continuation<? super PerformBillingAgreementDatasource$performBillingAgreementRecharge$2> continuation) {
        super(2, continuation);
        this.$response = response;
        this.this$0 = performBillingAgreementDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerformBillingAgreementDatasource$performBillingAgreementRecharge$2(this.$response, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<? extends PerformBillingAgreementResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Resource<PerformBillingAgreementResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Resource<PerformBillingAgreementResponse>> continuation) {
        return ((PerformBillingAgreementDatasource$performBillingAgreementRecharge$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        ResponseBody errorBody = this.$response.errorBody();
        String string = errorBody != null ? errorBody.string() : null;
        if (string != null) {
            PerformBillingAgreementDatasource performBillingAgreementDatasource = this.this$0;
            JSONObject jSONObject = new JSONObject(string);
            ?? string2 = jSONObject.getString("message");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            objectRef.element = string2;
            Object obj2 = objectRef.element;
            try {
                str = jSONObject.getString("status");
            } catch (JSONException unused) {
                str = "";
            }
            objectRef.element = obj2 + str;
            Object obj3 = objectRef.element;
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                str2 = performBillingAgreementDatasource.convertArrayJSON2String(jSONObject2, BaseSheetViewModel.SAVE_AMOUNT);
            } catch (JSONException unused2) {
            }
            objectRef.element = obj3 + str2;
        }
        return Resource.Companion.error$default(Resource.INSTANCE, (String) objectRef.element, null, null, this.$response.code(), 6, null);
    }
}
