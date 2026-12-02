package com.easytrip.user.core.datasource.myroute.calculateroute;

import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteResponse;
import com.easytrip.user.core.network.Api;
import com.easytrip.user.core.network.ApiService;
import com.easytrip.user.core.util.Resource;
import java.net.SocketTimeoutException;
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

/* compiled from: CalculateRouteDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "getCalculateRoute", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteResponse;", "uuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CalculateRouteDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public CalculateRouteDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.myroute.calculateroute.CalculateRouteDatasource$apiService$2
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCalculateRoute(String str, Continuation<? super Resource<CalculateRouteResponse>> continuation) {
        CalculateRouteDatasource$getCalculateRoute$1 calculateRouteDatasource$getCalculateRoute$1;
        int i;
        CalculateRouteDatasource calculateRouteDatasource;
        Response response;
        try {
            if (continuation instanceof CalculateRouteDatasource$getCalculateRoute$1) {
                calculateRouteDatasource$getCalculateRoute$1 = (CalculateRouteDatasource$getCalculateRoute$1) continuation;
                if ((calculateRouteDatasource$getCalculateRoute$1.label & Integer.MIN_VALUE) != 0) {
                    calculateRouteDatasource$getCalculateRoute$1.label -= Integer.MIN_VALUE;
                    Object obj = calculateRouteDatasource$getCalculateRoute$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = calculateRouteDatasource$getCalculateRoute$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str2 = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        calculateRouteDatasource$getCalculateRoute$1.L$0 = this;
                        calculateRouteDatasource$getCalculateRoute$1.label = 1;
                        obj = apiService.getCalculateRoute(str2, str, calculateRouteDatasource$getCalculateRoute$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        calculateRouteDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        calculateRouteDatasource = (CalculateRouteDatasource) calculateRouteDatasource$getCalculateRoute$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CalculateRouteDatasource$getCalculateRoute$2 calculateRouteDatasource$getCalculateRoute$2 = new CalculateRouteDatasource$getCalculateRoute$2(response, calculateRouteDatasource, null);
                    calculateRouteDatasource$getCalculateRoute$1.L$0 = null;
                    calculateRouteDatasource$getCalculateRoute$1.label = 2;
                    obj = BuildersKt.withContext(io2, calculateRouteDatasource$getCalculateRoute$2, calculateRouteDatasource$getCalculateRoute$1);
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
            if (th instanceof SocketTimeoutException) {
                return Resource.Companion.error$default(Resource.INSTANCE, "Tiempo de conexión excedido. Intentar más tarde.", null, null, 0, 14, null);
            }
            return Resource.Companion.error$default(Resource.INSTANCE, "Hubo algún problema de conexión. Intentar más tarde.", null, null, 0, 14, null);
        }
        calculateRouteDatasource$getCalculateRoute$1 = new CalculateRouteDatasource$getCalculateRoute$1(this, continuation);
        Object obj2 = calculateRouteDatasource$getCalculateRoute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = calculateRouteDatasource$getCalculateRoute$1.label;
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
