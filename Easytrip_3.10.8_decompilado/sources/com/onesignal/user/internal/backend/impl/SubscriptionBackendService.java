package com.onesignal.user.internal.backend.impl;

import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.http.HttpResponse;
import com.onesignal.core.internal.http.IHttpClient;
import com.onesignal.user.internal.backend.ISubscriptionBackendService;
import com.onesignal.user.internal.backend.SubscriptionObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: SubscriptionBackendService.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J3\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ!\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J-\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J1\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J)\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/onesignal/user/internal/backend/impl/SubscriptionBackendService;", "Lcom/onesignal/user/internal/backend/ISubscriptionBackendService;", "_httpClient", "Lcom/onesignal/core/internal/http/IHttpClient;", "(Lcom/onesignal/core/internal/http/IHttpClient;)V", "createSubscription", "", "appId", "aliasLabel", "aliasValue", "subscription", "Lcom/onesignal/user/internal/backend/SubscriptionObject;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/user/internal/backend/SubscriptionObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSubscription", "", "subscriptionId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIdentityFromSubscription", "", "transferSubscription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSubscription", "(Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/user/internal/backend/SubscriptionObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class SubscriptionBackendService implements ISubscriptionBackendService {
    private final IHttpClient _httpClient;

    public SubscriptionBackendService(IHttpClient _httpClient) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        this._httpClient = _httpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.onesignal.user.internal.backend.ISubscriptionBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createSubscription(String str, String str2, String str3, SubscriptionObject subscriptionObject, Continuation<? super String> continuation) {
        SubscriptionBackendService$createSubscription$1 subscriptionBackendService$createSubscription$1;
        int i;
        HttpResponse httpResponse;
        if (continuation instanceof SubscriptionBackendService$createSubscription$1) {
            subscriptionBackendService$createSubscription$1 = (SubscriptionBackendService$createSubscription$1) continuation;
            if ((subscriptionBackendService$createSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionBackendService$createSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionBackendService$createSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionBackendService$createSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject convertToJSON = JSONConverter.INSTANCE.convertToJSON(subscriptionObject);
                    convertToJSON.remove("id");
                    JSONObject requestJSON = new JSONObject().put("subscription", convertToJSON);
                    Intrinsics.checkNotNullExpressionValue(requestJSON, "requestJSON");
                    subscriptionBackendService$createSubscription$1.label = 1;
                    obj = this._httpClient.post("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions", requestJSON, subscriptionBackendService$createSubscription$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
                }
                String payload = httpResponse.getPayload();
                Intrinsics.checkNotNull(payload);
                JSONObject safeJSONObject = JSONObjectExtensionsKt.safeJSONObject(new JSONObject(payload), "subscription");
                if (safeJSONObject == null || !safeJSONObject.has("id")) {
                    return null;
                }
                return safeJSONObject.getString("id");
            }
        }
        subscriptionBackendService$createSubscription$1 = new SubscriptionBackendService$createSubscription$1(this, continuation);
        Object obj2 = subscriptionBackendService$createSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionBackendService$createSubscription$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.user.internal.backend.ISubscriptionBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateSubscription(String str, String str2, SubscriptionObject subscriptionObject, Continuation<? super Unit> continuation) {
        SubscriptionBackendService$updateSubscription$1 subscriptionBackendService$updateSubscription$1;
        int i;
        HttpResponse httpResponse;
        if (continuation instanceof SubscriptionBackendService$updateSubscription$1) {
            subscriptionBackendService$updateSubscription$1 = (SubscriptionBackendService$updateSubscription$1) continuation;
            if ((subscriptionBackendService$updateSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionBackendService$updateSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionBackendService$updateSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionBackendService$updateSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject requestJSON = new JSONObject().put("subscription", JSONConverter.INSTANCE.convertToJSON(subscriptionObject));
                    Intrinsics.checkNotNullExpressionValue(requestJSON, "requestJSON");
                    subscriptionBackendService$updateSubscription$1.label = 1;
                    obj = this._httpClient.patch("apps/" + str + "/subscriptions/" + str2, requestJSON, subscriptionBackendService$updateSubscription$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
                }
                return Unit.INSTANCE;
            }
        }
        subscriptionBackendService$updateSubscription$1 = new SubscriptionBackendService$updateSubscription$1(this, continuation);
        Object obj2 = subscriptionBackendService$updateSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionBackendService$updateSubscription$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.user.internal.backend.ISubscriptionBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteSubscription(String str, String str2, Continuation<? super Unit> continuation) {
        SubscriptionBackendService$deleteSubscription$1 subscriptionBackendService$deleteSubscription$1;
        int i;
        HttpResponse httpResponse;
        if (continuation instanceof SubscriptionBackendService$deleteSubscription$1) {
            subscriptionBackendService$deleteSubscription$1 = (SubscriptionBackendService$deleteSubscription$1) continuation;
            if ((subscriptionBackendService$deleteSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionBackendService$deleteSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionBackendService$deleteSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionBackendService$deleteSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    subscriptionBackendService$deleteSubscription$1.label = 1;
                    obj = this._httpClient.delete("apps/" + str + "/subscriptions/" + str2, subscriptionBackendService$deleteSubscription$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
                }
                return Unit.INSTANCE;
            }
        }
        subscriptionBackendService$deleteSubscription$1 = new SubscriptionBackendService$deleteSubscription$1(this, continuation);
        Object obj2 = subscriptionBackendService$deleteSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionBackendService$deleteSubscription$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.user.internal.backend.ISubscriptionBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object transferSubscription(String str, String str2, String str3, String str4, Continuation<? super Unit> continuation) {
        SubscriptionBackendService$transferSubscription$1 subscriptionBackendService$transferSubscription$1;
        int i;
        HttpResponse httpResponse;
        if (continuation instanceof SubscriptionBackendService$transferSubscription$1) {
            subscriptionBackendService$transferSubscription$1 = (SubscriptionBackendService$transferSubscription$1) continuation;
            if ((subscriptionBackendService$transferSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionBackendService$transferSubscription$1.label -= Integer.MIN_VALUE;
                Object obj = subscriptionBackendService$transferSubscription$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionBackendService$transferSubscription$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject requestJSON = new JSONObject().put("identity", new JSONObject().put(str3, str4));
                    Intrinsics.checkNotNullExpressionValue(requestJSON, "requestJSON");
                    subscriptionBackendService$transferSubscription$1.label = 1;
                    obj = this._httpClient.patch("apps/" + str + "/subscriptions/" + str2 + "/owner", requestJSON, subscriptionBackendService$transferSubscription$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
                }
                return Unit.INSTANCE;
            }
        }
        subscriptionBackendService$transferSubscription$1 = new SubscriptionBackendService$transferSubscription$1(this, continuation);
        Object obj2 = subscriptionBackendService$transferSubscription$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionBackendService$transferSubscription$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.onesignal.user.internal.backend.ISubscriptionBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getIdentityFromSubscription(String str, String str2, Continuation<? super Map<String, String>> continuation) {
        SubscriptionBackendService$getIdentityFromSubscription$1 subscriptionBackendService$getIdentityFromSubscription$1;
        int i;
        HttpResponse httpResponse;
        Map<String, Object> map;
        if (continuation instanceof SubscriptionBackendService$getIdentityFromSubscription$1) {
            subscriptionBackendService$getIdentityFromSubscription$1 = (SubscriptionBackendService$getIdentityFromSubscription$1) continuation;
            if ((subscriptionBackendService$getIdentityFromSubscription$1.label & Integer.MIN_VALUE) != 0) {
                subscriptionBackendService$getIdentityFromSubscription$1.label -= Integer.MIN_VALUE;
                SubscriptionBackendService$getIdentityFromSubscription$1 subscriptionBackendService$getIdentityFromSubscription$12 = subscriptionBackendService$getIdentityFromSubscription$1;
                Object obj = subscriptionBackendService$getIdentityFromSubscription$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = subscriptionBackendService$getIdentityFromSubscription$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    subscriptionBackendService$getIdentityFromSubscription$12.label = 1;
                    obj = IHttpClient.DefaultImpls.get$default(this._httpClient, "apps/" + str + "/subscriptions/" + str2 + "/user/identity", null, subscriptionBackendService$getIdentityFromSubscription$12, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
                }
                String payload = httpResponse.getPayload();
                Intrinsics.checkNotNull(payload);
                JSONObject safeJSONObject = JSONObjectExtensionsKt.safeJSONObject(new JSONObject(payload), "identity");
                if (safeJSONObject == null || (map = JSONObjectExtensionsKt.toMap(safeJSONObject)) == null) {
                    return MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
                return linkedHashMap;
            }
        }
        subscriptionBackendService$getIdentityFromSubscription$1 = new SubscriptionBackendService$getIdentityFromSubscription$1(this, continuation);
        SubscriptionBackendService$getIdentityFromSubscription$1 subscriptionBackendService$getIdentityFromSubscription$122 = subscriptionBackendService$getIdentityFromSubscription$1;
        Object obj2 = subscriptionBackendService$getIdentityFromSubscription$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = subscriptionBackendService$getIdentityFromSubscription$122.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }
}
