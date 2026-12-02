package com.easytrip.user.core.datasource.updatetermsandconditions;

import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsRequest;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsResponse;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import retrofit2.Response;

/* compiled from: UpdateTermsAndConditionsDatasource.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/easytrip/user/core/datasource/updatetermsandconditions/UpdateTermsAndConditionsDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "updateTermsAndConditions", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsResponse;", "updateTermsAndConditionsRequest", "Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsRequest;", "(Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateTermsAndConditionsDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public UpdateTermsAndConditionsDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.updatetermsandconditions.UpdateTermsAndConditionsDatasource$apiService$2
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:11:0x002b, B:12:0x0089, B:17:0x0037, B:18:0x005f, B:20:0x0067, B:22:0x0072, B:26:0x0040), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:11:0x002b, B:12:0x0089, B:17:0x0037, B:18:0x005f, B:20:0x0067, B:22:0x0072, B:26:0x0040), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateTermsAndConditions(UpdateTermsAndConditionsRequest updateTermsAndConditionsRequest, Continuation<? super Resource<UpdateTermsAndConditionsResponse>> continuation) {
        UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1 updateTermsAndConditionsDatasource$updateTermsAndConditions$1;
        int i;
        Response response;
        try {
            if (continuation instanceof UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1) {
                updateTermsAndConditionsDatasource$updateTermsAndConditions$1 = (UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1) continuation;
                if ((updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label & Integer.MIN_VALUE) != 0) {
                    updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label -= Integer.MIN_VALUE;
                    Object obj = updateTermsAndConditionsDatasource$updateTermsAndConditions$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label = 1;
                        obj = apiService.updateTermsAndConditions(str, updateTermsAndConditionsRequest, updateTermsAndConditionsDatasource$updateTermsAndConditions$1);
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
                    UpdateTermsAndConditionsDatasource$updateTermsAndConditions$2 updateTermsAndConditionsDatasource$updateTermsAndConditions$2 = new UpdateTermsAndConditionsDatasource$updateTermsAndConditions$2(response, null);
                    updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label = 2;
                    obj = BuildersKt.withContext(io2, updateTermsAndConditionsDatasource$updateTermsAndConditions$2, updateTermsAndConditionsDatasource$updateTermsAndConditions$1);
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
        updateTermsAndConditionsDatasource$updateTermsAndConditions$1 = new UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1(this, continuation);
        Object obj2 = updateTermsAndConditionsDatasource$updateTermsAndConditions$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = updateTermsAndConditionsDatasource$updateTermsAndConditions$1.label;
    }
}
