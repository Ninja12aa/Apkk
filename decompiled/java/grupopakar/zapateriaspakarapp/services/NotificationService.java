package com.grupopakar.zapateriaspakarapp.services;

import com.grupopakar.zapateriaspakarapp.utils.EndpointsURL;
import com.grupopakar.zapateriaspakarapp.utils.KtorClient;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: NotificationService.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/services/NotificationService;", "Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "<init>", "()V", "authHeader", "", "getListNotificationByUser", "Lio/ktor/client/statement/HttpResponse;", "idCliente", "page", "", "qty", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotificationService extends KtorClient {
    public static final int $stable = 8;

    private final String authHeader() {
        return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
    }

    public final Object getListNotificationByUser(String str, int i, int i2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.NOTIFICACIONES_GETALL);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "p", Boxing.boxInt(i));
        UtilsKt.parameter(httpRequestBuilder, "n", Boxing.boxInt(i2));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }
}
