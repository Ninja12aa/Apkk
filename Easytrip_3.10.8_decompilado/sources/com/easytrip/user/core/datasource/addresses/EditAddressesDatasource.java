package com.easytrip.user.core.datasource.addresses;

import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.addresses.update.UpdateAddressResponse;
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

/* compiled from: EditAddressesDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002JV\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u001bR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/easytrip/user/core/datasource/addresses/EditAddressesDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "updateAddress", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addresses/update/UpdateAddressResponse;", "addressId", "alias", "address", "postcode", ServerProtocol.DIALOG_PARAM_STATE, "city", "suburb", "references", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditAddressesDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public EditAddressesDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.addresses.EditAddressesDatasource$apiService$2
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:11:0x002f, B:12:0x00ae, B:18:0x0043, B:20:0x0082, B:22:0x008a, B:24:0x0095, B:28:0x004d), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:11:0x002f, B:12:0x00ae, B:18:0x0043, B:20:0x0082, B:22:0x008a, B:24:0x0095, B:28:0x004d), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation<? super Resource<UpdateAddressResponse>> continuation) {
        EditAddressesDatasource$updateAddress$1 editAddressesDatasource$updateAddress$1;
        int i;
        int i2;
        Object updateAddress;
        EditAddressesDatasource editAddressesDatasource;
        Response response;
        try {
            if (continuation instanceof EditAddressesDatasource$updateAddress$1) {
                editAddressesDatasource$updateAddress$1 = (EditAddressesDatasource$updateAddress$1) continuation;
                if ((editAddressesDatasource$updateAddress$1.label & Integer.MIN_VALUE) != 0) {
                    editAddressesDatasource$updateAddress$1.label -= Integer.MIN_VALUE;
                    Object obj = editAddressesDatasource$updateAddress$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = editAddressesDatasource$updateAddress$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str9 = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        editAddressesDatasource$updateAddress$1.L$0 = this;
                        editAddressesDatasource$updateAddress$1.label = 1;
                        i2 = 2;
                        updateAddress = apiService.updateAddress(str9, str, str2, str3, str8, str4, str5, str6, str7, editAddressesDatasource$updateAddress$1);
                        if (updateAddress == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        editAddressesDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        EditAddressesDatasource editAddressesDatasource2 = (EditAddressesDatasource) editAddressesDatasource$updateAddress$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        editAddressesDatasource = editAddressesDatasource2;
                        updateAddress = obj;
                        i2 = 2;
                    }
                    response = (Response) updateAddress;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    EditAddressesDatasource$updateAddress$2 editAddressesDatasource$updateAddress$2 = new EditAddressesDatasource$updateAddress$2(response, editAddressesDatasource, null);
                    editAddressesDatasource$updateAddress$1.L$0 = null;
                    editAddressesDatasource$updateAddress$1.label = i2;
                    obj = BuildersKt.withContext(io2, editAddressesDatasource$updateAddress$2, editAddressesDatasource$updateAddress$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (Resource) obj;
                }
            }
            if (i != 0) {
            }
            response = (Response) updateAddress;
            if (!response.isSuccessful()) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return Resource.Companion.error$default(Resource.INSTANCE, "Hubo algún problema de conexión. Intentar más tarde.", null, null, 0, 14, null);
        }
        editAddressesDatasource$updateAddress$1 = new EditAddressesDatasource$updateAddress$1(this, continuation);
        Object obj2 = editAddressesDatasource$updateAddress$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = editAddressesDatasource$updateAddress$1.label;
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
