package com.dynatrace.agent.events;

import com.dynatrace.agent.events.error.ErrorEvent;
import com.dynatrace.android.agent.util.Utility;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* compiled from: HttpRequestEventDataInternal.kt */
/* loaded from: classes.dex */
public final class HttpRequestEventDataInternal {
    private Integer bytesReceived;
    private Integer bytesSent;
    private long duration;
    private boolean hasCustomDuration;
    private boolean hasDroppedProperties;
    private boolean hasDroppedTraceparent;
    private final Map rawEventProperties;
    private String reasonPhrase;
    private String requestMethod;
    private Integer statusCode;
    private Throwable throwable;
    private String traceparentHeader;
    private final String url;
    private static final Companion Companion = new Companion(null);
    private static final Set ALLOWED_REQUEST_METHODS = SetsKt.setOf((Object[]) new String[]{"GET", "HEAD", "POST", "PUT", "DELETE", "CONNECT", "OPTIONS", "TRACE", "PATCH"});
    private static final Regex STRICT_HTTP_URL_REGEX = new Regex("^(https?)://[^\\s/$.?#].[^\\s]*$", RegexOption.IGNORE_CASE);

    public HttpRequestEventDataInternal(String url, String requestMethod) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        this.url = url;
        String upperCase = StringsKt.trim(requestMethod).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.requestMethod = upperCase;
        this.rawEventProperties = new LinkedHashMap();
    }

    public final HttpRequestEventDataInternal withDuration(long j) {
        this.hasCustomDuration = true;
        this.duration = j;
        return this;
    }

    public final HttpRequestEventDataInternal withStatusCode(int i) {
        this.statusCode = Integer.valueOf(i);
        return this;
    }

    public final HttpRequestEventDataInternal withReasonPhrase(String str) {
        this.reasonPhrase = str;
        return this;
    }

    public final HttpRequestEventDataInternal withThrowable(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.throwable = throwable;
        return this;
    }

    public final HttpRequestEventDataInternal withBytesSent(int i) {
        this.bytesSent = Integer.valueOf(i);
        return this;
    }

    public final HttpRequestEventDataInternal withBytesReceived(int i) {
        this.bytesReceived = Integer.valueOf(i);
        return this;
    }

    public final HttpRequestEventDataInternal addEventProperty(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.rawEventProperties.put(key, str);
        return this;
    }

    public final HttpRequestEventDataInternal addEventProperty(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.rawEventProperties.put(key, Integer.valueOf(i));
        return this;
    }

    public final HttpRequestEventDataInternal addEventProperty(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.rawEventProperties.put(key, Long.valueOf(j));
        return this;
    }

    public final HttpRequestEventDataInternal addEventProperty(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.rawEventProperties.put(key, Double.valueOf(d));
        return this;
    }

    public final HttpRequestEventDataInternal addEventProperty(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.rawEventProperties.put(key, Boolean.valueOf(z));
        return this;
    }

    public final HttpRequestEventDataInternal withTraceparentHeader(String traceparentHeader) {
        Intrinsics.checkNotNullParameter(traceparentHeader, "traceparentHeader");
        this.traceparentHeader = traceparentHeader;
        return this;
    }

    public final EventContent build() {
        TraceparentHeader traceparentHeader;
        if (!hasValidMandatoryAttributes()) {
            Utility.devLog("dtxEventGeneration", "HttpRequestEventData dropped invalid event");
            return null;
        }
        sanitizeStatusCodeAndReason();
        sanitizeTransmittedBytes();
        String str = this.traceparentHeader;
        boolean z = true;
        if (str != null) {
            traceparentHeader = TraceparentHeader.Companion.parse(str);
            if (traceparentHeader == null) {
                this.hasDroppedTraceparent = true;
            }
        } else {
            traceparentHeader = null;
        }
        IntRange intRange = new IntRange(400, 599);
        Integer num = this.statusCode;
        boolean z2 = (num != null && intRange.contains(num.intValue())) || this.throwable != null;
        EventBuildingContext eventBuildingContext = new EventBuildingContext(null, "HttpRequestEventData", 1, null);
        for (Map.Entry entry : this.rawEventProperties.entrySet()) {
            eventBuildingContext.putSafeProperty((String) entry.getKey(), entry.getValue());
        }
        if (this.hasCustomDuration) {
            eventBuildingContext.putDuration(this.duration);
        }
        JSONObject customProperties = eventBuildingContext.getCustomProperties();
        JSONObject buildAgentProperties = eventBuildingContext.buildAgentProperties();
        buildAgentProperties.put("url.full", this.url);
        buildAgentProperties.put("network.protocol.name", "http");
        buildAgentProperties.put("http.request.method", this.requestMethod);
        putIfValueNotNull(buildAgentProperties, "http.response.status_code", this.statusCode);
        putIfValueNotNull(buildAgentProperties, "http.response.reason_phrase", this.reasonPhrase);
        putIfValueNotNull(buildAgentProperties, "request.bytes_sent", this.bytesSent);
        putIfValueNotNull(buildAgentProperties, "request.bytes_received", this.bytesReceived);
        buildAgentProperties.put("characteristics.has_request", true);
        putIfTrue(buildAgentProperties, "characteristics.has_failed_request", z2);
        putIfTrue(buildAgentProperties, "characteristics.has_error", z2);
        if (this.throwable != null) {
            buildAgentProperties.put("characteristics.has_exception", true);
            ErrorEvent.ExceptionInfo parseThrowable = ErrorEvent.parseThrowable(this.throwable);
            putIfValueNotNull(buildAgentProperties, "exception.stack_trace", parseThrowable.getStacktrace());
            putIfValueNotNull(buildAgentProperties, "exception.type", parseThrowable.getClassName());
            putIfValueNotNull(buildAgentProperties, "exception.message", parseThrowable.getMessage());
        }
        putTraceparentInformation(buildAgentProperties, traceparentHeader, this.hasDroppedTraceparent);
        if (!this.hasDroppedProperties && !this.hasDroppedTraceparent) {
            z = false;
        }
        putIfTrue(buildAgentProperties, "dt.support.api.has_dropped_properties", z);
        return new EventContent(customProperties, buildAgentProperties);
    }

    private final void putTraceparentInformation(JSONObject jSONObject, TraceparentHeader traceparentHeader, boolean z) {
        if (traceparentHeader != null) {
            jSONObject.put("trace.id", traceparentHeader.getTraceId());
            jSONObject.put("span.id", traceparentHeader.getParentId());
            jSONObject.put("request.trace_context_hint", "api_set");
        } else if (z) {
            jSONObject.put("request.trace_context_hint", "invalid");
        } else {
            jSONObject.put("request.trace_context_hint", "api_unused");
        }
    }

    private final JSONObject putIfValueNotNull(JSONObject jSONObject, String str, Object obj) {
        if (obj != null) {
            return jSONObject.put(str, obj);
        }
        return null;
    }

    private final void putIfTrue(JSONObject jSONObject, String str, boolean z) {
        if (z) {
            jSONObject.put(str, z);
        }
    }

    private final boolean hasValidMandatoryAttributes() {
        boolean z;
        if (isInvalidUrl(this.url)) {
            Utility.devLog("dtxEventGeneration", "HttpRequestEventData: dropped event since given URL is malformed: '" + this.url + '\'');
            z = false;
        } else {
            z = true;
        }
        if (ALLOWED_REQUEST_METHODS.contains(this.requestMethod)) {
            return z;
        }
        Utility.devLog("dtxEventGeneration", "HttpRequestEventData: dropped event since given Request Method is invalid: '" + this.requestMethod + '\'');
        return false;
    }

    private final void sanitizeTransmittedBytes() {
        Integer num = this.bytesSent;
        if (num != null && num.intValue() < 0) {
            Utility.devLog("dtxEventGeneration", "HttpRequestEventData: dropping invalid value for Bytes Sent: '" + this.bytesSent + '\'');
            this.bytesSent = null;
            this.hasDroppedProperties = true;
        }
        Integer num2 = this.bytesReceived;
        if (num2 == null || num2.intValue() >= 0) {
            return;
        }
        Utility.devLog("dtxEventGeneration", "HttpRequestEventData: dropping invalid value for Bytes Received: '" + this.bytesReceived + '\'');
        this.bytesReceived = null;
        this.hasDroppedProperties = true;
    }

    private final void sanitizeStatusCodeAndReason() {
        if (this.statusCode == null && this.throwable == null) {
            this.statusCode = 0;
        }
        Integer num = this.statusCode;
        if (num != null && num.intValue() < 0) {
            Utility.devLog("dtxEventGeneration", "HttpRequestEventData: overriding invalid Status Code with 0");
            this.statusCode = 0;
            this.hasDroppedProperties = true;
        }
        String str = this.reasonPhrase;
        if (str == null || str.length() <= 5000) {
            return;
        }
        Utility.devLog("dtxEventGeneration", "HttpRequestEventData: trimming too long Reason Phrase to a length of 5000");
        this.reasonPhrase = StringsKt.take(str, 5000);
    }

    private final boolean isInvalidUrl(String str) {
        return !STRICT_HTTP_URL_REGEX.matches(str) || HttpUrl.Companion.parse(str) == null;
    }

    /* compiled from: HttpRequestEventDataInternal.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
