package com.grupopakar.zapateriaspakarapp.utils;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLParserKt;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.test.TestBuildersKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* compiled from: KtorClient.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "", "<init>", "()V", "client", "Lio/ktor/client/HttpClient;", "getClient", "()Lio/ktor/client/HttpClient;", "endPoint", "", "Lio/ktor/client/request/HttpRequestBuilder;", "path", "", "endPointSantander", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class KtorClient {
    public static final int $stable = 8;
    private final HttpClient client = HttpClientJvmKt.HttpClient(new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit client$lambda$3;
            client$lambda$3 = KtorClient.client$lambda$3((HttpClientConfig) obj);
            return client$lambda$3;
        }
    });

    public final HttpClient getClient() {
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$3(HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClient.install(HttpTimeoutKt.getHttpTimeout(), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit client$lambda$3$lambda$0;
                client$lambda$3$lambda$0 = KtorClient.client$lambda$3$lambda$0((HttpTimeoutConfig) obj);
                return client$lambda$3$lambda$0;
            }
        });
        HttpClient.install(ContentNegotiationKt.getContentNegotiation(), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit client$lambda$3$lambda$2;
                client$lambda$3$lambda$2 = KtorClient.client$lambda$3$lambda$2((ContentNegotiationConfig) obj);
                return client$lambda$3$lambda$2;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$3$lambda$0(HttpTimeoutConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        Long valueOf = Long.valueOf(TestBuildersKt.DEFAULT_DISPATCH_TIMEOUT_MS);
        install.setConnectTimeoutMillis(valueOf);
        install.setRequestTimeoutMillis(valueOf);
        install.setSocketTimeoutMillis(valueOf);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$3$lambda$2(ContentNegotiationConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        JsonSupportKt.json$default(install, JsonKt.Json$default(null, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit client$lambda$3$lambda$2$lambda$1;
                client$lambda$3$lambda$2$lambda$1 = KtorClient.client$lambda$3$lambda$2$lambda$1((JsonBuilder) obj);
                return client$lambda$3$lambda$2$lambda$1;
            }
        }, 1, null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$3$lambda$2$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setUseAlternativeNames(false);
        return Unit.INSTANCE;
    }

    public final void endPoint(final HttpRequestBuilder httpRequestBuilder, final String path) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        httpRequestBuilder.url(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit endPoint$lambda$4;
                endPoint$lambda$4 = KtorClient.endPoint$lambda$4(path, httpRequestBuilder, (URLBuilder) obj, (URLBuilder) obj2);
                return endPoint$lambda$4;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit endPoint$lambda$4(String str, HttpRequestBuilder httpRequestBuilder, URLBuilder url, URLBuilder it) {
        Intrinsics.checkNotNullParameter(url, "$this$url");
        Intrinsics.checkNotNullParameter(it, "it");
        URLParserKt.takeFrom(url, EndpointsURL.URL_BASE);
        URLBuilderKt.path(url, str);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        return Unit.INSTANCE;
    }

    public final void endPointSantander(final HttpRequestBuilder httpRequestBuilder, final String path) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        httpRequestBuilder.url(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.utils.KtorClient$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit endPointSantander$lambda$5;
                endPointSantander$lambda$5 = KtorClient.endPointSantander$lambda$5(path, httpRequestBuilder, (URLBuilder) obj, (URLBuilder) obj2);
                return endPointSantander$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit endPointSantander$lambda$5(String str, HttpRequestBuilder httpRequestBuilder, URLBuilder url, URLBuilder it) {
        Intrinsics.checkNotNullParameter(url, "$this$url");
        Intrinsics.checkNotNullParameter(it, "it");
        URLParserKt.takeFrom(url, EndpointsURL.URL_BASE_SANTANDER);
        URLBuilderKt.path(url, str);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        return Unit.INSTANCE;
    }
}
