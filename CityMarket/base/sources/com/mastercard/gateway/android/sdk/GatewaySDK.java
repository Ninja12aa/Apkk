package com.mastercard.gateway.android.sdk;

import Te.f;
import android.app.Application;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatewaySDK.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0013Jc\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u0016H\u0007¢\u0006\u0004\b\u0011\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u00020\u00068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\"\u0010\t\u001a\u00020\u00068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GatewaySDK;", "", "<init>", "()V", "Landroid/app/Application;", "context", "", "merchantId", "merchantName", "merchantUrl", "Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "region", "LTe/f;", "uiCustomization", "Lcom/mastercard/gateway/android/sdk/InitializationCallback;", "callback", "", "initialize", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayRegion;LTe/f;Lcom/mastercard/gateway/android/sdk/InitializationCallback;)V", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayRegion;LTe/f;Lcd/b;)Ljava/lang/Object;", "Lkotlin/Function0;", "success", "Lkotlin/Function1;", "", "error", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayRegion;LTe/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "getMerchantId$gateway_android_release", "()Ljava/lang/String;", "setMerchantId$gateway_android_release", "(Ljava/lang/String;)V", "getMerchantName$gateway_android_release", "setMerchantName$gateway_android_release", "getMerchantUrl$gateway_android_release", "setMerchantUrl$gateway_android_release", "Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "getRegion$gateway_android_release", "()Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "setRegion$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayRegion;)V", "", "getInitialized", "()Z", "initialized", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GatewaySDK {

    @NotNull
    public static final GatewaySDK INSTANCE = new GatewaySDK();
    public static String merchantId;
    public static String merchantName;
    public static String merchantUrl;
    public static GatewayRegion region;

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewaySDK$initialize$2, reason: invalid class name */
    /* JADX INFO: compiled from: GatewaySDK.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.GatewaySDK$initialize$2", f = "GatewaySDK.kt", l = {138}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements Function1<b<? super Unit>, Object> {
        final /* synthetic */ Application $context;
        final /* synthetic */ String $merchantId;
        final /* synthetic */ String $merchantName;
        final /* synthetic */ String $merchantUrl;
        final /* synthetic */ GatewayRegion $region;
        final /* synthetic */ f $uiCustomization;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Application application, String str, String str2, String str3, GatewayRegion gatewayRegion, f fVar, b<? super AnonymousClass2> bVar) {
            super(1, bVar);
            this.$context = application;
            this.$merchantId = str;
            this.$merchantName = str2;
            this.$merchantUrl = str3;
            this.$region = gatewayRegion;
            this.$uiCustomization = fVar;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new AnonymousClass2(this.$context, this.$merchantId, this.$merchantName, this.$merchantUrl, this.$region, this.$uiCustomization, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable b<? super Unit> bVar) {
            return ((AnonymousClass2) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                GatewaySDK gatewaySDK = GatewaySDK.INSTANCE;
                Application application = this.$context;
                String str = this.$merchantId;
                String str2 = this.$merchantName;
                String str3 = this.$merchantUrl;
                GatewayRegion gatewayRegion = this.$region;
                f fVar = this.$uiCustomization;
                this.label = 1;
                if (gatewaySDK.initialize(application, str, str2, str3, gatewayRegion, fVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewaySDK$initialize$3, reason: invalid class name */
    /* JADX INFO: compiled from: GatewaySDK.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends C2986p implements Function0<Unit> {
        public AnonymousClass3(Object obj) {
            super(0, obj, InitializationCallback.class, "onSuccess", "onSuccess()V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InitializationCallback) this.receiver).onSuccess();
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewaySDK$initialize$4, reason: invalid class name */
    /* JADX INFO: compiled from: GatewaySDK.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass4 extends C2986p implements Function1<Throwable, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, InitializationCallback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Throwable p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((InitializationCallback) this.receiver).onError(p10);
        }
    }

    private GatewaySDK() {
    }

    public static final void initialize(@NotNull Application context, @NotNull String merchantId2, @NotNull String merchantName2, @NotNull String merchantUrl2, @NotNull GatewayRegion region2, @NotNull f uiCustomization, @NotNull InitializationCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantId2, "merchantId");
        Intrinsics.checkNotNullParameter(merchantName2, "merchantName");
        Intrinsics.checkNotNullParameter(merchantUrl2, "merchantUrl");
        Intrinsics.checkNotNullParameter(region2, "region");
        Intrinsics.checkNotNullParameter(uiCustomization, "uiCustomization");
        Intrinsics.checkNotNullParameter(callback, "callback");
        INSTANCE.initialize(context, merchantId2, merchantName2, merchantUrl2, region2, uiCustomization, new AnonymousClass3(callback), new AnonymousClass4(callback));
    }

    public static final void initialize(@NotNull Application context, @NotNull String merchantId2, @NotNull String merchantName2, @NotNull String merchantUrl2, @NotNull GatewayRegion region2, @NotNull InitializationCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantId2, "merchantId");
        Intrinsics.checkNotNullParameter(merchantName2, "merchantName");
        Intrinsics.checkNotNullParameter(merchantUrl2, "merchantUrl");
        Intrinsics.checkNotNullParameter(region2, "region");
        Intrinsics.checkNotNullParameter(callback, "callback");
        initialize$default(context, merchantId2, merchantName2, merchantUrl2, region2, null, callback, 32, null);
    }

    public static /* synthetic */ void initialize$default(Application application, String str, String str2, String str3, GatewayRegion gatewayRegion, f fVar, InitializationCallback initializationCallback, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            fVar = new f();
        }
        initialize(application, str, str2, str3, gatewayRegion, fVar, initializationCallback);
    }

    public static /* synthetic */ void initialize$default(GatewaySDK gatewaySDK, Application application, String str, String str2, String str3, GatewayRegion gatewayRegion, f fVar, Function0 function0, Function1 function1, int i10, Object obj) {
        gatewaySDK.initialize(application, str, str2, str3, gatewayRegion, (i10 & 32) != 0 ? new f() : fVar, function0, function1);
    }

    public final boolean getInitialized() {
        return GatewayAPI.INSTANCE.getInitialized$gateway_android_release() && AuthenticationHandler.INSTANCE.getInitialized$gateway_android_release();
    }

    @NotNull
    public final String getMerchantId$gateway_android_release() {
        String str = merchantId;
        if (str != null) {
            return str;
        }
        Intrinsics.l("merchantId");
        throw null;
    }

    @NotNull
    public final String getMerchantName$gateway_android_release() {
        String str = merchantName;
        if (str != null) {
            return str;
        }
        Intrinsics.l("merchantName");
        throw null;
    }

    @NotNull
    public final String getMerchantUrl$gateway_android_release() {
        String str = merchantUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.l("merchantUrl");
        throw null;
    }

    @NotNull
    public final GatewayRegion getRegion$gateway_android_release() {
        GatewayRegion gatewayRegion = region;
        if (gatewayRegion != null) {
            return gatewayRegion;
        }
        Intrinsics.l("region");
        throw null;
    }

    @Nullable
    public final Object initialize(@NotNull Application application, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull GatewayRegion gatewayRegion, @NotNull f fVar, @NotNull b<? super Unit> bVar) {
        setMerchantId$gateway_android_release(str);
        setMerchantName$gateway_android_release(str2);
        setMerchantUrl$gateway_android_release(str3);
        setRegion$gateway_android_release(gatewayRegion);
        GatewayAPI.INSTANCE.initialize$gateway_android_release(gatewayRegion);
        Object objInitialize$gateway_android_release = AuthenticationHandler.INSTANCE.initialize$gateway_android_release(application, fVar, bVar);
        return objInitialize$gateway_android_release == CoroutineSingletons.COROUTINE_SUSPENDED ? objInitialize$gateway_android_release : Unit.f31176a;
    }

    public final void initialize(@NotNull Application context, @NotNull String merchantId2, @NotNull String merchantName2, @NotNull String merchantUrl2, @NotNull GatewayRegion region2, @NotNull f uiCustomization, @NotNull Function0<Unit> success, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantId2, "merchantId");
        Intrinsics.checkNotNullParameter(merchantName2, "merchantName");
        Intrinsics.checkNotNullParameter(merchantUrl2, "merchantUrl");
        Intrinsics.checkNotNullParameter(region2, "region");
        Intrinsics.checkNotNullParameter(uiCustomization, "uiCustomization");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        CoroutineWrapper.INSTANCE.main(success, error, new AnonymousClass2(context, merchantId2, merchantName2, merchantUrl2, region2, uiCustomization, null));
    }

    public final void initialize(@NotNull Application context, @NotNull String merchantId2, @NotNull String merchantName2, @NotNull String merchantUrl2, @NotNull GatewayRegion region2, @NotNull Function0<Unit> success, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantId2, "merchantId");
        Intrinsics.checkNotNullParameter(merchantName2, "merchantName");
        Intrinsics.checkNotNullParameter(merchantUrl2, "merchantUrl");
        Intrinsics.checkNotNullParameter(region2, "region");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        initialize$default(this, context, merchantId2, merchantName2, merchantUrl2, region2, null, success, error, 32, null);
    }

    public final void setMerchantId$gateway_android_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        merchantId = str;
    }

    public final void setMerchantName$gateway_android_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        merchantName = str;
    }

    public final void setMerchantUrl$gateway_android_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        merchantUrl = str;
    }

    public final void setRegion$gateway_android_release(@NotNull GatewayRegion gatewayRegion) {
        Intrinsics.checkNotNullParameter(gatewayRegion, "<set-?>");
        region = gatewayRegion;
    }
}
