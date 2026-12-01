package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.ClienteNotificacionesDTO;
import com.grupopakar.zapateriaspakarapp.services.NotificationService;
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

/* compiled from: NotificationRepository.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/NotificationRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/NotificationService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/NotificationService;)V", "getListNotificationByUser", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ClienteNotificacionesDTO;", "idUsuario", "", "page", "", "qty", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotificationRepository {
    public static final int $stable = 8;
    private final NotificationService service;

    public NotificationRepository(NotificationService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getListNotificationByUser(String str, int i, int i2, Continuation<? super List<ClienteNotificacionesDTO>> continuation) {
        NotificationRepository$getListNotificationByUser$1 notificationRepository$getListNotificationByUser$1;
        int i3;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof NotificationRepository$getListNotificationByUser$1) {
            notificationRepository$getListNotificationByUser$1 = (NotificationRepository$getListNotificationByUser$1) continuation;
            if ((notificationRepository$getListNotificationByUser$1.label & Integer.MIN_VALUE) != 0) {
                notificationRepository$getListNotificationByUser$1.label -= Integer.MIN_VALUE;
                Object obj = notificationRepository$getListNotificationByUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = notificationRepository$getListNotificationByUser$1.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationService notificationService = this.service;
                    notificationRepository$getListNotificationByUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    notificationRepository$getListNotificationByUser$1.I$0 = i;
                    notificationRepository$getListNotificationByUser$1.I$1 = i2;
                    notificationRepository$getListNotificationByUser$1.label = 1;
                    obj = notificationService.getListNotificationByUser(str, i, i2, notificationRepository$getListNotificationByUser$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i4 = notificationRepository$getListNotificationByUser$1.I$1;
                            int i5 = notificationRepository$getListNotificationByUser$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i6 = notificationRepository$getListNotificationByUser$1.I$2;
                        int i7 = notificationRepository$getListNotificationByUser$1.I$1;
                        int i8 = notificationRepository$getListNotificationByUser$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ClienteNotificacionesDTO>");
                    }
                    i2 = notificationRepository$getListNotificationByUser$1.I$1;
                    i = notificationRepository$getListNotificationByUser$1.I$0;
                    str = (String) notificationRepository$getListNotificationByUser$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    notificationRepository$getListNotificationByUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    notificationRepository$getListNotificationByUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    notificationRepository$getListNotificationByUser$1.I$0 = i;
                    notificationRepository$getListNotificationByUser$1.I$1 = i2;
                    notificationRepository$getListNotificationByUser$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, notificationRepository$getListNotificationByUser$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ClienteNotificacionesDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                notificationRepository$getListNotificationByUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                notificationRepository$getListNotificationByUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                notificationRepository$getListNotificationByUser$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                notificationRepository$getListNotificationByUser$1.I$0 = i;
                notificationRepository$getListNotificationByUser$1.I$1 = i2;
                notificationRepository$getListNotificationByUser$1.I$2 = 0;
                notificationRepository$getListNotificationByUser$1.label = 2;
                obj = call.bodyNullable(typeInfo, notificationRepository$getListNotificationByUser$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        notificationRepository$getListNotificationByUser$1 = new NotificationRepository$getListNotificationByUser$1(this, continuation);
        Object obj2 = notificationRepository$getListNotificationByUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = notificationRepository$getListNotificationByUser$1.label;
        if (i3 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
