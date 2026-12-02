package com.easytrip.user.core.datasource.addressesInvoices;

import com.easytrip.user.core.models.addressesInvoices.update.UpdateAddressInvoiceResponse;
import com.easytrip.user.core.util.Resource;
import com.facebook.internal.ServerProtocol;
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
/* compiled from: UpdateAddressInvoiceDatasource.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addressesInvoices.UpdateAddressInvoiceDatasource$updateAddressInvoice$2", f = "UpdateAddressInvoiceDatasource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class UpdateAddressInvoiceDatasource$updateAddressInvoice$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resource<? extends UpdateAddressInvoiceResponse>>, Object> {
    final /* synthetic */ Response<UpdateAddressInvoiceResponse> $response;
    int label;
    final /* synthetic */ UpdateAddressInvoiceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressInvoiceDatasource$updateAddressInvoice$2(Response<UpdateAddressInvoiceResponse> response, UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource, Continuation<? super UpdateAddressInvoiceDatasource$updateAddressInvoice$2> continuation) {
        super(2, continuation);
        this.$response = response;
        this.this$0 = updateAddressInvoiceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateAddressInvoiceDatasource$updateAddressInvoice$2(this.$response, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Resource<? extends UpdateAddressInvoiceResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Resource<UpdateAddressInvoiceResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Resource<UpdateAddressInvoiceResponse>> continuation) {
        return ((UpdateAddressInvoiceDatasource$updateAddressInvoice$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v14, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v22, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v28, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str12 = "";
        objectRef.element = "";
        ResponseBody errorBody = this.$response.errorBody();
        String string = errorBody != null ? errorBody.string() : null;
        if (string != null) {
            UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource = this.this$0;
            JSONObject jSONObject = new JSONObject(string);
            ?? string2 = jSONObject.getString("message");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            objectRef.element = string2;
            Object obj2 = objectRef.element;
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                str = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject2, "business_name");
            } catch (JSONException unused) {
                str = "";
            }
            objectRef.element = obj2 + str;
            Object obj3 = objectRef.element;
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                str2 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject3, "rfc");
            } catch (JSONException unused2) {
                str2 = "";
            }
            objectRef.element = obj3 + str2;
            Object obj4 = objectRef.element;
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                str3 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject4, "new_rfc");
            } catch (JSONException unused3) {
                str3 = "";
            }
            objectRef.element = obj4 + str3;
            Object obj5 = objectRef.element;
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject5, "getJSONObject(...)");
                str4 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject5, "fiscal_regime");
            } catch (JSONException unused4) {
                str4 = "";
            }
            objectRef.element = obj5 + str4;
            Object obj6 = objectRef.element;
            try {
                JSONObject jSONObject6 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject6, "getJSONObject(...)");
                str5 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject6, "cfdi");
            } catch (JSONException unused5) {
                str5 = "";
            }
            objectRef.element = obj6 + str5;
            Object obj7 = objectRef.element;
            try {
                JSONObject jSONObject7 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject7, "getJSONObject(...)");
                str6 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject7, "address");
            } catch (JSONException unused6) {
                str6 = "";
            }
            objectRef.element = obj7 + str6;
            Object obj8 = objectRef.element;
            try {
                JSONObject jSONObject8 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject8, "getJSONObject(...)");
                str7 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject8, "email");
            } catch (JSONException unused7) {
                str7 = "";
            }
            objectRef.element = obj8 + str7;
            Object obj9 = objectRef.element;
            try {
                JSONObject jSONObject9 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
                str8 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject9, "references");
            } catch (JSONException unused8) {
                str8 = "";
            }
            objectRef.element = obj9 + str8;
            Object obj10 = objectRef.element;
            try {
                JSONObject jSONObject10 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject10, "getJSONObject(...)");
                str9 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject10, "postcode");
            } catch (JSONException unused9) {
                str9 = "";
            }
            objectRef.element = obj10 + str9;
            Object obj11 = objectRef.element;
            try {
                JSONObject jSONObject11 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject11, "getJSONObject(...)");
                str10 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject11, ServerProtocol.DIALOG_PARAM_STATE);
            } catch (JSONException unused10) {
                str10 = "";
            }
            objectRef.element = obj11 + str10;
            Object obj12 = objectRef.element;
            try {
                JSONObject jSONObject12 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject12, "getJSONObject(...)");
                str11 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject12, "city");
            } catch (JSONException unused11) {
                str11 = "";
            }
            objectRef.element = obj12 + str11;
            Object obj13 = objectRef.element;
            try {
                JSONObject jSONObject13 = jSONObject.getJSONObject("errors");
                Intrinsics.checkNotNullExpressionValue(jSONObject13, "getJSONObject(...)");
                str12 = updateAddressInvoiceDatasource.convertArrayJSON2String(jSONObject13, "suburb");
            } catch (JSONException unused12) {
            }
            objectRef.element = obj13 + str12;
        }
        return Resource.Companion.error$default(Resource.INSTANCE, (String) objectRef.element, null, null, this.$response.code(), 6, null);
    }
}
