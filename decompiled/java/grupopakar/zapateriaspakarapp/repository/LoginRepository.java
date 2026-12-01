package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.NotificationTokenDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.services.AccessService;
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

/* compiled from: LoginRepository.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/LoginRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/AccessService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/AccessService;)V", "login", "Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;", "userRegistrationDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerUser", "setTokenNotification", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "notificationTokenDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginRepository {
    public static final int $stable = 8;
    private final AccessService service;

    public LoginRepository(AccessService service) {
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
    public final Object login(UserRegistrationDTO userRegistrationDTO, Continuation<? super UserDTO> continuation) {
        LoginRepository$login$1 loginRepository$login$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof LoginRepository$login$1) {
            loginRepository$login$1 = (LoginRepository$login$1) continuation;
            if ((loginRepository$login$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$login$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$login$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$login$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccessService accessService = this.service;
                    loginRepository$login$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                    loginRepository$login$1.label = 1;
                    obj = accessService.login(userRegistrationDTO, loginRepository$login$1);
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
                        int i2 = loginRepository$login$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (UserDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.UserDTO");
                    }
                    userRegistrationDTO = (UserRegistrationDTO) loginRepository$login$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    loginRepository$login$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                    loginRepository$login$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    loginRepository$login$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, loginRepository$login$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserDTO.class);
                try {
                    kType = Reflection.typeOf(UserDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                loginRepository$login$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                loginRepository$login$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$login$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$login$1.I$0 = 0;
                loginRepository$login$1.label = 2;
                obj = call.bodyNullable(typeInfo, loginRepository$login$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        loginRepository$login$1 = new LoginRepository$login$1(this, continuation);
        Object obj2 = loginRepository$login$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$login$1.label;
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
    public final Object registerUser(UserRegistrationDTO userRegistrationDTO, Continuation<? super UserDTO> continuation) {
        LoginRepository$registerUser$1 loginRepository$registerUser$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof LoginRepository$registerUser$1) {
            loginRepository$registerUser$1 = (LoginRepository$registerUser$1) continuation;
            if ((loginRepository$registerUser$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$registerUser$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$registerUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$registerUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccessService accessService = this.service;
                    loginRepository$registerUser$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                    loginRepository$registerUser$1.label = 1;
                    obj = accessService.registerUser(userRegistrationDTO, loginRepository$registerUser$1);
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
                        int i2 = loginRepository$registerUser$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (UserDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.UserDTO");
                    }
                    userRegistrationDTO = (UserRegistrationDTO) loginRepository$registerUser$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    loginRepository$registerUser$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                    loginRepository$registerUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    loginRepository$registerUser$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, loginRepository$registerUser$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserDTO.class);
                try {
                    kType = Reflection.typeOf(UserDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                loginRepository$registerUser$1.L$0 = SpillingKt.nullOutSpilledVariable(userRegistrationDTO);
                loginRepository$registerUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$registerUser$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$registerUser$1.I$0 = 0;
                loginRepository$registerUser$1.label = 2;
                obj = call.bodyNullable(typeInfo, loginRepository$registerUser$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        loginRepository$registerUser$1 = new LoginRepository$registerUser$1(this, continuation);
        Object obj2 = loginRepository$registerUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$registerUser$1.label;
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
    public final Object setTokenNotification(NotificationTokenDTO notificationTokenDTO, Continuation<? super MessageDTO> continuation) {
        LoginRepository$setTokenNotification$1 loginRepository$setTokenNotification$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof LoginRepository$setTokenNotification$1) {
            loginRepository$setTokenNotification$1 = (LoginRepository$setTokenNotification$1) continuation;
            if ((loginRepository$setTokenNotification$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$setTokenNotification$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$setTokenNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$setTokenNotification$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccessService accessService = this.service;
                    loginRepository$setTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(notificationTokenDTO);
                    loginRepository$setTokenNotification$1.label = 1;
                    obj = accessService.setTokenNotification(notificationTokenDTO, loginRepository$setTokenNotification$1);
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
                        int i2 = loginRepository$setTokenNotification$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    notificationTokenDTO = (NotificationTokenDTO) loginRepository$setTokenNotification$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    loginRepository$setTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(notificationTokenDTO);
                    loginRepository$setTokenNotification$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    loginRepository$setTokenNotification$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, loginRepository$setTokenNotification$1) == coroutine_suspended) {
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
                loginRepository$setTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(notificationTokenDTO);
                loginRepository$setTokenNotification$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$setTokenNotification$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                loginRepository$setTokenNotification$1.I$0 = 0;
                loginRepository$setTokenNotification$1.label = 2;
                obj = call.bodyNullable(typeInfo, loginRepository$setTokenNotification$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        loginRepository$setTokenNotification$1 = new LoginRepository$setTokenNotification$1(this, continuation);
        Object obj2 = loginRepository$setTokenNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$setTokenNotification$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
