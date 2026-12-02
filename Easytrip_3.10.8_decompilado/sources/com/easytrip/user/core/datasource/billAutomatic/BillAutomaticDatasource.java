package com.easytrip.user.core.datasource.billAutomatic;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticDeleteResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticStatusResponse;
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
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* compiled from: BillAutomaticDatasource.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0086@¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\fH\u0086@¢\u0006\u0002\u0010\u0018R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/datasource/billAutomatic/BillAutomaticDatasource;", "", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/TokenManager;)V", "apiService", "Lcom/easytrip/user/core/network/ApiService;", "getApiService", "()Lcom/easytrip/user/core/network/ApiService;", "apiService$delegate", "Lkotlin/Lazy;", "billAutomatic", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticResponse;", "rfc", "", TypedValues.CycleType.S_WAVE_PERIOD, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convertArrayJSON2String", "errorsBody", "Lorg/json/JSONObject;", "nameObjectError", "deleteBillAutomatic", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticDeleteResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBillAutomaticStatus", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillAutomaticDatasource {

    /* renamed from: apiService$delegate, reason: from kotlin metadata */
    private final Lazy apiService;
    private final TokenManager tokenManager;

    public BillAutomaticDatasource(TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.tokenManager = tokenManager;
        this.apiService = LazyKt.lazy(new Function0<ApiService>() { // from class: com.easytrip.user.core.datasource.billAutomatic.BillAutomaticDatasource$apiService$2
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
    public final Object getBillAutomaticStatus(Continuation<? super Resource<BillAutomaticStatusResponse>> continuation) {
        BillAutomaticDatasource$getBillAutomaticStatus$1 billAutomaticDatasource$getBillAutomaticStatus$1;
        int i;
        Response response;
        try {
            if (continuation instanceof BillAutomaticDatasource$getBillAutomaticStatus$1) {
                billAutomaticDatasource$getBillAutomaticStatus$1 = (BillAutomaticDatasource$getBillAutomaticStatus$1) continuation;
                if ((billAutomaticDatasource$getBillAutomaticStatus$1.label & Integer.MIN_VALUE) != 0) {
                    billAutomaticDatasource$getBillAutomaticStatus$1.label -= Integer.MIN_VALUE;
                    Object obj = billAutomaticDatasource$getBillAutomaticStatus$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = billAutomaticDatasource$getBillAutomaticStatus$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        billAutomaticDatasource$getBillAutomaticStatus$1.label = 1;
                        obj = apiService.getBillAutomatic(str, billAutomaticDatasource$getBillAutomaticStatus$1);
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
                    BillAutomaticDatasource$getBillAutomaticStatus$2 billAutomaticDatasource$getBillAutomaticStatus$2 = new BillAutomaticDatasource$getBillAutomaticStatus$2(response, null);
                    billAutomaticDatasource$getBillAutomaticStatus$1.label = 2;
                    obj = BuildersKt.withContext(io2, billAutomaticDatasource$getBillAutomaticStatus$2, billAutomaticDatasource$getBillAutomaticStatus$1);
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
        billAutomaticDatasource$getBillAutomaticStatus$1 = new BillAutomaticDatasource$getBillAutomaticStatus$1(this, continuation);
        Object obj2 = billAutomaticDatasource$getBillAutomaticStatus$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = billAutomaticDatasource$getBillAutomaticStatus$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object billAutomatic(String str, String str2, Continuation<? super Resource<BillAutomaticResponse>> continuation) {
        BillAutomaticDatasource$billAutomatic$1 billAutomaticDatasource$billAutomatic$1;
        int i;
        BillAutomaticDatasource billAutomaticDatasource;
        Response response;
        try {
            if (continuation instanceof BillAutomaticDatasource$billAutomatic$1) {
                billAutomaticDatasource$billAutomatic$1 = (BillAutomaticDatasource$billAutomatic$1) continuation;
                if ((billAutomaticDatasource$billAutomatic$1.label & Integer.MIN_VALUE) != 0) {
                    billAutomaticDatasource$billAutomatic$1.label -= Integer.MIN_VALUE;
                    Object obj = billAutomaticDatasource$billAutomatic$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = billAutomaticDatasource$billAutomatic$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str3 = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        billAutomaticDatasource$billAutomatic$1.L$0 = this;
                        billAutomaticDatasource$billAutomatic$1.label = 1;
                        obj = apiService.billAutomatic(str3, str, str2, billAutomaticDatasource$billAutomatic$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        billAutomaticDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        billAutomaticDatasource = (BillAutomaticDatasource) billAutomaticDatasource$billAutomatic$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    BillAutomaticDatasource$billAutomatic$2 billAutomaticDatasource$billAutomatic$2 = new BillAutomaticDatasource$billAutomatic$2(response, billAutomaticDatasource, null);
                    billAutomaticDatasource$billAutomatic$1.L$0 = null;
                    billAutomaticDatasource$billAutomatic$1.label = 2;
                    obj = BuildersKt.withContext(io2, billAutomaticDatasource$billAutomatic$2, billAutomaticDatasource$billAutomatic$1);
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
        billAutomaticDatasource$billAutomatic$1 = new BillAutomaticDatasource$billAutomatic$1(this, continuation);
        Object obj2 = billAutomaticDatasource$billAutomatic$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = billAutomaticDatasource$billAutomatic$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:12:0x0092, B:18:0x003d, B:19:0x0066, B:21:0x006e, B:23:0x0079, B:27:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteBillAutomatic(Continuation<? super Resource<BillAutomaticDeleteResponse>> continuation) {
        BillAutomaticDatasource$deleteBillAutomatic$1 billAutomaticDatasource$deleteBillAutomatic$1;
        int i;
        BillAutomaticDatasource billAutomaticDatasource;
        Response response;
        try {
            if (continuation instanceof BillAutomaticDatasource$deleteBillAutomatic$1) {
                billAutomaticDatasource$deleteBillAutomatic$1 = (BillAutomaticDatasource$deleteBillAutomatic$1) continuation;
                if ((billAutomaticDatasource$deleteBillAutomatic$1.label & Integer.MIN_VALUE) != 0) {
                    billAutomaticDatasource$deleteBillAutomatic$1.label -= Integer.MIN_VALUE;
                    Object obj = billAutomaticDatasource$deleteBillAutomatic$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = billAutomaticDatasource$deleteBillAutomatic$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = getApiService();
                        String str = "Bearer " + this.tokenManager.getTokenAuthenticated();
                        billAutomaticDatasource$deleteBillAutomatic$1.L$0 = this;
                        billAutomaticDatasource$deleteBillAutomatic$1.label = 1;
                        obj = apiService.deleteBillAutomatic(str, billAutomaticDatasource$deleteBillAutomatic$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        billAutomaticDatasource = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return (Resource) obj;
                        }
                        billAutomaticDatasource = (BillAutomaticDatasource) billAutomaticDatasource$deleteBillAutomatic$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    response = (Response) obj;
                    if (!response.isSuccessful()) {
                        return Resource.INSTANCE.success(response.body());
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    BillAutomaticDatasource$deleteBillAutomatic$2 billAutomaticDatasource$deleteBillAutomatic$2 = new BillAutomaticDatasource$deleteBillAutomatic$2(response, billAutomaticDatasource, null);
                    billAutomaticDatasource$deleteBillAutomatic$1.L$0 = null;
                    billAutomaticDatasource$deleteBillAutomatic$1.label = 2;
                    obj = BuildersKt.withContext(io2, billAutomaticDatasource$deleteBillAutomatic$2, billAutomaticDatasource$deleteBillAutomatic$1);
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
        billAutomaticDatasource$deleteBillAutomatic$1 = new BillAutomaticDatasource$deleteBillAutomatic$1(this, continuation);
        Object obj2 = billAutomaticDatasource$deleteBillAutomatic$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = billAutomaticDatasource$deleteBillAutomatic$1.label;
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
