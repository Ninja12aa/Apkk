package io.flutter.plugins.firebase.performance;

import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class HttpMetricOptions {
    public static final Companion Companion = new Companion(null);
    private final HttpMethod httpMethod;
    private final String url;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HttpMetricOptions fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.firebase.performance.HttpMethod");
            return new HttpMetricOptions(str, (HttpMethod) obj);
        }

        private Companion() {
        }
    }

    public HttpMetricOptions(String url, HttpMethod httpMethod) {
        l.f(url, "url");
        l.f(httpMethod, "httpMethod");
        this.url = url;
        this.httpMethod = httpMethod;
    }

    public static /* synthetic */ HttpMetricOptions copy$default(HttpMetricOptions httpMetricOptions, String str, HttpMethod httpMethod, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = httpMetricOptions.url;
        }
        if ((i5 & 2) != 0) {
            httpMethod = httpMetricOptions.httpMethod;
        }
        return httpMetricOptions.copy(str, httpMethod);
    }

    public final String component1() {
        return this.url;
    }

    public final HttpMethod component2() {
        return this.httpMethod;
    }

    public final HttpMetricOptions copy(String url, HttpMethod httpMethod) {
        l.f(url, "url");
        l.f(httpMethod, "httpMethod");
        return new HttpMetricOptions(url, httpMethod);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(HttpMetricOptions.class)) {
            if (this == obj) {
                return true;
            }
            HttpMetricOptions httpMetricOptions = (HttpMetricOptions) obj;
            GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
            if (generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.url, httpMetricOptions.url) && generatedAndroidFirebasePerformancePigeonUtils.deepEquals(this.httpMethod, httpMetricOptions.httpMethod)) {
                return true;
            }
        }
        return false;
    }

    public final HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = HttpMetricOptions.class.hashCode() * 31;
        GeneratedAndroidFirebasePerformancePigeonUtils generatedAndroidFirebasePerformancePigeonUtils = GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE;
        return ((hashCode + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.url)) * 31) + generatedAndroidFirebasePerformancePigeonUtils.deepHash(this.httpMethod);
    }

    public final List<Object> toList() {
        return G4.l.f(this.url, this.httpMethod);
    }

    public String toString() {
        return "HttpMetricOptions(url=" + this.url + ", httpMethod=" + this.httpMethod + ")";
    }
}
