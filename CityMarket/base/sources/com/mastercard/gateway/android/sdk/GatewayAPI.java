package com.mastercard.gateway.android.sdk;

import B.l;
import android.util.Base64;
import androidx.camera.camera2.pipe.internal.j;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: API.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\r\u0010\u0011J1\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u001cJ*\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u001dJO\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0014\u0010\u001eJ(\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u001dJM\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0016\u0010\u001eJ\u0018\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0080@¢\u0006\u0004\b \u0010!J\u0013\u0010%\u001a\u00020\u0012*\u00020\u0004H\u0000¢\u0006\u0004\b#\u0010$R$\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GatewayAPI;", "", "<init>", "()V", "Lcom/mastercard/gateway/android/sdk/Session;", "session", "Lcom/mastercard/gateway/android/sdk/GatewayMap;", "payload", "Lkotlin/Function1;", "", "success", "", "error", "updateSession", "(Lcom/mastercard/gateway/android/sdk/Session;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mastercard/gateway/android/sdk/GatewayCallback;", "callback", "(Lcom/mastercard/gateway/android/sdk/Session;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcom/mastercard/gateway/android/sdk/GatewayCallback;)V", "", "transactionId", "initiateAuthentication", "(Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcom/mastercard/gateway/android/sdk/GatewayCallback;)V", "authenticatePayer", "Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "region", "initialize$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayRegion;)V", "initialize", "(Lcom/mastercard/gateway/android/sdk/Session;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "(Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "(Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "url", "challengeComplete$gateway_android_release", "(Ljava/lang/String;Lcd/b;)Ljava/lang/Object;", "challengeComplete", "authHeader$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/Session;)Ljava/lang/String;", "authHeader", "", "<set-?>", "initialized", "Z", "getInitialized$gateway_android_release", "()Z", "Lcom/mastercard/gateway/android/sdk/GatewayService;", "gatewayService", "Lcom/mastercard/gateway/android/sdk/GatewayService;", "getGatewayService$gateway_android_release", "()Lcom/mastercard/gateway/android/sdk/GatewayService;", "setGatewayService$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayService;)V", "Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;", "challengeCompleteService", "Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;", "getChallengeCompleteService$gateway_android_release", "()Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;", "setChallengeCompleteService$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;)V", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GatewayAPI {

    @NotNull
    public static final GatewayAPI INSTANCE = new GatewayAPI();
    public static ChallengeCompleteService challengeCompleteService;
    public static GatewayService gatewayService;
    private static boolean initialized;

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$authenticatePayer$3, reason: invalid class name */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/mastercard/gateway/android/sdk/GatewayMap;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.GatewayAPI$authenticatePayer$3", f = "API.kt", l = {212}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements Function1<b<? super GatewayMap>, Object> {
        final /* synthetic */ GatewayMap $payload;
        final /* synthetic */ Session $session;
        final /* synthetic */ String $transactionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Session session, String str, GatewayMap gatewayMap, b<? super AnonymousClass3> bVar) {
            super(1, bVar);
            this.$session = session;
            this.$transactionId = str;
            this.$payload = gatewayMap;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new AnonymousClass3(this.$session, this.$transactionId, this.$payload, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable b<? super GatewayMap> bVar) {
            return ((AnonymousClass3) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                GatewayAPI gatewayAPI = GatewayAPI.INSTANCE;
                Session session = this.$session;
                String str = this.$transactionId;
                GatewayMap gatewayMap = this.$payload;
                this.label = 1;
                obj = gatewayAPI.authenticatePayer(session, str, gatewayMap, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$authenticatePayer$4, reason: invalid class name */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass4 extends C2986p implements Function1<GatewayMap, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, GatewayCallback.class, "onSuccess", "onSuccess(Lcom/mastercard/gateway/android/sdk/GatewayMap;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GatewayMap gatewayMap) {
            invoke2(gatewayMap);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull GatewayMap p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onSuccess(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$authenticatePayer$5, reason: invalid class name */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass5 extends C2986p implements Function1<Throwable, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, GatewayCallback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Throwable p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onError(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$initiateAuthentication$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/mastercard/gateway/android/sdk/GatewayMap;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.GatewayAPI$initiateAuthentication$3", f = "API.kt", l = {163}, m = "invokeSuspend")
    public static final class C24773 extends i implements Function1<b<? super GatewayMap>, Object> {
        final /* synthetic */ GatewayMap $payload;
        final /* synthetic */ Session $session;
        final /* synthetic */ String $transactionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24773(Session session, String str, GatewayMap gatewayMap, b<? super C24773> bVar) {
            super(1, bVar);
            this.$session = session;
            this.$transactionId = str;
            this.$payload = gatewayMap;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new C24773(this.$session, this.$transactionId, this.$payload, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable b<? super GatewayMap> bVar) {
            return ((C24773) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                GatewayAPI gatewayAPI = GatewayAPI.INSTANCE;
                Session session = this.$session;
                String str = this.$transactionId;
                GatewayMap gatewayMap = this.$payload;
                this.label = 1;
                obj = gatewayAPI.initiateAuthentication(session, str, gatewayMap, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$initiateAuthentication$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C24784 extends C2986p implements Function1<GatewayMap, Unit> {
        public C24784(Object obj) {
            super(1, obj, GatewayCallback.class, "onSuccess", "onSuccess(Lcom/mastercard/gateway/android/sdk/GatewayMap;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GatewayMap gatewayMap) {
            invoke2(gatewayMap);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull GatewayMap p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onSuccess(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$initiateAuthentication$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C24795 extends C2986p implements Function1<Throwable, Unit> {
        public C24795(Object obj) {
            super(1, obj, GatewayCallback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Throwable p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onError(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$updateSession$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/mastercard/gateway/android/sdk/GatewayMap;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.GatewayAPI$updateSession$3", f = "API.kt", l = {114}, m = "invokeSuspend")
    public static final class C24803 extends i implements Function1<b<? super GatewayMap>, Object> {
        final /* synthetic */ GatewayMap $payload;
        final /* synthetic */ Session $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24803(Session session, GatewayMap gatewayMap, b<? super C24803> bVar) {
            super(1, bVar);
            this.$session = session;
            this.$payload = gatewayMap;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new C24803(this.$session, this.$payload, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable b<? super GatewayMap> bVar) {
            return ((C24803) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                GatewayAPI gatewayAPI = GatewayAPI.INSTANCE;
                Session session = this.$session;
                GatewayMap gatewayMap = this.$payload;
                this.label = 1;
                obj = gatewayAPI.updateSession(session, gatewayMap, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$updateSession$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C24814 extends C2986p implements Function1<GatewayMap, Unit> {
        public C24814(Object obj) {
            super(1, obj, GatewayCallback.class, "onSuccess", "onSuccess(Lcom/mastercard/gateway/android/sdk/GatewayMap;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GatewayMap gatewayMap) {
            invoke2(gatewayMap);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull GatewayMap p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onSuccess(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GatewayAPI$updateSession$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: API.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C24825 extends C2986p implements Function1<Throwable, Unit> {
        public C24825(Object obj) {
            super(1, obj, GatewayCallback.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Throwable p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GatewayCallback) this.receiver).onError(p10);
        }
    }

    private GatewayAPI() {
    }

    public static final void authenticatePayer(@NotNull Session session, @NotNull String transactionId, @NotNull GatewayMap payload, @NotNull GatewayCallback callback) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        INSTANCE.authenticatePayer(session, transactionId, payload, new AnonymousClass4(callback), new AnonymousClass5(callback));
    }

    public static final void initiateAuthentication(@NotNull Session session, @NotNull String transactionId, @NotNull GatewayCallback callback) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        initiateAuthentication$default(session, transactionId, null, callback, 4, null);
    }

    public static final void initiateAuthentication(@NotNull Session session, @NotNull String transactionId, @NotNull GatewayMap payload, @NotNull GatewayCallback callback) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        INSTANCE.initiateAuthentication(session, transactionId, payload, new C24784(callback), new C24795(callback));
    }

    public static /* synthetic */ Object initiateAuthentication$default(GatewayAPI gatewayAPI, Session session, String str, GatewayMap gatewayMap, b bVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gatewayMap = new GatewayMap();
        }
        return gatewayAPI.initiateAuthentication(session, str, gatewayMap, (b<? super GatewayMap>) bVar);
    }

    public static /* synthetic */ void initiateAuthentication$default(GatewayAPI gatewayAPI, Session session, String str, GatewayMap gatewayMap, Function1 function1, Function1 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gatewayMap = new GatewayMap();
        }
        gatewayAPI.initiateAuthentication(session, str, gatewayMap, function1, function2);
    }

    public static /* synthetic */ void initiateAuthentication$default(Session session, String str, GatewayMap gatewayMap, GatewayCallback gatewayCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gatewayMap = new GatewayMap();
        }
        initiateAuthentication(session, str, gatewayMap, gatewayCallback);
    }

    public static final void updateSession(@NotNull Session session, @NotNull GatewayMap payload, @NotNull GatewayCallback callback) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        updateSession(session, payload, new C24814(callback), new C24825(callback));
    }

    public static final void updateSession(@NotNull Session session, @NotNull GatewayMap payload, @NotNull Function1<? super GatewayMap, Unit> success, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        CoroutineWrapper.INSTANCE.io(success, error, new C24803(session, payload, null));
    }

    @NotNull
    public final String authHeader$gateway_android_release(@NotNull Session session) {
        Intrinsics.checkNotNullParameter(session, "<this>");
        byte[] bytes = j.m("merchant.", GatewaySDK.INSTANCE.getMerchantId$gateway_android_release(), ":", session.getId()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return l.k("Basic ", Base64.encodeToString(bytes, 2));
    }

    @Nullable
    public final Object authenticatePayer(@NotNull Session session, @NotNull String str, @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar) {
        GatewayService gatewayService$gateway_android_release = getGatewayService$gateway_android_release();
        String apiVersion = session.getApiVersion();
        String merchantId$gateway_android_release = GatewaySDK.INSTANCE.getMerchantId$gateway_android_release();
        String orderId = session.getOrderId();
        String strAuthHeader$gateway_android_release = authHeader$gateway_android_release(session);
        gatewayMap.set("apiOperation", "AUTHENTICATE_PAYER");
        gatewayMap.set("session.id", session.getId());
        Unit unit = Unit.f31176a;
        return gatewayService$gateway_android_release.authentication(apiVersion, merchantId$gateway_android_release, orderId, str, strAuthHeader$gateway_android_release, gatewayMap, bVar);
    }

    public final void authenticatePayer(@NotNull Session session, @NotNull String transactionId, @NotNull GatewayMap payload, @NotNull Function1<? super GatewayMap, Unit> success, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        CoroutineWrapper.INSTANCE.io(success, error, new AnonymousClass3(session, transactionId, payload, null));
    }

    @Nullable
    public final Object challengeComplete$gateway_android_release(@NotNull String str, @NotNull b<? super String> bVar) {
        return getChallengeCompleteService$gateway_android_release().challengeComplete(str, bVar);
    }

    @NotNull
    public final ChallengeCompleteService getChallengeCompleteService$gateway_android_release() {
        ChallengeCompleteService challengeCompleteService2 = challengeCompleteService;
        if (challengeCompleteService2 != null) {
            return challengeCompleteService2;
        }
        Intrinsics.l("challengeCompleteService");
        throw null;
    }

    @NotNull
    public final GatewayService getGatewayService$gateway_android_release() {
        GatewayService gatewayService2 = gatewayService;
        if (gatewayService2 != null) {
            return gatewayService2;
        }
        Intrinsics.l("gatewayService");
        throw null;
    }

    public final boolean getInitialized$gateway_android_release() {
        return initialized;
    }

    public final void initialize$gateway_android_release(@NotNull GatewayRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        if (initialized) {
            return;
        }
        ServiceProvider serviceProvider = ServiceProvider.INSTANCE;
        setGatewayService$gateway_android_release(serviceProvider.buildGatewayService(region));
        setChallengeCompleteService$gateway_android_release(serviceProvider.buildChallengeCompleteApi(region));
        initialized = true;
    }

    @Nullable
    public final Object initiateAuthentication(@NotNull Session session, @NotNull String str, @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar) {
        GatewayService gatewayService$gateway_android_release = getGatewayService$gateway_android_release();
        String apiVersion = session.getApiVersion();
        String merchantId$gateway_android_release = GatewaySDK.INSTANCE.getMerchantId$gateway_android_release();
        String orderId = session.getOrderId();
        String strAuthHeader$gateway_android_release = authHeader$gateway_android_release(session);
        gatewayMap.set("apiOperation", "INITIATE_AUTHENTICATION");
        gatewayMap.set("session.id", session.getId());
        Unit unit = Unit.f31176a;
        return gatewayService$gateway_android_release.authentication(apiVersion, merchantId$gateway_android_release, orderId, str, strAuthHeader$gateway_android_release, gatewayMap, bVar);
    }

    public final void initiateAuthentication(@NotNull Session session, @NotNull String transactionId, @NotNull GatewayMap payload, @NotNull Function1<? super GatewayMap, Unit> success, @NotNull Function1<? super Throwable, Unit> error) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        CoroutineWrapper.INSTANCE.io(success, error, new C24773(session, transactionId, payload, null));
    }

    public final void setChallengeCompleteService$gateway_android_release(@NotNull ChallengeCompleteService challengeCompleteService2) {
        Intrinsics.checkNotNullParameter(challengeCompleteService2, "<set-?>");
        challengeCompleteService = challengeCompleteService2;
    }

    public final void setGatewayService$gateway_android_release(@NotNull GatewayService gatewayService2) {
        Intrinsics.checkNotNullParameter(gatewayService2, "<set-?>");
        gatewayService = gatewayService2;
    }

    @Nullable
    public final Object updateSession(@NotNull Session session, @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar) {
        GatewayService gatewayService$gateway_android_release = getGatewayService$gateway_android_release();
        String apiVersion = session.getApiVersion();
        String merchantId$gateway_android_release = GatewaySDK.INSTANCE.getMerchantId$gateway_android_release();
        String id2 = session.getId();
        String strAuthHeader$gateway_android_release = authHeader$gateway_android_release(session);
        gatewayMap.set("device.browser", BuildConfig.USER_AGENT);
        Unit unit = Unit.f31176a;
        return gatewayService$gateway_android_release.updateSession(apiVersion, merchantId$gateway_android_release, id2, strAuthHeader$gateway_android_release, gatewayMap, bVar);
    }
}
