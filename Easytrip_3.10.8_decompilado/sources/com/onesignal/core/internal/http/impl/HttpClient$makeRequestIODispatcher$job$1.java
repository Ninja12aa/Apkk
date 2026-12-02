package com.onesignal.core.internal.http.impl;

import android.net.TrafficStats;
import android.os.Build;
import com.onesignal.common.JSONUtils;
import com.onesignal.common.OneSignalWrapper;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.device.IInstallIdService;
import com.onesignal.core.internal.http.HttpResponse;
import com.onesignal.core.internal.preferences.IPreferencesService;
import com.onesignal.core.internal.preferences.PreferenceOneSignalKeys;
import com.onesignal.core.internal.preferences.PreferenceStores;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.internal.logging.Logging;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HttpClient.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.http.impl.HttpClient$makeRequestIODispatcher$job$1", f = "HttpClient.kt", i = {0, 0}, l = {155}, m = "invokeSuspend", n = {"con", "httpResponse"}, s = {"L$0", "I$0"})
/* loaded from: classes5.dex */
public final class HttpClient$makeRequestIODispatcher$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ JSONObject $jsonBody;
    final /* synthetic */ String $method;
    final /* synthetic */ Ref.ObjectRef<HttpResponse> $retVal;
    final /* synthetic */ int $timeout;
    final /* synthetic */ String $url;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HttpClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClient$makeRequestIODispatcher$job$1(HttpClient httpClient, String str, int i, JSONObject jSONObject, String str2, String str3, Ref.ObjectRef<HttpResponse> objectRef, Continuation<? super HttpClient$makeRequestIODispatcher$job$1> continuation) {
        super(2, continuation);
        this.this$0 = httpClient;
        this.$url = str;
        this.$timeout = i;
        this.$jsonBody = jSONObject;
        this.$method = str2;
        this.$cacheKey = str3;
        this.$retVal = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpClient$makeRequestIODispatcher$job$1(this.this$0, this.$url, this.$timeout, this.$jsonBody, this.$method, this.$cacheKey, this.$retVal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HttpClient$makeRequestIODispatcher$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x03f3, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x03ee, code lost:
    
        if (r13 != null) goto L93;
     */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r2v24, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r3v21, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        HttpURLConnection httpURLConnection;
        IHttpConnectionFactory iHttpConnectionFactory;
        ConfigModelStore configModelStore;
        IInstallIdService iInstallIdService;
        Object id;
        String str;
        HttpURLConnection httpURLConnection2;
        Integer retryAfterFromResponse;
        ITime iTime;
        long j;
        IPreferencesService iPreferencesService;
        String headerField;
        IPreferencesService iPreferencesService2;
        IPreferencesService iPreferencesService3;
        String str2;
        IPreferencesService iPreferencesService4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Build.VERSION.SDK_INT >= 26) {
                TrafficStats.setThreadStatsTag(10000);
            }
            try {
                iHttpConnectionFactory = this.this$0._connectionFactory;
                httpURLConnection = iHttpConnectionFactory.newHttpURLConnection(this.$url);
                try {
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(this.$timeout);
                    httpURLConnection.setReadTimeout(this.$timeout);
                    httpURLConnection.setRequestProperty("SDK-Version", "onesignal/android/050113");
                    if (OneSignalWrapper.getSdkType() != null && OneSignalWrapper.getSdkVersion() != null) {
                        httpURLConnection.setRequestProperty("SDK-Wrapper", "onesignal/" + OneSignalWrapper.getSdkType() + '/' + OneSignalWrapper.getSdkVersion());
                    }
                    httpURLConnection.setRequestProperty("Accept", "application/vnd.onesignal.v1+json");
                    configModelStore = this.this$0._configModelStore;
                    String pushSubscriptionId = configModelStore.getModel().getPushSubscriptionId();
                    if (pushSubscriptionId != null && pushSubscriptionId.length() > 0) {
                        httpURLConnection.setRequestProperty("OneSignal-Subscription-Id", pushSubscriptionId);
                    }
                    iInstallIdService = this.this$0._installIdService;
                    this.L$0 = httpURLConnection;
                    this.L$1 = httpURLConnection;
                    this.L$2 = "OneSignal-Install-Id";
                    this.I$0 = -1;
                    this.label = 1;
                    id = iInstallIdService.getId(this);
                    if (id == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = "OneSignal-Install-Id";
                    httpURLConnection2 = httpURLConnection;
                } catch (Throwable th) {
                    th = th;
                    i = -1;
                    if (!(th instanceof ConnectException)) {
                        Logging.warn("HttpClient: " + this.$method + " Error thrown from network stack. ", th);
                        this.$retVal.element = new HttpResponse(i, null, th, null, 8, null);
                    }
                    Logging.info$default("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                    this.$retVal.element = new HttpResponse(i, null, th, null, 8, null);
                }
            } catch (Throwable th2) {
                th = th2;
                i = -1;
                httpURLConnection = null;
            }
        } else if (i2 == 1) {
            int i3 = this.I$0;
            str = (String) this.L$2;
            httpURLConnection2 = (HttpURLConnection) this.L$1;
            httpURLConnection = (HttpURLConnection) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                id = obj;
            } catch (Throwable th3) {
                th = th3;
                i = i3;
                try {
                    if (!(th instanceof ConnectException) && !(th instanceof UnknownHostException)) {
                        Logging.warn("HttpClient: " + this.$method + " Error thrown from network stack. ", th);
                        this.$retVal.element = new HttpResponse(i, null, th, null, 8, null);
                    }
                    Logging.info$default("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                    this.$retVal.element = new HttpResponse(i, null, th, null, 8, null);
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        httpURLConnection2.setRequestProperty(str, ((UUID) id).toString());
        if (this.$jsonBody != null) {
            httpURLConnection.setDoInput(true);
        }
        if (this.$method != null) {
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpURLConnection.setRequestMethod(this.$method);
            httpURLConnection.setDoOutput(true);
        }
        HttpClient httpClient = this.this$0;
        String requestMethod = httpURLConnection.getRequestMethod();
        URL url = httpURLConnection.getURL();
        Intrinsics.checkNotNullExpressionValue(url, "con.url");
        JSONObject jSONObject = this.$jsonBody;
        Map<String, List<String>> requestProperties = httpURLConnection.getRequestProperties();
        Intrinsics.checkNotNullExpressionValue(requestProperties, "con.requestProperties");
        httpClient.logHTTPSent(requestMethod, url, jSONObject, requestProperties);
        if (this.$jsonBody != null) {
            String unescapedEUIDString = JSONUtils.INSTANCE.toUnescapedEUIDString(this.$jsonBody);
            Charset forName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(forName, "forName(charsetName)");
            byte[] bytes = unescapedEUIDString.getBytes(forName);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
            httpURLConnection.getOutputStream().write(bytes);
        }
        if (this.$cacheKey != null) {
            iPreferencesService4 = this.this$0._prefs;
            String string$default = IPreferencesService.DefaultImpls.getString$default(iPreferencesService4, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_ETAG_PREFIX + this.$cacheKey, null, 4, null);
            if (string$default != null) {
                httpURLConnection.setRequestProperty("if-none-match", string$default);
                Logging.debug$default("HttpClient: Adding header if-none-match: " + string$default, null, 2, null);
            }
        }
        int responseCode = httpURLConnection.getResponseCode();
        retryAfterFromResponse = this.this$0.retryAfterFromResponse(httpURLConnection);
        iTime = this.this$0._time;
        long currentTimeMillis = iTime.getCurrentTimeMillis() + ((retryAfterFromResponse != null ? retryAfterFromResponse.intValue() : 0) * 1000);
        j = this.this$0.delayNewRequestsUntil;
        if (currentTimeMillis > j) {
            this.this$0.delayNewRequestsUntil = currentTimeMillis;
        }
        String str3 = "GET";
        if (responseCode == 304) {
            iPreferencesService = this.this$0._prefs;
            String string$default2 = IPreferencesService.DefaultImpls.getString$default(iPreferencesService, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_HTTP_CACHE_PREFIX + this.$cacheKey, null, 4, null);
            StringBuilder sb = new StringBuilder("HttpClient: Got Response = ");
            String str4 = this.$method;
            sb.append(str4 == null ? "GET" : str4);
            sb.append(' ');
            sb.append(httpURLConnection.getURL());
            sb.append(" - Using Cached response due to 304: ");
            sb.append(string$default2);
            Logging.debug$default(sb.toString(), null, 2, null);
            this.$retVal.element = new HttpResponse(responseCode, string$default2, null, retryAfterFromResponse, 4, null);
        } else {
            switch (responseCode) {
                case 200:
                case 201:
                case 202:
                    Scanner scanner = new Scanner(httpURLConnection.getInputStream(), "UTF-8");
                    String next = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                    scanner.close();
                    StringBuilder sb2 = new StringBuilder("HttpClient: Got Response = ");
                    String str5 = this.$method;
                    sb2.append(str5 == null ? "GET" : str5);
                    sb2.append(' ');
                    sb2.append(httpURLConnection.getURL());
                    sb2.append(" - STATUS: ");
                    sb2.append(responseCode);
                    sb2.append(" - Body: ");
                    sb2.append(next);
                    Logging.debug$default(sb2.toString(), null, 2, null);
                    if (this.$cacheKey != null && (headerField = httpURLConnection.getHeaderField("etag")) != null) {
                        Logging.debug$default("HttpClient: Got Response = Response has etag of " + headerField + " so caching the response.", null, 2, null);
                        iPreferencesService2 = this.this$0._prefs;
                        iPreferencesService2.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_ETAG_PREFIX + this.$cacheKey, headerField);
                        iPreferencesService3 = this.this$0._prefs;
                        iPreferencesService3.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_HTTP_CACHE_PREFIX + this.$cacheKey, next);
                    }
                    this.$retVal.element = new HttpResponse(responseCode, next, null, retryAfterFromResponse, 4, null);
                    break;
                default:
                    StringBuilder sb3 = new StringBuilder("HttpClient: Got Response = ");
                    String str6 = this.$method;
                    if (str6 != null) {
                        str3 = str6;
                    }
                    sb3.append(str3);
                    sb3.append(' ');
                    sb3.append(httpURLConnection.getURL());
                    sb3.append(" - FAILED STATUS: ");
                    sb3.append(responseCode);
                    Logging.debug$default(sb3.toString(), null, 2, null);
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream == null) {
                        errorStream = httpURLConnection.getInputStream();
                    }
                    if (errorStream != null) {
                        Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                        String next2 = scanner2.useDelimiter("\\A").hasNext() ? scanner2.next() : "";
                        scanner2.close();
                        Logging.warn$default("HttpClient: Got Response = " + this.$method + " - STATUS: " + responseCode + " - Body: " + next2, null, 2, null);
                        str2 = next2;
                    } else {
                        Logging.warn$default("HttpClient: Got Response = " + this.$method + " - STATUS: " + responseCode + " - No response body!", null, 2, null);
                        str2 = null;
                    }
                    this.$retVal.element = new HttpResponse(responseCode, str2, null, retryAfterFromResponse, 4, null);
                    break;
            }
        }
    }
}
