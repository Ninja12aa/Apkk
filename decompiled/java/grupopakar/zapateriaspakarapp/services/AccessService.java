package com.grupopakar.zapateriaspakarapp.services;

import com.grupopakar.zapateriaspakarapp.dto.NotificationTokenDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.utils.EndpointsURL;
import com.grupopakar.zapateriaspakarapp.utils.KtorClient;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* compiled from: AccessService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/services/AccessService;", "Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "<init>", "()V", "authHeader", "", "registerUser", "Lio/ktor/client/statement/HttpResponse;", "userRegistrationDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "setTokenNotification", "notificationTokenDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccessService extends KtorClient {
    public static final int $stable = 8;

    private final String authHeader() {
        return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
    }

    public final Object registerUser(UserRegistrationDTO userRegistrationDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.REGISTRO);
        KType kType = null;
        if (userRegistrationDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserRegistrationDTO.class);
            try {
                kType = Reflection.typeOf(UserRegistrationDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (userRegistrationDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(userRegistrationDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(userRegistrationDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserRegistrationDTO.class);
            try {
                kType = Reflection.typeOf(UserRegistrationDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object login(UserRegistrationDTO userRegistrationDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.LOGIN);
        KType kType = null;
        if (userRegistrationDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserRegistrationDTO.class);
            try {
                kType = Reflection.typeOf(UserRegistrationDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (userRegistrationDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(userRegistrationDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(userRegistrationDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserRegistrationDTO.class);
            try {
                kType = Reflection.typeOf(UserRegistrationDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object setTokenNotification(NotificationTokenDTO notificationTokenDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.SET_TOKEN_NOTIFICATION);
        KType kType = null;
        if (notificationTokenDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NotificationTokenDTO.class);
            try {
                kType = Reflection.typeOf(NotificationTokenDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (notificationTokenDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(notificationTokenDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(notificationTokenDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(NotificationTokenDTO.class);
            try {
                kType = Reflection.typeOf(NotificationTokenDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }
}
