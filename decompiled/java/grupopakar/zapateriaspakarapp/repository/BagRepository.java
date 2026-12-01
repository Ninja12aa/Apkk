package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.EventDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageAddBagDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderResponseDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDetailDTO;
import com.grupopakar.zapateriaspakarapp.dto.SaleDTO;
import com.grupopakar.zapateriaspakarapp.services.BagService;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: BagRepository.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010 J&\u0010!\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010&\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010,\u001a\u00020#H\u0086@¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ&\u0010/\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u00100\u001a\u0002012\u0006\u0010,\u001a\u00020#H\u0086@¢\u0006\u0002\u00102J&\u00103\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u00100\u001a\u0002012\u0006\u0010,\u001a\u00020#H\u0086@¢\u0006\u0002\u00102J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u00108J&\u00109\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010:\u001a\u0002012\u0006\u0010;\u001a\u000201H\u0086@¢\u0006\u0002\u0010<J\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\u0006\u0010\u001d\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u00072\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010A\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010B\u001a\u00020C2\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010D\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010,\u001a\u00020#H\u0086@¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/BagRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/BagService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/BagService;)V", "getPaymentMethod", "", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;", "idStore", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addEvent", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "eventDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBag", "bagDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBagStore", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageAddBagDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payNow", "payNowStore", "confirmOrder", "idOrder", "showBag", "idUser", "deleteProductBag", "codeVariant", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProductBagStore", "idLine", "", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emptyBag", "emptyBagStore", "registerSale", "saleDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkMercadoPago", "idAddress", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkPayPal", "getLinkAplazo", "new", "", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkKueski", "getLinkSantander", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderResponseDTO;", "paymentSantanderDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateStatusOrder", "purchaseNow", "pedidoTienda", "(Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPurchaseHistorial", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;", "getPurchaseDetail", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDetailDTO;", "sendEmailEcommers", "getTotalBag", "", "updateAddress", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BagRepository {
    public static final int $stable = 8;
    private BagService service;

    public BagRepository(BagService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPaymentMethod(String str, Continuation<? super List<PaymentMethodDTO>> continuation) {
        BagRepository$getPaymentMethod$1 bagRepository$getPaymentMethod$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getPaymentMethod$1) {
            bagRepository$getPaymentMethod$1 = (BagRepository$getPaymentMethod$1) continuation;
            if ((bagRepository$getPaymentMethod$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getPaymentMethod$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getPaymentMethod$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getPaymentMethod$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getPaymentMethod$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPaymentMethod$1.label = 1;
                    obj = bagService.getPaymentMethod(str, bagRepository$getPaymentMethod$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getPaymentMethod$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO>");
                    }
                    str = (String) bagRepository$getPaymentMethod$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getPaymentMethod$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPaymentMethod$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getPaymentMethod$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getPaymentMethod$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PaymentMethodDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getPaymentMethod$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getPaymentMethod$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPaymentMethod$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPaymentMethod$1.I$0 = 0;
                bagRepository$getPaymentMethod$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getPaymentMethod$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getPaymentMethod$1 = new BagRepository$getPaymentMethod$1(this, continuation);
        Object obj2 = bagRepository$getPaymentMethod$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getPaymentMethod$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addEvent(EventDTO eventDTO, Continuation<? super MessageDTO> continuation) {
        BagRepository$addEvent$1 bagRepository$addEvent$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$addEvent$1) {
            bagRepository$addEvent$1 = (BagRepository$addEvent$1) continuation;
            if ((bagRepository$addEvent$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$addEvent$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$addEvent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$addEvent$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$addEvent$1.L$0 = SpillingKt.nullOutSpilledVariable(eventDTO);
                    bagRepository$addEvent$1.label = 1;
                    obj = bagService.addEvent(eventDTO, bagRepository$addEvent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$addEvent$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    eventDTO = (EventDTO) bagRepository$addEvent$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$addEvent$1.L$0 = SpillingKt.nullOutSpilledVariable(eventDTO);
                    bagRepository$addEvent$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$addEvent$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$addEvent$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$addEvent$1.L$0 = SpillingKt.nullOutSpilledVariable(eventDTO);
                bagRepository$addEvent$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addEvent$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addEvent$1.I$0 = 0;
                bagRepository$addEvent$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$addEvent$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$addEvent$1 = new BagRepository$addEvent$1(this, continuation);
        Object obj2 = bagRepository$addEvent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$addEvent$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addBag(BagDTO bagDTO, Continuation<? super MessageDTO> continuation) {
        BagRepository$addBag$1 bagRepository$addBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$addBag$1) {
            bagRepository$addBag$1 = (BagRepository$addBag$1) continuation;
            if ((bagRepository$addBag$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$addBag$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$addBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$addBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$addBag$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$addBag$1.label = 1;
                    obj = bagService.addBag(bagDTO, bagRepository$addBag$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$addBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    bagDTO = (BagDTO) bagRepository$addBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$addBag$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$addBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$addBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$addBag$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$addBag$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                bagRepository$addBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addBag$1.I$0 = 0;
                bagRepository$addBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$addBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$addBag$1 = new BagRepository$addBag$1(this, continuation);
        Object obj2 = bagRepository$addBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$addBag$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addBagStore(BagDTO bagDTO, String str, Continuation<? super MessageAddBagDTO> continuation) {
        BagRepository$addBagStore$1 bagRepository$addBagStore$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$addBagStore$1) {
            bagRepository$addBagStore$1 = (BagRepository$addBagStore$1) continuation;
            if ((bagRepository$addBagStore$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$addBagStore$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$addBagStore$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$addBagStore$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$addBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$addBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$addBagStore$1.label = 1;
                    obj = bagService.addBagStore(bagDTO, str, bagRepository$addBagStore$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$addBagStore$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageAddBagDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageAddBagDTO");
                    }
                    str = (String) bagRepository$addBagStore$1.L$1;
                    bagDTO = (BagDTO) bagRepository$addBagStore$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$addBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$addBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$addBagStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$addBagStore$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$addBagStore$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageAddBagDTO.class);
                try {
                    kType = Reflection.typeOf(MessageAddBagDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$addBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                bagRepository$addBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$addBagStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addBagStore$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$addBagStore$1.I$0 = 0;
                bagRepository$addBagStore$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$addBagStore$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$addBagStore$1 = new BagRepository$addBagStore$1(this, continuation);
        Object obj2 = bagRepository$addBagStore$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$addBagStore$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object payNow(BagDTO bagDTO, Continuation<? super String> continuation) {
        BagRepository$payNow$1 bagRepository$payNow$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$payNow$1) {
            bagRepository$payNow$1 = (BagRepository$payNow$1) continuation;
            if ((bagRepository$payNow$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$payNow$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$payNow$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$payNow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$payNow$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$payNow$1.label = 1;
                    obj = bagService.payNow(bagDTO, bagRepository$payNow$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$payNow$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    bagDTO = (BagDTO) bagRepository$payNow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$payNow$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$payNow$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$payNow$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$payNow$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$payNow$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                bagRepository$payNow$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$payNow$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$payNow$1.I$0 = 0;
                bagRepository$payNow$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$payNow$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$payNow$1 = new BagRepository$payNow$1(this, continuation);
        Object obj2 = bagRepository$payNow$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$payNow$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object payNowStore(BagDTO bagDTO, String str, Continuation<? super MessageAddBagDTO> continuation) {
        BagRepository$payNowStore$1 bagRepository$payNowStore$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$payNowStore$1) {
            bagRepository$payNowStore$1 = (BagRepository$payNowStore$1) continuation;
            if ((bagRepository$payNowStore$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$payNowStore$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$payNowStore$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$payNowStore$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$payNowStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$payNowStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$payNowStore$1.label = 1;
                    obj = bagService.payNowStore(bagDTO, str, bagRepository$payNowStore$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$payNowStore$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageAddBagDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageAddBagDTO");
                    }
                    str = (String) bagRepository$payNowStore$1.L$1;
                    bagDTO = (BagDTO) bagRepository$payNowStore$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$payNowStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                    bagRepository$payNowStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$payNowStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$payNowStore$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$payNowStore$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageAddBagDTO.class);
                try {
                    kType = Reflection.typeOf(MessageAddBagDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$payNowStore$1.L$0 = SpillingKt.nullOutSpilledVariable(bagDTO);
                bagRepository$payNowStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$payNowStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$payNowStore$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$payNowStore$1.I$0 = 0;
                bagRepository$payNowStore$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$payNowStore$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$payNowStore$1 = new BagRepository$payNowStore$1(this, continuation);
        Object obj2 = bagRepository$payNowStore$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$payNowStore$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object confirmOrder(String str, Continuation<? super String> continuation) {
        BagRepository$confirmOrder$1 bagRepository$confirmOrder$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$confirmOrder$1) {
            bagRepository$confirmOrder$1 = (BagRepository$confirmOrder$1) continuation;
            if ((bagRepository$confirmOrder$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$confirmOrder$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$confirmOrder$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$confirmOrder$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$confirmOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$confirmOrder$1.label = 1;
                    obj = bagService.confirmOrder(str, bagRepository$confirmOrder$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$confirmOrder$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) bagRepository$confirmOrder$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$confirmOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$confirmOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$confirmOrder$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$confirmOrder$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$confirmOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$confirmOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$confirmOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$confirmOrder$1.I$0 = 0;
                bagRepository$confirmOrder$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$confirmOrder$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$confirmOrder$1 = new BagRepository$confirmOrder$1(this, continuation);
        Object obj2 = bagRepository$confirmOrder$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$confirmOrder$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object showBag(String str, Continuation<? super List<BagDTO>> continuation) {
        BagRepository$showBag$1 bagRepository$showBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$showBag$1) {
            bagRepository$showBag$1 = (BagRepository$showBag$1) continuation;
            if ((bagRepository$showBag$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$showBag$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$showBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$showBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$showBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$showBag$1.label = 1;
                    obj = bagService.showBag(str, bagRepository$showBag$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$showBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.BagDTO>");
                    }
                    str = (String) bagRepository$showBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$showBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$showBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$showBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$showBag$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(BagDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$showBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$showBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$showBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$showBag$1.I$0 = 0;
                bagRepository$showBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$showBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$showBag$1 = new BagRepository$showBag$1(this, continuation);
        Object obj2 = bagRepository$showBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$showBag$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteProductBag(String str, String str2, Continuation<? super MessageDTO> continuation) {
        BagRepository$deleteProductBag$1 bagRepository$deleteProductBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$deleteProductBag$1) {
            bagRepository$deleteProductBag$1 = (BagRepository$deleteProductBag$1) continuation;
            if ((bagRepository$deleteProductBag$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$deleteProductBag$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$deleteProductBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$deleteProductBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$deleteProductBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$deleteProductBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    bagRepository$deleteProductBag$1.label = 1;
                    obj = bagService.deleteProductBag(str, str2, bagRepository$deleteProductBag$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$deleteProductBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) bagRepository$deleteProductBag$1.L$1;
                    str = (String) bagRepository$deleteProductBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$deleteProductBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$deleteProductBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    bagRepository$deleteProductBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$deleteProductBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$deleteProductBag$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$deleteProductBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$deleteProductBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                bagRepository$deleteProductBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$deleteProductBag$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$deleteProductBag$1.I$0 = 0;
                bagRepository$deleteProductBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$deleteProductBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$deleteProductBag$1 = new BagRepository$deleteProductBag$1(this, continuation);
        Object obj2 = bagRepository$deleteProductBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$deleteProductBag$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteProductBagStore(String str, int i, String str2, Continuation<? super String> continuation) {
        BagRepository$deleteProductBagStore$1 bagRepository$deleteProductBagStore$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$deleteProductBagStore$1) {
            bagRepository$deleteProductBagStore$1 = (BagRepository$deleteProductBagStore$1) continuation;
            if ((bagRepository$deleteProductBagStore$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$deleteProductBagStore$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$deleteProductBagStore$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = bagRepository$deleteProductBagStore$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$deleteProductBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$deleteProductBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    bagRepository$deleteProductBagStore$1.I$0 = i;
                    bagRepository$deleteProductBagStore$1.label = 1;
                    obj = bagService.deleteProductBagStore(str, i, str2, bagRepository$deleteProductBagStore$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = bagRepository$deleteProductBagStore$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = bagRepository$deleteProductBagStore$1.I$1;
                        int i5 = bagRepository$deleteProductBagStore$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    i = bagRepository$deleteProductBagStore$1.I$0;
                    str2 = (String) bagRepository$deleteProductBagStore$1.L$1;
                    str = (String) bagRepository$deleteProductBagStore$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$deleteProductBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$deleteProductBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    bagRepository$deleteProductBagStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$deleteProductBagStore$1.I$0 = i;
                    bagRepository$deleteProductBagStore$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$deleteProductBagStore$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$deleteProductBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$deleteProductBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                bagRepository$deleteProductBagStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$deleteProductBagStore$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$deleteProductBagStore$1.I$0 = i;
                bagRepository$deleteProductBagStore$1.I$1 = 0;
                bagRepository$deleteProductBagStore$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$deleteProductBagStore$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$deleteProductBagStore$1 = new BagRepository$deleteProductBagStore$1(this, continuation);
        Object obj2 = bagRepository$deleteProductBagStore$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = bagRepository$deleteProductBagStore$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emptyBag(String str, Continuation<? super MessageDTO> continuation) {
        BagRepository$emptyBag$1 bagRepository$emptyBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$emptyBag$1) {
            bagRepository$emptyBag$1 = (BagRepository$emptyBag$1) continuation;
            if ((bagRepository$emptyBag$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$emptyBag$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$emptyBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$emptyBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$emptyBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$emptyBag$1.label = 1;
                    obj = bagService.emptyBag(str, bagRepository$emptyBag$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$emptyBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str = (String) bagRepository$emptyBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$emptyBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$emptyBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$emptyBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$emptyBag$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$emptyBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$emptyBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$emptyBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$emptyBag$1.I$0 = 0;
                bagRepository$emptyBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$emptyBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$emptyBag$1 = new BagRepository$emptyBag$1(this, continuation);
        Object obj2 = bagRepository$emptyBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$emptyBag$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emptyBagStore(String str, Continuation<? super String> continuation) {
        BagRepository$emptyBagStore$1 bagRepository$emptyBagStore$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$emptyBagStore$1) {
            bagRepository$emptyBagStore$1 = (BagRepository$emptyBagStore$1) continuation;
            if ((bagRepository$emptyBagStore$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$emptyBagStore$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$emptyBagStore$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$emptyBagStore$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$emptyBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$emptyBagStore$1.label = 1;
                    obj = bagService.emptyBagStore(str, bagRepository$emptyBagStore$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$emptyBagStore$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) bagRepository$emptyBagStore$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$emptyBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$emptyBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$emptyBagStore$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$emptyBagStore$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$emptyBagStore$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$emptyBagStore$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$emptyBagStore$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$emptyBagStore$1.I$0 = 0;
                bagRepository$emptyBagStore$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$emptyBagStore$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$emptyBagStore$1 = new BagRepository$emptyBagStore$1(this, continuation);
        Object obj2 = bagRepository$emptyBagStore$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$emptyBagStore$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object registerSale(SaleDTO saleDTO, Continuation<? super String> continuation) {
        BagRepository$registerSale$1 bagRepository$registerSale$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$registerSale$1) {
            bagRepository$registerSale$1 = (BagRepository$registerSale$1) continuation;
            if ((bagRepository$registerSale$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$registerSale$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$registerSale$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$registerSale$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$registerSale$1.L$0 = SpillingKt.nullOutSpilledVariable(saleDTO);
                    bagRepository$registerSale$1.label = 1;
                    obj = bagService.registerSale(saleDTO, bagRepository$registerSale$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$registerSale$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    saleDTO = (SaleDTO) bagRepository$registerSale$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$registerSale$1.L$0 = SpillingKt.nullOutSpilledVariable(saleDTO);
                    bagRepository$registerSale$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$registerSale$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$registerSale$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$registerSale$1.L$0 = SpillingKt.nullOutSpilledVariable(saleDTO);
                bagRepository$registerSale$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$registerSale$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$registerSale$1.I$0 = 0;
                bagRepository$registerSale$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$registerSale$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$registerSale$1 = new BagRepository$registerSale$1(this, continuation);
        Object obj2 = bagRepository$registerSale$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$registerSale$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLinkMercadoPago(String str, int i, Continuation<? super String> continuation) {
        BagRepository$getLinkMercadoPago$1 bagRepository$getLinkMercadoPago$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getLinkMercadoPago$1) {
            bagRepository$getLinkMercadoPago$1 = (BagRepository$getLinkMercadoPago$1) continuation;
            if ((bagRepository$getLinkMercadoPago$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getLinkMercadoPago$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getLinkMercadoPago$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = bagRepository$getLinkMercadoPago$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getLinkMercadoPago$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkMercadoPago$1.I$0 = i;
                    bagRepository$getLinkMercadoPago$1.label = 1;
                    obj = bagService.getLinkMercadoPago(str, i, bagRepository$getLinkMercadoPago$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = bagRepository$getLinkMercadoPago$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = bagRepository$getLinkMercadoPago$1.I$1;
                        int i5 = bagRepository$getLinkMercadoPago$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    i = bagRepository$getLinkMercadoPago$1.I$0;
                    str = (String) bagRepository$getLinkMercadoPago$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getLinkMercadoPago$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkMercadoPago$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getLinkMercadoPago$1.I$0 = i;
                    bagRepository$getLinkMercadoPago$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getLinkMercadoPago$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getLinkMercadoPago$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getLinkMercadoPago$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkMercadoPago$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkMercadoPago$1.I$0 = i;
                bagRepository$getLinkMercadoPago$1.I$1 = 0;
                bagRepository$getLinkMercadoPago$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getLinkMercadoPago$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getLinkMercadoPago$1 = new BagRepository$getLinkMercadoPago$1(this, continuation);
        Object obj2 = bagRepository$getLinkMercadoPago$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = bagRepository$getLinkMercadoPago$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLinkPayPal(String str, Continuation<? super String> continuation) {
        BagRepository$getLinkPayPal$1 bagRepository$getLinkPayPal$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getLinkPayPal$1) {
            bagRepository$getLinkPayPal$1 = (BagRepository$getLinkPayPal$1) continuation;
            if ((bagRepository$getLinkPayPal$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getLinkPayPal$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getLinkPayPal$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getLinkPayPal$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getLinkPayPal$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkPayPal$1.label = 1;
                    obj = bagService.getLinkPayPal(str, bagRepository$getLinkPayPal$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getLinkPayPal$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) bagRepository$getLinkPayPal$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getLinkPayPal$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkPayPal$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getLinkPayPal$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getLinkPayPal$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getLinkPayPal$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getLinkPayPal$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkPayPal$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkPayPal$1.I$0 = 0;
                bagRepository$getLinkPayPal$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getLinkPayPal$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getLinkPayPal$1 = new BagRepository$getLinkPayPal$1(this, continuation);
        Object obj2 = bagRepository$getLinkPayPal$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getLinkPayPal$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLinkAplazo(String str, boolean z, int i, Continuation<? super String> continuation) {
        BagRepository$getLinkAplazo$1 bagRepository$getLinkAplazo$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getLinkAplazo$1) {
            bagRepository$getLinkAplazo$1 = (BagRepository$getLinkAplazo$1) continuation;
            if ((bagRepository$getLinkAplazo$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getLinkAplazo$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getLinkAplazo$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = bagRepository$getLinkAplazo$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getLinkAplazo$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkAplazo$1.Z$0 = z;
                    bagRepository$getLinkAplazo$1.I$0 = i;
                    bagRepository$getLinkAplazo$1.label = 1;
                    obj = bagService.getLinkAplazo(str, z, i, bagRepository$getLinkAplazo$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = bagRepository$getLinkAplazo$1.I$0;
                            boolean z2 = bagRepository$getLinkAplazo$1.Z$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = bagRepository$getLinkAplazo$1.I$1;
                        int i5 = bagRepository$getLinkAplazo$1.I$0;
                        boolean z3 = bagRepository$getLinkAplazo$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    i = bagRepository$getLinkAplazo$1.I$0;
                    z = bagRepository$getLinkAplazo$1.Z$0;
                    str = (String) bagRepository$getLinkAplazo$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getLinkAplazo$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkAplazo$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getLinkAplazo$1.Z$0 = z;
                    bagRepository$getLinkAplazo$1.I$0 = i;
                    bagRepository$getLinkAplazo$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getLinkAplazo$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getLinkAplazo$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getLinkAplazo$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkAplazo$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkAplazo$1.Z$0 = z;
                bagRepository$getLinkAplazo$1.I$0 = i;
                bagRepository$getLinkAplazo$1.I$1 = 0;
                bagRepository$getLinkAplazo$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getLinkAplazo$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getLinkAplazo$1 = new BagRepository$getLinkAplazo$1(this, continuation);
        Object obj2 = bagRepository$getLinkAplazo$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = bagRepository$getLinkAplazo$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLinkKueski(String str, boolean z, int i, Continuation<? super String> continuation) {
        BagRepository$getLinkKueski$1 bagRepository$getLinkKueski$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getLinkKueski$1) {
            bagRepository$getLinkKueski$1 = (BagRepository$getLinkKueski$1) continuation;
            if ((bagRepository$getLinkKueski$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getLinkKueski$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getLinkKueski$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = bagRepository$getLinkKueski$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getLinkKueski$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkKueski$1.Z$0 = z;
                    bagRepository$getLinkKueski$1.I$0 = i;
                    bagRepository$getLinkKueski$1.label = 1;
                    obj = bagService.getLinkKueski(str, z, i, bagRepository$getLinkKueski$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = bagRepository$getLinkKueski$1.I$0;
                            boolean z2 = bagRepository$getLinkKueski$1.Z$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = bagRepository$getLinkKueski$1.I$1;
                        int i5 = bagRepository$getLinkKueski$1.I$0;
                        boolean z3 = bagRepository$getLinkKueski$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    i = bagRepository$getLinkKueski$1.I$0;
                    z = bagRepository$getLinkKueski$1.Z$0;
                    str = (String) bagRepository$getLinkKueski$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getLinkKueski$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getLinkKueski$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getLinkKueski$1.Z$0 = z;
                    bagRepository$getLinkKueski$1.I$0 = i;
                    bagRepository$getLinkKueski$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getLinkKueski$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getLinkKueski$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getLinkKueski$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkKueski$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkKueski$1.Z$0 = z;
                bagRepository$getLinkKueski$1.I$0 = i;
                bagRepository$getLinkKueski$1.I$1 = 0;
                bagRepository$getLinkKueski$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getLinkKueski$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getLinkKueski$1 = new BagRepository$getLinkKueski$1(this, continuation);
        Object obj2 = bagRepository$getLinkKueski$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = bagRepository$getLinkKueski$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLinkSantander(PaymentSantanderDTO paymentSantanderDTO, Continuation<? super PaymentSantanderResponseDTO> continuation) {
        BagRepository$getLinkSantander$1 bagRepository$getLinkSantander$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getLinkSantander$1) {
            bagRepository$getLinkSantander$1 = (BagRepository$getLinkSantander$1) continuation;
            if ((bagRepository$getLinkSantander$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getLinkSantander$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getLinkSantander$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getLinkSantander$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getLinkSantander$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentSantanderDTO);
                    bagRepository$getLinkSantander$1.label = 1;
                    obj = bagService.getLinkSantander(paymentSantanderDTO, bagRepository$getLinkSantander$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getLinkSantander$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (PaymentSantanderResponseDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderResponseDTO");
                    }
                    paymentSantanderDTO = (PaymentSantanderDTO) bagRepository$getLinkSantander$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getLinkSantander$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentSantanderDTO);
                    bagRepository$getLinkSantander$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getLinkSantander$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getLinkSantander$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PaymentSantanderResponseDTO.class);
                try {
                    kType = Reflection.typeOf(PaymentSantanderResponseDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getLinkSantander$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentSantanderDTO);
                bagRepository$getLinkSantander$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkSantander$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getLinkSantander$1.I$0 = 0;
                bagRepository$getLinkSantander$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getLinkSantander$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getLinkSantander$1 = new BagRepository$getLinkSantander$1(this, continuation);
        Object obj2 = bagRepository$getLinkSantander$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getLinkSantander$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validateStatusOrder(String str, boolean z, boolean z2, Continuation<? super MessageDTO> continuation) {
        BagRepository$validateStatusOrder$1 bagRepository$validateStatusOrder$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$validateStatusOrder$1) {
            bagRepository$validateStatusOrder$1 = (BagRepository$validateStatusOrder$1) continuation;
            if ((bagRepository$validateStatusOrder$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$validateStatusOrder$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$validateStatusOrder$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$validateStatusOrder$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$validateStatusOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$validateStatusOrder$1.Z$0 = z;
                    bagRepository$validateStatusOrder$1.Z$1 = z2;
                    bagRepository$validateStatusOrder$1.label = 1;
                    obj = bagService.validateStatusOrder(str, z, z2, bagRepository$validateStatusOrder$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            boolean z3 = bagRepository$validateStatusOrder$1.Z$1;
                            boolean z4 = bagRepository$validateStatusOrder$1.Z$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$validateStatusOrder$1.I$0;
                        boolean z5 = bagRepository$validateStatusOrder$1.Z$1;
                        boolean z6 = bagRepository$validateStatusOrder$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    z2 = bagRepository$validateStatusOrder$1.Z$1;
                    z = bagRepository$validateStatusOrder$1.Z$0;
                    str = (String) bagRepository$validateStatusOrder$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$validateStatusOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$validateStatusOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$validateStatusOrder$1.Z$0 = z;
                    bagRepository$validateStatusOrder$1.Z$1 = z2;
                    bagRepository$validateStatusOrder$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$validateStatusOrder$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$validateStatusOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$validateStatusOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$validateStatusOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$validateStatusOrder$1.Z$0 = z;
                bagRepository$validateStatusOrder$1.Z$1 = z2;
                bagRepository$validateStatusOrder$1.I$0 = 0;
                bagRepository$validateStatusOrder$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$validateStatusOrder$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$validateStatusOrder$1 = new BagRepository$validateStatusOrder$1(this, continuation);
        Object obj2 = bagRepository$validateStatusOrder$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$validateStatusOrder$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPurchaseHistorial(String str, Continuation<? super List<PurchaseDTO>> continuation) {
        BagRepository$getPurchaseHistorial$1 bagRepository$getPurchaseHistorial$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getPurchaseHistorial$1) {
            bagRepository$getPurchaseHistorial$1 = (BagRepository$getPurchaseHistorial$1) continuation;
            if ((bagRepository$getPurchaseHistorial$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getPurchaseHistorial$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getPurchaseHistorial$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getPurchaseHistorial$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getPurchaseHistorial$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPurchaseHistorial$1.label = 1;
                    obj = bagService.getPurchaseHistorial(str, bagRepository$getPurchaseHistorial$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getPurchaseHistorial$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.PurchaseDTO>");
                    }
                    str = (String) bagRepository$getPurchaseHistorial$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getPurchaseHistorial$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPurchaseHistorial$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getPurchaseHistorial$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getPurchaseHistorial$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PurchaseDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getPurchaseHistorial$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getPurchaseHistorial$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPurchaseHistorial$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPurchaseHistorial$1.I$0 = 0;
                bagRepository$getPurchaseHistorial$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getPurchaseHistorial$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getPurchaseHistorial$1 = new BagRepository$getPurchaseHistorial$1(this, continuation);
        Object obj2 = bagRepository$getPurchaseHistorial$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getPurchaseHistorial$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPurchaseDetail(String str, Continuation<? super List<PurchaseDetailDTO>> continuation) {
        BagRepository$getPurchaseDetail$1 bagRepository$getPurchaseDetail$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getPurchaseDetail$1) {
            bagRepository$getPurchaseDetail$1 = (BagRepository$getPurchaseDetail$1) continuation;
            if ((bagRepository$getPurchaseDetail$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getPurchaseDetail$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getPurchaseDetail$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getPurchaseDetail$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getPurchaseDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPurchaseDetail$1.label = 1;
                    obj = bagService.getPurchaseDetail(str, bagRepository$getPurchaseDetail$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getPurchaseDetail$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.PurchaseDetailDTO>");
                    }
                    str = (String) bagRepository$getPurchaseDetail$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getPurchaseDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getPurchaseDetail$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getPurchaseDetail$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getPurchaseDetail$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PurchaseDetailDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getPurchaseDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getPurchaseDetail$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPurchaseDetail$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getPurchaseDetail$1.I$0 = 0;
                bagRepository$getPurchaseDetail$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getPurchaseDetail$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getPurchaseDetail$1 = new BagRepository$getPurchaseDetail$1(this, continuation);
        Object obj2 = bagRepository$getPurchaseDetail$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getPurchaseDetail$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendEmailEcommers(String str, Continuation<? super String> continuation) {
        BagRepository$sendEmailEcommers$1 bagRepository$sendEmailEcommers$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$sendEmailEcommers$1) {
            bagRepository$sendEmailEcommers$1 = (BagRepository$sendEmailEcommers$1) continuation;
            if ((bagRepository$sendEmailEcommers$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$sendEmailEcommers$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$sendEmailEcommers$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$sendEmailEcommers$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$sendEmailEcommers$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$sendEmailEcommers$1.label = 1;
                    obj = bagService.sendEmailEcommers(str, bagRepository$sendEmailEcommers$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$sendEmailEcommers$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) bagRepository$sendEmailEcommers$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$sendEmailEcommers$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$sendEmailEcommers$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$sendEmailEcommers$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$sendEmailEcommers$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kType = Reflection.typeOf(String.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$sendEmailEcommers$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$sendEmailEcommers$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$sendEmailEcommers$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$sendEmailEcommers$1.I$0 = 0;
                bagRepository$sendEmailEcommers$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$sendEmailEcommers$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$sendEmailEcommers$1 = new BagRepository$sendEmailEcommers$1(this, continuation);
        Object obj2 = bagRepository$sendEmailEcommers$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$sendEmailEcommers$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTotalBag(String str, Continuation<? super Double> continuation) {
        BagRepository$getTotalBag$1 bagRepository$getTotalBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$getTotalBag$1) {
            bagRepository$getTotalBag$1 = (BagRepository$getTotalBag$1) continuation;
            if ((bagRepository$getTotalBag$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$getTotalBag$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$getTotalBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = bagRepository$getTotalBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$getTotalBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getTotalBag$1.label = 1;
                    obj = bagService.getTotalBag(str, bagRepository$getTotalBag$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i2 = bagRepository$getTotalBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (Double) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                    }
                    str = (String) bagRepository$getTotalBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$getTotalBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$getTotalBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$getTotalBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$getTotalBag$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Double.class);
                try {
                    kType = Reflection.typeOf(Double.TYPE);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$getTotalBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$getTotalBag$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getTotalBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$getTotalBag$1.I$0 = 0;
                bagRepository$getTotalBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$getTotalBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$getTotalBag$1 = new BagRepository$getTotalBag$1(this, continuation);
        Object obj2 = bagRepository$getTotalBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = bagRepository$getTotalBag$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateAddress(String str, int i, Continuation<? super MessageDTO> continuation) {
        BagRepository$updateAddress$1 bagRepository$updateAddress$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof BagRepository$updateAddress$1) {
            bagRepository$updateAddress$1 = (BagRepository$updateAddress$1) continuation;
            if ((bagRepository$updateAddress$1.label & Integer.MIN_VALUE) != 0) {
                bagRepository$updateAddress$1.label -= Integer.MIN_VALUE;
                Object obj = bagRepository$updateAddress$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = bagRepository$updateAddress$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    BagService bagService = this.service;
                    bagRepository$updateAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$updateAddress$1.I$0 = i;
                    bagRepository$updateAddress$1.label = 1;
                    obj = bagService.updateAddress(str, i, bagRepository$updateAddress$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = bagRepository$updateAddress$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = bagRepository$updateAddress$1.I$1;
                        int i5 = bagRepository$updateAddress$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    i = bagRepository$updateAddress$1.I$0;
                    str = (String) bagRepository$updateAddress$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    bagRepository$updateAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    bagRepository$updateAddress$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    bagRepository$updateAddress$1.I$0 = i;
                    bagRepository$updateAddress$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, bagRepository$updateAddress$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MessageDTO.class);
                try {
                    kType = Reflection.typeOf(MessageDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                bagRepository$updateAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bagRepository$updateAddress$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$updateAddress$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                bagRepository$updateAddress$1.I$0 = i;
                bagRepository$updateAddress$1.I$1 = 0;
                bagRepository$updateAddress$1.label = 2;
                obj = call.bodyNullable(typeInfo, bagRepository$updateAddress$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        bagRepository$updateAddress$1 = new BagRepository$updateAddress$1(this, continuation);
        Object obj2 = bagRepository$updateAddress$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = bagRepository$updateAddress$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
