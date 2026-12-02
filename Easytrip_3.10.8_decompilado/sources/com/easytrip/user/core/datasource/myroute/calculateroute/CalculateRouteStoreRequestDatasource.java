package com.easytrip.user.core.datasource.myroute.calculateroute;

import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteStoreRequestResponse;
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

/* compiled from: CalculateRouteStoreRequestDatasource.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J4\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0017R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteStoreRequestDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "convertArrayJSON2String", "", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "getCalculateRouteStoreRequest", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestResponse;", "startX", "startY", "endX", "endY", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CalculateRouteStoreRequestDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public CalculateRouteStoreRequestDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.myroute.calculateroute.CalculateRouteStoreRequestDatasource$apiService$2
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:11:0x002e, B:12:0x009f, B:18:0x0042, B:19:0x0073, B:21:0x007b, B:23:0x0086, B:27:0x0049), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:11:0x002e, B:12:0x009f, B:18:0x0042, B:19:0x0073, B:21:0x007b, B:23:0x0086, B:27:0x0049), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCalculateRouteStoreRequest(String str, String str2, String str3, String str4, Continuation<? super Resource<CalculateRouteStoreRequestResponse>> continuation) {
        CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1 calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1;
        int i;
        CalculateRouteStoreRequestDatasource calculateRouteStoreRequestDatasource;
        Response response;
        try {
            if (continuation instanceof CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1) {
                calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1 = (CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1) continuation;
                if ((calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label & Integer.MIN_VALUE) != 0) {
                    calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label -= Integer.MIN_VALUE;
                    Object obj = calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str5 = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.L$0 = this;
                        calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label = 1;
                        obj = apiService.getCalculateRouteStoreRequest(str5, str, str2, str3, str4, calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        calculateRouteStoreRequestDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        calculateRouteStoreRequestDatasource = (CalculateRouteStoreRequestDatasource) calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$2 calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$2 = new CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$2(response, calculateRouteStoreRequestDatasource, null);
                    calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.L$0 = null;
                    calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label = 2;
                    obj = BuildersKt.withContext(io2, calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$2, calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1);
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
        calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1 = new CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1(this, continuation);
        Object obj2 = calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = calculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1.label;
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
