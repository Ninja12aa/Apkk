package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.ConfigInitDTO;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.services.ListProductsService;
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

/* compiled from: ListProductsRepository.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0014J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010%J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/ListProductsRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/ListProductsService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/ListProductsService;)V", "getProducts", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "idUser", "", "idCollection", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNProducts", "n", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsSearch", "tag", "page", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsPreferences", "getProductsNews", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsOffer", "getProductsTop", "getProductOptions", "type", "color", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFavorite", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTokenNotification", "token", "getValidaVersion", "Lcom/grupopakar/zapateriaspakarapp/dto/VersionDTO;", "valor", "origenApp", "getConfigInit", "Lcom/grupopakar/zapateriaspakarapp/dto/ConfigInitDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ListProductsRepository {
    public static final int $stable = 8;
    private ListProductsService service;

    public ListProductsRepository(ListProductsService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProducts(String str, int i, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProducts$1 listProductsRepository$getProducts$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProducts$1) {
            listProductsRepository$getProducts$1 = (ListProductsRepository$getProducts$1) continuation;
            if ((listProductsRepository$getProducts$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProducts$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProducts$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = listProductsRepository$getProducts$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProducts$1.I$0 = i;
                    listProductsRepository$getProducts$1.label = 1;
                    obj = listProductsService.getProducts(str, i, listProductsRepository$getProducts$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = listProductsRepository$getProducts$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = listProductsRepository$getProducts$1.I$1;
                        int i5 = listProductsRepository$getProducts$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    i = listProductsRepository$getProducts$1.I$0;
                    str = (String) listProductsRepository$getProducts$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProducts$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProducts$1.I$0 = i;
                    listProductsRepository$getProducts$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProducts$1) == coroutine_suspended) {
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
                listProductsRepository$getProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProducts$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProducts$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProducts$1.I$0 = i;
                listProductsRepository$getProducts$1.I$1 = 0;
                listProductsRepository$getProducts$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProducts$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProducts$1 = new ListProductsRepository$getProducts$1(this, continuation);
        Object obj2 = listProductsRepository$getProducts$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = listProductsRepository$getProducts$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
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
    public final Object getNProducts(String str, int i, int i2, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getNProducts$1 listProductsRepository$getNProducts$1;
        int i3;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getNProducts$1) {
            listProductsRepository$getNProducts$1 = (ListProductsRepository$getNProducts$1) continuation;
            if ((listProductsRepository$getNProducts$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getNProducts$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getNProducts$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = listProductsRepository$getNProducts$1.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getNProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getNProducts$1.I$0 = i;
                    listProductsRepository$getNProducts$1.I$1 = i2;
                    listProductsRepository$getNProducts$1.label = 1;
                    obj = listProductsService.getNProducts(str, i, i2, listProductsRepository$getNProducts$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i4 = listProductsRepository$getNProducts$1.I$1;
                            int i5 = listProductsRepository$getNProducts$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i6 = listProductsRepository$getNProducts$1.I$2;
                        int i7 = listProductsRepository$getNProducts$1.I$1;
                        int i8 = listProductsRepository$getNProducts$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    i2 = listProductsRepository$getNProducts$1.I$1;
                    i = listProductsRepository$getNProducts$1.I$0;
                    str = (String) listProductsRepository$getNProducts$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getNProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getNProducts$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getNProducts$1.I$0 = i;
                    listProductsRepository$getNProducts$1.I$1 = i2;
                    listProductsRepository$getNProducts$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getNProducts$1) == coroutine_suspended) {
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
                listProductsRepository$getNProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getNProducts$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getNProducts$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getNProducts$1.I$0 = i;
                listProductsRepository$getNProducts$1.I$1 = i2;
                listProductsRepository$getNProducts$1.I$2 = 0;
                listProductsRepository$getNProducts$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getNProducts$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getNProducts$1 = new ListProductsRepository$getNProducts$1(this, continuation);
        Object obj2 = listProductsRepository$getNProducts$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = listProductsRepository$getNProducts$1.label;
        if (i3 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductsSearch(String str, String str2, int i, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductsSearch$1 listProductsRepository$getProductsSearch$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductsSearch$1) {
            listProductsRepository$getProductsSearch$1 = (ListProductsRepository$getProductsSearch$1) continuation;
            if ((listProductsRepository$getProductsSearch$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductsSearch$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductsSearch$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = listProductsRepository$getProductsSearch$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductsSearch$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsSearch$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$getProductsSearch$1.I$0 = i;
                    listProductsRepository$getProductsSearch$1.label = 1;
                    obj = listProductsService.getProductsSearch(str, str2, i, listProductsRepository$getProductsSearch$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = listProductsRepository$getProductsSearch$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = listProductsRepository$getProductsSearch$1.I$1;
                        int i5 = listProductsRepository$getProductsSearch$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    i = listProductsRepository$getProductsSearch$1.I$0;
                    str2 = (String) listProductsRepository$getProductsSearch$1.L$1;
                    str = (String) listProductsRepository$getProductsSearch$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductsSearch$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsSearch$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$getProductsSearch$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductsSearch$1.I$0 = i;
                    listProductsRepository$getProductsSearch$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductsSearch$1) == coroutine_suspended) {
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
                listProductsRepository$getProductsSearch$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductsSearch$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                listProductsRepository$getProductsSearch$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsSearch$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsSearch$1.I$0 = i;
                listProductsRepository$getProductsSearch$1.I$1 = 0;
                listProductsRepository$getProductsSearch$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductsSearch$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductsSearch$1 = new ListProductsRepository$getProductsSearch$1(this, continuation);
        Object obj2 = listProductsRepository$getProductsSearch$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = listProductsRepository$getProductsSearch$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductsPreferences(String str, int i, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductsPreferences$1 listProductsRepository$getProductsPreferences$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductsPreferences$1) {
            listProductsRepository$getProductsPreferences$1 = (ListProductsRepository$getProductsPreferences$1) continuation;
            if ((listProductsRepository$getProductsPreferences$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductsPreferences$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductsPreferences$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = listProductsRepository$getProductsPreferences$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductsPreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsPreferences$1.I$0 = i;
                    listProductsRepository$getProductsPreferences$1.label = 1;
                    obj = listProductsService.getProductsPreferences(str, i, listProductsRepository$getProductsPreferences$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = listProductsRepository$getProductsPreferences$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = listProductsRepository$getProductsPreferences$1.I$1;
                        int i5 = listProductsRepository$getProductsPreferences$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    i = listProductsRepository$getProductsPreferences$1.I$0;
                    str = (String) listProductsRepository$getProductsPreferences$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductsPreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsPreferences$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductsPreferences$1.I$0 = i;
                    listProductsRepository$getProductsPreferences$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductsPreferences$1) == coroutine_suspended) {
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
                listProductsRepository$getProductsPreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductsPreferences$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsPreferences$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsPreferences$1.I$0 = i;
                listProductsRepository$getProductsPreferences$1.I$1 = 0;
                listProductsRepository$getProductsPreferences$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductsPreferences$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductsPreferences$1 = new ListProductsRepository$getProductsPreferences$1(this, continuation);
        Object obj2 = listProductsRepository$getProductsPreferences$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = listProductsRepository$getProductsPreferences$1.label;
        if (i2 != 0) {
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
    public final Object getProductsNews(String str, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductsNews$1 listProductsRepository$getProductsNews$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductsNews$1) {
            listProductsRepository$getProductsNews$1 = (ListProductsRepository$getProductsNews$1) continuation;
            if ((listProductsRepository$getProductsNews$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductsNews$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductsNews$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$getProductsNews$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductsNews$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsNews$1.label = 1;
                    obj = listProductsService.getProductsNews(str, listProductsRepository$getProductsNews$1);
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
                        int i2 = listProductsRepository$getProductsNews$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    str = (String) listProductsRepository$getProductsNews$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductsNews$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsNews$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductsNews$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductsNews$1) == coroutine_suspended) {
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
                listProductsRepository$getProductsNews$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductsNews$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsNews$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsNews$1.I$0 = 0;
                listProductsRepository$getProductsNews$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductsNews$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductsNews$1 = new ListProductsRepository$getProductsNews$1(this, continuation);
        Object obj2 = listProductsRepository$getProductsNews$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$getProductsNews$1.label;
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
    public final Object getProductsOffer(String str, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductsOffer$1 listProductsRepository$getProductsOffer$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductsOffer$1) {
            listProductsRepository$getProductsOffer$1 = (ListProductsRepository$getProductsOffer$1) continuation;
            if ((listProductsRepository$getProductsOffer$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductsOffer$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductsOffer$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$getProductsOffer$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductsOffer$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsOffer$1.label = 1;
                    obj = listProductsService.getProductsOffer(str, listProductsRepository$getProductsOffer$1);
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
                        int i2 = listProductsRepository$getProductsOffer$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    str = (String) listProductsRepository$getProductsOffer$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductsOffer$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsOffer$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductsOffer$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductsOffer$1) == coroutine_suspended) {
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
                listProductsRepository$getProductsOffer$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductsOffer$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsOffer$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsOffer$1.I$0 = 0;
                listProductsRepository$getProductsOffer$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductsOffer$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductsOffer$1 = new ListProductsRepository$getProductsOffer$1(this, continuation);
        Object obj2 = listProductsRepository$getProductsOffer$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$getProductsOffer$1.label;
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
    public final Object getProductsTop(String str, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductsTop$1 listProductsRepository$getProductsTop$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductsTop$1) {
            listProductsRepository$getProductsTop$1 = (ListProductsRepository$getProductsTop$1) continuation;
            if ((listProductsRepository$getProductsTop$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductsTop$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductsTop$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$getProductsTop$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductsTop$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsTop$1.label = 1;
                    obj = listProductsService.getProductsTop(str, listProductsRepository$getProductsTop$1);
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
                        int i2 = listProductsRepository$getProductsTop$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    str = (String) listProductsRepository$getProductsTop$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductsTop$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductsTop$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductsTop$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductsTop$1) == coroutine_suspended) {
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
                listProductsRepository$getProductsTop$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductsTop$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsTop$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductsTop$1.I$0 = 0;
                listProductsRepository$getProductsTop$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductsTop$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductsTop$1 = new ListProductsRepository$getProductsTop$1(this, continuation);
        Object obj2 = listProductsRepository$getProductsTop$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$getProductsTop$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductOptions(String str, String str2, String str3, Continuation<? super List<ProductDTO>> continuation) {
        ListProductsRepository$getProductOptions$1 listProductsRepository$getProductOptions$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getProductOptions$1) {
            listProductsRepository$getProductOptions$1 = (ListProductsRepository$getProductOptions$1) continuation;
            if ((listProductsRepository$getProductOptions$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getProductOptions$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getProductOptions$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$getProductOptions$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getProductOptions$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductOptions$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$getProductOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    listProductsRepository$getProductOptions$1.label = 1;
                    obj = listProductsService.getProductOptions(str, str2, str3, listProductsRepository$getProductOptions$1);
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
                        int i2 = listProductsRepository$getProductOptions$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ProductDTO>");
                    }
                    str3 = (String) listProductsRepository$getProductOptions$1.L$2;
                    str2 = (String) listProductsRepository$getProductOptions$1.L$1;
                    str = (String) listProductsRepository$getProductOptions$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getProductOptions$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getProductOptions$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$getProductOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    listProductsRepository$getProductOptions$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getProductOptions$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getProductOptions$1) == coroutine_suspended) {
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
                listProductsRepository$getProductOptions$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getProductOptions$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                listProductsRepository$getProductOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                listProductsRepository$getProductOptions$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductOptions$1.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getProductOptions$1.I$0 = 0;
                listProductsRepository$getProductOptions$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getProductOptions$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getProductOptions$1 = new ListProductsRepository$getProductOptions$1(this, continuation);
        Object obj2 = listProductsRepository$getProductOptions$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$getProductOptions$1.label;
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
    public final Object addFavorite(FavoriteDTO favoriteDTO, Continuation<? super MessageDTO> continuation) {
        ListProductsRepository$addFavorite$1 listProductsRepository$addFavorite$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$addFavorite$1) {
            listProductsRepository$addFavorite$1 = (ListProductsRepository$addFavorite$1) continuation;
            if ((listProductsRepository$addFavorite$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$addFavorite$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$addFavorite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$addFavorite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    listProductsRepository$addFavorite$1.label = 1;
                    obj = listProductsService.addFavorites(favoriteDTO, listProductsRepository$addFavorite$1);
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
                        int i2 = listProductsRepository$addFavorite$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    favoriteDTO = (FavoriteDTO) listProductsRepository$addFavorite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    listProductsRepository$addFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$addFavorite$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$addFavorite$1) == coroutine_suspended) {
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
                listProductsRepository$addFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                listProductsRepository$addFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$addFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$addFavorite$1.I$0 = 0;
                listProductsRepository$addFavorite$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$addFavorite$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$addFavorite$1 = new ListProductsRepository$addFavorite$1(this, continuation);
        Object obj2 = listProductsRepository$addFavorite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$addFavorite$1.label;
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
    public final Object deleteFavorite(String str, String str2, Continuation<? super MessageDTO> continuation) {
        ListProductsRepository$deleteFavorite$1 listProductsRepository$deleteFavorite$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$deleteFavorite$1) {
            listProductsRepository$deleteFavorite$1 = (ListProductsRepository$deleteFavorite$1) continuation;
            if ((listProductsRepository$deleteFavorite$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$deleteFavorite$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$deleteFavorite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$deleteFavorite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$deleteFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$deleteFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$deleteFavorite$1.label = 1;
                    obj = listProductsService.deleteFavorite(str, str2, listProductsRepository$deleteFavorite$1);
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
                        int i2 = listProductsRepository$deleteFavorite$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) listProductsRepository$deleteFavorite$1.L$1;
                    str = (String) listProductsRepository$deleteFavorite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$deleteFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$deleteFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$deleteFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$deleteFavorite$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$deleteFavorite$1) == coroutine_suspended) {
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
                listProductsRepository$deleteFavorite$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$deleteFavorite$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                listProductsRepository$deleteFavorite$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$deleteFavorite$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$deleteFavorite$1.I$0 = 0;
                listProductsRepository$deleteFavorite$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$deleteFavorite$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$deleteFavorite$1 = new ListProductsRepository$deleteFavorite$1(this, continuation);
        Object obj2 = listProductsRepository$deleteFavorite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$deleteFavorite$1.label;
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
    public final Object deleteTokenNotification(String str, String str2, Continuation<? super MessageDTO> continuation) {
        ListProductsRepository$deleteTokenNotification$1 listProductsRepository$deleteTokenNotification$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$deleteTokenNotification$1) {
            listProductsRepository$deleteTokenNotification$1 = (ListProductsRepository$deleteTokenNotification$1) continuation;
            if ((listProductsRepository$deleteTokenNotification$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$deleteTokenNotification$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$deleteTokenNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$deleteTokenNotification$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$deleteTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$deleteTokenNotification$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$deleteTokenNotification$1.label = 1;
                    obj = listProductsService.deleteTokenNotification(str, str2, listProductsRepository$deleteTokenNotification$1);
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
                        int i2 = listProductsRepository$deleteTokenNotification$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) listProductsRepository$deleteTokenNotification$1.L$1;
                    str = (String) listProductsRepository$deleteTokenNotification$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$deleteTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$deleteTokenNotification$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    listProductsRepository$deleteTokenNotification$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$deleteTokenNotification$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$deleteTokenNotification$1) == coroutine_suspended) {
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
                listProductsRepository$deleteTokenNotification$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$deleteTokenNotification$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                listProductsRepository$deleteTokenNotification$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$deleteTokenNotification$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$deleteTokenNotification$1.I$0 = 0;
                listProductsRepository$deleteTokenNotification$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$deleteTokenNotification$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$deleteTokenNotification$1 = new ListProductsRepository$deleteTokenNotification$1(this, continuation);
        Object obj2 = listProductsRepository$deleteTokenNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$deleteTokenNotification$1.label;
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
    public final Object getValidaVersion(String str, int i, Continuation<? super VersionDTO> continuation) {
        ListProductsRepository$getValidaVersion$1 listProductsRepository$getValidaVersion$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getValidaVersion$1) {
            listProductsRepository$getValidaVersion$1 = (ListProductsRepository$getValidaVersion$1) continuation;
            if ((listProductsRepository$getValidaVersion$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getValidaVersion$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getValidaVersion$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = listProductsRepository$getValidaVersion$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getValidaVersion$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getValidaVersion$1.I$0 = i;
                    listProductsRepository$getValidaVersion$1.label = 1;
                    obj = listProductsService.getValidaVersion(str, i, listProductsRepository$getValidaVersion$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = listProductsRepository$getValidaVersion$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = listProductsRepository$getValidaVersion$1.I$1;
                        int i5 = listProductsRepository$getValidaVersion$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (VersionDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.VersionDTO");
                    }
                    i = listProductsRepository$getValidaVersion$1.I$0;
                    str = (String) listProductsRepository$getValidaVersion$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getValidaVersion$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getValidaVersion$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getValidaVersion$1.I$0 = i;
                    listProductsRepository$getValidaVersion$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getValidaVersion$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(VersionDTO.class);
                try {
                    kType = Reflection.typeOf(VersionDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                listProductsRepository$getValidaVersion$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getValidaVersion$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getValidaVersion$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getValidaVersion$1.I$0 = i;
                listProductsRepository$getValidaVersion$1.I$1 = 0;
                listProductsRepository$getValidaVersion$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getValidaVersion$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getValidaVersion$1 = new ListProductsRepository$getValidaVersion$1(this, continuation);
        Object obj2 = listProductsRepository$getValidaVersion$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = listProductsRepository$getValidaVersion$1.label;
        if (i2 != 0) {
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
    public final Object getConfigInit(String str, Continuation<? super List<ConfigInitDTO>> continuation) {
        ListProductsRepository$getConfigInit$1 listProductsRepository$getConfigInit$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ListProductsRepository$getConfigInit$1) {
            listProductsRepository$getConfigInit$1 = (ListProductsRepository$getConfigInit$1) continuation;
            if ((listProductsRepository$getConfigInit$1.label & Integer.MIN_VALUE) != 0) {
                listProductsRepository$getConfigInit$1.label -= Integer.MIN_VALUE;
                Object obj = listProductsRepository$getConfigInit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductsRepository$getConfigInit$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ListProductsService listProductsService = this.service;
                    listProductsRepository$getConfigInit$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getConfigInit$1.label = 1;
                    obj = listProductsService.getConfigInit(str, listProductsRepository$getConfigInit$1);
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
                        int i2 = listProductsRepository$getConfigInit$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ConfigInitDTO>");
                    }
                    str = (String) listProductsRepository$getConfigInit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    listProductsRepository$getConfigInit$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    listProductsRepository$getConfigInit$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    listProductsRepository$getConfigInit$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, listProductsRepository$getConfigInit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ConfigInitDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                listProductsRepository$getConfigInit$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                listProductsRepository$getConfigInit$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getConfigInit$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                listProductsRepository$getConfigInit$1.I$0 = 0;
                listProductsRepository$getConfigInit$1.label = 2;
                obj = call.bodyNullable(typeInfo, listProductsRepository$getConfigInit$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        listProductsRepository$getConfigInit$1 = new ListProductsRepository$getConfigInit$1(this, continuation);
        Object obj2 = listProductsRepository$getConfigInit$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductsRepository$getConfigInit$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
