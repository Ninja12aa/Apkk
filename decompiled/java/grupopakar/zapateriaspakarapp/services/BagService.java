package com.grupopakar.zapateriaspakarapp.services;

import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.EventDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderDTO;
import com.grupopakar.zapateriaspakarapp.dto.SaleDTO;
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

/* compiled from: BagService.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ&\u0010+\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010.J&\u0010/\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010.J\u0016\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u000202H\u0086@¢\u0006\u0002\u00103J&\u00104\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u00105\u001a\u00020-2\u0006\u00106\u001a\u00020-H\u0086@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u00109\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010:\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010;\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010<\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010)¨\u0006="}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/services/BagService;", "Lcom/grupopakar/zapateriaspakarapp/utils/KtorClient;", "<init>", "()V", "authHeader", "", "getPaymentMethod", "Lio/ktor/client/statement/HttpResponse;", "idStore", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addEvent", "eventDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBag", "bagDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBagStore", "(Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payNow", "payNowStore", "confirmOrder", "idOrder", "showBag", "idUser", "deleteProductBag", "codeVariant", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProductBagStore", "idLine", "", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emptyBag", "emptyBagStore", "registerSale", "saleDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkMercadoPago", "idAddress", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkPayPal", "getLinkAplazo", "new", "", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkKueski", "getLinkSantander", "paymentSantanderDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateStatusOrder", "purchaseNow", "pedidoTienda", "(Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPurchaseHistorial", "getPurchaseDetail", "sendEmailEcommers", "getTotalBag", "updateAddress", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BagService extends KtorClient {
    public static final int $stable = 8;

    private final String authHeader() {
        return "Bearer " + Util.INSTANCE.createJwt(Strings.user_logo);
    }

    public final Object getPaymentMethod(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_MP);
        UtilsKt.parameter(httpRequestBuilder, "idAlmacen", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addEvent(EventDTO eventDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.ADD_EVENTO);
        KType kType = null;
        if (eventDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EventDTO.class);
            try {
                kType = Reflection.typeOf(EventDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (eventDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(eventDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(eventDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(EventDTO.class);
            try {
                kType = Reflection.typeOf(EventDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addBag(BagDTO bagDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.ADD_BOLSA);
        KType kType = null;
        if (bagDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (bagDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(bagDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(bagDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object addBagStore(BagDTO bagDTO, String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.ADD_BOLSA_TIENDA);
        KType kType = null;
        if (bagDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (bagDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(bagDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(bagDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.parameter(httpRequestBuilder, "idAlmacenDestino", str);
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object payNow(BagDTO bagDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.COMPRAR_AHORA);
        KType kType = null;
        if (bagDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (bagDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(bagDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(bagDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object payNowStore(BagDTO bagDTO, String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.COMPRAR_AHORA_TIENDA);
        UtilsKt.parameter(httpRequestBuilder, "idAlmacenDestino", str);
        KType kType = null;
        if (bagDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (bagDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(bagDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(bagDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(BagDTO.class);
            try {
                kType = Reflection.typeOf(BagDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object confirmOrder(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.CONFIRMA_PEDIDO);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object showBag(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_BOLSA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object deleteProductBag(String str, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.DEL_ITEM_BOLSA);
        UtilsKt.parameter(httpRequestBuilder, "codigoVariante", str);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str2);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object deleteProductBagStore(String str, int i, String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.DEL_ITEM_BOLSA_TIENDA);
        UtilsKt.parameter(httpRequestBuilder, "codigoVariante", str);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str2);
        UtilsKt.parameter(httpRequestBuilder, "linea", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object emptyBag(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VACIAR_BOLSA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object emptyBagStore(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VACIAR_BOLSA_TIENDA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object registerSale(SaleDTO saleDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.REG_VENTA);
        KType kType = null;
        if (saleDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SaleDTO.class);
            try {
                kType = Reflection.typeOf(SaleDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (saleDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(saleDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(saleDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(SaleDTO.class);
            try {
                kType = Reflection.typeOf(SaleDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLinkMercadoPago(String str, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_LINK_MERCADO_PAGO);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.parameter(httpRequestBuilder, "idDireccion", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLinkPayPal(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_LINK_PAYPAL);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLinkAplazo(String str, boolean z, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_LINK_APLAZO);
        UtilsKt.parameter(httpRequestBuilder, "cartId", str);
        UtilsKt.parameter(httpRequestBuilder, "nuevo", Boxing.boxBoolean(z));
        UtilsKt.parameter(httpRequestBuilder, "idDireccion", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLinkKueski(String str, boolean z, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.GET_LINK_KUESKI);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.parameter(httpRequestBuilder, "nuevo", Boxing.boxBoolean(z));
        UtilsKt.parameter(httpRequestBuilder, "idDireccion", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getLinkSantander(PaymentSantanderDTO paymentSantanderDTO, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPointSantander(httpRequestBuilder, EndpointsURL.GET_LINK_SANTANDER);
        KType kType = null;
        if (paymentSantanderDTO == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PaymentSantanderDTO.class);
            try {
                kType = Reflection.typeOf(PaymentSantanderDTO.class);
            } catch (Throwable unused) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kType));
        } else if (paymentSantanderDTO instanceof OutgoingContent) {
            httpRequestBuilder.setBody(paymentSantanderDTO);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(paymentSantanderDTO);
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PaymentSantanderDTO.class);
            try {
                kType = Reflection.typeOf(PaymentSantanderDTO.class);
            } catch (Throwable unused2) {
            }
            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kType));
        }
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object validateStatusOrder(String str, boolean z, boolean z2, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.VALIDAR_ESTATUS_COMPRA);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.parameter(httpRequestBuilder, "compraUnica", Boxing.boxBoolean(z));
        UtilsKt.parameter(httpRequestBuilder, "pedidoTienda", Boxing.boxBoolean(z2));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getPurchaseHistorial(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.HISTORIAL_COMPRA);
        UtilsKt.parameter(httpRequestBuilder, "idCliente", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getPurchaseDetail(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.DETALLE_COMPRA);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object sendEmailEcommers(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        endPoint(httpRequestBuilder, EndpointsURL.SEND_EMAIL_ECOMMERS);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.header(httpRequestBuilder2, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object getTotalBag(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.TOTAL_BOLSA);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }

    public final Object updateAddress(String str, int i, Continuation<? super HttpResponse> continuation) {
        HttpClient client = getClient();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        endPoint(httpRequestBuilder, EndpointsURL.UPD_DIRECCION);
        UtilsKt.parameter(httpRequestBuilder, "idOrden", str);
        UtilsKt.parameter(httpRequestBuilder, "idDireccion", Boxing.boxInt(i));
        UtilsKt.header(httpRequestBuilder, HttpHeaders.INSTANCE.getAuthorization(), authHeader());
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, client).execute(continuation);
    }
}
