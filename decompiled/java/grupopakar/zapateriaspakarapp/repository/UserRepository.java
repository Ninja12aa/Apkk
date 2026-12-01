package com.grupopakar.zapateriaspakarapp.repository;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO;
import com.grupopakar.zapateriaspakarapp.dto.InvoiceDTO;
import com.grupopakar.zapateriaspakarapp.dto.LoyaltyClientDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.TransactionDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserValidateMember;
import com.grupopakar.zapateriaspakarapp.services.UserService;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;

/* compiled from: UserRepository.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ&\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001a2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010)\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u001e\u0010+\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u0016\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ&\u0010.\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJD\u00100\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\t2\f\u00105\u001a\b\u0012\u0004\u0012\u00020(0\u001aH\u0086@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u000209H\u0086@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0018\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ,\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010CJ\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u001a2\u0006\u0010F\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010G\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u001e\u0010I\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010J\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u001e\u0010K\u001a\u00020L2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010M\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u001e\u0010N\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010&J\u0016\u0010O\u001a\u00020\t2\u0006\u0010P\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/UserRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/UserService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/UserService;)V", "validateMember", "Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;", "idUser", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delUser", "changeUserPass", "passOld", "passNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addUserGeneral", "userGeneralDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserGeneral", "addAddress", "addressDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddresses", "", "delAddress", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "idAddress", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delFavorite", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "replicaFavorites", "token", "replicaBag", "recoverPassword", "email", "validateRecoveryPass", HintConstants.AUTOFILL_HINT_PASSWORD, "sendEmailDev", "idOrder", "contact", "nProducts", "motivo", "products", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmailInvoice", "invoiceDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inputText", "input", "getLoyaltyClient", "Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;", "getHistoryPoints", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "page", "qty", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getColony", "Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO;", "cp", "setColorFavorite", "color", "activeScheme", HintConstants.AUTOFILL_HINT_PHONE, "linkTicketLoyalty", "Lcom/grupopakar/zapateriaspakarapp/dto/TransactionDTO;", "ticket", "saveCP", "getBases", "propiedad", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserRepository {
    public static final int $stable = 8;
    private UserService service;

    public UserRepository(UserService service) {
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
    public final Object validateMember(String str, Continuation<? super UserValidateMember> continuation) {
        UserRepository$validateMember$1 userRepository$validateMember$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$validateMember$1) {
            userRepository$validateMember$1 = (UserRepository$validateMember$1) continuation;
            if ((userRepository$validateMember$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$validateMember$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$validateMember$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$validateMember$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$validateMember$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$validateMember$1.label = 1;
                    obj = userService.validateMember(str, userRepository$validateMember$1);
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
                        int i2 = userRepository$validateMember$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (UserValidateMember) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.UserValidateMember");
                    }
                    str = (String) userRepository$validateMember$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$validateMember$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$validateMember$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$validateMember$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$validateMember$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserValidateMember.class);
                try {
                    kType = Reflection.typeOf(UserValidateMember.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$validateMember$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$validateMember$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$validateMember$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$validateMember$1.I$0 = 0;
                userRepository$validateMember$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$validateMember$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$validateMember$1 = new UserRepository$validateMember$1(this, continuation);
        Object obj2 = userRepository$validateMember$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$validateMember$1.label;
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
    public final Object delUser(String str, Continuation<? super String> continuation) {
        UserRepository$delUser$1 userRepository$delUser$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$delUser$1) {
            userRepository$delUser$1 = (UserRepository$delUser$1) continuation;
            if ((userRepository$delUser$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$delUser$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$delUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$delUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$delUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$delUser$1.label = 1;
                    obj = userService.delUser(str, userRepository$delUser$1);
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
                        int i2 = userRepository$delUser$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) userRepository$delUser$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$delUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$delUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$delUser$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$delUser$1) == coroutine_suspended) {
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
                userRepository$delUser$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$delUser$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delUser$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delUser$1.I$0 = 0;
                userRepository$delUser$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$delUser$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$delUser$1 = new UserRepository$delUser$1(this, continuation);
        Object obj2 = userRepository$delUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$delUser$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object changeUserPass(String str, String str2, String str3, Continuation<? super String> continuation) {
        UserRepository$changeUserPass$1 userRepository$changeUserPass$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$changeUserPass$1) {
            userRepository$changeUserPass$1 = (UserRepository$changeUserPass$1) continuation;
            if ((userRepository$changeUserPass$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$changeUserPass$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$changeUserPass$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$changeUserPass$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$changeUserPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$changeUserPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$changeUserPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    userRepository$changeUserPass$1.label = 1;
                    obj = userService.changeUserPassword(str, str2, str3, userRepository$changeUserPass$1);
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
                        int i2 = userRepository$changeUserPass$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str3 = (String) userRepository$changeUserPass$1.L$2;
                    str2 = (String) userRepository$changeUserPass$1.L$1;
                    str = (String) userRepository$changeUserPass$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$changeUserPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$changeUserPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$changeUserPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    userRepository$changeUserPass$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$changeUserPass$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$changeUserPass$1) == coroutine_suspended) {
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
                userRepository$changeUserPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$changeUserPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$changeUserPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                userRepository$changeUserPass$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$changeUserPass$1.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$changeUserPass$1.I$0 = 0;
                userRepository$changeUserPass$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$changeUserPass$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$changeUserPass$1 = new UserRepository$changeUserPass$1(this, continuation);
        Object obj2 = userRepository$changeUserPass$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$changeUserPass$1.label;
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
    public final Object addUserGeneral(UserGeneralDTO userGeneralDTO, Continuation<? super String> continuation) {
        UserRepository$addUserGeneral$1 userRepository$addUserGeneral$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$addUserGeneral$1) {
            userRepository$addUserGeneral$1 = (UserRepository$addUserGeneral$1) continuation;
            if ((userRepository$addUserGeneral$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$addUserGeneral$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$addUserGeneral$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$addUserGeneral$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$addUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(userGeneralDTO);
                    userRepository$addUserGeneral$1.label = 1;
                    obj = userService.addUserGeneral(userGeneralDTO, userRepository$addUserGeneral$1);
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
                        int i2 = userRepository$addUserGeneral$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    userGeneralDTO = (UserGeneralDTO) userRepository$addUserGeneral$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$addUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(userGeneralDTO);
                    userRepository$addUserGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$addUserGeneral$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$addUserGeneral$1) == coroutine_suspended) {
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
                userRepository$addUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(userGeneralDTO);
                userRepository$addUserGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addUserGeneral$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addUserGeneral$1.I$0 = 0;
                userRepository$addUserGeneral$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$addUserGeneral$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$addUserGeneral$1 = new UserRepository$addUserGeneral$1(this, continuation);
        Object obj2 = userRepository$addUserGeneral$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$addUserGeneral$1.label;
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
    public final Object getUserGeneral(String str, Continuation<? super UserGeneralDTO> continuation) {
        UserRepository$getUserGeneral$1 userRepository$getUserGeneral$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getUserGeneral$1) {
            userRepository$getUserGeneral$1 = (UserRepository$getUserGeneral$1) continuation;
            if ((userRepository$getUserGeneral$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getUserGeneral$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getUserGeneral$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getUserGeneral$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getUserGeneral$1.label = 1;
                    obj = userService.getUserGeneral(str, userRepository$getUserGeneral$1);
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
                        int i2 = userRepository$getUserGeneral$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (UserGeneralDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO");
                    }
                    str = (String) userRepository$getUserGeneral$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getUserGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getUserGeneral$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getUserGeneral$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserGeneralDTO.class);
                try {
                    kType = Reflection.typeOf(UserGeneralDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$getUserGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getUserGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getUserGeneral$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getUserGeneral$1.I$0 = 0;
                userRepository$getUserGeneral$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getUserGeneral$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getUserGeneral$1 = new UserRepository$getUserGeneral$1(this, continuation);
        Object obj2 = userRepository$getUserGeneral$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getUserGeneral$1.label;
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
    public final Object addAddress(UserAddressDTO userAddressDTO, Continuation<? super String> continuation) {
        UserRepository$addAddress$1 userRepository$addAddress$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$addAddress$1) {
            userRepository$addAddress$1 = (UserRepository$addAddress$1) continuation;
            if ((userRepository$addAddress$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$addAddress$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$addAddress$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$addAddress$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$addAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(userAddressDTO);
                    userRepository$addAddress$1.label = 1;
                    obj = userService.addAddress(userAddressDTO, userRepository$addAddress$1);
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
                        int i2 = userRepository$addAddress$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    userAddressDTO = (UserAddressDTO) userRepository$addAddress$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$addAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(userAddressDTO);
                    userRepository$addAddress$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$addAddress$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$addAddress$1) == coroutine_suspended) {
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
                userRepository$addAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(userAddressDTO);
                userRepository$addAddress$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addAddress$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addAddress$1.I$0 = 0;
                userRepository$addAddress$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$addAddress$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$addAddress$1 = new UserRepository$addAddress$1(this, continuation);
        Object obj2 = userRepository$addAddress$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$addAddress$1.label;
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
    public final Object getAddresses(String str, Continuation<? super List<UserAddressDTO>> continuation) {
        UserRepository$getAddresses$1 userRepository$getAddresses$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getAddresses$1) {
            userRepository$getAddresses$1 = (UserRepository$getAddresses$1) continuation;
            if ((userRepository$getAddresses$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getAddresses$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getAddresses$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getAddresses$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getAddresses$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getAddresses$1.label = 1;
                    obj = userService.getAddresses(str, userRepository$getAddresses$1);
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
                        int i2 = userRepository$getAddresses$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO>");
                    }
                    str = (String) userRepository$getAddresses$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getAddresses$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getAddresses$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getAddresses$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getAddresses$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(UserAddressDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$getAddresses$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getAddresses$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getAddresses$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getAddresses$1.I$0 = 0;
                userRepository$getAddresses$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getAddresses$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getAddresses$1 = new UserRepository$getAddresses$1(this, continuation);
        Object obj2 = userRepository$getAddresses$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getAddresses$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object delAddress(int i, Continuation<? super MessageDTO> continuation) {
        UserRepository$delAddress$1 userRepository$delAddress$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$delAddress$1) {
            userRepository$delAddress$1 = (UserRepository$delAddress$1) continuation;
            if ((userRepository$delAddress$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$delAddress$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$delAddress$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = userRepository$delAddress$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$delAddress$1.I$0 = i;
                    userRepository$delAddress$1.label = 1;
                    obj = userService.delAddress(i, userRepository$delAddress$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = userRepository$delAddress$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = userRepository$delAddress$1.I$1;
                        int i5 = userRepository$delAddress$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    i = userRepository$delAddress$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$delAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$delAddress$1.I$0 = i;
                    userRepository$delAddress$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$delAddress$1) == coroutine_suspended) {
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
                userRepository$delAddress$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delAddress$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delAddress$1.I$0 = i;
                userRepository$delAddress$1.I$1 = 0;
                userRepository$delAddress$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$delAddress$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$delAddress$1 = new UserRepository$delAddress$1(this, continuation);
        Object obj2 = userRepository$delAddress$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = userRepository$delAddress$1.label;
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
    public final Object addFavorite(FavoriteDTO favoriteDTO, Continuation<? super MessageDTO> continuation) {
        UserRepository$addFavorite$1 userRepository$addFavorite$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$addFavorite$1) {
            userRepository$addFavorite$1 = (UserRepository$addFavorite$1) continuation;
            if ((userRepository$addFavorite$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$addFavorite$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$addFavorite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$addFavorite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    userRepository$addFavorite$1.label = 1;
                    obj = userService.addFavorite(favoriteDTO, userRepository$addFavorite$1);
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
                        int i2 = userRepository$addFavorite$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    favoriteDTO = (FavoriteDTO) userRepository$addFavorite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    userRepository$addFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$addFavorite$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$addFavorite$1) == coroutine_suspended) {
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
                userRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                userRepository$addFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$addFavorite$1.I$0 = 0;
                userRepository$addFavorite$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$addFavorite$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$addFavorite$1 = new UserRepository$addFavorite$1(this, continuation);
        Object obj2 = userRepository$addFavorite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$addFavorite$1.label;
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
    public final Object delFavorite(String str, String str2, Continuation<? super MessageDTO> continuation) {
        UserRepository$delFavorite$1 userRepository$delFavorite$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$delFavorite$1) {
            userRepository$delFavorite$1 = (UserRepository$delFavorite$1) continuation;
            if ((userRepository$delFavorite$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$delFavorite$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$delFavorite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$delFavorite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$delFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$delFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$delFavorite$1.label = 1;
                    obj = userService.delFavorite(str, str2, userRepository$delFavorite$1);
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
                        int i2 = userRepository$delFavorite$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) userRepository$delFavorite$1.L$1;
                    str = (String) userRepository$delFavorite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$delFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$delFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$delFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$delFavorite$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$delFavorite$1) == coroutine_suspended) {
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
                userRepository$delFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$delFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$delFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delFavorite$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$delFavorite$1.I$0 = 0;
                userRepository$delFavorite$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$delFavorite$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$delFavorite$1 = new UserRepository$delFavorite$1(this, continuation);
        Object obj2 = userRepository$delFavorite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$delFavorite$1.label;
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
    public final Object getFavorites(String str, Continuation<? super List<ProductDTO>> continuation) {
        UserRepository$getFavorites$1 userRepository$getFavorites$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getFavorites$1) {
            userRepository$getFavorites$1 = (UserRepository$getFavorites$1) continuation;
            if ((userRepository$getFavorites$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getFavorites$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getFavorites$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getFavorites$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getFavorites$1.label = 1;
                    obj = userService.getFavorites(str, userRepository$getFavorites$1);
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
                        int i2 = userRepository$getFavorites$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    str = (String) userRepository$getFavorites$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getFavorites$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getFavorites$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ProductDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$getFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getFavorites$1.I$0 = 0;
                userRepository$getFavorites$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getFavorites$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getFavorites$1 = new UserRepository$getFavorites$1(this, continuation);
        Object obj2 = userRepository$getFavorites$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getFavorites$1.label;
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
    public final Object replicaFavorites(String str, String str2, Continuation<? super String> continuation) {
        UserRepository$replicaFavorites$1 userRepository$replicaFavorites$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$replicaFavorites$1) {
            userRepository$replicaFavorites$1 = (UserRepository$replicaFavorites$1) continuation;
            if ((userRepository$replicaFavorites$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$replicaFavorites$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$replicaFavorites$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$replicaFavorites$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$replicaFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$replicaFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$replicaFavorites$1.label = 1;
                    obj = userService.replicaFavorites(str, str2, userRepository$replicaFavorites$1);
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
                        int i2 = userRepository$replicaFavorites$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str2 = (String) userRepository$replicaFavorites$1.L$1;
                    str = (String) userRepository$replicaFavorites$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$replicaFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$replicaFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$replicaFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$replicaFavorites$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$replicaFavorites$1) == coroutine_suspended) {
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
                userRepository$replicaFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$replicaFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$replicaFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$replicaFavorites$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$replicaFavorites$1.I$0 = 0;
                userRepository$replicaFavorites$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$replicaFavorites$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$replicaFavorites$1 = new UserRepository$replicaFavorites$1(this, continuation);
        Object obj2 = userRepository$replicaFavorites$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$replicaFavorites$1.label;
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
    public final Object replicaBag(String str, String str2, Continuation<? super String> continuation) {
        UserRepository$replicaBag$1 userRepository$replicaBag$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$replicaBag$1) {
            userRepository$replicaBag$1 = (UserRepository$replicaBag$1) continuation;
            if ((userRepository$replicaBag$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$replicaBag$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$replicaBag$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$replicaBag$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$replicaBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$replicaBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$replicaBag$1.label = 1;
                    obj = userService.replicaBag(str, str2, userRepository$replicaBag$1);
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
                        int i2 = userRepository$replicaBag$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str2 = (String) userRepository$replicaBag$1.L$1;
                    str = (String) userRepository$replicaBag$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$replicaBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$replicaBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$replicaBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$replicaBag$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$replicaBag$1) == coroutine_suspended) {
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
                userRepository$replicaBag$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$replicaBag$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$replicaBag$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$replicaBag$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$replicaBag$1.I$0 = 0;
                userRepository$replicaBag$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$replicaBag$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$replicaBag$1 = new UserRepository$replicaBag$1(this, continuation);
        Object obj2 = userRepository$replicaBag$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$replicaBag$1.label;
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
    public final Object recoverPassword(String str, Continuation<? super MessageDTO> continuation) {
        UserRepository$recoverPassword$1 userRepository$recoverPassword$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$recoverPassword$1) {
            userRepository$recoverPassword$1 = (UserRepository$recoverPassword$1) continuation;
            if ((userRepository$recoverPassword$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$recoverPassword$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$recoverPassword$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$recoverPassword$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$recoverPassword$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$recoverPassword$1.label = 1;
                    obj = userService.recoverPassword(str, userRepository$recoverPassword$1);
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
                        int i2 = userRepository$recoverPassword$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str = (String) userRepository$recoverPassword$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$recoverPassword$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$recoverPassword$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$recoverPassword$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$recoverPassword$1) == coroutine_suspended) {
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
                userRepository$recoverPassword$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$recoverPassword$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$recoverPassword$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$recoverPassword$1.I$0 = 0;
                userRepository$recoverPassword$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$recoverPassword$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$recoverPassword$1 = new UserRepository$recoverPassword$1(this, continuation);
        Object obj2 = userRepository$recoverPassword$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$recoverPassword$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validateRecoveryPass(String str, String str2, String str3, Continuation<? super MessageDTO> continuation) {
        UserRepository$validateRecoveryPass$1 userRepository$validateRecoveryPass$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$validateRecoveryPass$1) {
            userRepository$validateRecoveryPass$1 = (UserRepository$validateRecoveryPass$1) continuation;
            if ((userRepository$validateRecoveryPass$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$validateRecoveryPass$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$validateRecoveryPass$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$validateRecoveryPass$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$validateRecoveryPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$validateRecoveryPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$validateRecoveryPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    userRepository$validateRecoveryPass$1.label = 1;
                    obj = userService.validateRecoveryPass(str, str2, str3, userRepository$validateRecoveryPass$1);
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
                        int i2 = userRepository$validateRecoveryPass$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str3 = (String) userRepository$validateRecoveryPass$1.L$2;
                    str2 = (String) userRepository$validateRecoveryPass$1.L$1;
                    str = (String) userRepository$validateRecoveryPass$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$validateRecoveryPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$validateRecoveryPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$validateRecoveryPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    userRepository$validateRecoveryPass$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$validateRecoveryPass$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$validateRecoveryPass$1) == coroutine_suspended) {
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
                userRepository$validateRecoveryPass$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$validateRecoveryPass$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$validateRecoveryPass$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                userRepository$validateRecoveryPass$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$validateRecoveryPass$1.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$validateRecoveryPass$1.I$0 = 0;
                userRepository$validateRecoveryPass$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$validateRecoveryPass$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$validateRecoveryPass$1 = new UserRepository$validateRecoveryPass$1(this, continuation);
        Object obj2 = userRepository$validateRecoveryPass$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$validateRecoveryPass$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendEmailDev(String str, String str2, String str3, int i, String str4, List<ProductDTO> list, Continuation<? super MessageDTO> continuation) {
        UserRepository$sendEmailDev$1 userRepository$sendEmailDev$1;
        int i2;
        int i3;
        Object sendEmailDev;
        String str5;
        String str6;
        String str7;
        String str8;
        List<ProductDTO> list2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$sendEmailDev$1) {
            userRepository$sendEmailDev$1 = (UserRepository$sendEmailDev$1) continuation;
            if ((userRepository$sendEmailDev$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$sendEmailDev$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$sendEmailDev$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = userRepository$sendEmailDev$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$sendEmailDev$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$sendEmailDev$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$sendEmailDev$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    userRepository$sendEmailDev$1.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    userRepository$sendEmailDev$1.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    i3 = i;
                    userRepository$sendEmailDev$1.I$0 = i3;
                    userRepository$sendEmailDev$1.label = 1;
                    sendEmailDev = userService.sendEmailDev(str, str2, str3, i, str4, list, userRepository$sendEmailDev$1);
                    if (sendEmailDev == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str;
                    str6 = str2;
                    str7 = str3;
                    str8 = str4;
                    list2 = list;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i4 = userRepository$sendEmailDev$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i5 = userRepository$sendEmailDev$1.I$1;
                        int i6 = userRepository$sendEmailDev$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    int i7 = userRepository$sendEmailDev$1.I$0;
                    list2 = (List) userRepository$sendEmailDev$1.L$4;
                    str8 = (String) userRepository$sendEmailDev$1.L$3;
                    str7 = (String) userRepository$sendEmailDev$1.L$2;
                    str6 = (String) userRepository$sendEmailDev$1.L$1;
                    str5 = (String) userRepository$sendEmailDev$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    sendEmailDev = obj;
                    i3 = i7;
                }
                httpResponse = (HttpResponse) sendEmailDev;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$sendEmailDev$1.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    userRepository$sendEmailDev$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    userRepository$sendEmailDev$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                    userRepository$sendEmailDev$1.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                    userRepository$sendEmailDev$1.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                    userRepository$sendEmailDev$1.L$5 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$sendEmailDev$1.I$0 = i3;
                    userRepository$sendEmailDev$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$sendEmailDev$1) == coroutine_suspended) {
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
                userRepository$sendEmailDev$1.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                userRepository$sendEmailDev$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                userRepository$sendEmailDev$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                userRepository$sendEmailDev$1.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                userRepository$sendEmailDev$1.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                userRepository$sendEmailDev$1.L$5 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$sendEmailDev$1.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$sendEmailDev$1.I$0 = i3;
                userRepository$sendEmailDev$1.I$1 = 0;
                userRepository$sendEmailDev$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$sendEmailDev$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$sendEmailDev$1 = new UserRepository$sendEmailDev$1(this, continuation);
        Object obj2 = userRepository$sendEmailDev$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = userRepository$sendEmailDev$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) sendEmailDev;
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
    public final Object sendEmailInvoice(InvoiceDTO invoiceDTO, Continuation<? super MessageDTO> continuation) {
        UserRepository$sendEmailInvoice$1 userRepository$sendEmailInvoice$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$sendEmailInvoice$1) {
            userRepository$sendEmailInvoice$1 = (UserRepository$sendEmailInvoice$1) continuation;
            if ((userRepository$sendEmailInvoice$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$sendEmailInvoice$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$sendEmailInvoice$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$sendEmailInvoice$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$sendEmailInvoice$1.L$0 = SpillingKt.nullOutSpilledVariable(invoiceDTO);
                    userRepository$sendEmailInvoice$1.label = 1;
                    obj = userService.sendEmailInvoice(invoiceDTO, userRepository$sendEmailInvoice$1);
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
                        int i2 = userRepository$sendEmailInvoice$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    invoiceDTO = (InvoiceDTO) userRepository$sendEmailInvoice$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$sendEmailInvoice$1.L$0 = SpillingKt.nullOutSpilledVariable(invoiceDTO);
                    userRepository$sendEmailInvoice$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$sendEmailInvoice$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$sendEmailInvoice$1) == coroutine_suspended) {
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
                userRepository$sendEmailInvoice$1.L$0 = SpillingKt.nullOutSpilledVariable(invoiceDTO);
                userRepository$sendEmailInvoice$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$sendEmailInvoice$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$sendEmailInvoice$1.I$0 = 0;
                userRepository$sendEmailInvoice$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$sendEmailInvoice$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$sendEmailInvoice$1 = new UserRepository$sendEmailInvoice$1(this, continuation);
        Object obj2 = userRepository$sendEmailInvoice$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$sendEmailInvoice$1.label;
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
    public final Object inputText(String str, Continuation<? super String> continuation) {
        UserRepository$inputText$1 userRepository$inputText$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$inputText$1) {
            userRepository$inputText$1 = (UserRepository$inputText$1) continuation;
            if ((userRepository$inputText$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$inputText$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$inputText$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$inputText$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$inputText$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$inputText$1.label = 1;
                    obj = userService.inputText(str, userRepository$inputText$1);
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
                        int i2 = userRepository$inputText$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) userRepository$inputText$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$inputText$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$inputText$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$inputText$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$inputText$1) == coroutine_suspended) {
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
                userRepository$inputText$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$inputText$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$inputText$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$inputText$1.I$0 = 0;
                userRepository$inputText$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$inputText$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$inputText$1 = new UserRepository$inputText$1(this, continuation);
        Object obj2 = userRepository$inputText$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$inputText$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getLoyaltyClient(String str, Continuation<? super LoyaltyClientDTO> continuation) {
        UserRepository$getLoyaltyClient$1 userRepository$getLoyaltyClient$1;
        int i;
        HttpResponse httpResponse;
        String str2;
        if (continuation instanceof UserRepository$getLoyaltyClient$1) {
            userRepository$getLoyaltyClient$1 = (UserRepository$getLoyaltyClient$1) continuation;
            if ((userRepository$getLoyaltyClient$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getLoyaltyClient$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getLoyaltyClient$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getLoyaltyClient$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getLoyaltyClient$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getLoyaltyClient$1.label = 1;
                    obj = userService.getLoyaltyClient(str, userRepository$getLoyaltyClient$1);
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
                        ResultKt.throwOnFailure(obj);
                        str2 = (String) obj;
                        if (!StringsKt.isBlank(str2)) {
                            return null;
                        }
                        Json.Companion companion = Json.INSTANCE;
                        companion.getSerializersModule();
                        return companion.decodeFromString(LoyaltyClientDTO.INSTANCE.serializer(), str2);
                    }
                    str = (String) userRepository$getLoyaltyClient$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (!Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    userRepository$getLoyaltyClient$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getLoyaltyClient$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getLoyaltyClient$1.label = 2;
                    obj = HttpResponseKt.bodyAsText$default(httpResponse, null, userRepository$getLoyaltyClient$1, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = (String) obj;
                    if (!StringsKt.isBlank(str2)) {
                    }
                } else {
                    Util util = Util.INSTANCE;
                    userRepository$getLoyaltyClient$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getLoyaltyClient$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getLoyaltyClient$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getLoyaltyClient$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
            }
        }
        userRepository$getLoyaltyClient$1 = new UserRepository$getLoyaltyClient$1(this, continuation);
        Object obj2 = userRepository$getLoyaltyClient$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getLoyaltyClient$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (!Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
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
    public final Object getHistoryPoints(String str, int i, int i2, Continuation<? super List<PointsHistoryDTO>> continuation) {
        UserRepository$getHistoryPoints$1 userRepository$getHistoryPoints$1;
        int i3;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getHistoryPoints$1) {
            userRepository$getHistoryPoints$1 = (UserRepository$getHistoryPoints$1) continuation;
            if ((userRepository$getHistoryPoints$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getHistoryPoints$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getHistoryPoints$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = userRepository$getHistoryPoints$1.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getHistoryPoints$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getHistoryPoints$1.I$0 = i;
                    userRepository$getHistoryPoints$1.I$1 = i2;
                    userRepository$getHistoryPoints$1.label = 1;
                    obj = userService.getHistoryPoints(str, i, i2, userRepository$getHistoryPoints$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i4 = userRepository$getHistoryPoints$1.I$1;
                            int i5 = userRepository$getHistoryPoints$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i6 = userRepository$getHistoryPoints$1.I$2;
                        int i7 = userRepository$getHistoryPoints$1.I$1;
                        int i8 = userRepository$getHistoryPoints$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO>");
                    }
                    i2 = userRepository$getHistoryPoints$1.I$1;
                    i = userRepository$getHistoryPoints$1.I$0;
                    str = (String) userRepository$getHistoryPoints$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getHistoryPoints$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getHistoryPoints$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getHistoryPoints$1.I$0 = i;
                    userRepository$getHistoryPoints$1.I$1 = i2;
                    userRepository$getHistoryPoints$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getHistoryPoints$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PointsHistoryDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$getHistoryPoints$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getHistoryPoints$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getHistoryPoints$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getHistoryPoints$1.I$0 = i;
                userRepository$getHistoryPoints$1.I$1 = i2;
                userRepository$getHistoryPoints$1.I$2 = 0;
                userRepository$getHistoryPoints$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getHistoryPoints$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getHistoryPoints$1 = new UserRepository$getHistoryPoints$1(this, continuation);
        Object obj2 = userRepository$getHistoryPoints$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = userRepository$getHistoryPoints$1.label;
        if (i3 != 0) {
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
    public final Object getColony(String str, Continuation<? super List<GeneralCPDTO>> continuation) {
        UserRepository$getColony$1 userRepository$getColony$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getColony$1) {
            userRepository$getColony$1 = (UserRepository$getColony$1) continuation;
            if ((userRepository$getColony$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getColony$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getColony$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getColony$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getColony$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getColony$1.label = 1;
                    obj = userService.getColony(str, userRepository$getColony$1);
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
                        int i2 = userRepository$getColony$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO>");
                    }
                    str = (String) userRepository$getColony$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getColony$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getColony$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getColony$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getColony$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(GeneralCPDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$getColony$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getColony$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getColony$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getColony$1.I$0 = 0;
                userRepository$getColony$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getColony$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getColony$1 = new UserRepository$getColony$1(this, continuation);
        Object obj2 = userRepository$getColony$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getColony$1.label;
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
    public final Object setColorFavorite(String str, String str2, Continuation<? super String> continuation) {
        UserRepository$setColorFavorite$1 userRepository$setColorFavorite$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$setColorFavorite$1) {
            userRepository$setColorFavorite$1 = (UserRepository$setColorFavorite$1) continuation;
            if ((userRepository$setColorFavorite$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$setColorFavorite$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$setColorFavorite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$setColorFavorite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$setColorFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$setColorFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$setColorFavorite$1.label = 1;
                    obj = userService.setColorFavorite(str, str2, userRepository$setColorFavorite$1);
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
                        int i2 = userRepository$setColorFavorite$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str2 = (String) userRepository$setColorFavorite$1.L$1;
                    str = (String) userRepository$setColorFavorite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$setColorFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$setColorFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$setColorFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$setColorFavorite$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$setColorFavorite$1) == coroutine_suspended) {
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
                userRepository$setColorFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$setColorFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$setColorFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$setColorFavorite$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$setColorFavorite$1.I$0 = 0;
                userRepository$setColorFavorite$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$setColorFavorite$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$setColorFavorite$1 = new UserRepository$setColorFavorite$1(this, continuation);
        Object obj2 = userRepository$setColorFavorite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$setColorFavorite$1.label;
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
    public final Object activeScheme(String str, String str2, Continuation<? super MessageDTO> continuation) {
        UserRepository$activeScheme$1 userRepository$activeScheme$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$activeScheme$1) {
            userRepository$activeScheme$1 = (UserRepository$activeScheme$1) continuation;
            if ((userRepository$activeScheme$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$activeScheme$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$activeScheme$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$activeScheme$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$activeScheme$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$activeScheme$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$activeScheme$1.label = 1;
                    obj = userService.activeScheme(str, str2, userRepository$activeScheme$1);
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
                        int i2 = userRepository$activeScheme$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) userRepository$activeScheme$1.L$1;
                    str = (String) userRepository$activeScheme$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$activeScheme$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$activeScheme$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$activeScheme$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$activeScheme$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$activeScheme$1) == coroutine_suspended) {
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
                userRepository$activeScheme$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$activeScheme$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$activeScheme$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$activeScheme$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$activeScheme$1.I$0 = 0;
                userRepository$activeScheme$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$activeScheme$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$activeScheme$1 = new UserRepository$activeScheme$1(this, continuation);
        Object obj2 = userRepository$activeScheme$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$activeScheme$1.label;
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
    public final Object linkTicketLoyalty(String str, String str2, Continuation<? super TransactionDTO> continuation) {
        UserRepository$linkTicketLoyalty$1 userRepository$linkTicketLoyalty$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$linkTicketLoyalty$1) {
            userRepository$linkTicketLoyalty$1 = (UserRepository$linkTicketLoyalty$1) continuation;
            if ((userRepository$linkTicketLoyalty$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$linkTicketLoyalty$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$linkTicketLoyalty$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$linkTicketLoyalty$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$linkTicketLoyalty$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$linkTicketLoyalty$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$linkTicketLoyalty$1.label = 1;
                    obj = userService.linkTicketLoyalty(str, str2, userRepository$linkTicketLoyalty$1);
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
                        int i2 = userRepository$linkTicketLoyalty$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (TransactionDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.TransactionDTO");
                    }
                    str2 = (String) userRepository$linkTicketLoyalty$1.L$1;
                    str = (String) userRepository$linkTicketLoyalty$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$linkTicketLoyalty$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$linkTicketLoyalty$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$linkTicketLoyalty$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$linkTicketLoyalty$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$linkTicketLoyalty$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TransactionDTO.class);
                try {
                    kType = Reflection.typeOf(TransactionDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                userRepository$linkTicketLoyalty$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$linkTicketLoyalty$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$linkTicketLoyalty$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$linkTicketLoyalty$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$linkTicketLoyalty$1.I$0 = 0;
                userRepository$linkTicketLoyalty$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$linkTicketLoyalty$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$linkTicketLoyalty$1 = new UserRepository$linkTicketLoyalty$1(this, continuation);
        Object obj2 = userRepository$linkTicketLoyalty$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$linkTicketLoyalty$1.label;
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
    public final Object saveCP(String str, String str2, Continuation<? super MessageDTO> continuation) {
        UserRepository$saveCP$1 userRepository$saveCP$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$saveCP$1) {
            userRepository$saveCP$1 = (UserRepository$saveCP$1) continuation;
            if ((userRepository$saveCP$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$saveCP$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$saveCP$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$saveCP$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$saveCP$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$saveCP$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$saveCP$1.label = 1;
                    obj = userService.saveCP(str, str2, userRepository$saveCP$1);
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
                        int i2 = userRepository$saveCP$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) userRepository$saveCP$1.L$1;
                    str = (String) userRepository$saveCP$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$saveCP$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$saveCP$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userRepository$saveCP$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$saveCP$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$saveCP$1) == coroutine_suspended) {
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
                userRepository$saveCP$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$saveCP$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                userRepository$saveCP$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$saveCP$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$saveCP$1.I$0 = 0;
                userRepository$saveCP$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$saveCP$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$saveCP$1 = new UserRepository$saveCP$1(this, continuation);
        Object obj2 = userRepository$saveCP$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$saveCP$1.label;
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
    public final Object getBases(String str, Continuation<? super String> continuation) {
        UserRepository$getBases$1 userRepository$getBases$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof UserRepository$getBases$1) {
            userRepository$getBases$1 = (UserRepository$getBases$1) continuation;
            if ((userRepository$getBases$1.label & Integer.MIN_VALUE) != 0) {
                userRepository$getBases$1.label -= Integer.MIN_VALUE;
                Object obj = userRepository$getBases$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepository$getBases$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserService userService = this.service;
                    userRepository$getBases$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getBases$1.label = 1;
                    obj = userService.getBases(str, userRepository$getBases$1);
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
                        int i2 = userRepository$getBases$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (String) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    str = (String) userRepository$getBases$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    userRepository$getBases$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepository$getBases$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    userRepository$getBases$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, userRepository$getBases$1) == coroutine_suspended) {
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
                userRepository$getBases$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                userRepository$getBases$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getBases$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                userRepository$getBases$1.I$0 = 0;
                userRepository$getBases$1.label = 2;
                obj = call.bodyNullable(typeInfo, userRepository$getBases$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        userRepository$getBases$1 = new UserRepository$getBases$1(this, continuation);
        Object obj2 = userRepository$getBases$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepository$getBases$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
