package com.easytrip.user.core.datasource.login;

import com.easytrip.user.core.models.LoginRequest;
import com.easytrip.user.core.models.LoginResponse;
import com.easytrip.user.core.network.Api;
import com.easytrip.user.core.network.ApiService;
import com.easytrip.user.core.util.Resource;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* compiled from: LoginDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/datasource/login/LoginDatasource;", "", "()V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", FirebaseAnalytics.Event.LOGIN, "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/LoginResponse;", "loginRequest", "Lcom/easytrip/user/core/models/LoginRequest;", "(Lcom/easytrip/user/core/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.login.LoginDatasource$apiService$2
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
    public final Object login(LoginRequest loginRequest, Continuation<? super Resource<LoginResponse>> continuation) {
        LoginDatasource$login$1 loginDatasource$login$1;
        int i;
        LoginDatasource loginDatasource;
        Response response;
        try {
            if (continuation instanceof LoginDatasource$login$1) {
                loginDatasource$login$1 = (LoginDatasource$login$1) continuation;
                if ((loginDatasource$login$1.label & Integer.MIN_VALUE) != 0) {
                    loginDatasource$login$1.label -= Integer.MIN_VALUE;
                    Object obj = loginDatasource$login$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = loginDatasource$login$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        loginDatasource$login$1.L$0 = this;
                        loginDatasource$login$1.label = 1;
                        obj = apiService.getToken(loginRequest, loginDatasource$login$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loginDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        loginDatasource = (LoginDatasource) loginDatasource$login$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    LoginDatasource$login$2 loginDatasource$login$2 = new LoginDatasource$login$2(response, loginDatasource, null);
                    loginDatasource$login$1.L$0 = null;
                    loginDatasource$login$1.label = 2;
                    obj = BuildersKt.withContext(io2, loginDatasource$login$2, loginDatasource$login$1);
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
        loginDatasource$login$1 = new LoginDatasource$login$1(this, continuation);
        Object obj2 = loginDatasource$login$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginDatasource$login$1.label;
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
