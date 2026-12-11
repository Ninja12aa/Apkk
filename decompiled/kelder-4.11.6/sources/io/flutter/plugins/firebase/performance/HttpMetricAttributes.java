package io.flutter.plugins.firebase.performance;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class HttpMetricAttributes {
    public static final Companion Companion = new Companion(null);
    private final Map<String, String> attributes;
    private final Long httpResponseCode;
    private final Long requestPayloadSize;
    private final String responseContentType;
    private final Long responsePayloadSize;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HttpMetricAttributes fromList(List<? extends Object> pigeonVar_list) {
            l.f(pigeonVar_list, "pigeonVar_list");
            return new HttpMetricAttributes((Long) pigeonVar_list.get(0), (Long) pigeonVar_list.get(1), (Long) pigeonVar_list.get(2), (String) pigeonVar_list.get(3), (Map) pigeonVar_list.get(4));
        }

        private Companion() {
        }
    }

    public HttpMetricAttributes() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ HttpMetricAttributes copy$default(HttpMetricAttributes httpMetricAttributes, Long l6, Long l7, Long l8, String str, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            l6 = httpMetricAttributes.httpResponseCode;
        }
        if ((i5 & 2) != 0) {
            l7 = httpMetricAttributes.requestPayloadSize;
        }
        if ((i5 & 4) != 0) {
            l8 = httpMetricAttributes.responsePayloadSize;
        }
        if ((i5 & 8) != 0) {
            str = httpMetricAttributes.responseContentType;
        }
        if ((i5 & 16) != 0) {
            map = httpMetricAttributes.attributes;
        }
        Map map2 = map;
        Long l9 = l8;
        return httpMetricAttributes.copy(l6, l7, l9, str, map2);
    }

    public final Long component1() {
        return this.httpResponseCode;
    }

    public final Long component2() {
        return this.requestPayloadSize;
    }

    public final Long component3() {
        return this.responsePayloadSize;
    }

    public final String component4() {
        return this.responseContentType;
    }

    public final Map<String, String> component5() {
        return this.attributes;
    }

    public final HttpMetricAttributes copy(Long l6, Long l7, Long l8, String str, Map<String, String> map) {
        return new HttpMetricAttributes(l6, l7, l8, str, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(HttpMetricAttributes.class)) {
            if (this == obj) {
                return true;
            }
            HttpMetricAttributes httpMetricAttributes = (HttpMetricAttributes) obj;
            GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
            if (generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.httpResponseCode, httpMetricAttributes.httpResponseCode) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.requestPayloadSize, httpMetricAttributes.requestPayloadSize) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.responsePayloadSize, httpMetricAttributes.responsePayloadSize) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.responseContentType, httpMetricAttributes.responseContentType) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.attributes, httpMetricAttributes.attributes)) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final Long getHttpResponseCode() {
        return this.httpResponseCode;
    }

    public final Long getRequestPayloadSize() {
        return this.requestPayloadSize;
    }

    public final String getResponseContentType() {
        return this.responseContentType;
    }

    public final Long getResponsePayloadSize() {
        return this.responsePayloadSize;
    }

    public int hashCode() {
        int hashCode = HttpMetricAttributes.class.hashCode() * 31;
        GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
        return ((((((((hashCode + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.httpResponseCode)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.requestPayloadSize)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.responsePayloadSize)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.responseContentType)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.attributes);
    }

    public final List<Object> toList() {
        return G4.l.f(this.httpResponseCode, this.requestPayloadSize, this.responsePayloadSize, this.responseContentType, this.attributes);
    }

    public String toString() {
        return "HttpMetricAttributes(httpResponseCode=" + this.httpResponseCode + ", requestPayloadSize=" + this.requestPayloadSize + ", responsePayloadSize=" + this.responsePayloadSize + ", responseContentType=" + this.responseContentType + ", attributes=" + this.attributes + ")";
    }

    public HttpMetricAttributes(Long l6, Long l7, Long l8, String str, Map<String, String> map) {
        this.httpResponseCode = l6;
        this.requestPayloadSize = l7;
        this.responsePayloadSize = l8;
        this.responseContentType = str;
        this.attributes = map;
    }

    public /* synthetic */ HttpMetricAttributes(Long l6, Long l7, Long l8, String str, Map map, int i5, f fVar) {
        this((i5 & 1) != 0 ? null : l6, (i5 & 2) != 0 ? null : l7, (i5 & 4) != 0 ? null : l8, (i5 & 8) != 0 ? null : str, (i5 & 16) != 0 ? null : map);
    }
}
