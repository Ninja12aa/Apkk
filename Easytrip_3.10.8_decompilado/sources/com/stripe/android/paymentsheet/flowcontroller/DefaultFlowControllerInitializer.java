package com.stripe.android.paymentsheet.flowcontroller;

import com.stripe.android.core.Logger;
import com.stripe.android.core.injection.IOContext;
import com.stripe.android.googlepaylauncher.GooglePayEnvironment;
import com.stripe.android.googlepaylauncher.GooglePayRepository;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.PrefsRepository;
import com.stripe.android.paymentsheet.flowcontroller.FlowControllerInitializer;
import com.stripe.android.paymentsheet.model.ClientSecret;
import com.stripe.android.paymentsheet.model.PaymentSelection;
import com.stripe.android.paymentsheet.model.SavedSelection;
import com.stripe.android.paymentsheet.model.StripeIntentValidator;
import com.stripe.android.paymentsheet.model.SupportedPaymentMethod;
import com.stripe.android.paymentsheet.repositories.CustomerRepository;
import com.stripe.android.paymentsheet.repositories.StripeIntentRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: DefaultFlowControllerInitializer.kt */
@Singleton
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0019\u0010\u0002\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J3\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ+\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J#\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001b\u0010\u001c\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010$J\u0019\u0010%\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'J/\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010.R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0002\u001a\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Lcom/stripe/android/paymentsheet/flowcontroller/DefaultFlowControllerInitializer;", "Lcom/stripe/android/paymentsheet/flowcontroller/FlowControllerInitializer;", "prefsRepositoryFactory", "Lkotlin/Function1;", "Lcom/stripe/android/paymentsheet/PaymentSheet$CustomerConfiguration;", "Lcom/stripe/android/paymentsheet/PrefsRepository;", "Lkotlin/jvm/JvmSuppressWildcards;", "googlePayRepositoryFactory", "Lcom/stripe/android/googlepaylauncher/GooglePayEnvironment;", "Lcom/stripe/android/googlepaylauncher/GooglePayRepository;", "stripeIntentRepository", "Lcom/stripe/android/paymentsheet/repositories/StripeIntentRepository;", "stripeIntentValidator", "Lcom/stripe/android/paymentsheet/model/StripeIntentValidator;", "customerRepository", "Lcom/stripe/android/paymentsheet/repositories/CustomerRepository;", "logger", "Lcom/stripe/android/core/Logger;", "workContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/stripe/android/paymentsheet/repositories/StripeIntentRepository;Lcom/stripe/android/paymentsheet/model/StripeIntentValidator;Lcom/stripe/android/paymentsheet/repositories/CustomerRepository;Lcom/stripe/android/core/Logger;Lkotlin/coroutines/CoroutineContext;)V", "createWithCustomer", "Lcom/stripe/android/paymentsheet/flowcontroller/FlowControllerInitializer$InitResult;", "clientSecret", "Lcom/stripe/android/paymentsheet/model/ClientSecret;", "customerConfig", "config", "Lcom/stripe/android/paymentsheet/PaymentSheet$Configuration;", "isGooglePayReady", "", "(Lcom/stripe/android/paymentsheet/model/ClientSecret;Lcom/stripe/android/paymentsheet/PaymentSheet$CustomerConfiguration;Lcom/stripe/android/paymentsheet/PaymentSheet$Configuration;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createWithoutCustomer", "(Lcom/stripe/android/paymentsheet/model/ClientSecret;Lcom/stripe/android/paymentsheet/PaymentSheet$Configuration;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "init", "paymentSheetConfiguration", "(Lcom/stripe/android/paymentsheet/model/ClientSecret;Lcom/stripe/android/paymentsheet/PaymentSheet$Configuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/stripe/android/paymentsheet/PaymentSheet$Configuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveStripeIntent", "Lcom/stripe/android/model/StripeIntent;", "(Lcom/stripe/android/paymentsheet/model/ClientSecret;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLastSavedPaymentMethod", "", "prefsRepository", "paymentMethods", "", "Lcom/stripe/android/model/PaymentMethod;", "(Lcom/stripe/android/paymentsheet/PrefsRepository;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentsheet_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefaultFlowControllerInitializer implements FlowControllerInitializer {
    private final CustomerRepository customerRepository;
    private final Function1<GooglePayEnvironment, GooglePayRepository> googlePayRepositoryFactory;
    private final Logger logger;
    private final Function1<PaymentSheet.CustomerConfiguration, PrefsRepository> prefsRepositoryFactory;
    private final StripeIntentRepository stripeIntentRepository;
    private final StripeIntentValidator stripeIntentValidator;
    private final CoroutineContext workContext;

    /* compiled from: DefaultFlowControllerInitializer.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentSheet.GooglePayConfiguration.Environment.values().length];
            iArr[PaymentSheet.GooglePayConfiguration.Environment.Production.ordinal()] = 1;
            iArr[PaymentSheet.GooglePayConfiguration.Environment.Test.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DefaultFlowControllerInitializer(Function1<PaymentSheet.CustomerConfiguration, PrefsRepository> prefsRepositoryFactory, Function1<GooglePayEnvironment, GooglePayRepository> googlePayRepositoryFactory, StripeIntentRepository stripeIntentRepository, StripeIntentValidator stripeIntentValidator, CustomerRepository customerRepository, Logger logger, @IOContext CoroutineContext workContext) {
        Intrinsics.checkNotNullParameter(prefsRepositoryFactory, "prefsRepositoryFactory");
        Intrinsics.checkNotNullParameter(googlePayRepositoryFactory, "googlePayRepositoryFactory");
        Intrinsics.checkNotNullParameter(stripeIntentRepository, "stripeIntentRepository");
        Intrinsics.checkNotNullParameter(stripeIntentValidator, "stripeIntentValidator");
        Intrinsics.checkNotNullParameter(customerRepository, "customerRepository");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        this.prefsRepositoryFactory = prefsRepositoryFactory;
        this.googlePayRepositoryFactory = googlePayRepositoryFactory;
        this.stripeIntentRepository = stripeIntentRepository;
        this.stripeIntentValidator = stripeIntentValidator;
        this.customerRepository = customerRepository;
        this.logger = logger;
        this.workContext = workContext;
    }

    @Override // com.stripe.android.paymentsheet.flowcontroller.FlowControllerInitializer
    public Object init(ClientSecret clientSecret, PaymentSheet.Configuration configuration, Continuation<? super FlowControllerInitializer.InitResult> continuation) {
        return BuildersKt.withContext(this.workContext, new DefaultFlowControllerInitializer$init$2(this, configuration, clientSecret, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isGooglePayReady(PaymentSheet.Configuration configuration, Continuation<? super Boolean> continuation) {
        DefaultFlowControllerInitializer$isGooglePayReady$1 defaultFlowControllerInitializer$isGooglePayReady$1;
        int i;
        PaymentSheet.GooglePayConfiguration googlePay;
        PaymentSheet.GooglePayConfiguration.Environment environment;
        GooglePayEnvironment googlePayEnvironment;
        Flow<Boolean> isReady;
        Boolean bool;
        if (continuation instanceof DefaultFlowControllerInitializer$isGooglePayReady$1) {
            defaultFlowControllerInitializer$isGooglePayReady$1 = (DefaultFlowControllerInitializer$isGooglePayReady$1) continuation;
            if ((defaultFlowControllerInitializer$isGooglePayReady$1.label & Integer.MIN_VALUE) != 0) {
                defaultFlowControllerInitializer$isGooglePayReady$1.label -= Integer.MIN_VALUE;
                Object obj = defaultFlowControllerInitializer$isGooglePayReady$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultFlowControllerInitializer$isGooglePayReady$1.label;
                boolean z = false;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (configuration != null && (googlePay = configuration.getGooglePay()) != null && (environment = googlePay.getEnvironment()) != null) {
                        Function1<GooglePayEnvironment, GooglePayRepository> function1 = this.googlePayRepositoryFactory;
                        int i2 = WhenMappings.$EnumSwitchMapping$0[environment.ordinal()];
                        if (i2 == 1) {
                            googlePayEnvironment = GooglePayEnvironment.Production;
                        } else {
                            if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            googlePayEnvironment = GooglePayEnvironment.Test;
                        }
                        GooglePayRepository invoke = function1.invoke(googlePayEnvironment);
                        if (invoke != null && (isReady = invoke.isReady()) != null) {
                            defaultFlowControllerInitializer$isGooglePayReady$1.label = 1;
                            obj = FlowKt.first(isReady, defaultFlowControllerInitializer$isGooglePayReady$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Boxing.boxBoolean(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                bool = (Boolean) obj;
                if (bool != null) {
                    z = bool.booleanValue();
                }
                return Boxing.boxBoolean(z);
            }
        }
        defaultFlowControllerInitializer$isGooglePayReady$1 = new DefaultFlowControllerInitializer$isGooglePayReady$1(this, continuation);
        Object obj2 = defaultFlowControllerInitializer$isGooglePayReady$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultFlowControllerInitializer$isGooglePayReady$1.label;
        boolean z2 = false;
        if (i != 0) {
        }
        bool = (Boolean) obj2;
        if (bool != null) {
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|(1:(1:(1:(1:(3:12|13|14)(2:16|17))(4:18|19|20|(1:22)(3:23|13|14)))(6:24|25|(4:28|(3:30|31|32)(1:34)|33|26)|35|36|(1:38)(4:39|19|20|(0)(0))))(4:40|41|42|43))(10:68|69|70|71|72|73|74|75|76|(1:78)(1:79))|44|45|46|47|(5:49|(2:52|50)|53|54|(1:56)(6:57|25|(1:26)|35|36|(0)(0)))(2:58|59)))|89|6|(0)(0)|44|45|46|47|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0101, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0102, code lost:
    
        r16 = r10;
        r10 = r0;
        r0 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createWithCustomer(ClientSecret clientSecret, PaymentSheet.CustomerConfiguration customerConfiguration, PaymentSheet.Configuration configuration, boolean z, Continuation<? super FlowControllerInitializer.InitResult> continuation) {
        DefaultFlowControllerInitializer$createWithCustomer$1 defaultFlowControllerInitializer$createWithCustomer$1;
        int i;
        PrefsRepository invoke;
        PaymentSheet.Configuration configuration2;
        boolean z2;
        Throwable th;
        DefaultFlowControllerInitializer defaultFlowControllerInitializer;
        PaymentSheet.CustomerConfiguration customerConfiguration2;
        PrefsRepository prefsRepository;
        PaymentSheet.Configuration configuration3;
        ClientSecret clientSecret2;
        DefaultFlowControllerInitializer defaultFlowControllerInitializer2;
        DefaultFlowControllerInitializer defaultFlowControllerInitializer3;
        Object m4812constructorimpl;
        ClientSecret clientSecret3;
        boolean z3;
        PaymentSheet.CustomerConfiguration customerConfiguration3;
        Throwable m4815exceptionOrNullimpl;
        PaymentSheet.Configuration configuration4;
        DefaultFlowControllerInitializer defaultFlowControllerInitializer4;
        StripeIntent stripeIntent;
        PrefsRepository prefsRepository2;
        ArrayList arrayList;
        PrefsRepository prefsRepository3;
        StripeIntent stripeIntent2;
        PaymentSheet.Configuration configuration5;
        boolean z4;
        StripeIntent stripeIntent3;
        ClientSecret clientSecret4;
        List<PaymentMethod> list;
        ClientSecret clientSecret5 = clientSecret;
        PaymentSheet.CustomerConfiguration customerConfiguration4 = customerConfiguration;
        if (continuation instanceof DefaultFlowControllerInitializer$createWithCustomer$1) {
            defaultFlowControllerInitializer$createWithCustomer$1 = (DefaultFlowControllerInitializer$createWithCustomer$1) continuation;
            if ((defaultFlowControllerInitializer$createWithCustomer$1.label & Integer.MIN_VALUE) != 0) {
                defaultFlowControllerInitializer$createWithCustomer$1.label -= Integer.MIN_VALUE;
                Object obj = defaultFlowControllerInitializer$createWithCustomer$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultFlowControllerInitializer$createWithCustomer$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    invoke = this.prefsRepositoryFactory.invoke(customerConfiguration4);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DefaultFlowControllerInitializer defaultFlowControllerInitializer5 = this;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$0 = this;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$1 = clientSecret5;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$2 = customerConfiguration4;
                        configuration2 = configuration;
                        try {
                            defaultFlowControllerInitializer$createWithCustomer$1.L$3 = configuration2;
                            defaultFlowControllerInitializer$createWithCustomer$1.L$4 = invoke;
                            z2 = z;
                            try {
                                defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z2;
                                defaultFlowControllerInitializer$createWithCustomer$1.label = 1;
                                obj = retrieveStripeIntent(clientSecret5, defaultFlowControllerInitializer$createWithCustomer$1);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                customerConfiguration2 = customerConfiguration4;
                                prefsRepository = invoke;
                                configuration3 = configuration2;
                                clientSecret2 = clientSecret5;
                                defaultFlowControllerInitializer2 = this;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                defaultFlowControllerInitializer = this;
                                Result.Companion companion2 = Result.INSTANCE;
                                boolean z5 = z2;
                                defaultFlowControllerInitializer3 = defaultFlowControllerInitializer;
                                m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                clientSecret3 = clientSecret5;
                                z3 = z5;
                                PrefsRepository prefsRepository4 = invoke;
                                customerConfiguration3 = customerConfiguration4;
                                prefsRepository = prefsRepository4;
                                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                                if (m4815exceptionOrNullimpl == null) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = z;
                            th = th;
                            defaultFlowControllerInitializer = this;
                            Result.Companion companion22 = Result.INSTANCE;
                            boolean z52 = z2;
                            defaultFlowControllerInitializer3 = defaultFlowControllerInitializer;
                            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            clientSecret3 = clientSecret5;
                            z3 = z52;
                            PrefsRepository prefsRepository42 = invoke;
                            customerConfiguration3 = customerConfiguration4;
                            prefsRepository = prefsRepository42;
                            m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                            if (m4815exceptionOrNullimpl == null) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        configuration2 = configuration;
                    }
                } else if (i == 1) {
                    boolean z6 = defaultFlowControllerInitializer$createWithCustomer$1.Z$0;
                    prefsRepository = (PrefsRepository) defaultFlowControllerInitializer$createWithCustomer$1.L$4;
                    configuration3 = (PaymentSheet.Configuration) defaultFlowControllerInitializer$createWithCustomer$1.L$3;
                    customerConfiguration2 = (PaymentSheet.CustomerConfiguration) defaultFlowControllerInitializer$createWithCustomer$1.L$2;
                    clientSecret2 = (ClientSecret) defaultFlowControllerInitializer$createWithCustomer$1.L$1;
                    DefaultFlowControllerInitializer defaultFlowControllerInitializer6 = (DefaultFlowControllerInitializer) defaultFlowControllerInitializer$createWithCustomer$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        z2 = z6;
                        defaultFlowControllerInitializer2 = defaultFlowControllerInitializer6;
                    } catch (Throwable th5) {
                        PaymentSheet.CustomerConfiguration customerConfiguration5 = customerConfiguration2;
                        th = th5;
                        defaultFlowControllerInitializer = defaultFlowControllerInitializer6;
                        z2 = z6;
                        clientSecret5 = clientSecret2;
                        configuration2 = configuration3;
                        invoke = prefsRepository;
                        customerConfiguration4 = customerConfiguration5;
                        Result.Companion companion222 = Result.INSTANCE;
                        boolean z522 = z2;
                        defaultFlowControllerInitializer3 = defaultFlowControllerInitializer;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        clientSecret3 = clientSecret5;
                        z3 = z522;
                        PrefsRepository prefsRepository422 = invoke;
                        customerConfiguration3 = customerConfiguration4;
                        prefsRepository = prefsRepository422;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            boolean z7 = defaultFlowControllerInitializer$createWithCustomer$1.Z$0;
                            configuration5 = (PaymentSheet.Configuration) defaultFlowControllerInitializer$createWithCustomer$1.L$3;
                            ClientSecret clientSecret6 = (ClientSecret) defaultFlowControllerInitializer$createWithCustomer$1.L$2;
                            StripeIntent stripeIntent4 = (StripeIntent) defaultFlowControllerInitializer$createWithCustomer$1.L$1;
                            List<PaymentMethod> list2 = (List) defaultFlowControllerInitializer$createWithCustomer$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            z4 = z7;
                            list = list2;
                            clientSecret4 = clientSecret6;
                            stripeIntent3 = stripeIntent4;
                            return new FlowControllerInitializer.InitResult.Success(new InitData(configuration5, clientSecret4, stripeIntent3, list, (SavedSelection) obj, z4));
                        }
                        z3 = defaultFlowControllerInitializer$createWithCustomer$1.Z$0;
                        List<PaymentMethod> list3 = (List) defaultFlowControllerInitializer$createWithCustomer$1.L$4;
                        stripeIntent2 = (StripeIntent) defaultFlowControllerInitializer$createWithCustomer$1.L$3;
                        prefsRepository3 = (PrefsRepository) defaultFlowControllerInitializer$createWithCustomer$1.L$2;
                        configuration4 = (PaymentSheet.Configuration) defaultFlowControllerInitializer$createWithCustomer$1.L$1;
                        clientSecret3 = (ClientSecret) defaultFlowControllerInitializer$createWithCustomer$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        arrayList = list3;
                        configuration5 = configuration4;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$0 = arrayList;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$1 = stripeIntent2;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$2 = clientSecret3;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$3 = configuration5;
                        defaultFlowControllerInitializer$createWithCustomer$1.L$4 = null;
                        defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z3;
                        defaultFlowControllerInitializer$createWithCustomer$1.label = 4;
                        obj = prefsRepository3.getSavedSelection(z3, defaultFlowControllerInitializer$createWithCustomer$1);
                        if (obj != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z4 = z3;
                        stripeIntent3 = stripeIntent2;
                        clientSecret4 = clientSecret3;
                        list = arrayList;
                        return new FlowControllerInitializer.InitResult.Success(new InitData(configuration5, clientSecret4, stripeIntent3, list, (SavedSelection) obj, z4));
                    }
                    z3 = defaultFlowControllerInitializer$createWithCustomer$1.Z$0;
                    stripeIntent = (StripeIntent) defaultFlowControllerInitializer$createWithCustomer$1.L$4;
                    prefsRepository2 = (PrefsRepository) defaultFlowControllerInitializer$createWithCustomer$1.L$3;
                    configuration4 = (PaymentSheet.Configuration) defaultFlowControllerInitializer$createWithCustomer$1.L$2;
                    clientSecret3 = (ClientSecret) defaultFlowControllerInitializer$createWithCustomer$1.L$1;
                    defaultFlowControllerInitializer4 = (DefaultFlowControllerInitializer) defaultFlowControllerInitializer$createWithCustomer$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : (Iterable) obj) {
                        if (((PaymentMethod) obj2).hasExpectedDetails()) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList = arrayList2;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$0 = clientSecret3;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$1 = configuration4;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$2 = prefsRepository2;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$3 = stripeIntent;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$4 = arrayList;
                    defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z3;
                    defaultFlowControllerInitializer$createWithCustomer$1.label = 3;
                    if (defaultFlowControllerInitializer4.setLastSavedPaymentMethod(prefsRepository2, z3, arrayList, defaultFlowControllerInitializer$createWithCustomer$1) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prefsRepository3 = prefsRepository2;
                    stripeIntent2 = stripeIntent;
                    configuration5 = configuration4;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$0 = arrayList;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$1 = stripeIntent2;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$2 = clientSecret3;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$3 = configuration5;
                    defaultFlowControllerInitializer$createWithCustomer$1.L$4 = null;
                    defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z3;
                    defaultFlowControllerInitializer$createWithCustomer$1.label = 4;
                    obj = prefsRepository3.getSavedSelection(z3, defaultFlowControllerInitializer$createWithCustomer$1);
                    if (obj != coroutine_suspended) {
                    }
                }
                m4812constructorimpl = Result.m4812constructorimpl((StripeIntent) obj);
                boolean z8 = z2;
                defaultFlowControllerInitializer3 = defaultFlowControllerInitializer2;
                z3 = z8;
                ClientSecret clientSecret7 = clientSecret2;
                configuration2 = configuration3;
                customerConfiguration3 = customerConfiguration2;
                clientSecret3 = clientSecret7;
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl == null) {
                    defaultFlowControllerInitializer3.logger.error("Failure initializing FlowController", m4815exceptionOrNullimpl);
                    return new FlowControllerInitializer.InitResult.Failure(m4815exceptionOrNullimpl);
                }
                StripeIntent stripeIntent5 = (StripeIntent) m4812constructorimpl;
                List<SupportedPaymentMethod> supportedSavedCustomerPMs$paymentsheet_release = SupportedPaymentMethod.INSTANCE.getSupportedSavedCustomerPMs$paymentsheet_release(stripeIntent5, configuration2);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(supportedSavedCustomerPMs$paymentsheet_release, 10));
                Iterator<T> it = supportedSavedCustomerPMs$paymentsheet_release.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((SupportedPaymentMethod) it.next()).getType());
                }
                CustomerRepository customerRepository = defaultFlowControllerInitializer3.customerRepository;
                defaultFlowControllerInitializer$createWithCustomer$1.L$0 = defaultFlowControllerInitializer3;
                defaultFlowControllerInitializer$createWithCustomer$1.L$1 = clientSecret3;
                defaultFlowControllerInitializer$createWithCustomer$1.L$2 = configuration2;
                defaultFlowControllerInitializer$createWithCustomer$1.L$3 = prefsRepository;
                defaultFlowControllerInitializer$createWithCustomer$1.L$4 = stripeIntent5;
                defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z3;
                defaultFlowControllerInitializer$createWithCustomer$1.label = 2;
                Object paymentMethods = customerRepository.getPaymentMethods(customerConfiguration3, arrayList3, defaultFlowControllerInitializer$createWithCustomer$1);
                if (paymentMethods == coroutine_suspended) {
                    return coroutine_suspended;
                }
                configuration4 = configuration2;
                defaultFlowControllerInitializer4 = defaultFlowControllerInitializer3;
                PrefsRepository prefsRepository5 = prefsRepository;
                stripeIntent = stripeIntent5;
                obj = paymentMethods;
                prefsRepository2 = prefsRepository5;
                ArrayList arrayList22 = new ArrayList();
                while (r0.hasNext()) {
                }
                arrayList = arrayList22;
                defaultFlowControllerInitializer$createWithCustomer$1.L$0 = clientSecret3;
                defaultFlowControllerInitializer$createWithCustomer$1.L$1 = configuration4;
                defaultFlowControllerInitializer$createWithCustomer$1.L$2 = prefsRepository2;
                defaultFlowControllerInitializer$createWithCustomer$1.L$3 = stripeIntent;
                defaultFlowControllerInitializer$createWithCustomer$1.L$4 = arrayList;
                defaultFlowControllerInitializer$createWithCustomer$1.Z$0 = z3;
                defaultFlowControllerInitializer$createWithCustomer$1.label = 3;
                if (defaultFlowControllerInitializer4.setLastSavedPaymentMethod(prefsRepository2, z3, arrayList, defaultFlowControllerInitializer$createWithCustomer$1) != coroutine_suspended) {
                }
            }
        }
        defaultFlowControllerInitializer$createWithCustomer$1 = new DefaultFlowControllerInitializer$createWithCustomer$1(this, continuation);
        Object obj3 = defaultFlowControllerInitializer$createWithCustomer$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultFlowControllerInitializer$createWithCustomer$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((StripeIntent) obj3);
        boolean z82 = z2;
        defaultFlowControllerInitializer3 = defaultFlowControllerInitializer2;
        z3 = z82;
        ClientSecret clientSecret72 = clientSecret2;
        configuration2 = configuration3;
        customerConfiguration3 = customerConfiguration2;
        clientSecret3 = clientSecret72;
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createWithoutCustomer(ClientSecret clientSecret, PaymentSheet.Configuration configuration, boolean z, Continuation<? super FlowControllerInitializer.InitResult> continuation) {
        DefaultFlowControllerInitializer$createWithoutCustomer$1 defaultFlowControllerInitializer$createWithoutCustomer$1;
        int i;
        DefaultFlowControllerInitializer defaultFlowControllerInitializer;
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        SavedSelection.None none;
        if (continuation instanceof DefaultFlowControllerInitializer$createWithoutCustomer$1) {
            defaultFlowControllerInitializer$createWithoutCustomer$1 = (DefaultFlowControllerInitializer$createWithoutCustomer$1) continuation;
            if ((defaultFlowControllerInitializer$createWithoutCustomer$1.label & Integer.MIN_VALUE) != 0) {
                defaultFlowControllerInitializer$createWithoutCustomer$1.label -= Integer.MIN_VALUE;
                Object obj = defaultFlowControllerInitializer$createWithoutCustomer$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultFlowControllerInitializer$createWithoutCustomer$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DefaultFlowControllerInitializer defaultFlowControllerInitializer2 = this;
                        defaultFlowControllerInitializer$createWithoutCustomer$1.L$0 = this;
                        defaultFlowControllerInitializer$createWithoutCustomer$1.L$1 = clientSecret;
                        defaultFlowControllerInitializer$createWithoutCustomer$1.L$2 = configuration;
                        defaultFlowControllerInitializer$createWithoutCustomer$1.Z$0 = z;
                        defaultFlowControllerInitializer$createWithoutCustomer$1.label = 1;
                        obj = retrieveStripeIntent(clientSecret, defaultFlowControllerInitializer$createWithoutCustomer$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultFlowControllerInitializer = this;
                    } catch (Throwable th) {
                        th = th;
                        defaultFlowControllerInitializer = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        ClientSecret clientSecret2 = clientSecret;
                        PaymentSheet.Configuration configuration2 = configuration;
                        boolean z2 = z;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = defaultFlowControllerInitializer$createWithoutCustomer$1.Z$0;
                    configuration = (PaymentSheet.Configuration) defaultFlowControllerInitializer$createWithoutCustomer$1.L$2;
                    clientSecret = (ClientSecret) defaultFlowControllerInitializer$createWithoutCustomer$1.L$1;
                    defaultFlowControllerInitializer = (DefaultFlowControllerInitializer) defaultFlowControllerInitializer$createWithoutCustomer$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        ClientSecret clientSecret22 = clientSecret;
                        PaymentSheet.Configuration configuration22 = configuration;
                        boolean z22 = z;
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                }
                m4812constructorimpl = Result.m4812constructorimpl((StripeIntent) obj);
                ClientSecret clientSecret222 = clientSecret;
                PaymentSheet.Configuration configuration222 = configuration;
                boolean z222 = z;
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    StripeIntent stripeIntent = (StripeIntent) m4812constructorimpl;
                    if (z222) {
                        none = SavedSelection.GooglePay.INSTANCE;
                    } else {
                        none = SavedSelection.None.INSTANCE;
                    }
                    return new FlowControllerInitializer.InitResult.Success(new InitData(configuration222, clientSecret222, stripeIntent, CollectionsKt.emptyList(), none, z222));
                }
                defaultFlowControllerInitializer.logger.error("Failure initializing FlowController", m4815exceptionOrNullimpl);
                return new FlowControllerInitializer.InitResult.Failure(m4815exceptionOrNullimpl);
            }
        }
        defaultFlowControllerInitializer$createWithoutCustomer$1 = new DefaultFlowControllerInitializer$createWithoutCustomer$1(this, continuation);
        Object obj2 = defaultFlowControllerInitializer$createWithoutCustomer$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultFlowControllerInitializer$createWithoutCustomer$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((StripeIntent) obj2);
        ClientSecret clientSecret2222 = clientSecret;
        PaymentSheet.Configuration configuration2222 = configuration;
        boolean z2222 = z;
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object setLastSavedPaymentMethod(PrefsRepository prefsRepository, boolean z, List<PaymentMethod> list, Continuation<? super Unit> continuation) {
        DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1 defaultFlowControllerInitializer$setLastSavedPaymentMethod$1;
        Object obj;
        int i;
        PaymentSelection.GooglePay googlePay;
        if (continuation instanceof DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1) {
            defaultFlowControllerInitializer$setLastSavedPaymentMethod$1 = (DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1) continuation;
            if ((defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.label & Integer.MIN_VALUE) != 0) {
                defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.label -= Integer.MIN_VALUE;
                obj = defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.L$0 = prefsRepository;
                    defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.L$1 = list;
                    defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.Z$0 = z;
                    defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.label = 1;
                    obj = prefsRepository.getSavedSelection(z, defaultFlowControllerInitializer$setLastSavedPaymentMethod$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.Z$0;
                    list = (List) defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.L$1;
                    prefsRepository = (PrefsRepository) defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (Intrinsics.areEqual(obj, SavedSelection.None.INSTANCE)) {
                    if (!list.isEmpty()) {
                        googlePay = new PaymentSelection.Saved((PaymentMethod) CollectionsKt.first((List) list));
                    } else if (z) {
                        googlePay = PaymentSelection.GooglePay.INSTANCE;
                    } else {
                        googlePay = null;
                    }
                    if (googlePay != null) {
                        prefsRepository.savePaymentSelection(googlePay);
                    }
                }
                return Unit.INSTANCE;
            }
        }
        defaultFlowControllerInitializer$setLastSavedPaymentMethod$1 = new DefaultFlowControllerInitializer$setLastSavedPaymentMethod$1(this, continuation);
        obj = defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultFlowControllerInitializer$setLastSavedPaymentMethod$1.label;
        if (i != 0) {
        }
        if (Intrinsics.areEqual(obj, SavedSelection.None.INSTANCE)) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object retrieveStripeIntent(ClientSecret clientSecret, Continuation<? super StripeIntent> continuation) {
        DefaultFlowControllerInitializer$retrieveStripeIntent$1 defaultFlowControllerInitializer$retrieveStripeIntent$1;
        int i;
        StripeIntentValidator stripeIntentValidator;
        if (continuation instanceof DefaultFlowControllerInitializer$retrieveStripeIntent$1) {
            defaultFlowControllerInitializer$retrieveStripeIntent$1 = (DefaultFlowControllerInitializer$retrieveStripeIntent$1) continuation;
            if ((defaultFlowControllerInitializer$retrieveStripeIntent$1.label & Integer.MIN_VALUE) != 0) {
                defaultFlowControllerInitializer$retrieveStripeIntent$1.label -= Integer.MIN_VALUE;
                Object obj = defaultFlowControllerInitializer$retrieveStripeIntent$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultFlowControllerInitializer$retrieveStripeIntent$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    StripeIntentValidator stripeIntentValidator2 = this.stripeIntentValidator;
                    StripeIntentRepository stripeIntentRepository = this.stripeIntentRepository;
                    defaultFlowControllerInitializer$retrieveStripeIntent$1.L$0 = stripeIntentValidator2;
                    defaultFlowControllerInitializer$retrieveStripeIntent$1.label = 1;
                    Object obj2 = stripeIntentRepository.get(clientSecret, defaultFlowControllerInitializer$retrieveStripeIntent$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = obj2;
                    stripeIntentValidator = stripeIntentValidator2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    stripeIntentValidator = (StripeIntentValidator) defaultFlowControllerInitializer$retrieveStripeIntent$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return stripeIntentValidator.requireValid((StripeIntent) obj);
            }
        }
        defaultFlowControllerInitializer$retrieveStripeIntent$1 = new DefaultFlowControllerInitializer$retrieveStripeIntent$1(this, continuation);
        Object obj3 = defaultFlowControllerInitializer$retrieveStripeIntent$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultFlowControllerInitializer$retrieveStripeIntent$1.label;
        if (i != 0) {
        }
        return stripeIntentValidator.requireValid((StripeIntent) obj3);
    }
}
