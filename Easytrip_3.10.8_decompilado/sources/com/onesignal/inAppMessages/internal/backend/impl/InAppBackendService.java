package com.onesignal.inAppMessages.internal.backend.impl;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.onesignal.common.NetworkUtils;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.http.HttpResponse;
import com.onesignal.core.internal.http.IHttpClient;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.inAppMessages.BuildConfig;
import com.onesignal.inAppMessages.internal.InAppMessage;
import com.onesignal.inAppMessages.internal.InAppMessageContent;
import com.onesignal.inAppMessages.internal.InAppMessagePage;
import com.onesignal.inAppMessages.internal.backend.GetIAMDataResponse;
import com.onesignal.inAppMessages.internal.backend.IInAppBackendService;
import com.onesignal.inAppMessages.internal.hydrators.InAppHydrator;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: InAppBackendService.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ+\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J#\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002JE\u0010!\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J3\u0010&\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'J=\u0010(\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/onesignal/inAppMessages/internal/backend/impl/InAppBackendService;", "Lcom/onesignal/inAppMessages/internal/backend/IInAppBackendService;", "_httpClient", "Lcom/onesignal/core/internal/http/IHttpClient;", "_deviceService", "Lcom/onesignal/core/internal/device/IDeviceService;", "_hydrator", "Lcom/onesignal/inAppMessages/internal/hydrators/InAppHydrator;", "(Lcom/onesignal/core/internal/http/IHttpClient;Lcom/onesignal/core/internal/device/IDeviceService;Lcom/onesignal/inAppMessages/internal/hydrators/InAppHydrator;)V", "htmlNetworkRequestAttemptCount", "", "getIAMData", "Lcom/onesignal/inAppMessages/internal/backend/GetIAMDataResponse;", "appId", "", "messageId", "variantId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIAMPreviewData", "Lcom/onesignal/inAppMessages/internal/InAppMessageContent;", "previewUUID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "htmlPathForMessage", "listInAppMessages", "", "Lcom/onesignal/inAppMessages/internal/InAppMessage;", "subscriptionId", "printHttpErrorForInAppMessageRequest", "", "requestType", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "response", "printHttpSuccessForInAppMessageRequest", "sendIAMClick", "clickId", "isFirstClick", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendIAMImpression", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendIAMPageImpression", InAppMessagePage.PAGE_ID, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class InAppBackendService implements IInAppBackendService {
    private final IDeviceService _deviceService;
    private final IHttpClient _httpClient;
    private final InAppHydrator _hydrator;
    private int htmlNetworkRequestAttemptCount;

    public InAppBackendService(IHttpClient _httpClient, IDeviceService _deviceService, InAppHydrator _hydrator) {
        Intrinsics.checkNotNullParameter(_httpClient, "_httpClient");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_hydrator, "_hydrator");
        this._httpClient = _httpClient;
        this._deviceService = _deviceService;
        this._hydrator = _hydrator;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object listInAppMessages(String str, String str2, Continuation<? super List<InAppMessage>> continuation) {
        InAppBackendService$listInAppMessages$1 inAppBackendService$listInAppMessages$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$listInAppMessages$1) {
            inAppBackendService$listInAppMessages$1 = (InAppBackendService$listInAppMessages$1) continuation;
            if ((inAppBackendService$listInAppMessages$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$listInAppMessages$1.label -= Integer.MIN_VALUE;
                InAppBackendService$listInAppMessages$1 inAppBackendService$listInAppMessages$12 = inAppBackendService$listInAppMessages$1;
                Object obj = inAppBackendService$listInAppMessages$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$listInAppMessages$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    inAppBackendService$listInAppMessages$12.L$0 = this;
                    inAppBackendService$listInAppMessages$12.label = 1;
                    obj = IHttpClient.DefaultImpls.get$default(this._httpClient, "apps/" + str + "/subscriptions/" + str2 + "/iams", null, inAppBackendService$listInAppMessages$12, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$listInAppMessages$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (httpResponse.isSuccess()) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(httpResponse.getPayload());
                if (!jSONObject.has("in_app_messages")) {
                    return null;
                }
                JSONArray iamMessagesAsJSON = jSONObject.getJSONArray("in_app_messages");
                InAppHydrator inAppHydrator = inAppBackendService._hydrator;
                Intrinsics.checkNotNullExpressionValue(iamMessagesAsJSON, "iamMessagesAsJSON");
                return inAppHydrator.hydrateIAMMessages(iamMessagesAsJSON);
            }
        }
        inAppBackendService$listInAppMessages$1 = new InAppBackendService$listInAppMessages$1(this, continuation);
        InAppBackendService$listInAppMessages$1 inAppBackendService$listInAppMessages$122 = inAppBackendService$listInAppMessages$1;
        Object obj2 = inAppBackendService$listInAppMessages$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$listInAppMessages$122.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getIAMData(String str, String str2, String str3, Continuation<? super GetIAMDataResponse> continuation) {
        InAppBackendService$getIAMData$1 inAppBackendService$getIAMData$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$getIAMData$1) {
            inAppBackendService$getIAMData$1 = (InAppBackendService$getIAMData$1) continuation;
            if ((inAppBackendService$getIAMData$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$getIAMData$1.label -= Integer.MIN_VALUE;
                Object obj = inAppBackendService$getIAMData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$getIAMData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String htmlPathForMessage = htmlPathForMessage(str2, str3, str);
                    if (htmlPathForMessage == null) {
                        return new GetIAMDataResponse(null, false);
                    }
                    IHttpClient iHttpClient = this._httpClient;
                    inAppBackendService$getIAMData$1.L$0 = this;
                    inAppBackendService$getIAMData$1.label = 1;
                    obj = iHttpClient.get(htmlPathForMessage, null, inAppBackendService$getIAMData$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$getIAMData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!httpResponse.isSuccess()) {
                    inAppBackendService.htmlNetworkRequestAttemptCount = 0;
                    String payload = httpResponse.getPayload();
                    Intrinsics.checkNotNull(payload);
                    return new GetIAMDataResponse(inAppBackendService._hydrator.hydrateIAMMessageContent(new JSONObject(payload)), false);
                }
                inAppBackendService.printHttpErrorForInAppMessageRequest(InAppMessageContent.HTML, httpResponse.getStatusCode(), httpResponse.getPayload());
                if (NetworkUtils.INSTANCE.getResponseStatusType(httpResponse.getStatusCode()) != NetworkUtils.ResponseStatusType.RETRYABLE || inAppBackendService.htmlNetworkRequestAttemptCount >= NetworkUtils.INSTANCE.getMaxNetworkRequestAttemptCount()) {
                    inAppBackendService.htmlNetworkRequestAttemptCount = 0;
                    return new GetIAMDataResponse(null, false);
                }
                inAppBackendService.htmlNetworkRequestAttemptCount++;
                return new GetIAMDataResponse(null, true);
            }
        }
        inAppBackendService$getIAMData$1 = new InAppBackendService$getIAMData$1(this, continuation);
        Object obj2 = inAppBackendService$getIAMData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$getIAMData$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getIAMPreviewData(String str, String str2, Continuation<? super InAppMessageContent> continuation) {
        InAppBackendService$getIAMPreviewData$1 inAppBackendService$getIAMPreviewData$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$getIAMPreviewData$1) {
            inAppBackendService$getIAMPreviewData$1 = (InAppBackendService$getIAMPreviewData$1) continuation;
            if ((inAppBackendService$getIAMPreviewData$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$getIAMPreviewData$1.label -= Integer.MIN_VALUE;
                Object obj = inAppBackendService$getIAMPreviewData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$getIAMPreviewData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String str3 = "in_app_messages/device_preview?preview_id=" + str2 + "&app_id=" + str;
                    IHttpClient iHttpClient = this._httpClient;
                    inAppBackendService$getIAMPreviewData$1.L$0 = this;
                    inAppBackendService$getIAMPreviewData$1.label = 1;
                    obj = iHttpClient.get(str3, null, inAppBackendService$getIAMPreviewData$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$getIAMPreviewData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!httpResponse.isSuccess()) {
                    String payload = httpResponse.getPayload();
                    Intrinsics.checkNotNull(payload);
                    return inAppBackendService._hydrator.hydrateIAMMessageContent(new JSONObject(payload));
                }
                inAppBackendService.printHttpErrorForInAppMessageRequest(InAppMessageContent.HTML, httpResponse.getStatusCode(), httpResponse.getPayload());
                return null;
            }
        }
        inAppBackendService$getIAMPreviewData$1 = new InAppBackendService$getIAMPreviewData$1(this, continuation);
        Object obj2 = inAppBackendService$getIAMPreviewData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$getIAMPreviewData$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object sendIAMClick(final String str, final String str2, final String str3, String str4, final String str5, final boolean z, Continuation<? super Unit> continuation) {
        InAppBackendService$sendIAMClick$1 inAppBackendService$sendIAMClick$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$sendIAMClick$1) {
            inAppBackendService$sendIAMClick$1 = (InAppBackendService$sendIAMClick$1) continuation;
            if ((inAppBackendService$sendIAMClick$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$sendIAMClick$1.label -= Integer.MIN_VALUE;
                InAppBackendService$sendIAMClick$1 inAppBackendService$sendIAMClick$12 = inAppBackendService$sendIAMClick$1;
                Object obj = inAppBackendService$sendIAMClick$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$sendIAMClick$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject jSONObject = new JSONObject(str, this, str2, str5, str3, z) { // from class: com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService$sendIAMClick$json$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            IDeviceService iDeviceService;
                            put("app_id", str);
                            iDeviceService = this._deviceService;
                            put(PaymentAnalyticsRequestFactory.FIELD_DEVICE_TYPE, iDeviceService.getDeviceType().getValue());
                            put("player_id", str2);
                            put("click_id", str5);
                            put("variant_id", str3);
                            if (z) {
                                put("first_click", true);
                            }
                        }
                    };
                    inAppBackendService$sendIAMClick$12.L$0 = this;
                    inAppBackendService$sendIAMClick$12.label = 1;
                    obj = this._httpClient.post("in_app_messages/" + str4 + "/click", jSONObject, inAppBackendService$sendIAMClick$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$sendIAMClick$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!httpResponse.isSuccess()) {
                    String payload = httpResponse.getPayload();
                    Intrinsics.checkNotNull(payload);
                    inAppBackendService.printHttpSuccessForInAppMessageRequest("engagement", payload);
                    return Unit.INSTANCE;
                }
                inAppBackendService.printHttpErrorForInAppMessageRequest("engagement", httpResponse.getStatusCode(), httpResponse.getPayload());
                throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
            }
        }
        inAppBackendService$sendIAMClick$1 = new InAppBackendService$sendIAMClick$1(this, continuation);
        InAppBackendService$sendIAMClick$1 inAppBackendService$sendIAMClick$122 = inAppBackendService$sendIAMClick$1;
        Object obj2 = inAppBackendService$sendIAMClick$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$sendIAMClick$122.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object sendIAMPageImpression(final String str, final String str2, final String str3, String str4, final String str5, Continuation<? super Unit> continuation) {
        InAppBackendService$sendIAMPageImpression$1 inAppBackendService$sendIAMPageImpression$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$sendIAMPageImpression$1) {
            inAppBackendService$sendIAMPageImpression$1 = (InAppBackendService$sendIAMPageImpression$1) continuation;
            if ((inAppBackendService$sendIAMPageImpression$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$sendIAMPageImpression$1.label -= Integer.MIN_VALUE;
                InAppBackendService$sendIAMPageImpression$1 inAppBackendService$sendIAMPageImpression$12 = inAppBackendService$sendIAMPageImpression$1;
                Object obj = inAppBackendService$sendIAMPageImpression$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$sendIAMPageImpression$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject jSONObject = new JSONObject(str, str2, str3, this, str5) { // from class: com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService$sendIAMPageImpression$json$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            IDeviceService iDeviceService;
                            put("app_id", str);
                            put("player_id", str2);
                            put("variant_id", str3);
                            iDeviceService = this._deviceService;
                            put(PaymentAnalyticsRequestFactory.FIELD_DEVICE_TYPE, iDeviceService.getDeviceType().getValue());
                            put("page_id", str5);
                        }
                    };
                    inAppBackendService$sendIAMPageImpression$12.L$0 = this;
                    inAppBackendService$sendIAMPageImpression$12.label = 1;
                    obj = this._httpClient.post("in_app_messages/" + str4 + "/pageImpression", jSONObject, inAppBackendService$sendIAMPageImpression$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$sendIAMPageImpression$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!httpResponse.isSuccess()) {
                    String payload = httpResponse.getPayload();
                    Intrinsics.checkNotNull(payload);
                    inAppBackendService.printHttpSuccessForInAppMessageRequest("page impression", payload);
                    return Unit.INSTANCE;
                }
                inAppBackendService.printHttpErrorForInAppMessageRequest("page impression", httpResponse.getStatusCode(), httpResponse.getPayload());
                throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
            }
        }
        inAppBackendService$sendIAMPageImpression$1 = new InAppBackendService$sendIAMPageImpression$1(this, continuation);
        InAppBackendService$sendIAMPageImpression$1 inAppBackendService$sendIAMPageImpression$122 = inAppBackendService$sendIAMPageImpression$1;
        Object obj2 = inAppBackendService$sendIAMPageImpression$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$sendIAMPageImpression$122.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!httpResponse.isSuccess()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.inAppMessages.internal.backend.IInAppBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object sendIAMImpression(final String str, final String str2, final String str3, String str4, Continuation<? super Unit> continuation) {
        InAppBackendService$sendIAMImpression$1 inAppBackendService$sendIAMImpression$1;
        int i;
        InAppBackendService inAppBackendService;
        HttpResponse httpResponse;
        if (continuation instanceof InAppBackendService$sendIAMImpression$1) {
            inAppBackendService$sendIAMImpression$1 = (InAppBackendService$sendIAMImpression$1) continuation;
            if ((inAppBackendService$sendIAMImpression$1.label & Integer.MIN_VALUE) != 0) {
                inAppBackendService$sendIAMImpression$1.label -= Integer.MIN_VALUE;
                Object obj = inAppBackendService$sendIAMImpression$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inAppBackendService$sendIAMImpression$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject jSONObject = new JSONObject(str, str2, str3, this) { // from class: com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService$sendIAMImpression$json$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            IDeviceService iDeviceService;
                            put("app_id", str);
                            put("player_id", str2);
                            put("variant_id", str3);
                            iDeviceService = this._deviceService;
                            put(PaymentAnalyticsRequestFactory.FIELD_DEVICE_TYPE, iDeviceService.getDeviceType().getValue());
                            put("first_impression", true);
                        }
                    };
                    inAppBackendService$sendIAMImpression$1.L$0 = this;
                    inAppBackendService$sendIAMImpression$1.label = 1;
                    obj = this._httpClient.post("in_app_messages/" + str4 + "/impression", jSONObject, inAppBackendService$sendIAMImpression$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppBackendService = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inAppBackendService = (InAppBackendService) inAppBackendService$sendIAMImpression$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!httpResponse.isSuccess()) {
                    String payload = httpResponse.getPayload();
                    Intrinsics.checkNotNull(payload);
                    inAppBackendService.printHttpSuccessForInAppMessageRequest("impression", payload);
                    return Unit.INSTANCE;
                }
                inAppBackendService.printHttpErrorForInAppMessageRequest("impression", httpResponse.getStatusCode(), httpResponse.getPayload());
                throw new BackendException(httpResponse.getStatusCode(), httpResponse.getPayload(), httpResponse.getRetryAfterSeconds());
            }
        }
        inAppBackendService$sendIAMImpression$1 = new InAppBackendService$sendIAMImpression$1(this, continuation);
        Object obj2 = inAppBackendService$sendIAMImpression$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inAppBackendService$sendIAMImpression$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!httpResponse.isSuccess()) {
        }
    }

    private final String htmlPathForMessage(String messageId, String variantId, String appId) {
        if (variantId == null) {
            Logging.error$default("Unable to find a variant for in-app message " + messageId, null, 2, null);
            return null;
        }
        return "in_app_messages/" + messageId + "/variants/" + variantId + "/html?app_id=" + appId;
    }

    private final void printHttpSuccessForInAppMessageRequest(String requestType, String response) {
        Logging.debug$default("Successful post for in-app message " + requestType + " request: " + response, null, 2, null);
    }

    private final void printHttpErrorForInAppMessageRequest(String requestType, int statusCode, String response) {
        Logging.error$default("Encountered a " + statusCode + " error while attempting in-app message " + requestType + " request: " + response, null, 2, null);
    }
}
