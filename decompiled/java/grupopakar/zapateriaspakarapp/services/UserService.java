package com.grupopakar.zapateriaspakarapp.services;

import androidx.autofill.HintConstants;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.InvoiceDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: UserService.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u000e\u0010'\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ&\u0010.\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0012JD\u00100\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0086@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020;H\u0086@¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ&\u0010>\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010D\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010F\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010H\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010J\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\t¨\u0006M"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/services/UserService;", "Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "<init>", "()V", "authHeader", "", "validateMember", "Lio/ktor/client/statement/HttpResponse;", "idUser", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserGeneral", "addUserGeneral", "userGeneralDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeUserPassword", "passOld", "passNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAddress", "addressDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddresses", "delAddress", "idAddress", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delFavorite", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "replicaFavorites", "token", "replicaBag", "getPreferencesCategories", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delUser", "inputText", "input", "recoverPassword", "email", "validateRecoveryPass", HintConstants.AUTOFILL_HINT_PASSWORD, "sendEmailDev", "idOrder", "contact", "nProducts", "motivo", "products", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmailInvoice", "invoiceDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLoyaltyClient", "getHistoryPoints", "page", "qty", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getColony", "cp", "setColorFavorite", "color", "activeScheme", HintConstants.AUTOFILL_HINT_PHONE, "linkTicketLoyalty", "ticket", "saveCP", "getBases", "propiedad", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserService extends KtorClient {
    public static final int $stable = 8;

    private final String authHeader() {
        return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
    }

    public final Object validateMember(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VALIDA_BENEFICIO);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getUserGeneral(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.CLIENTE_GENERALES);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addUserGeneral(UserGeneralDTO userGeneralDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.ADD_GENERALES);
        KType kType = null;
        if (userGeneralDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserGeneralDTO.class);
            try {
                kType = Reflection.typeOf(UserGeneralDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (userGeneralDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(userGeneralDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(userGeneralDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserGeneralDTO.class);
            try {
                kType = Reflection.typeOf(UserGeneralDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object changeUserPassword(String str, String str2, String str3, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.CAMBIO_PASS);
        UtilsKt.parameter(httpRequestBuilder, "passOld", str);
        UtilsKt.parameter(httpRequestBuilder, "passNew", str2);
        UtilsKt.parameter(httpRequestBuilder, "idSocio", str3);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addAddress(UserAddressDTO userAddressDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.ADD_DIRECCION);
        KType kType = null;
        if (userAddressDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserAddressDTO.class);
            try {
                kType = Reflection.typeOf(UserAddressDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (userAddressDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(userAddressDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(userAddressDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UserAddressDTO.class);
            try {
                kType = Reflection.typeOf(UserAddressDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getAddresses(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_DIRECCIONES);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object delAddress(int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.DEL_DIRECCION);
        UtilsKt.parameter(httpRequestBuilder, "idDireccion", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addFavorite(FavoriteDTO favoriteDTO, Continuation<? super HttpResponse> continuation) {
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

    public final Object delFavorite(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.ELIMINA_FAVORITO);
        UtilsKt.parameter(httpRequestBuilder, "llave", str);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getFavorites(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_FAVORITOS);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object replicaFavorites(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.REPLICA_FAVORITOS);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "token", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object replicaBag(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.REPLICA_BOLSA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "token", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getPreferencesCategories(Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_CAT_PREF);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object delUser(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.DEL_CLIENTE);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object inputText(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.INPUT_ET);
        UtilsKt.parameter(httpRequestBuilder, "input", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object recoverPassword(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.RECUPERA_PASS);
        UtilsKt.parameter(httpRequestBuilder, "c", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object validateRecoveryPass(String str, String str2, String str3, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VALIDATE_RECUPERA_PASS);
        UtilsKt.parameter(httpRequestBuilder, "token", str);
        UtilsKt.parameter(httpRequestBuilder, "correo", str2);
        UtilsKt.parameter(httpRequestBuilder, HintConstants.AUTOFILL_HINT_PASSWORD, str3);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object sendEmailDev(String str, String str2, String str3, int i, String str4, List<ProductDTO> list, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.DEVOLUCION);
        UtilsKt.parameter(httpRequestBuilder, "correo", str);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str2);
        UtilsKt.parameter(httpRequestBuilder, "telefono", str3);
        UtilsKt.parameter(httpRequestBuilder, "nProductos", Boxing.boxInt(i));
        UtilsKt.parameter(httpRequestBuilder, "motivos", str4);
        KType kType = null;
        if (list == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
            try {
                kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ProductDTO.class)));
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (list instanceof OutgoingContent) {
            httpRequestBuilder.setBody(list);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(list);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(List.class);
            try {
                kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ProductDTO.class)));
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object sendEmailInvoice(InvoiceDTO invoiceDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.FACTURACION);
        KType kType = null;
        if (invoiceDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InvoiceDTO.class);
            try {
                kType = Reflection.typeOf(InvoiceDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (invoiceDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(invoiceDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(invoiceDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(InvoiceDTO.class);
            try {
                kType = Reflection.typeOf(InvoiceDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLoyaltyClient(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_LOYALTY_CLIENT);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getHistoryPoints(String str, int i, int i2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_HISTORIAL_PUNTOS);
        UtilsKt.parameter(httpRequestBuilder, "strBusqueda", str);
        UtilsKt.parameter(httpRequestBuilder, "n", Boxing.boxInt(i));
        UtilsKt.parameter(httpRequestBuilder, "r", Boxing.boxInt(i2));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getColony(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_COLONIAS);
        UtilsKt.parameter(httpRequestBuilder, "cp", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object setColorFavorite(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.SET_COLOR_FAVORITO);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "color", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object activeScheme(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.REGISTER_LOYALTY);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "telefono", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object linkTicketLoyalty(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VINCULA_TICKET);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "ticket", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object saveCP(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.SAVE_CP);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.parameter(httpRequestBuilder, "cp", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getBases(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.BASES_LOYALTY);
        UtilsKt.parameter(httpRequestBuilder, "propiedad", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }
}
