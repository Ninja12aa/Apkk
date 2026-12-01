package com.grupopakar.zapateriaspakarapp.services;

import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* compiled from: ListProductsService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u001b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ&\u0010\u001f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010(\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001c¨\u0006)"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/services/ListProductsService;", "Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "<init>", "()V", "authHeader", "", "addFavorites", "Lio/ktor/client/statement/HttpResponse;", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFavorite", "key", "idUser", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsSearch", "tag", "page", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProducts", "idCollection", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNProducts", "n", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsPreferences", "getProductsOffer", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsTop", "getProductsNews", "getProductOptions", "type", "color", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTokenNotification", "token", "getValidaVersion", "valor", "origenApp", "getConfigInit", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ListProductsService extends KtorClient {
    public static final int $stable = 8;

    private final String authHeader() {
        return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
    }

    public final Object addFavorites(FavoriteDTO favoriteDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.AGREGA_FAVORITO);
        KType kType = null;
        if (favoriteDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FavoriteDTO.class);
            try {
                kType = Reflection.typeOf(FavoriteDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (favoriteDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(favoriteDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(favoriteDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(FavoriteDTO.class);
            try {
                kType = Reflection.typeOf(FavoriteDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object deleteFavorite(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.ELIMINA_FAVORITO);
        UtilsKt.parameter(httpRequestBuilder, "llave", str);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductsSearch(String str, String str2, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS_BUSQUEDA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "tag", str2);
        UtilsKt.parameter(httpRequestBuilder, "pagina", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProducts(String str, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "idLis", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getNProducts(String str, int i, int i2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS_N);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "idLis", Boxing.boxInt(i));
        UtilsKt.parameter(httpRequestBuilder, "n", Boxing.boxInt(i2));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductsPreferences(String str, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, "ZapateriasPakarWS/cliente/productosPreferidos");
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "n", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductsOffer(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS_OFERTAS);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductsTop(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS_TOP);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductsNews(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTOS_NOVEDADES);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getProductOptions(String str, String str2, String str3, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.PRODUCTO_OPCIONES);
        UtilsKt.parameter(httpRequestBuilder, "tipo", str2);
        UtilsKt.parameter(httpRequestBuilder, "color", str3);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object deleteTokenNotification(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.SOCIO_TOKEN_NOTIFICATION_ELIMINA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "token", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getValidaVersion(String str, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VALIDATE_VERSION_APP);
        UtilsKt.parameter(httpRequestBuilder, "v", str);
        UtilsKt.parameter(httpRequestBuilder, "origen", Boxing.boxInt(i));
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getConfigInit(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.CONF_BAG_INIT);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }
}
