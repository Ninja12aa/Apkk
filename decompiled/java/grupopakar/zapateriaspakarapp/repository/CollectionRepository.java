package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.BrandsDTO;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import com.grupopakar.zapateriaspakarapp.services.CollectionService;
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

/* compiled from: CollectionRepository.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/CollectionRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/CollectionService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/CollectionService;)V", "getCollections", "", "Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoriesMenu", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "getMarcas", "Lcom/grupopakar/zapateriaspakarapp/dto/BrandsDTO;", "idCollection", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CollectionRepository {
    public static final int $stable = 8;
    private CollectionService service;

    public CollectionRepository(CollectionService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCollections(Continuation<? super List<CollectionDTO>> continuation) {
        CollectionRepository$getCollections$1 collectionRepository$getCollections$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof CollectionRepository$getCollections$1) {
            collectionRepository$getCollections$1 = (CollectionRepository$getCollections$1) continuation;
            if ((collectionRepository$getCollections$1.label & Integer.MIN_VALUE) != 0) {
                collectionRepository$getCollections$1.label -= Integer.MIN_VALUE;
                Object obj = collectionRepository$getCollections$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = collectionRepository$getCollections$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    CollectionService collectionService = this.service;
                    collectionRepository$getCollections$1.label = 1;
                    obj = collectionService.getCollections(collectionRepository$getCollections$1);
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
                        int i2 = collectionRepository$getCollections$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.CollectionDTO>");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    collectionRepository$getCollections$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    collectionRepository$getCollections$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, collectionRepository$getCollections$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(CollectionDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                collectionRepository$getCollections$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getCollections$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getCollections$1.I$0 = 0;
                collectionRepository$getCollections$1.label = 2;
                obj = call.bodyNullable(typeInfo, collectionRepository$getCollections$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        collectionRepository$getCollections$1 = new CollectionRepository$getCollections$1(this, continuation);
        Object obj2 = collectionRepository$getCollections$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = collectionRepository$getCollections$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCategoriesMenu(Continuation<? super List<ItemMenuDTO>> continuation) {
        CollectionRepository$getCategoriesMenu$1 collectionRepository$getCategoriesMenu$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof CollectionRepository$getCategoriesMenu$1) {
            collectionRepository$getCategoriesMenu$1 = (CollectionRepository$getCategoriesMenu$1) continuation;
            if ((collectionRepository$getCategoriesMenu$1.label & Integer.MIN_VALUE) != 0) {
                collectionRepository$getCategoriesMenu$1.label -= Integer.MIN_VALUE;
                Object obj = collectionRepository$getCategoriesMenu$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = collectionRepository$getCategoriesMenu$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    CollectionService collectionService = this.service;
                    collectionRepository$getCategoriesMenu$1.label = 1;
                    obj = collectionService.getCategoriesMenu(collectionRepository$getCategoriesMenu$1);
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
                        int i2 = collectionRepository$getCategoriesMenu$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO>");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    collectionRepository$getCategoriesMenu$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    collectionRepository$getCategoriesMenu$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, collectionRepository$getCategoriesMenu$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ItemMenuDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                collectionRepository$getCategoriesMenu$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getCategoriesMenu$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getCategoriesMenu$1.I$0 = 0;
                collectionRepository$getCategoriesMenu$1.label = 2;
                obj = call.bodyNullable(typeInfo, collectionRepository$getCategoriesMenu$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        collectionRepository$getCategoriesMenu$1 = new CollectionRepository$getCategoriesMenu$1(this, continuation);
        Object obj2 = collectionRepository$getCategoriesMenu$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = collectionRepository$getCategoriesMenu$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getMarcas(int i, Continuation<? super List<BrandsDTO>> continuation) {
        CollectionRepository$getMarcas$1 collectionRepository$getMarcas$1;
        int i2;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof CollectionRepository$getMarcas$1) {
            collectionRepository$getMarcas$1 = (CollectionRepository$getMarcas$1) continuation;
            if ((collectionRepository$getMarcas$1.label & Integer.MIN_VALUE) != 0) {
                collectionRepository$getMarcas$1.label -= Integer.MIN_VALUE;
                Object obj = collectionRepository$getMarcas$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = collectionRepository$getMarcas$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    CollectionService collectionService = this.service;
                    collectionRepository$getMarcas$1.I$0 = i;
                    collectionRepository$getMarcas$1.label = 1;
                    obj = collectionService.getMarcas(i, collectionRepository$getMarcas$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = collectionRepository$getMarcas$1.I$0;
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        int i4 = collectionRepository$getMarcas$1.I$1;
                        int i5 = collectionRepository$getMarcas$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.BrandsDTO>");
                    }
                    i = collectionRepository$getMarcas$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    collectionRepository$getMarcas$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    collectionRepository$getMarcas$1.I$0 = i;
                    collectionRepository$getMarcas$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, collectionRepository$getMarcas$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(BrandsDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                collectionRepository$getMarcas$1.L$0 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getMarcas$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                collectionRepository$getMarcas$1.I$0 = i;
                collectionRepository$getMarcas$1.I$1 = 0;
                collectionRepository$getMarcas$1.label = 2;
                obj = call.bodyNullable(typeInfo, collectionRepository$getMarcas$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        collectionRepository$getMarcas$1 = new CollectionRepository$getMarcas$1(this, continuation);
        Object obj2 = collectionRepository$getMarcas$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = collectionRepository$getMarcas$1.label;
        if (i2 != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
