package com.stripe.android;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import com.google.android.instantapps.InstantApps;
import com.stripe.android.PaymentController;
import com.stripe.android.PaymentRelayStarter;
import com.stripe.android.core.Logger;
import com.stripe.android.core.exception.APIConnectionException;
import com.stripe.android.core.exception.APIException;
import com.stripe.android.core.exception.InvalidRequestException;
import com.stripe.android.core.injection.NamedConstantsKt;
import com.stripe.android.core.networking.AnalyticsRequestExecutor;
import com.stripe.android.core.networking.DefaultAnalyticsRequestExecutor;
import com.stripe.android.core.networking.RetryDelaySupplier;
import com.stripe.android.exception.AuthenticationException;
import com.stripe.android.model.AlipayAuthResult;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.ConfirmSetupIntentParams;
import com.stripe.android.model.ConfirmStripeIntentParams;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.Source;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.model.WeChatPayNextAction;
import com.stripe.android.networking.AlipayRepository;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.DefaultAlipayRepository;
import com.stripe.android.networking.PaymentAnalyticsEvent;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.payments.DefaultReturnUrl;
import com.stripe.android.payments.PaymentFlowFailureMessageFactory;
import com.stripe.android.payments.PaymentFlowResult;
import com.stripe.android.payments.PaymentIntentFlowResultProcessor;
import com.stripe.android.payments.SetupIntentFlowResultProcessor;
import com.stripe.android.payments.core.authentication.DefaultPaymentAuthenticatorRegistry;
import com.stripe.android.payments.core.authentication.PaymentAuthenticatorRegistry;
import com.stripe.android.view.AuthActivityStarterHost;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: StripePaymentController.kt */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 k2\u00020\u0001:\u0001kB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f¢\u0006\u0002\u0010\u0014J)\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0082@ø\u0001\u0000¢\u0006\u0002\u00101J)\u00102\u001a\u00020*2\u0006\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u00105J!\u00106\u001a\u00020,2\u0006\u00107\u001a\u0002042\u0006\u0010/\u001a\u000200H\u0082@ø\u0001\u0000¢\u0006\u0002\u00108J!\u00109\u001a\u00020:2\u0006\u00107\u001a\u00020;2\u0006\u0010/\u001a\u000200H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010<J!\u0010=\u001a\u00020>2\u0006\u00103\u001a\u0002042\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010CJ\u0019\u0010D\u001a\u00020*2\u0006\u0010A\u001a\u00020BH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010CJ\u0019\u0010E\u001a\u00020F2\u0006\u0010A\u001a\u00020BH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010CJ)\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010NJ)\u0010O\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u0010P\u001a\u00020Q2\u0006\u0010/\u001a\u000200H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010RJ\u0012\u0010S\u001a\u00020H2\b\u0010T\u001a\u0004\u0018\u00010\u0006H\u0002J)\u0010U\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u0010V\u001a\u00020@2\u0006\u0010/\u001a\u000200H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010WJ\u001e\u0010X\u001a\u00020H2\u0006\u0010Y\u001a\u00020Z2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\H\u0016J\u001a\u0010^\u001a\u00020\n2\u0006\u0010J\u001a\u00020K2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u001a\u0010_\u001a\u00020\n2\u0006\u0010J\u001a\u00020K2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J\u001a\u0010`\u001a\u00020\n2\u0006\u0010J\u001a\u00020K2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J1\u0010a\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u0010b\u001a\u00020\u00062\u0006\u0010/\u001a\u0002002\u0006\u0010c\u001a\u00020dH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010eJ)\u0010f\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u0010V\u001a\u00020@2\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010WJ)\u0010g\u001a\u00020H2\u0006\u0010I\u001a\u00020#2\u0006\u00107\u001a\u00020h2\u0006\u0010/\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020HH\u0016R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006l"}, d2 = {"Lcom/stripe/android/StripePaymentController;", "Lcom/stripe/android/PaymentController;", "context", "Landroid/content/Context;", "publishableKeyProvider", "Lkotlin/Function0;", "", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", NamedConstantsKt.ENABLE_LOGGING, "", "workContext", "Lkotlin/coroutines/CoroutineContext;", "analyticsRequestExecutor", "Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;", "paymentAnalyticsRequestFactory", "Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;", "alipayRepository", "Lcom/stripe/android/networking/AlipayRepository;", "uiContext", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lcom/stripe/android/networking/StripeRepository;ZLkotlin/coroutines/CoroutineContext;Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;Lcom/stripe/android/networking/AlipayRepository;Lkotlin/coroutines/CoroutineContext;)V", "authenticatorRegistry", "Lcom/stripe/android/payments/core/authentication/PaymentAuthenticatorRegistry;", "defaultReturnUrl", "Lcom/stripe/android/payments/DefaultReturnUrl;", "failureMessageFactory", "Lcom/stripe/android/payments/PaymentFlowFailureMessageFactory;", com.stripe.android.payments.core.injection.NamedConstantsKt.IS_INSTANT_APP, "paymentIntentFlowResultProcessor", "Lcom/stripe/android/payments/PaymentIntentFlowResultProcessor;", "paymentRelayLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/stripe/android/PaymentRelayStarter$Args;", "paymentRelayStarterFactory", "Lkotlin/Function1;", "Lcom/stripe/android/view/AuthActivityStarterHost;", "Lcom/stripe/android/PaymentRelayStarter;", "setupIntentFlowResultProcessor", "Lcom/stripe/android/payments/SetupIntentFlowResultProcessor;", "threeDs1IntentReturnUrlMap", "", "authenticateAlipay", "Lcom/stripe/android/PaymentIntentResult;", "paymentIntent", "Lcom/stripe/android/model/PaymentIntent;", "authenticator", "Lcom/stripe/android/AlipayAuthenticator;", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "(Lcom/stripe/android/model/PaymentIntent;Lcom/stripe/android/AlipayAuthenticator;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmAndAuthenticateAlipay", "confirmPaymentIntentParams", "Lcom/stripe/android/model/ConfirmPaymentIntentParams;", "(Lcom/stripe/android/model/ConfirmPaymentIntentParams;Lcom/stripe/android/AlipayAuthenticator;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentIntent", "confirmStripeIntentParams", "(Lcom/stripe/android/model/ConfirmPaymentIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmSetupIntent", "Lcom/stripe/android/model/SetupIntent;", "Lcom/stripe/android/model/ConfirmSetupIntentParams;", "(Lcom/stripe/android/model/ConfirmSetupIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmWeChatPay", "Lcom/stripe/android/model/WeChatPayNextAction;", "getAuthenticateSourceResult", "Lcom/stripe/android/model/Source;", "data", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentIntentResult", "getSetupIntentResult", "Lcom/stripe/android/SetupIntentResult;", "handleError", "", "host", "requestCode", "", "throwable", "", "(Lcom/stripe/android/view/AuthActivityStarterHost;ILjava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleNextAction", "stripeIntent", "Lcom/stripe/android/model/StripeIntent;", "(Lcom/stripe/android/view/AuthActivityStarterHost;Lcom/stripe/android/model/StripeIntent;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logReturnUrl", "returnUrl", "onSourceRetrieved", "source", "(Lcom/stripe/android/view/AuthActivityStarterHost;Lcom/stripe/android/model/Source;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerLaunchersWithActivityResultCaller", "activityResultCaller", "Landroidx/activity/result/ActivityResultCaller;", "activityResultCallback", "Landroidx/activity/result/ActivityResultCallback;", "Lcom/stripe/android/payments/PaymentFlowResult$Unvalidated;", "shouldHandlePaymentResult", "shouldHandleSetupResult", "shouldHandleSourceResult", "startAuth", "clientSecret", "type", "Lcom/stripe/android/PaymentController$StripeIntentType;", "(Lcom/stripe/android/view/AuthActivityStarterHost;Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/PaymentController$StripeIntentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startAuthenticateSource", "startConfirmAndAuth", "Lcom/stripe/android/model/ConfirmStripeIntentParams;", "(Lcom/stripe/android/view/AuthActivityStarterHost;Lcom/stripe/android/model/ConfirmStripeIntentParams;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregisterLaunchers", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StripePaymentController implements PaymentController {
    public static final int PAYMENT_REQUEST_CODE = 50000;
    private static final String REQUIRED_ERROR = "API request returned an invalid response.";
    public static final int SETUP_REQUEST_CODE = 50001;
    public static final int SOURCE_REQUEST_CODE = 50002;
    private final AlipayRepository alipayRepository;
    private final AnalyticsRequestExecutor analyticsRequestExecutor;
    private final PaymentAuthenticatorRegistry authenticatorRegistry;
    private final DefaultReturnUrl defaultReturnUrl;
    private final boolean enableLogging;
    private final PaymentFlowFailureMessageFactory failureMessageFactory;
    private final boolean isInstantApp;
    private final PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
    private final PaymentIntentFlowResultProcessor paymentIntentFlowResultProcessor;
    private ActivityResultLauncher<PaymentRelayStarter.Args> paymentRelayLauncher;
    private final Function1<AuthActivityStarterHost, PaymentRelayStarter> paymentRelayStarterFactory;
    private final Function0<String> publishableKeyProvider;
    private final SetupIntentFlowResultProcessor setupIntentFlowResultProcessor;
    private final StripeRepository stripeRepository;
    private final Map<String, String> threeDs1IntentReturnUrlMap;
    private final CoroutineContext uiContext;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> EXPAND_PAYMENT_METHOD = CollectionsKt.listOf("payment_method");
    private static final long CHALLENGE_DELAY = TimeUnit.SECONDS.toMillis(2);

    /* compiled from: StripePaymentController.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentController.StripeIntentType.values().length];
            iArr[PaymentController.StripeIntentType.PaymentIntent.ordinal()] = 1;
            iArr[PaymentController.StripeIntentType.SetupIntent.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final PaymentController create(Context context, String str, StripeRepository stripeRepository) {
        return INSTANCE.create(context, str, stripeRepository);
    }

    @JvmStatic
    public static final PaymentController create(Context context, String str, StripeRepository stripeRepository, boolean z) {
        return INSTANCE.create(context, str, stripeRepository, z);
    }

    @Override // com.stripe.android.PaymentController
    public boolean shouldHandlePaymentResult(int requestCode, Intent data) {
        return requestCode == 50000 && data != null;
    }

    @Override // com.stripe.android.PaymentController
    public boolean shouldHandleSetupResult(int requestCode, Intent data) {
        return requestCode == 50001 && data != null;
    }

    @Override // com.stripe.android.PaymentController
    public boolean shouldHandleSourceResult(int requestCode, Intent data) {
        return requestCode == 50002 && data != null;
    }

    public StripePaymentController(Context context, Function0<String> publishableKeyProvider, StripeRepository stripeRepository, boolean z, CoroutineContext workContext, AnalyticsRequestExecutor analyticsRequestExecutor, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, AlipayRepository alipayRepository, CoroutineContext uiContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(alipayRepository, "alipayRepository");
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        this.publishableKeyProvider = publishableKeyProvider;
        this.stripeRepository = stripeRepository;
        this.enableLogging = z;
        this.analyticsRequestExecutor = analyticsRequestExecutor;
        this.paymentAnalyticsRequestFactory = paymentAnalyticsRequestFactory;
        this.alipayRepository = alipayRepository;
        this.uiContext = uiContext;
        this.failureMessageFactory = new PaymentFlowFailureMessageFactory(context);
        this.paymentIntentFlowResultProcessor = new PaymentIntentFlowResultProcessor(context, publishableKeyProvider, stripeRepository, Logger.INSTANCE.getInstance(z), workContext, new RetryDelaySupplier());
        this.setupIntentFlowResultProcessor = new SetupIntentFlowResultProcessor(context, publishableKeyProvider, stripeRepository, Logger.INSTANCE.getInstance(z), workContext);
        this.defaultReturnUrl = DefaultReturnUrl.INSTANCE.create(context);
        boolean isInstantApp = InstantApps.isInstantApp(context);
        this.isInstantApp = isInstantApp;
        this.paymentRelayStarterFactory = new Function1<AuthActivityStarterHost, PaymentRelayStarter>() { // from class: com.stripe.android.StripePaymentController$paymentRelayStarterFactory$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final PaymentRelayStarter invoke(AuthActivityStarterHost host) {
                ActivityResultLauncher activityResultLauncher;
                Intrinsics.checkNotNullParameter(host, "host");
                activityResultLauncher = StripePaymentController.this.paymentRelayLauncher;
                PaymentRelayStarter.Modern modern = activityResultLauncher == null ? null : new PaymentRelayStarter.Modern(activityResultLauncher);
                if (modern != null) {
                    return modern;
                }
                return new PaymentRelayStarter.Legacy(host);
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.threeDs1IntentReturnUrlMap = linkedHashMap;
        this.authenticatorRegistry = DefaultPaymentAuthenticatorRegistry.INSTANCE.createInstance(context, stripeRepository, analyticsRequestExecutor, paymentAnalyticsRequestFactory, z, workContext, uiContext, linkedHashMap, publishableKeyProvider, paymentAnalyticsRequestFactory.getDefaultProductUsageTokens$payments_core_release(), isInstantApp);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ StripePaymentController(Context context, final Function0 function0, StripeRepository stripeRepository, boolean z, CoroutineContext coroutineContext, AnalyticsRequestExecutor analyticsRequestExecutor, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, AlipayRepository alipayRepository, CoroutineContext coroutineContext2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, stripeRepository, r6, r7, r8, r9, (i & 128) != 0 ? new DefaultAlipayRepository(stripeRepository) : alipayRepository, (i & 256) != 0 ? Dispatchers.getMain() : coroutineContext2);
        PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory2;
        boolean z2 = (i & 8) != 0 ? false : z;
        CoroutineContext io2 = (i & 16) != 0 ? Dispatchers.getIO() : coroutineContext;
        AnalyticsRequestExecutor defaultAnalyticsRequestExecutor = (i & 32) != 0 ? new DefaultAnalyticsRequestExecutor(Logger.INSTANCE.getInstance(z2), io2) : analyticsRequestExecutor;
        if ((i & 64) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "constructor(\n    context…nvalid response.\"\n    }\n}");
            paymentAnalyticsRequestFactory2 = new PaymentAnalyticsRequestFactory(applicationContext, new Provider() { // from class: com.stripe.android.StripePaymentController$$ExternalSyntheticLambda0
                @Override // javax.inject.Provider
                public final Object get() {
                    String m4531_init_$lambda0;
                    m4531_init_$lambda0 = StripePaymentController.m4531_init_$lambda0(Function0.this);
                    return m4531_init_$lambda0;
                }
            });
        } else {
            paymentAnalyticsRequestFactory2 = paymentAnalyticsRequestFactory;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-0, reason: not valid java name */
    public static final String m4531_init_$lambda0(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (String) tmp0.invoke();
    }

    @Override // com.stripe.android.PaymentController
    public void registerLaunchersWithActivityResultCaller(ActivityResultCaller activityResultCaller, ActivityResultCallback<PaymentFlowResult.Unvalidated> activityResultCallback) {
        Intrinsics.checkNotNullParameter(activityResultCaller, "activityResultCaller");
        Intrinsics.checkNotNullParameter(activityResultCallback, "activityResultCallback");
        this.paymentRelayLauncher = activityResultCaller.registerForActivityResult(new PaymentRelayContract(), activityResultCallback);
        this.authenticatorRegistry.onNewActivityResultCaller(activityResultCaller, activityResultCallback);
    }

    @Override // com.stripe.android.PaymentController
    public void unregisterLaunchers() {
        ActivityResultLauncher<PaymentRelayStarter.Args> activityResultLauncher = this.paymentRelayLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        this.paymentRelayLauncher = null;
        this.authenticatorRegistry.onLauncherInvalidated();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(9:5|6|7|(2:62|(1:(1:(3:69|37|38)(2:67|68))(4:70|71|72|49))(4:73|74|75|20))(5:9|(1:11)(4:55|(1:57)|61|(1:60))|12|13|(2:15|(1:17)(2:19|20))(2:43|(2:45|(1:47)(2:48|49))(2:50|51)))|21|22|(4:24|(3:30|(1:32)|33)|34|(1:36))(2:39|(1:41))|37|38))|79|6|7|(0)(0)|21|22|(0)(0)|37|38|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a0, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r2) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d4, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0080  */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31, types: [com.stripe.android.model.ConfirmSetupIntentParams] */
    /* JADX WARN: Type inference failed for: r2v36, types: [com.stripe.android.model.ConfirmPaymentIntentParams] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object startConfirmAndAuth(AuthActivityStarterHost authActivityStarterHost, ConfirmStripeIntentParams confirmStripeIntentParams, ApiRequest.Options options, Continuation<? super Unit> continuation) {
        StripePaymentController$startConfirmAndAuth$1 stripePaymentController$startConfirmAndAuth$1;
        ?? r2;
        Object m4812constructorimpl;
        String str;
        StripePaymentController stripePaymentController;
        Throwable m4815exceptionOrNullimpl;
        String id;
        String str2;
        Object obj;
        String str3;
        Object obj2;
        StripePaymentController stripePaymentController2;
        StripeIntent stripeIntent;
        StripePaymentController stripePaymentController3;
        if (continuation instanceof StripePaymentController$startConfirmAndAuth$1) {
            stripePaymentController$startConfirmAndAuth$1 = (StripePaymentController$startConfirmAndAuth$1) continuation;
            if ((stripePaymentController$startConfirmAndAuth$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$startConfirmAndAuth$1.label -= Integer.MIN_VALUE;
                ?? r13 = stripePaymentController$startConfirmAndAuth$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r2 = stripePaymentController$startConfirmAndAuth$1.label;
                ?? r5 = 2;
                r5 = 2;
                if (r2 != 0) {
                    ResultKt.throwOnFailure(r13);
                    logReturnUrl(confirmStripeIntentParams.getReturnUrl());
                    if (this.isInstantApp) {
                        r13 = confirmStripeIntentParams.getReturnUrl();
                    } else {
                        String returnUrl = confirmStripeIntentParams.getReturnUrl();
                        String str4 = returnUrl;
                        if (str4 != null) {
                            r13 = returnUrl;
                        }
                        r13 = 0;
                        if (r13 == 0) {
                            r13 = this.defaultReturnUrl.getValue();
                        }
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripePaymentController stripePaymentController4 = this;
                        if (confirmStripeIntentParams instanceof ConfirmPaymentIntentParams) {
                            ((ConfirmPaymentIntentParams) confirmStripeIntentParams).setReturnUrl(r13);
                            stripePaymentController$startConfirmAndAuth$1.L$0 = this;
                            stripePaymentController$startConfirmAndAuth$1.L$1 = authActivityStarterHost;
                            stripePaymentController$startConfirmAndAuth$1.L$2 = confirmStripeIntentParams;
                            stripePaymentController$startConfirmAndAuth$1.L$3 = options;
                            stripePaymentController$startConfirmAndAuth$1.L$4 = r13;
                            stripePaymentController$startConfirmAndAuth$1.label = 1;
                            obj = confirmPaymentIntent((ConfirmPaymentIntentParams) confirmStripeIntentParams, options, stripePaymentController$startConfirmAndAuth$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            stripePaymentController3 = this;
                            str2 = r13;
                            stripeIntent = (StripeIntent) obj;
                            r5 = stripePaymentController3;
                            r13 = str2;
                        } else {
                            if (!(confirmStripeIntentParams instanceof ConfirmSetupIntentParams)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ((ConfirmSetupIntentParams) confirmStripeIntentParams).setReturnUrl(r13);
                            stripePaymentController$startConfirmAndAuth$1.L$0 = this;
                            stripePaymentController$startConfirmAndAuth$1.L$1 = authActivityStarterHost;
                            stripePaymentController$startConfirmAndAuth$1.L$2 = confirmStripeIntentParams;
                            stripePaymentController$startConfirmAndAuth$1.L$3 = options;
                            stripePaymentController$startConfirmAndAuth$1.L$4 = r13;
                            stripePaymentController$startConfirmAndAuth$1.label = 2;
                            obj2 = confirmSetupIntent((ConfirmSetupIntentParams) confirmStripeIntentParams, options, stripePaymentController$startConfirmAndAuth$1);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            stripePaymentController2 = this;
                            str3 = r13;
                            stripeIntent = (StripeIntent) obj2;
                            r5 = stripePaymentController2;
                            r13 = str3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r5 = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        stripePaymentController = r5;
                        str = r13;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    try {
                    } catch (Throwable th2) {
                        r13 = authActivityStarterHost;
                        authActivityStarterHost = r2;
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        stripePaymentController = r5;
                        str = r13;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (r2 == 1) {
                        String str5 = (String) stripePaymentController$startConfirmAndAuth$1.L$4;
                        options = (ApiRequest.Options) stripePaymentController$startConfirmAndAuth$1.L$3;
                        confirmStripeIntentParams = (ConfirmStripeIntentParams) stripePaymentController$startConfirmAndAuth$1.L$2;
                        AuthActivityStarterHost authActivityStarterHost2 = (AuthActivityStarterHost) stripePaymentController$startConfirmAndAuth$1.L$1;
                        StripePaymentController stripePaymentController5 = (StripePaymentController) stripePaymentController$startConfirmAndAuth$1.L$0;
                        ResultKt.throwOnFailure(r13);
                        str2 = str5;
                        authActivityStarterHost = authActivityStarterHost2;
                        obj = r13;
                        stripePaymentController3 = stripePaymentController5;
                        stripeIntent = (StripeIntent) obj;
                        r5 = stripePaymentController3;
                        r13 = str2;
                    } else {
                        if (r2 != 2) {
                            if (r2 == 3 || r2 == 4) {
                                ResultKt.throwOnFailure(r13);
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        String str6 = (String) stripePaymentController$startConfirmAndAuth$1.L$4;
                        options = (ApiRequest.Options) stripePaymentController$startConfirmAndAuth$1.L$3;
                        confirmStripeIntentParams = (ConfirmStripeIntentParams) stripePaymentController$startConfirmAndAuth$1.L$2;
                        AuthActivityStarterHost authActivityStarterHost3 = (AuthActivityStarterHost) stripePaymentController$startConfirmAndAuth$1.L$1;
                        StripePaymentController stripePaymentController6 = (StripePaymentController) stripePaymentController$startConfirmAndAuth$1.L$0;
                        ResultKt.throwOnFailure(r13);
                        str3 = str6;
                        authActivityStarterHost = authActivityStarterHost3;
                        obj2 = r13;
                        stripePaymentController2 = stripePaymentController6;
                        stripeIntent = (StripeIntent) obj2;
                        r5 = stripePaymentController2;
                        r13 = str3;
                    }
                }
                m4812constructorimpl = Result.m4812constructorimpl(stripeIntent);
                stripePaymentController = r5;
                str = r13;
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    StripeIntent stripeIntent2 = (StripeIntent) m4812constructorimpl;
                    StripeIntent.NextActionData nextActionData = stripeIntent2.getNextActionData();
                    if (nextActionData != null && (nextActionData instanceof StripeIntent.NextActionData.SdkData.Use3DS1) && (id = stripeIntent2.getId()) != null) {
                        Map<String, String> map = stripePaymentController.threeDs1IntentReturnUrlMap;
                        String str7 = str;
                        if (str == null) {
                            str7 = "";
                        }
                        map.put(id, str7);
                    }
                    stripePaymentController$startConfirmAndAuth$1.L$0 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$1 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$2 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$3 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$4 = null;
                    stripePaymentController$startConfirmAndAuth$1.label = 3;
                    if (stripePaymentController.handleNextAction(authActivityStarterHost, stripeIntent2, options, stripePaymentController$startConfirmAndAuth$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    int requestCode$payments_core_release = INSTANCE.getRequestCode$payments_core_release(confirmStripeIntentParams);
                    stripePaymentController$startConfirmAndAuth$1.L$0 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$1 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$2 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$3 = null;
                    stripePaymentController$startConfirmAndAuth$1.L$4 = null;
                    stripePaymentController$startConfirmAndAuth$1.label = 4;
                    if (stripePaymentController.handleError(authActivityStarterHost, requestCode$payments_core_release, m4815exceptionOrNullimpl, stripePaymentController$startConfirmAndAuth$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        stripePaymentController$startConfirmAndAuth$1 = new StripePaymentController$startConfirmAndAuth$1(this, continuation);
        ?? r132 = stripePaymentController$startConfirmAndAuth$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = stripePaymentController$startConfirmAndAuth$1.label;
        ?? r52 = 2;
        r52 = 2;
        if (r2 != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl(stripeIntent);
        stripePaymentController = r52;
        str = r132;
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b A[PHI: r9
      0x006b: PHI (r9v6 java.lang.Object) = (r9v5 java.lang.Object), (r9v1 java.lang.Object) binds: [B:17:0x0068, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object confirmAndAuthenticateAlipay(ConfirmPaymentIntentParams confirmPaymentIntentParams, AlipayAuthenticator alipayAuthenticator, ApiRequest.Options options, Continuation<? super PaymentIntentResult> continuation) {
        StripePaymentController$confirmAndAuthenticateAlipay$1 stripePaymentController$confirmAndAuthenticateAlipay$1;
        int i;
        StripePaymentController stripePaymentController;
        if (continuation instanceof StripePaymentController$confirmAndAuthenticateAlipay$1) {
            stripePaymentController$confirmAndAuthenticateAlipay$1 = (StripePaymentController$confirmAndAuthenticateAlipay$1) continuation;
            if ((stripePaymentController$confirmAndAuthenticateAlipay$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$confirmAndAuthenticateAlipay$1.label -= Integer.MIN_VALUE;
                Object obj = stripePaymentController$confirmAndAuthenticateAlipay$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$confirmAndAuthenticateAlipay$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    stripePaymentController$confirmAndAuthenticateAlipay$1.L$0 = alipayAuthenticator;
                    stripePaymentController$confirmAndAuthenticateAlipay$1.L$1 = options;
                    stripePaymentController$confirmAndAuthenticateAlipay$1.L$2 = this;
                    stripePaymentController$confirmAndAuthenticateAlipay$1.label = 1;
                    obj = confirmPaymentIntent(confirmPaymentIntentParams, options, stripePaymentController$confirmAndAuthenticateAlipay$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stripePaymentController = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    stripePaymentController = (StripePaymentController) stripePaymentController$confirmAndAuthenticateAlipay$1.L$2;
                    options = (ApiRequest.Options) stripePaymentController$confirmAndAuthenticateAlipay$1.L$1;
                    alipayAuthenticator = (AlipayAuthenticator) stripePaymentController$confirmAndAuthenticateAlipay$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                stripePaymentController$confirmAndAuthenticateAlipay$1.L$0 = null;
                stripePaymentController$confirmAndAuthenticateAlipay$1.L$1 = null;
                stripePaymentController$confirmAndAuthenticateAlipay$1.L$2 = null;
                stripePaymentController$confirmAndAuthenticateAlipay$1.label = 2;
                obj = stripePaymentController.authenticateAlipay((PaymentIntent) obj, alipayAuthenticator, options, stripePaymentController$confirmAndAuthenticateAlipay$1);
                return obj != coroutine_suspended ? coroutine_suspended : obj;
            }
        }
        stripePaymentController$confirmAndAuthenticateAlipay$1 = new StripePaymentController$confirmAndAuthenticateAlipay$1(this, continuation);
        Object obj2 = stripePaymentController$confirmAndAuthenticateAlipay$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$confirmAndAuthenticateAlipay$1.label;
        if (i != 0) {
        }
        stripePaymentController$confirmAndAuthenticateAlipay$1.L$0 = null;
        stripePaymentController$confirmAndAuthenticateAlipay$1.L$1 = null;
        stripePaymentController$confirmAndAuthenticateAlipay$1.L$2 = null;
        stripePaymentController$confirmAndAuthenticateAlipay$1.label = 2;
        obj2 = stripePaymentController.authenticateAlipay((PaymentIntent) obj2, alipayAuthenticator, options, stripePaymentController$confirmAndAuthenticateAlipay$1);
        if (obj2 != coroutine_suspended2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object confirmWeChatPay(ConfirmPaymentIntentParams confirmPaymentIntentParams, ApiRequest.Options options, Continuation<? super WeChatPayNextAction> continuation) {
        StripePaymentController$confirmWeChatPay$1 stripePaymentController$confirmWeChatPay$1;
        int i;
        PaymentIntent paymentIntent;
        if (continuation instanceof StripePaymentController$confirmWeChatPay$1) {
            stripePaymentController$confirmWeChatPay$1 = (StripePaymentController$confirmWeChatPay$1) continuation;
            if ((stripePaymentController$confirmWeChatPay$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$confirmWeChatPay$1.label -= Integer.MIN_VALUE;
                Object obj = stripePaymentController$confirmWeChatPay$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$confirmWeChatPay$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    stripePaymentController$confirmWeChatPay$1.label = 1;
                    obj = confirmPaymentIntent(confirmPaymentIntentParams, options, stripePaymentController$confirmWeChatPay$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                paymentIntent = (PaymentIntent) obj;
                if (paymentIntent.getNextActionData() instanceof StripeIntent.NextActionData.WeChatPayRedirect) {
                    throw new IllegalArgumentException("Unable to confirm Payment Intent with WeChatPay SDK".toString());
                }
                return new WeChatPayNextAction(paymentIntent, ((StripeIntent.NextActionData.WeChatPayRedirect) paymentIntent.getNextActionData()).getWeChat());
            }
        }
        stripePaymentController$confirmWeChatPay$1 = new StripePaymentController$confirmWeChatPay$1(this, continuation);
        Object obj2 = stripePaymentController$confirmWeChatPay$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$confirmWeChatPay$1.label;
        if (i != 0) {
        }
        paymentIntent = (PaymentIntent) obj2;
        if (paymentIntent.getNextActionData() instanceof StripeIntent.NextActionData.WeChatPayRedirect) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object confirmPaymentIntent(ConfirmPaymentIntentParams confirmPaymentIntentParams, ApiRequest.Options options, Continuation<? super PaymentIntent> continuation) {
        StripePaymentController$confirmPaymentIntent$1 stripePaymentController$confirmPaymentIntent$1;
        Object obj;
        int i;
        if (continuation instanceof StripePaymentController$confirmPaymentIntent$1) {
            stripePaymentController$confirmPaymentIntent$1 = (StripePaymentController$confirmPaymentIntent$1) continuation;
            if ((stripePaymentController$confirmPaymentIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$confirmPaymentIntent$1.label -= Integer.MIN_VALUE;
                obj = stripePaymentController$confirmPaymentIntent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$confirmPaymentIntent$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    StripeRepository stripeRepository = this.stripeRepository;
                    ConfirmPaymentIntentParams withShouldUseStripeSdk = confirmPaymentIntentParams.withShouldUseStripeSdk(true);
                    List<String> list = EXPAND_PAYMENT_METHOD;
                    stripePaymentController$confirmPaymentIntent$1.label = 1;
                    obj = stripeRepository.confirmPaymentIntent$payments_core_release(withShouldUseStripeSdk, options, list, stripePaymentController$confirmPaymentIntent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    return obj;
                }
                throw new IllegalArgumentException("API request returned an invalid response.".toString());
            }
        }
        stripePaymentController$confirmPaymentIntent$1 = new StripePaymentController$confirmPaymentIntent$1(this, continuation);
        obj = stripePaymentController$confirmPaymentIntent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$confirmPaymentIntent$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object confirmSetupIntent(ConfirmSetupIntentParams confirmSetupIntentParams, ApiRequest.Options options, Continuation<? super SetupIntent> continuation) {
        StripePaymentController$confirmSetupIntent$1 stripePaymentController$confirmSetupIntent$1;
        Object obj;
        int i;
        if (continuation instanceof StripePaymentController$confirmSetupIntent$1) {
            stripePaymentController$confirmSetupIntent$1 = (StripePaymentController$confirmSetupIntent$1) continuation;
            if ((stripePaymentController$confirmSetupIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$confirmSetupIntent$1.label -= Integer.MIN_VALUE;
                obj = stripePaymentController$confirmSetupIntent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$confirmSetupIntent$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    StripeRepository stripeRepository = this.stripeRepository;
                    ConfirmSetupIntentParams withShouldUseStripeSdk = confirmSetupIntentParams.withShouldUseStripeSdk(true);
                    List<String> list = EXPAND_PAYMENT_METHOD;
                    stripePaymentController$confirmSetupIntent$1.label = 1;
                    obj = stripeRepository.confirmSetupIntent$payments_core_release(withShouldUseStripeSdk, options, list, stripePaymentController$confirmSetupIntent$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    return obj;
                }
                throw new IllegalArgumentException("API request returned an invalid response.".toString());
            }
        }
        stripePaymentController$confirmSetupIntent$1 = new StripePaymentController$confirmSetupIntent$1(this, continuation);
        obj = stripePaymentController$confirmSetupIntent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$confirmSetupIntent$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(5:5|6|7|(2:59|(1:(1:(3:66|30|31)(2:64|65))(4:67|68|69|22))(4:70|71|72|53))(5:9|10|11|12|(1:(4:15|16|17|(1:19)(2:21|22))(3:46|47|48))(2:49|(1:51)(2:52|53)))|(5:24|25|(2:27|(1:29))(4:32|(2:34|(1:36)(2:40|41))(1:42)|37|(1:39))|30|31)(2:43|44)))|76|6|7|(0)(0)|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e0 A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:22:0x00b5, B:24:0x00e0, B:43:0x00e5, B:44:0x00f0, B:53:0x00dc), top: B:7:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5 A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:22:0x00b5, B:24:0x00e0, B:43:0x00e5, B:44:0x00f0, B:53:0x00dc), top: B:7:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0080  */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object startAuth(AuthActivityStarterHost authActivityStarterHost, String str, ApiRequest.Options options, PaymentController.StripeIntentType stripeIntentType, Continuation<? super Unit> continuation) {
        StripePaymentController$startAuth$1 stripePaymentController$startAuth$1;
        ?? r3;
        Object m4812constructorimpl;
        PaymentController.StripeIntentType stripeIntentType2;
        StripePaymentController stripePaymentController;
        Throwable m4815exceptionOrNullimpl;
        int i;
        Object obj;
        Object obj2;
        StripePaymentController stripePaymentController2;
        StripeIntent stripeIntent;
        Object obj3;
        StripePaymentController stripePaymentController3;
        StripePaymentController stripePaymentController4;
        AuthActivityStarterHost authActivityStarterHost2 = authActivityStarterHost;
        ApiRequest.Options options2 = options;
        Object obj4 = stripeIntentType;
        if (continuation instanceof StripePaymentController$startAuth$1) {
            stripePaymentController$startAuth$1 = (StripePaymentController$startAuth$1) continuation;
            ?? r5 = -2147483648;
            r5 = -2147483648;
            ?? r4 = stripePaymentController$startAuth$1.label & Integer.MIN_VALUE;
            if (r4 != 0) {
                stripePaymentController$startAuth$1.label -= Integer.MIN_VALUE;
                StripePaymentController$startAuth$1 stripePaymentController$startAuth$12 = stripePaymentController$startAuth$1;
                Object obj5 = stripePaymentController$startAuth$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r3 = stripePaymentController$startAuth$12.label;
                int i2 = 4;
                if (r3 == 0) {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        obj4 = authActivityStarterHost2;
                        options2 = r3;
                        authActivityStarterHost2 = r4;
                        i2 = 1;
                        Result.Companion companion = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        stripePaymentController = r5;
                        stripeIntentType2 = obj4;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl == null) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (r3 == 1) {
                        PaymentController.StripeIntentType stripeIntentType3 = (PaymentController.StripeIntentType) stripePaymentController$startAuth$12.L$3;
                        ApiRequest.Options options3 = (ApiRequest.Options) stripePaymentController$startAuth$12.L$2;
                        AuthActivityStarterHost authActivityStarterHost3 = (AuthActivityStarterHost) stripePaymentController$startAuth$12.L$1;
                        StripePaymentController stripePaymentController5 = (StripePaymentController) stripePaymentController$startAuth$12.L$0;
                        ResultKt.throwOnFailure(obj5);
                        obj = stripeIntentType3;
                        options2 = options3;
                        authActivityStarterHost2 = authActivityStarterHost3;
                        i2 = 1;
                        stripePaymentController2 = stripePaymentController5;
                        stripeIntent = (StripeIntent) obj5;
                        stripePaymentController3 = stripePaymentController2;
                        obj3 = obj;
                    } else {
                        if (r3 != 2) {
                            if (r3 == 3 || r3 == 4) {
                                ResultKt.throwOnFailure(obj5);
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        PaymentController.StripeIntentType stripeIntentType4 = (PaymentController.StripeIntentType) stripePaymentController$startAuth$12.L$3;
                        ApiRequest.Options options4 = (ApiRequest.Options) stripePaymentController$startAuth$12.L$2;
                        AuthActivityStarterHost authActivityStarterHost4 = (AuthActivityStarterHost) stripePaymentController$startAuth$12.L$1;
                        StripePaymentController stripePaymentController6 = (StripePaymentController) stripePaymentController$startAuth$12.L$0;
                        ResultKt.throwOnFailure(obj5);
                        obj2 = stripeIntentType4;
                        options2 = options4;
                        authActivityStarterHost2 = authActivityStarterHost4;
                        i2 = 1;
                        stripePaymentController4 = stripePaymentController6;
                        stripeIntent = (StripeIntent) obj5;
                        stripePaymentController3 = stripePaymentController4;
                        obj3 = obj2;
                    }
                } else {
                    ResultKt.throwOnFailure(obj5);
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        StripePaymentController stripePaymentController7 = this;
                        int i3 = WhenMappings.$EnumSwitchMapping$0[stripeIntentType.ordinal()];
                        try {
                            if (i3 == 1) {
                                i2 = 1;
                                StripeRepository stripeRepository = this.stripeRepository;
                                stripePaymentController$startAuth$12.L$0 = this;
                                stripePaymentController$startAuth$12.L$1 = authActivityStarterHost2;
                                stripePaymentController$startAuth$12.L$2 = options2;
                                stripePaymentController$startAuth$12.L$3 = obj4;
                                stripePaymentController$startAuth$12.label = 1;
                                obj5 = StripeRepository.retrievePaymentIntent$default(stripeRepository, str, options, null, stripePaymentController$startAuth$12, 4, null);
                                if (obj5 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                stripePaymentController2 = this;
                                obj = obj4;
                                stripeIntent = (StripeIntent) obj5;
                                stripePaymentController3 = stripePaymentController2;
                                obj3 = obj;
                            } else {
                                if (i3 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                StripeRepository stripeRepository2 = this.stripeRepository;
                                stripePaymentController$startAuth$12.L$0 = this;
                                stripePaymentController$startAuth$12.L$1 = authActivityStarterHost2;
                                stripePaymentController$startAuth$12.L$2 = options2;
                                stripePaymentController$startAuth$12.L$3 = obj4;
                                stripePaymentController$startAuth$12.label = 2;
                                i2 = 1;
                                obj5 = StripeRepository.retrieveSetupIntent$default(stripeRepository2, str, options, null, stripePaymentController$startAuth$12, 4, null);
                                if (obj5 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                stripePaymentController4 = this;
                                obj2 = obj4;
                                stripeIntent = (StripeIntent) obj5;
                                stripePaymentController3 = stripePaymentController4;
                                obj3 = obj2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = this;
                            Result.Companion companion3 = Result.INSTANCE;
                            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            stripePaymentController = r5;
                            stripeIntentType2 = obj4;
                            m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                            if (m4815exceptionOrNullimpl == null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i2 = 1;
                    }
                }
                if (stripeIntent == null) {
                    m4812constructorimpl = Result.m4812constructorimpl(stripeIntent);
                    stripePaymentController = stripePaymentController3;
                    stripeIntentType2 = obj3;
                    m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        stripePaymentController$startAuth$12.L$0 = null;
                        stripePaymentController$startAuth$12.L$1 = null;
                        stripePaymentController$startAuth$12.L$2 = null;
                        stripePaymentController$startAuth$12.L$3 = null;
                        stripePaymentController$startAuth$12.label = 3;
                        if (stripePaymentController.handleNextAction(authActivityStarterHost2, (StripeIntent) m4812constructorimpl, options2, stripePaymentController$startAuth$12) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        int i4 = WhenMappings.$EnumSwitchMapping$0[stripeIntentType2.ordinal()];
                        if (i4 == i2) {
                            i = PAYMENT_REQUEST_CODE;
                        } else {
                            if (i4 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = SETUP_REQUEST_CODE;
                        }
                        stripePaymentController$startAuth$12.L$0 = null;
                        stripePaymentController$startAuth$12.L$1 = null;
                        stripePaymentController$startAuth$12.L$2 = null;
                        stripePaymentController$startAuth$12.L$3 = null;
                        stripePaymentController$startAuth$12.label = 4;
                        if (stripePaymentController.handleError(authActivityStarterHost2, i, m4815exceptionOrNullimpl, stripePaymentController$startAuth$12) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        stripePaymentController$startAuth$1 = new StripePaymentController$startAuth$1(this, continuation);
        StripePaymentController$startAuth$1 stripePaymentController$startAuth$122 = stripePaymentController$startAuth$1;
        Object obj52 = stripePaymentController$startAuth$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = stripePaymentController$startAuth$122.label;
        int i22 = 4;
        if (r3 == 0) {
        }
        if (stripeIntent == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0098 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:19:0x004c, B:21:0x0098, B:30:0x009f, B:31:0x00aa), top: B:18:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:19:0x004c, B:21:0x0098, B:30:0x009f, B:31:0x00aa), top: B:18:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object startAuthenticateSource(AuthActivityStarterHost authActivityStarterHost, Source source, ApiRequest.Options options, Continuation<? super Unit> continuation) {
        StripePaymentController$startAuthenticateSource$1 stripePaymentController$startAuthenticateSource$1;
        Object obj;
        int i;
        AuthActivityStarterHost authActivityStarterHost2;
        StripePaymentController stripePaymentController;
        AuthActivityStarterHost authActivityStarterHost3;
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        ApiRequest.Options options2 = options;
        if (continuation instanceof StripePaymentController$startAuthenticateSource$1) {
            stripePaymentController$startAuthenticateSource$1 = (StripePaymentController$startAuthenticateSource$1) continuation;
            if ((stripePaymentController$startAuthenticateSource$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$startAuthenticateSource$1.label -= Integer.MIN_VALUE;
                obj = stripePaymentController$startAuthenticateSource$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$startAuthenticateSource$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.AuthSourceStart, null, null, null, null, 30, null));
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        StripePaymentController stripePaymentController2 = this;
                        StripeRepository stripeRepository = this.stripeRepository;
                        String id = source.getId();
                        String str = "";
                        if (id == null) {
                            id = "";
                        }
                        String clientSecret = source.getClientSecret();
                        if (clientSecret != null) {
                            str = clientSecret;
                        }
                        stripePaymentController$startAuthenticateSource$1.L$0 = this;
                        authActivityStarterHost2 = authActivityStarterHost;
                        try {
                            stripePaymentController$startAuthenticateSource$1.L$1 = authActivityStarterHost2;
                            stripePaymentController$startAuthenticateSource$1.L$2 = options2;
                            stripePaymentController$startAuthenticateSource$1.label = 1;
                            obj = stripeRepository.retrieveSource$payments_core_release(id, str, options2, stripePaymentController$startAuthenticateSource$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            stripePaymentController = this;
                            authActivityStarterHost3 = authActivityStarterHost2;
                        } catch (Throwable th) {
                            th = th;
                            stripePaymentController = this;
                            Result.Companion companion2 = Result.INSTANCE;
                            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            authActivityStarterHost3 = authActivityStarterHost2;
                            m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                            if (m4815exceptionOrNullimpl == null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        authActivityStarterHost2 = authActivityStarterHost;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2 || i == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    options2 = (ApiRequest.Options) stripePaymentController$startAuthenticateSource$1.L$2;
                    authActivityStarterHost3 = (AuthActivityStarterHost) stripePaymentController$startAuthenticateSource$1.L$1;
                    stripePaymentController = (StripePaymentController) stripePaymentController$startAuthenticateSource$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        authActivityStarterHost2 = authActivityStarterHost3;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        authActivityStarterHost3 = authActivityStarterHost2;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl == null) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                if (obj == null) {
                    m4812constructorimpl = Result.m4812constructorimpl((Source) obj);
                    m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        stripePaymentController$startAuthenticateSource$1.L$0 = null;
                        stripePaymentController$startAuthenticateSource$1.L$1 = null;
                        stripePaymentController$startAuthenticateSource$1.L$2 = null;
                        stripePaymentController$startAuthenticateSource$1.label = 2;
                        if (stripePaymentController.onSourceRetrieved(authActivityStarterHost3, (Source) m4812constructorimpl, options2, stripePaymentController$startAuthenticateSource$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        stripePaymentController$startAuthenticateSource$1.L$0 = null;
                        stripePaymentController$startAuthenticateSource$1.L$1 = null;
                        stripePaymentController$startAuthenticateSource$1.L$2 = null;
                        stripePaymentController$startAuthenticateSource$1.label = 3;
                        if (stripePaymentController.handleError(authActivityStarterHost3, SOURCE_REQUEST_CODE, m4815exceptionOrNullimpl, stripePaymentController$startAuthenticateSource$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        stripePaymentController$startAuthenticateSource$1 = new StripePaymentController$startAuthenticateSource$1(this, continuation);
        obj = stripePaymentController$startAuthenticateSource$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$startAuthenticateSource$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onSourceRetrieved(AuthActivityStarterHost authActivityStarterHost, Source source, ApiRequest.Options options, Continuation<? super Unit> continuation) {
        Object authenticate = this.authenticatorRegistry.getAuthenticator(source).authenticate(authActivityStarterHost, source, options, continuation);
        return authenticate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? authenticate : Unit.INSTANCE;
    }

    @Override // com.stripe.android.PaymentController
    public Object getPaymentIntentResult(Intent intent, Continuation<? super PaymentIntentResult> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, IllegalArgumentException {
        return this.paymentIntentFlowResultProcessor.processResult(PaymentFlowResult.Unvalidated.INSTANCE.fromIntent(intent), continuation);
    }

    @Override // com.stripe.android.PaymentController
    public Object getSetupIntentResult(Intent intent, Continuation<? super SetupIntentResult> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, IllegalArgumentException {
        return this.setupIntentFlowResultProcessor.processResult(PaymentFlowResult.Unvalidated.INSTANCE.fromIntent(intent), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.stripe.android.PaymentController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAuthenticateSourceResult(Intent intent, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, IllegalArgumentException {
        StripePaymentController$getAuthenticateSourceResult$1 stripePaymentController$getAuthenticateSourceResult$1;
        Object obj;
        int i;
        if (continuation instanceof StripePaymentController$getAuthenticateSourceResult$1) {
            stripePaymentController$getAuthenticateSourceResult$1 = (StripePaymentController$getAuthenticateSourceResult$1) continuation;
            if ((stripePaymentController$getAuthenticateSourceResult$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$getAuthenticateSourceResult$1.label -= Integer.MIN_VALUE;
                obj = stripePaymentController$getAuthenticateSourceResult$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$getAuthenticateSourceResult$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentFlowResult.Unvalidated fromIntent = PaymentFlowResult.Unvalidated.INSTANCE.fromIntent(intent);
                    String sourceId$payments_core_release = fromIntent.getSourceId$payments_core_release();
                    if (sourceId$payments_core_release == null) {
                        sourceId$payments_core_release = "";
                    }
                    String clientSecret = fromIntent.getClientSecret();
                    String str = clientSecret != null ? clientSecret : "";
                    ApiRequest.Options options = new ApiRequest.Options(this.publishableKeyProvider.invoke(), fromIntent.getStripeAccountId$payments_core_release(), null, 4, null);
                    this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.AuthSourceResult, null, null, null, null, 30, null));
                    StripeRepository stripeRepository = this.stripeRepository;
                    stripePaymentController$getAuthenticateSourceResult$1.label = 1;
                    obj = stripeRepository.retrieveSource$payments_core_release(sourceId$payments_core_release, str, options, stripePaymentController$getAuthenticateSourceResult$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    return obj;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        stripePaymentController$getAuthenticateSourceResult$1 = new StripePaymentController$getAuthenticateSourceResult$1(this, continuation);
        obj = stripePaymentController$getAuthenticateSourceResult$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$getAuthenticateSourceResult$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object authenticateAlipay(PaymentIntent paymentIntent, AlipayAuthenticator alipayAuthenticator, ApiRequest.Options options, Continuation<? super PaymentIntentResult> continuation) {
        StripePaymentController$authenticateAlipay$1 stripePaymentController$authenticateAlipay$1;
        Object coroutine_suspended;
        int i;
        StripePaymentController stripePaymentController;
        String clientSecret;
        Object retrievePaymentIntent;
        int i2;
        if (continuation instanceof StripePaymentController$authenticateAlipay$1) {
            stripePaymentController$authenticateAlipay$1 = (StripePaymentController$authenticateAlipay$1) continuation;
            if ((stripePaymentController$authenticateAlipay$1.label & Integer.MIN_VALUE) != 0) {
                stripePaymentController$authenticateAlipay$1.label -= Integer.MIN_VALUE;
                Object obj = stripePaymentController$authenticateAlipay$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripePaymentController$authenticateAlipay$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AlipayRepository alipayRepository = this.alipayRepository;
                    stripePaymentController$authenticateAlipay$1.L$0 = this;
                    stripePaymentController$authenticateAlipay$1.L$1 = paymentIntent;
                    stripePaymentController$authenticateAlipay$1.L$2 = options;
                    stripePaymentController$authenticateAlipay$1.label = 1;
                    obj = alipayRepository.authenticate(paymentIntent, alipayAuthenticator, options, stripePaymentController$authenticateAlipay$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stripePaymentController = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = stripePaymentController$authenticateAlipay$1.I$0;
                        stripePaymentController = (StripePaymentController) stripePaymentController$authenticateAlipay$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            PaymentIntent paymentIntent2 = (PaymentIntent) obj;
                            return new PaymentIntentResult(paymentIntent2, i2, stripePaymentController.failureMessageFactory.create(paymentIntent2, i2));
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    options = (ApiRequest.Options) stripePaymentController$authenticateAlipay$1.L$2;
                    paymentIntent = (PaymentIntent) stripePaymentController$authenticateAlipay$1.L$1;
                    stripePaymentController = (StripePaymentController) stripePaymentController$authenticateAlipay$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                int outcome = ((AlipayAuthResult) obj).getOutcome();
                StripeRepository stripeRepository = stripePaymentController.stripeRepository;
                clientSecret = paymentIntent.getClientSecret();
                if (clientSecret == null) {
                    clientSecret = "";
                }
                List<String> list = EXPAND_PAYMENT_METHOD;
                stripePaymentController$authenticateAlipay$1.L$0 = stripePaymentController;
                stripePaymentController$authenticateAlipay$1.L$1 = null;
                stripePaymentController$authenticateAlipay$1.L$2 = null;
                stripePaymentController$authenticateAlipay$1.I$0 = outcome;
                stripePaymentController$authenticateAlipay$1.label = 2;
                retrievePaymentIntent = stripeRepository.retrievePaymentIntent(clientSecret, options, list, stripePaymentController$authenticateAlipay$1);
                if (retrievePaymentIntent != coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = retrievePaymentIntent;
                i2 = outcome;
                if (obj == null) {
                }
            }
        }
        stripePaymentController$authenticateAlipay$1 = new StripePaymentController$authenticateAlipay$1(this, continuation);
        Object obj2 = stripePaymentController$authenticateAlipay$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripePaymentController$authenticateAlipay$1.label;
        if (i != 0) {
        }
        int outcome2 = ((AlipayAuthResult) obj2).getOutcome();
        StripeRepository stripeRepository2 = stripePaymentController.stripeRepository;
        clientSecret = paymentIntent.getClientSecret();
        if (clientSecret == null) {
        }
        List<String> list2 = EXPAND_PAYMENT_METHOD;
        stripePaymentController$authenticateAlipay$1.L$0 = stripePaymentController;
        stripePaymentController$authenticateAlipay$1.L$1 = null;
        stripePaymentController$authenticateAlipay$1.L$2 = null;
        stripePaymentController$authenticateAlipay$1.I$0 = outcome2;
        stripePaymentController$authenticateAlipay$1.label = 2;
        retrievePaymentIntent = stripeRepository2.retrievePaymentIntent(clientSecret, options, list2, stripePaymentController$authenticateAlipay$1);
        if (retrievePaymentIntent != coroutine_suspended) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleError(AuthActivityStarterHost authActivityStarterHost, int i, Throwable th, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(this.uiContext, new StripePaymentController$handleError$2(this, authActivityStarterHost, th, i, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Override // com.stripe.android.PaymentController
    public Object handleNextAction(AuthActivityStarterHost authActivityStarterHost, StripeIntent stripeIntent, ApiRequest.Options options, Continuation<? super Unit> continuation) {
        Object authenticate = this.authenticatorRegistry.getAuthenticator(stripeIntent).authenticate(authActivityStarterHost, stripeIntent, options, continuation);
        return authenticate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? authenticate : Unit.INSTANCE;
    }

    private final void logReturnUrl(String returnUrl) {
        PaymentAnalyticsEvent paymentAnalyticsEvent;
        if (Intrinsics.areEqual(returnUrl, this.defaultReturnUrl.getValue())) {
            paymentAnalyticsEvent = PaymentAnalyticsEvent.ConfirmReturnUrlDefault;
        } else if (returnUrl == null) {
            paymentAnalyticsEvent = PaymentAnalyticsEvent.ConfirmReturnUrlNull;
        } else {
            paymentAnalyticsEvent = PaymentAnalyticsEvent.ConfirmReturnUrlCustom;
        }
        this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, paymentAnalyticsEvent, null, null, null, null, 30, null));
    }

    /* compiled from: StripePaymentController.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0002\b\u001dR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/stripe/android/StripePaymentController$Companion;", "", "()V", "CHALLENGE_DELAY", "", "getCHALLENGE_DELAY$payments_core_release", "()J", "EXPAND_PAYMENT_METHOD", "", "", "getEXPAND_PAYMENT_METHOD$payments_core_release", "()Ljava/util/List;", "PAYMENT_REQUEST_CODE", "", "REQUIRED_ERROR", "SETUP_REQUEST_CODE", "SOURCE_REQUEST_CODE", "create", "Lcom/stripe/android/PaymentController;", "context", "Landroid/content/Context;", com.stripe.android.payments.core.injection.NamedConstantsKt.PUBLISHABLE_KEY, "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", NamedConstantsKt.ENABLE_LOGGING, "", "getRequestCode", "params", "Lcom/stripe/android/model/ConfirmStripeIntentParams;", "getRequestCode$payments_core_release", "intent", "Lcom/stripe/android/model/StripeIntent;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PaymentController create(Context context, String publishableKey, StripeRepository stripeRepository) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(publishableKey, "publishableKey");
            Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
            return create$default(this, context, publishableKey, stripeRepository, false, 8, null);
        }

        private Companion() {
        }

        public final /* synthetic */ int getRequestCode$payments_core_release(StripeIntent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent instanceof PaymentIntent ? StripePaymentController.PAYMENT_REQUEST_CODE : StripePaymentController.SETUP_REQUEST_CODE;
        }

        public final /* synthetic */ int getRequestCode$payments_core_release(ConfirmStripeIntentParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (params instanceof ConfirmPaymentIntentParams) {
                return StripePaymentController.PAYMENT_REQUEST_CODE;
            }
            if (params instanceof ConfirmSetupIntentParams) {
                return StripePaymentController.SETUP_REQUEST_CODE;
            }
            throw new NoWhenBranchMatchedException();
        }

        public static /* synthetic */ PaymentController create$default(Companion companion, Context context, String str, StripeRepository stripeRepository, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.create(context, str, stripeRepository, z);
        }

        @JvmStatic
        public final PaymentController create(Context context, final String publishableKey, StripeRepository stripeRepository, boolean enableLogging) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(publishableKey, "publishableKey");
            Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            return new StripePaymentController(applicationContext, new Function0<String>() { // from class: com.stripe.android.StripePaymentController$Companion$create$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return publishableKey;
                }
            }, stripeRepository, enableLogging, null, null, null, null, null, 496, null);
        }

        public final List<String> getEXPAND_PAYMENT_METHOD$payments_core_release() {
            return StripePaymentController.EXPAND_PAYMENT_METHOD;
        }

        public final long getCHALLENGE_DELAY$payments_core_release() {
            return StripePaymentController.CHALLENGE_DELAY;
        }
    }
}
