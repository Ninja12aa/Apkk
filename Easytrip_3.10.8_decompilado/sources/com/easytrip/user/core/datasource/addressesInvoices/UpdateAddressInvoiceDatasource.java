package com.easytrip.user.core.datasource.addressesInvoices;

import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.addressesInvoices.update.UpdateAddressInvoiceResponse;
import com.easytrip.user.core.network.Api;
import com.easytrip.user.core.network.ApiService;
import com.easytrip.user.core.util.Resource;
import com.facebook.internal.ServerProtocol;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* compiled from: UpdateAddressInvoiceDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002Jn\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u001eR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/easytrip/user/core/datasource/addressesInvoices/UpdateAddressInvoiceDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "updateAddressInvoice", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceResponse;", "rfcId", "businessName", "newRfc", "fiscalRegimen", "cfdi", "address", "postcode", ServerProtocol.DIALOG_PARAM_STATE, "city", "suburb", "references", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateAddressInvoiceDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public UpdateAddressInvoiceDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.addressesInvoices.UpdateAddressInvoiceDatasource$apiService$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ApiService invoke() {
                return Api.INSTANCE.getService();
            }
        });
    }

    private final ApiService getApiService() {
        return (ApiService) this.apiService.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:11:0x002f, B:12:0x00b7, B:18:0x0043, B:20:0x008b, B:22:0x0093, B:24:0x009e, B:28:0x004e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:11:0x002f, B:12:0x00b7, B:18:0x0043, B:20:0x008b, B:22:0x0093, B:24:0x009e, B:28:0x004e), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateAddressInvoice(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Continuation<? super Resource<UpdateAddressInvoiceResponse>> continuation) {
        UpdateAddressInvoiceDatasource$updateAddressInvoice$1 updateAddressInvoiceDatasource$updateAddressInvoice$1;
        int i;
        int i2;
        Object obj;
        Object updateAddressInvoice;
        UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource;
        Response response;
        try {
            if (continuation instanceof UpdateAddressInvoiceDatasource$updateAddressInvoice$1) {
                updateAddressInvoiceDatasource$updateAddressInvoice$1 = (UpdateAddressInvoiceDatasource$updateAddressInvoice$1) continuation;
                if ((updateAddressInvoiceDatasource$updateAddressInvoice$1.label & Integer.MIN_VALUE) != 0) {
                    updateAddressInvoiceDatasource$updateAddressInvoice$1.label -= Integer.MIN_VALUE;
                    Object obj2 = updateAddressInvoiceDatasource$updateAddressInvoice$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = updateAddressInvoiceDatasource$updateAddressInvoice$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        ApiService apiService = getApiService();
                        String str12 = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        updateAddressInvoiceDatasource$updateAddressInvoice$1.L$0 = this;
                        updateAddressInvoiceDatasource$updateAddressInvoice$1.label = 1;
                        i2 = 2;
                        obj = coroutine_suspended;
                        updateAddressInvoice = apiService.updateAddressInvoice(str12, str, str2, str3, str4, str5, str6, str11, str7, str8, str9, str10, updateAddressInvoiceDatasource$updateAddressInvoice$1);
                        if (updateAddressInvoice == obj) {
                            return obj;
                        }
                        updateAddressInvoiceDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                            return (Resource) obj2;
                        }
                        UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource2 = (UpdateAddressInvoiceDatasource) updateAddressInvoiceDatasource$updateAddressInvoice$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        updateAddressInvoice = obj2;
                        updateAddressInvoiceDatasource = updateAddressInvoiceDatasource2;
                        i2 = 2;
                        obj = coroutine_suspended;
                    }
                    response = (Response) updateAddressInvoice;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    UpdateAddressInvoiceDatasource$updateAddressInvoice$2 updateAddressInvoiceDatasource$updateAddressInvoice$2 = new UpdateAddressInvoiceDatasource$updateAddressInvoice$2(response, updateAddressInvoiceDatasource, null);
                    updateAddressInvoiceDatasource$updateAddressInvoice$1.L$0 = null;
                    updateAddressInvoiceDatasource$updateAddressInvoice$1.label = i2;
                    obj2 = BuildersKt.withContext(io2, updateAddressInvoiceDatasource$updateAddressInvoice$2, updateAddressInvoiceDatasource$updateAddressInvoice$1);
                    if (obj2 == obj) {
                        return obj;
                    }
                    return (Resource) obj2;
                }
            }
            if (i != 0) {
            }
            response = (Response) updateAddressInvoice;
            if (!response.isSuccessful()) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return Resource.Companion.error$default(Resource.INSTANCE, "Hubo algún problema de conexión. Intentar más tarde.", null, null, 0, 14, null);
        }
        updateAddressInvoiceDatasource$updateAddressInvoice$1 = new UpdateAddressInvoiceDatasource$updateAddressInvoice$1(this, continuation);
        Object obj22 = updateAddressInvoiceDatasource$updateAddressInvoice$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = updateAddressInvoiceDatasource$updateAddressInvoice$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertArrayJSON2String(JSONObject errorsBody, String nameObjectError) {
        try {
            int length = errorsBody.getJSONArray(nameObjectError).length();
            String str = "";
            for (int i = 0; i < length; i++) {
                str = str + errorsBody.getJSONArray(nameObjectError).get(i);
            }
            return "\n" + str;
        } catch (JSONException unused) {
            return "";
        }
    }
}
