package com.easytrip.user.core.datasource.registerfacebook;

import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.models.registersocialfacebook.RegisterFacebookRequest;
import com.easytrip.user.core.network.Api;
import com.easytrip.user.core.network.ApiService;
import com.easytrip.user.core.util.Resource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* compiled from: RegisterFacebookDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/datasource/registerfacebook/RegisterFacebookDatasource;", "", "()V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "registerFacebook", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RegisterResponse;", "registerFacebookRequest", "Lcom/easytrip/user/core/models/registersocialfacebook/RegisterFacebookRequest;", "(Lcom/easytrip/user/core/models/registersocialfacebook/RegisterFacebookRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RegisterFacebookDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.registerfacebook.RegisterFacebookDatasource$apiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ApiService invoke() {
            return Api.INSTANCE.getService();
        }
    });

    private final ApiService getApiService() {
        return (ApiService) this.apiService.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:11:0x0029, B:12:0x007e, B:18:0x003b, B:19:0x0052, B:21:0x005a, B:23:0x0065, B:27:0x0042), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:11:0x0029, B:12:0x007e, B:18:0x003b, B:19:0x0052, B:21:0x005a, B:23:0x0065, B:27:0x0042), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object registerFacebook(RegisterFacebookRequest registerFacebookRequest, Continuation<? super Resource<RegisterResponse>> continuation) {
        RegisterFacebookDatasource$registerFacebook$1 registerFacebookDatasource$registerFacebook$1;
        int i;
        RegisterFacebookDatasource registerFacebookDatasource;
        Response response;
        try {
            if (continuation instanceof RegisterFacebookDatasource$registerFacebook$1) {
                registerFacebookDatasource$registerFacebook$1 = (RegisterFacebookDatasource$registerFacebook$1) continuation;
                if ((registerFacebookDatasource$registerFacebook$1.label & Integer.MIN_VALUE) != 0) {
                    registerFacebookDatasource$registerFacebook$1.label -= Integer.MIN_VALUE;
                    Object obj = registerFacebookDatasource$registerFacebook$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = registerFacebookDatasource$registerFacebook$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        registerFacebookDatasource$registerFacebook$1.L$0 = this;
                        registerFacebookDatasource$registerFacebook$1.label = 1;
                        obj = apiService.registerFacebook(registerFacebookRequest, registerFacebookDatasource$registerFacebook$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        registerFacebookDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        registerFacebookDatasource = (RegisterFacebookDatasource) registerFacebookDatasource$registerFacebook$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    RegisterFacebookDatasource$registerFacebook$2 registerFacebookDatasource$registerFacebook$2 = new RegisterFacebookDatasource$registerFacebook$2(response, registerFacebookDatasource, null);
                    registerFacebookDatasource$registerFacebook$1.L$0 = null;
                    registerFacebookDatasource$registerFacebook$1.label = 2;
                    obj = BuildersKt.withContext(io2, registerFacebookDatasource$registerFacebook$2, registerFacebookDatasource$registerFacebook$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (Resource) obj;
                }
            }
            if (i != 0) {
            }
            response = (Response) obj;
            if (!response.isSuccessful()) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return Resource.Companion.error$default(Resource.INSTANCE, "Hubo algún problema de conexión. Intentar más tarde.", null, null, 0, 14, null);
        }
        registerFacebookDatasource$registerFacebook$1 = new RegisterFacebookDatasource$registerFacebook$1(this, continuation);
        Object obj2 = registerFacebookDatasource$registerFacebook$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = registerFacebookDatasource$registerFacebook$1.label;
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
