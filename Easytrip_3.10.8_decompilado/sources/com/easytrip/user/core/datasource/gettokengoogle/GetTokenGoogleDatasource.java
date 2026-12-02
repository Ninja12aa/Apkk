package com.easytrip.user.core.datasource.gettokengoogle;

import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleRequest;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleResponse;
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
import retrofit2.Response;

/* compiled from: GetTokenGoogleDatasource.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/core/datasource/gettokengoogle/GetTokenGoogleDatasource;", "", "()V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "getTokenGoogle", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleResponse;", "getTokenGoogleRequest", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleRequest;", "(Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GetTokenGoogleDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.gettokengoogle.GetTokenGoogleDatasource$apiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ApiService invoke() {
            return Api.INSTANCE.getService();
        }
    });

    private final ApiService getApiService() {
        return (ApiService) this.apiService.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:11:0x0029, B:12:0x0075, B:17:0x0035, B:18:0x004b, B:20:0x0053, B:22:0x005e, B:26:0x003e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:11:0x0029, B:12:0x0075, B:17:0x0035, B:18:0x004b, B:20:0x0053, B:22:0x005e, B:26:0x003e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTokenGoogle(GetTokenGoogleRequest getTokenGoogleRequest, Continuation<? super Resource<GetTokenGoogleResponse>> continuation) {
        GetTokenGoogleDatasource$getTokenGoogle$1 getTokenGoogleDatasource$getTokenGoogle$1;
        int i;
        Response response;
        try {
            if (continuation instanceof GetTokenGoogleDatasource$getTokenGoogle$1) {
                getTokenGoogleDatasource$getTokenGoogle$1 = (GetTokenGoogleDatasource$getTokenGoogle$1) continuation;
                if ((getTokenGoogleDatasource$getTokenGoogle$1.label & Integer.MIN_VALUE) != 0) {
                    getTokenGoogleDatasource$getTokenGoogle$1.label -= Integer.MIN_VALUE;
                    Object obj = getTokenGoogleDatasource$getTokenGoogle$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = getTokenGoogleDatasource$getTokenGoogle$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        getTokenGoogleDatasource$getTokenGoogle$1.label = 1;
                        obj = apiService.getTokenGoogle(getTokenGoogleRequest, getTokenGoogleDatasource$getTokenGoogle$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    GetTokenGoogleDatasource$getTokenGoogle$2 getTokenGoogleDatasource$getTokenGoogle$2 = new GetTokenGoogleDatasource$getTokenGoogle$2(response, null);
                    getTokenGoogleDatasource$getTokenGoogle$1.label = 2;
                    obj = BuildersKt.withContext(io2, getTokenGoogleDatasource$getTokenGoogle$2, getTokenGoogleDatasource$getTokenGoogle$1);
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
        getTokenGoogleDatasource$getTokenGoogle$1 = new GetTokenGoogleDatasource$getTokenGoogle$1(this, continuation);
        Object obj2 = getTokenGoogleDatasource$getTokenGoogle$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getTokenGoogleDatasource$getTokenGoogle$1.label;
    }
}
