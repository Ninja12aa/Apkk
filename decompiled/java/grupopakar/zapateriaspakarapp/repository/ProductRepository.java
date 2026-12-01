package com.grupopakar.zapateriaspakarapp.repository;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.PreferencesDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.services.ProductService;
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

/* compiled from: ProductRepository.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/repository/ProductRepository;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/grupopakar/zapateriaspakarapp/services/ProductService;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/services/ProductService;)V", "addFavorites", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductSizes", "", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "key", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductGeneral", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "code", "idUser", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductShots", "deleteFavorites", "savePreferences", "preferencesDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO;", "(Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductRepository {
    public static final int $stable = 8;
    private final ProductService service;

    public ProductRepository(ProductService service) {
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
    public final Object addFavorites(FavoriteDTO favoriteDTO, Continuation<? super MessageDTO> continuation) {
        ProductRepository$addFavorites$1 productRepository$addFavorites$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$addFavorites$1) {
            productRepository$addFavorites$1 = (ProductRepository$addFavorites$1) continuation;
            if ((productRepository$addFavorites$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$addFavorites$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$addFavorites$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$addFavorites$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$addFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    productRepository$addFavorites$1.label = 1;
                    obj = productService.addFavorites(favoriteDTO, productRepository$addFavorites$1);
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
                        int i2 = productRepository$addFavorites$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    favoriteDTO = (FavoriteDTO) productRepository$addFavorites$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$addFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                    productRepository$addFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$addFavorites$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$addFavorites$1) == coroutine_suspended) {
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
                productRepository$addFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(favoriteDTO);
                productRepository$addFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$addFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$addFavorites$1.I$0 = 0;
                productRepository$addFavorites$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$addFavorites$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$addFavorites$1 = new ProductRepository$addFavorites$1(this, continuation);
        Object obj2 = productRepository$addFavorites$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$addFavorites$1.label;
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
    public final Object getProductSizes(String str, Continuation<? super List<SizeDTO>> continuation) {
        ProductRepository$getProductSizes$1 productRepository$getProductSizes$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$getProductSizes$1) {
            productRepository$getProductSizes$1 = (ProductRepository$getProductSizes$1) continuation;
            if ((productRepository$getProductSizes$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$getProductSizes$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$getProductSizes$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$getProductSizes$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$getProductSizes$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductSizes$1.label = 1;
                    obj = productService.getProductSizes(str, productRepository$getProductSizes$1);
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
                        int i2 = productRepository$getProductSizes$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.grupopakar.zapateriaspakarapp.dto.SizeDTO>");
                    }
                    str = (String) productRepository$getProductSizes$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$getProductSizes$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductSizes$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$getProductSizes$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$getProductSizes$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SizeDTO.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                productRepository$getProductSizes$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                productRepository$getProductSizes$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductSizes$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductSizes$1.I$0 = 0;
                productRepository$getProductSizes$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$getProductSizes$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$getProductSizes$1 = new ProductRepository$getProductSizes$1(this, continuation);
        Object obj2 = productRepository$getProductSizes$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$getProductSizes$1.label;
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
    public final Object getProductGeneral(String str, String str2, Continuation<? super ProductDTO> continuation) {
        ProductRepository$getProductGeneral$1 productRepository$getProductGeneral$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$getProductGeneral$1) {
            productRepository$getProductGeneral$1 = (ProductRepository$getProductGeneral$1) continuation;
            if ((productRepository$getProductGeneral$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$getProductGeneral$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$getProductGeneral$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$getProductGeneral$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$getProductGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$getProductGeneral$1.label = 1;
                    obj = productService.getProductGeneral(str, str2, productRepository$getProductGeneral$1);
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
                        int i2 = productRepository$getProductGeneral$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (ProductDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.ProductDTO");
                    }
                    str2 = (String) productRepository$getProductGeneral$1.L$1;
                    str = (String) productRepository$getProductGeneral$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$getProductGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$getProductGeneral$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$getProductGeneral$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$getProductGeneral$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductDTO.class);
                try {
                    kType = Reflection.typeOf(ProductDTO.class);
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                productRepository$getProductGeneral$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                productRepository$getProductGeneral$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                productRepository$getProductGeneral$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductGeneral$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductGeneral$1.I$0 = 0;
                productRepository$getProductGeneral$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$getProductGeneral$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$getProductGeneral$1 = new ProductRepository$getProductGeneral$1(this, continuation);
        Object obj2 = productRepository$getProductGeneral$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$getProductGeneral$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getProductShots(String str, String str2, Continuation<? super List<String>> continuation) {
        ProductRepository$getProductShots$1 productRepository$getProductShots$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$getProductShots$1) {
            productRepository$getProductShots$1 = (ProductRepository$getProductShots$1) continuation;
            if ((productRepository$getProductShots$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$getProductShots$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$getProductShots$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$getProductShots$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$getProductShots$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductShots$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$getProductShots$1.label = 1;
                    obj = productService.getProductShots(str, str2, productRepository$getProductShots$1);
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
                        int i2 = productRepository$getProductShots$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (List) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    }
                    str2 = (String) productRepository$getProductShots$1.L$1;
                    str = (String) productRepository$getProductShots$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$getProductShots$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$getProductShots$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$getProductShots$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$getProductShots$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$getProductShots$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new KotlinNothingValueException();
                }
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                try {
                    kType = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                } catch (Throwable unused) {
                    kType = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kType);
                productRepository$getProductShots$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                productRepository$getProductShots$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                productRepository$getProductShots$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductShots$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$getProductShots$1.I$0 = 0;
                productRepository$getProductShots$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$getProductShots$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$getProductShots$1 = new ProductRepository$getProductShots$1(this, continuation);
        Object obj2 = productRepository$getProductShots$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$getProductShots$1.label;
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
    public final Object deleteFavorites(String str, String str2, Continuation<? super MessageDTO> continuation) {
        ProductRepository$deleteFavorites$1 productRepository$deleteFavorites$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$deleteFavorites$1) {
            productRepository$deleteFavorites$1 = (ProductRepository$deleteFavorites$1) continuation;
            if ((productRepository$deleteFavorites$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$deleteFavorites$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$deleteFavorites$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$deleteFavorites$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$deleteFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$deleteFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$deleteFavorites$1.label = 1;
                    obj = productService.deleteFavorites(str, str2, productRepository$deleteFavorites$1);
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
                        int i2 = productRepository$deleteFavorites$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    str2 = (String) productRepository$deleteFavorites$1.L$1;
                    str = (String) productRepository$deleteFavorites$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$deleteFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    productRepository$deleteFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    productRepository$deleteFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$deleteFavorites$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$deleteFavorites$1) == coroutine_suspended) {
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
                productRepository$deleteFavorites$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                productRepository$deleteFavorites$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                productRepository$deleteFavorites$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$deleteFavorites$1.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$deleteFavorites$1.I$0 = 0;
                productRepository$deleteFavorites$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$deleteFavorites$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$deleteFavorites$1 = new ProductRepository$deleteFavorites$1(this, continuation);
        Object obj2 = productRepository$deleteFavorites$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$deleteFavorites$1.label;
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
    public final Object savePreferences(PreferencesDTO preferencesDTO, Continuation<? super MessageDTO> continuation) {
        ProductRepository$savePreferences$1 productRepository$savePreferences$1;
        int i;
        HttpResponse httpResponse;
        KType kType;
        if (continuation instanceof ProductRepository$savePreferences$1) {
            productRepository$savePreferences$1 = (ProductRepository$savePreferences$1) continuation;
            if ((productRepository$savePreferences$1.label & Integer.MIN_VALUE) != 0) {
                productRepository$savePreferences$1.label -= Integer.MIN_VALUE;
                Object obj = productRepository$savePreferences$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productRepository$savePreferences$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ProductService productService = this.service;
                    productRepository$savePreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(preferencesDTO);
                    productRepository$savePreferences$1.label = 1;
                    obj = productService.savePreferences(preferencesDTO, productRepository$savePreferences$1);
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
                        int i2 = productRepository$savePreferences$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return (MessageDTO) obj;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.grupopakar.zapateriaspakarapp.dto.MessageDTO");
                    }
                    preferencesDTO = (PreferencesDTO) productRepository$savePreferences$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                httpResponse = (HttpResponse) obj;
                if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                    Util util = Util.INSTANCE;
                    productRepository$savePreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(preferencesDTO);
                    productRepository$savePreferences$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    productRepository$savePreferences$1.label = 3;
                    if (util.handleErrorResponse(httpResponse, productRepository$savePreferences$1) == coroutine_suspended) {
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
                productRepository$savePreferences$1.L$0 = SpillingKt.nullOutSpilledVariable(preferencesDTO);
                productRepository$savePreferences$1.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$savePreferences$1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                productRepository$savePreferences$1.I$0 = 0;
                productRepository$savePreferences$1.label = 2;
                obj = call.bodyNullable(typeInfo, productRepository$savePreferences$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == null) {
                }
            }
        }
        productRepository$savePreferences$1 = new ProductRepository$savePreferences$1(this, continuation);
        Object obj2 = productRepository$savePreferences$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productRepository$savePreferences$1.label;
        if (i != 0) {
        }
        httpResponse = (HttpResponse) obj2;
        if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
        }
    }
}
