package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseGeneralDTO;
import com.grupopakar.zapateriaspakarapp.services.PurchaseRegistrationService;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.reflect.TypeInfo;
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

/* compiled from: PurchaseRegistrationRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/PurchaseRegistrationRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/PurchaseRegistrationService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/PurchaseRegistrationService;)V", "recoveryPurchaseData", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseGeneralDTO;", "idOrder", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAppreciation", "valoration", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchaseRegistrationRepository {
    public static final int $stable = 8;
    private PurchaseRegistrationService service;

    public PurchaseRegistrationRepository(PurchaseRegistrationService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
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
    public final Object recoveryPurchaseData(String str, Continuation<? super PurchaseGeneralDTO> continuation) {
        PurchaseRegistrationRepository$recoveryPurchaseData$1 purchaseRegistrationRepository$recoveryPurchaseData$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof PurchaseRegistrationRepository$recoveryPurchaseData$1) {
            purchaseRegistrationRepository$recoveryPurchaseData$1 = (PurchaseRegistrationRepository$recoveryPurchaseData$1) continuation;
            if ((purchaseRegistrationRepository$recoveryPurchaseData$1.label & Integer.MIN_VALUE) != 0) {
                purchaseRegistrationRepository$recoveryPurchaseData$1.label -= Integer.MIN_VALUE;
                Object obj = purchaseRegistrationRepository$recoveryPurchaseData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = purchaseRegistrationRepository$recoveryPurchaseData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PurchaseRegistrationService purchaseRegistrationService = this.service;
                    purchaseRegistrationRepository$recoveryPurchaseData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    purchaseRegistrationRepository$recoveryPurchaseData$1.label = 1;
                    obj = purchaseRegistrationService.recoveryPurchaseData(str, purchaseRegistrationRepository$recoveryPurchaseData$1);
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
                        int i2 = purchaseRegistrationRepository$recoveryPurchaseData$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (PurchaseGeneralDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.PurchaseGeneralDTO");
                    }
                    str = (String) purchaseRegistrationRepository$recoveryPurchaseData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    purchaseRegistrationRepository$recoveryPurchaseData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    purchaseRegistrationRepository$recoveryPurchaseData$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    purchaseRegistrationRepository$recoveryPurchaseData$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, purchaseRegistrationRepository$recoveryPurchaseData$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PurchaseGeneralDTO.class);
                try {
                    kType = Reflection.typeOf(PurchaseGeneralDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                purchaseRegistrationRepository$recoveryPurchaseData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                purchaseRegistrationRepository$recoveryPurchaseData$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                purchaseRegistrationRepository$recoveryPurchaseData$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                purchaseRegistrationRepository$recoveryPurchaseData$1.I$0 = 0;
                purchaseRegistrationRepository$recoveryPurchaseData$1.label = 2;
                obj = call.bodyNullable(typeInfo, purchaseRegistrationRepository$recoveryPurchaseData$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        purchaseRegistrationRepository$recoveryPurchaseData$1 = new PurchaseRegistrationRepository$recoveryPurchaseData$1(this, continuation);
        Object obj2 = purchaseRegistrationRepository$recoveryPurchaseData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = purchaseRegistrationRepository$recoveryPurchaseData$1.label;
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
    public final Object addAppreciation(String str, int i, Continuation<? super String> continuation) {
        PurchaseRegistrationRepository$addAppreciation$1 purchaseRegistrationRepository$addAppreciation$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof PurchaseRegistrationRepository$addAppreciation$1) {
            purchaseRegistrationRepository$addAppreciation$1 = (PurchaseRegistrationRepository$addAppreciation$1) continuation;
            if ((purchaseRegistrationRepository$addAppreciation$1.label & Integer.MIN_VALUE) != 0) {
                purchaseRegistrationRepository$addAppreciation$1.label -= Integer.MIN_VALUE;
                Object obj = purchaseRegistrationRepository$addAppreciation$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = purchaseRegistrationRepository$addAppreciation$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    PurchaseRegistrationService purchaseRegistrationService = this.service;
                    purchaseRegistrationRepository$addAppreciation$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    purchaseRegistrationRepository$addAppreciation$1.I$0 = i;
                    purchaseRegistrationRepository$addAppreciation$1.label = 1;
                    obj = purchaseRegistrationService.addAppreciation(str, i, purchaseRegistrationRepository$addAppreciation$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = purchaseRegistrationRepository$addAppreciation$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = purchaseRegistrationRepository$addAppreciation$1.I$1;
                        int i5 = purchaseRegistrationRepository$addAppreciation$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    i = purchaseRegistrationRepository$addAppreciation$1.I$0;
                    str = (String) purchaseRegistrationRepository$addAppreciation$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    purchaseRegistrationRepository$addAppreciation$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    purchaseRegistrationRepository$addAppreciation$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    purchaseRegistrationRepository$addAppreciation$1.I$0 = i;
                    purchaseRegistrationRepository$addAppreciation$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, purchaseRegistrationRepository$addAppreciation$1) == coroutine_suspended) {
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
                purchaseRegistrationRepository$addAppreciation$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                purchaseRegistrationRepository$addAppreciation$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                purchaseRegistrationRepository$addAppreciation$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                purchaseRegistrationRepository$addAppreciation$1.I$0 = i;
                purchaseRegistrationRepository$addAppreciation$1.I$1 = 0;
                purchaseRegistrationRepository$addAppreciation$1.label = 2;
                obj = call.bodyNullable(typeInfo, purchaseRegistrationRepository$addAppreciation$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        purchaseRegistrationRepository$addAppreciation$1 = new PurchaseRegistrationRepository$addAppreciation$1(this, continuation);
        Object obj2 = purchaseRegistrationRepository$addAppreciation$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = purchaseRegistrationRepository$addAppreciation$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
