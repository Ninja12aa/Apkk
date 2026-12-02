package com.bugsnag.android;

import android.net.TrafficStats;
import com.bugsnag.android.JsonStream;
import com.bugsnag.android.internal.JsonHelper;
import com.bugsnag.android.internal.TrimMetrics;
import com.stripe.android.model.PaymentMethodOptionsParams;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.text.Charsets;

/* compiled from: DefaultDelivery.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\fH\u0002J.\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0016H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bugsnag/android/DefaultDelivery;", "Lcom/bugsnag/android/Delivery;", "connectivity", "Lcom/bugsnag/android/Connectivity;", "apiKey", "", "maxStringValueLength", "", "logger", "Lcom/bugsnag/android/Logger;", "(Lcom/bugsnag/android/Connectivity;Ljava/lang/String;ILcom/bugsnag/android/Logger;)V", "deliver", "Lcom/bugsnag/android/DeliveryStatus;", "payload", "Lcom/bugsnag/android/EventPayload;", "deliveryParams", "Lcom/bugsnag/android/DeliveryParams;", "Lcom/bugsnag/android/Session;", "urlString", "json", "", "headers", "", "getDeliveryStatus", "responseCode", "getDeliveryStatus$bugsnag_android_core_release", "isUnrecoverableStatusCode", "", "logRequestInfo", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "conn", "Ljava/net/HttpURLConnection;", "status", "makeRequest", "url", "Ljava/net/URL;", "serializePayload", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class DefaultDelivery implements Delivery {
    public static final int maxPayloadSize = 999700;
    private final String apiKey;
    private final Connectivity connectivity;
    private final Logger logger;
    private final int maxStringValueLength;

    private final boolean isUnrecoverableStatusCode(int responseCode) {
        return 400 <= responseCode && 499 >= responseCode && responseCode != 408 && responseCode != 429;
    }

    public DefaultDelivery(Connectivity connectivity, String apiKey, int i, Logger logger) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(apiKey, "apiKey");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.connectivity = connectivity;
        this.apiKey = apiKey;
        this.maxStringValueLength = i;
        this.logger = logger;
    }

    @Override // com.bugsnag.android.Delivery
    public DeliveryStatus deliver(Session payload, DeliveryParams deliveryParams) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(payload, "payload");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(deliveryParams, "deliveryParams");
        DeliveryStatus deliver = deliver(deliveryParams.getEndpoint(), JsonHelper.INSTANCE.serialize((JsonStream.Streamable) payload), deliveryParams.getHeaders());
        this.logger.i("Session API request finished with status " + deliver);
        return deliver;
    }

    private final byte[] serializePayload(EventPayload payload) {
        EventPayload eventPayload = payload;
        byte[] serialize = JsonHelper.INSTANCE.serialize((JsonStream.Streamable) eventPayload);
        if (serialize.length <= 999700) {
            return serialize;
        }
        Event event = payload.getEvent();
        if (event == null) {
            File eventFile = payload.getEventFile();
            if (eventFile == null) {
                kotlin.jvm.internal.Intrinsics.throwNpe();
            }
            event = new MarshalledEventSource(eventFile, this.apiKey, this.logger).invoke();
            payload.setEvent$bugsnag_android_core_release(event);
            payload.setApiKey(this.apiKey);
        }
        TrimMetrics trimMetadataStringsTo = event.getImpl().trimMetadataStringsTo(this.maxStringValueLength);
        event.getImpl().getInternalMetrics().setMetadataTrimMetrics(trimMetadataStringsTo.getItemsTrimmed(), trimMetadataStringsTo.getDataTrimmed());
        byte[] serialize2 = JsonHelper.INSTANCE.serialize((JsonStream.Streamable) eventPayload);
        if (serialize2.length <= 999700) {
            return serialize2;
        }
        TrimMetrics trimBreadcrumbsBy = event.getImpl().trimBreadcrumbsBy(serialize2.length - maxPayloadSize);
        event.getImpl().getInternalMetrics().setBreadcrumbTrimMetrics(trimBreadcrumbsBy.getItemsTrimmed(), trimBreadcrumbsBy.getDataTrimmed());
        return JsonHelper.INSTANCE.serialize((JsonStream.Streamable) eventPayload);
    }

    @Override // com.bugsnag.android.Delivery
    public DeliveryStatus deliver(EventPayload payload, DeliveryParams deliveryParams) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(payload, "payload");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(deliveryParams, "deliveryParams");
        DeliveryStatus deliver = deliver(deliveryParams.getEndpoint(), serializePayload(payload), deliveryParams.getHeaders());
        this.logger.i("Error API request finished with status " + deliver);
        return deliver;
    }

    public final DeliveryStatus deliver(String urlString, byte[] json, Map<String, String> headers) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(urlString, "urlString");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(json, "json");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(headers, "headers");
        TrafficStats.setThreadStatsTag(1);
        Connectivity connectivity = this.connectivity;
        if (connectivity != null && !connectivity.hasNetworkConnection()) {
            return DeliveryStatus.UNDELIVERED;
        }
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnection = makeRequest(new URL(urlString), json, headers);
                int responseCode = httpURLConnection.getResponseCode();
                DeliveryStatus deliveryStatus$bugsnag_android_core_release = getDeliveryStatus$bugsnag_android_core_release(responseCode);
                logRequestInfo(responseCode, httpURLConnection, deliveryStatus$bugsnag_android_core_release);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return deliveryStatus$bugsnag_android_core_release;
            } catch (IOException e) {
                this.logger.w("IOException encountered in request", e);
                DeliveryStatus deliveryStatus = DeliveryStatus.UNDELIVERED;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return deliveryStatus;
            } catch (Exception e2) {
                this.logger.w("Unexpected error delivering payload", e2);
                DeliveryStatus deliveryStatus2 = DeliveryStatus.FAILURE;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return deliveryStatus2;
            } catch (OutOfMemoryError e3) {
                this.logger.w("Encountered OOM delivering payload, falling back to persist on disk", e3);
                DeliveryStatus deliveryStatus3 = DeliveryStatus.UNDELIVERED;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return deliveryStatus3;
            }
        } catch (Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    private final HttpURLConnection makeRequest(URL url, byte[] json, Map<String, String> headers) {
        URLConnection openConnection = url.openConnection();
        if (openConnection == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setFixedLengthStreamingMode(json.length);
        String computeSha1Digest = DeliveryHeadersKt.computeSha1Digest(json);
        if (computeSha1Digest != null) {
            httpURLConnection.addRequestProperty(DeliveryHeadersKt.HEADER_BUGSNAG_INTEGRITY, computeSha1Digest);
        }
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                httpURLConnection.addRequestProperty(key, value);
            }
        }
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            outputStream.write(json);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, null);
            return httpURLConnection;
        } finally {
        }
    }

    private final void logRequestInfo(int code, HttpURLConnection conn, DeliveryStatus status) {
        BufferedReader bufferedReader;
        try {
            Result.Companion companion = Result.INSTANCE;
            DefaultDelivery defaultDelivery = this;
            this.logger.i("Request completed with code " + code + ", message: " + conn.getResponseMessage() + ", headers: " + conn.getHeaderFields());
            Result.m4812constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            DefaultDelivery defaultDelivery2 = this;
            InputStream inputStream = conn.getInputStream();
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(inputStream, "conn.inputStream");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                this.logger.d("Received request response: " + TextStreamsKt.readText(bufferedReader));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                Result.m4812constructorimpl(Unit.INSTANCE);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4812constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            DefaultDelivery defaultDelivery3 = this;
            if (status != DeliveryStatus.DELIVERED) {
                InputStream errorStream = conn.getErrorStream();
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(errorStream, "conn.errorStream");
                Reader inputStreamReader2 = new InputStreamReader(errorStream, Charsets.UTF_8);
                bufferedReader = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                try {
                    this.logger.w("Request error details: " + TextStreamsKt.readText(bufferedReader));
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                } finally {
                }
            }
            Result.m4812constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m4812constructorimpl(ResultKt.createFailure(th3));
        }
    }

    public final DeliveryStatus getDeliveryStatus$bugsnag_android_core_release(int responseCode) {
        if (200 <= responseCode && 299 >= responseCode) {
            return DeliveryStatus.DELIVERED;
        }
        return isUnrecoverableStatusCode(responseCode) ? DeliveryStatus.FAILURE : DeliveryStatus.UNDELIVERED;
    }
}
