package com.stripe.android.googlepaylauncher;

import android.app.Application;
import android.content.Intent;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.stripe.android.AppInfo;
import com.stripe.android.FraudDetectionDataRepository;
import com.stripe.android.GooglePayJsonFactory;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.PaymentController;
import com.stripe.android.StripePaymentController;
import com.stripe.android.core.Logger;
import com.stripe.android.core.injection.NamedConstantsKt;
import com.stripe.android.core.networking.AnalyticsRequestExecutor;
import com.stripe.android.core.networking.StripeNetworkClient;
import com.stripe.android.googlepaylauncher.GooglePayLauncher;
import com.stripe.android.googlepaylauncher.GooglePayLauncherContract;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.ConfirmSetupIntentParams;
import com.stripe.android.model.MandateDataParams;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import com.stripe.android.networking.StripeApiRepository;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.view.AuthActivityStarterHost;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONObject;

/* compiled from: GooglePayLauncherViewModel.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001?B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J!\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010%J\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0019\u0010*\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u0007H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010,J\u001d\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3J#\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0081@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0011\u0010;\u001a\u00020\u001aH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0016\u0010<\u001a\u00020 2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u000e\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020\u0013R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00130\u00130\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"}, d2 = {"Lcom/stripe/android/googlepaylauncher/GooglePayLauncherViewModel;", "Landroidx/lifecycle/ViewModel;", "paymentsClient", "Lcom/google/android/gms/wallet/PaymentsClient;", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "args", "Lcom/stripe/android/googlepaylauncher/GooglePayLauncherContract$Args;", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", "paymentController", "Lcom/stripe/android/PaymentController;", "googlePayJsonFactory", "Lcom/stripe/android/GooglePayJsonFactory;", "googlePayRepository", "Lcom/stripe/android/googlepaylauncher/GooglePayRepository;", "(Lcom/google/android/gms/wallet/PaymentsClient;Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/googlepaylauncher/GooglePayLauncherContract$Args;Lcom/stripe/android/networking/StripeRepository;Lcom/stripe/android/PaymentController;Lcom/stripe/android/GooglePayJsonFactory;Lcom/stripe/android/googlepaylauncher/GooglePayRepository;)V", "_googleResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/stripe/android/googlepaylauncher/GooglePayLauncher$Result;", "googlePayResult", "Landroidx/lifecycle/LiveData;", "kotlin.jvm.PlatformType", "getGooglePayResult$payments_core_release", "()Landroidx/lifecycle/LiveData;", "hasLaunched", "", "getHasLaunched", "()Z", "setHasLaunched", "(Z)V", "confirmStripeIntent", "", "host", "Lcom/stripe/android/view/AuthActivityStarterHost;", "params", "Lcom/stripe/android/model/PaymentMethodCreateParams;", "(Lcom/stripe/android/view/AuthActivityStarterHost;Lcom/stripe/android/model/PaymentMethodCreateParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLoadPaymentDataTask", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/wallet/PaymentData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentDataRequest", "Lorg/json/JSONObject;", "(Lcom/stripe/android/googlepaylauncher/GooglePayLauncherContract$Args;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTransactionInfo", "Lcom/stripe/android/GooglePayJsonFactory$TransactionInfo;", "stripeIntent", "Lcom/stripe/android/model/StripeIntent;", "currencyCode", "", "createTransactionInfo$payments_core_release", "getResultFromConfirmation", "requestCode", "", "data", "Landroid/content/Intent;", "getResultFromConfirmation$payments_core_release", "(ILandroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyToPay", "onConfirmResult", "updateResult", "result", "Factory", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GooglePayLauncherViewModel extends ViewModel {
    private final MutableLiveData<GooglePayLauncher.Result> _googleResult;
    private final GooglePayLauncherContract.Args args;
    private final GooglePayJsonFactory googlePayJsonFactory;
    private final GooglePayRepository googlePayRepository;
    private final LiveData<GooglePayLauncher.Result> googlePayResult;
    private boolean hasLaunched;
    private final PaymentController paymentController;
    private final PaymentsClient paymentsClient;
    private final ApiRequest.Options requestOptions;
    private final StripeRepository stripeRepository;

    /* compiled from: GooglePayLauncherViewModel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GooglePayLauncher.BillingAddressConfig.Format.values().length];
            iArr[GooglePayLauncher.BillingAddressConfig.Format.Min.ordinal()] = 1;
            iArr[GooglePayLauncher.BillingAddressConfig.Format.Full.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GooglePayLauncherViewModel(PaymentsClient paymentsClient, ApiRequest.Options requestOptions, GooglePayLauncherContract.Args args, StripeRepository stripeRepository, PaymentController paymentController, GooglePayJsonFactory googlePayJsonFactory, GooglePayRepository googlePayRepository) {
        Intrinsics.checkNotNullParameter(paymentsClient, "paymentsClient");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(paymentController, "paymentController");
        Intrinsics.checkNotNullParameter(googlePayJsonFactory, "googlePayJsonFactory");
        Intrinsics.checkNotNullParameter(googlePayRepository, "googlePayRepository");
        this.paymentsClient = paymentsClient;
        this.requestOptions = requestOptions;
        this.args = args;
        this.stripeRepository = stripeRepository;
        this.paymentController = paymentController;
        this.googlePayJsonFactory = googlePayJsonFactory;
        this.googlePayRepository = googlePayRepository;
        MutableLiveData<GooglePayLauncher.Result> mutableLiveData = new MutableLiveData<>();
        this._googleResult = mutableLiveData;
        LiveData<GooglePayLauncher.Result> distinctUntilChanged = Transformations.distinctUntilChanged(mutableLiveData);
        Intrinsics.checkNotNullExpressionValue(distinctUntilChanged, "distinctUntilChanged(this)");
        this.googlePayResult = distinctUntilChanged;
    }

    public final boolean getHasLaunched() {
        return this.hasLaunched;
    }

    public final void setHasLaunched(boolean z) {
        this.hasLaunched = z;
    }

    public final LiveData<GooglePayLauncher.Result> getGooglePayResult$payments_core_release() {
        return this.googlePayResult;
    }

    public final void updateResult(GooglePayLauncher.Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this._googleResult.setValue(result);
    }

    public final Object isReadyToPay(Continuation<? super Boolean> continuation) {
        return FlowKt.first(this.googlePayRepository.isReady(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createPaymentDataRequest(GooglePayLauncherContract.Args args, Continuation<? super JSONObject> continuation) {
        GooglePayLauncherViewModel$createPaymentDataRequest$1 googlePayLauncherViewModel$createPaymentDataRequest$1;
        int i;
        GooglePayLauncherViewModel googlePayLauncherViewModel;
        GooglePayJsonFactory.TransactionInfo createTransactionInfo$payments_core_release;
        int i2;
        GooglePayJsonFactory.BillingAddressParameters.Format format;
        if (continuation instanceof GooglePayLauncherViewModel$createPaymentDataRequest$1) {
            googlePayLauncherViewModel$createPaymentDataRequest$1 = (GooglePayLauncherViewModel$createPaymentDataRequest$1) continuation;
            if ((googlePayLauncherViewModel$createPaymentDataRequest$1.label & Integer.MIN_VALUE) != 0) {
                googlePayLauncherViewModel$createPaymentDataRequest$1.label -= Integer.MIN_VALUE;
                GooglePayLauncherViewModel$createPaymentDataRequest$1 googlePayLauncherViewModel$createPaymentDataRequest$12 = googlePayLauncherViewModel$createPaymentDataRequest$1;
                Object obj = googlePayLauncherViewModel$createPaymentDataRequest$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = googlePayLauncherViewModel$createPaymentDataRequest$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (args instanceof GooglePayLauncherContract.PaymentIntentArgs) {
                        StripeRepository stripeRepository = this.stripeRepository;
                        String clientSecret = args.getClientSecret();
                        ApiRequest.Options options = this.requestOptions;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.L$0 = this;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.L$1 = args;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.label = 1;
                        obj = StripeRepository.retrievePaymentIntent$default(stripeRepository, clientSecret, options, null, googlePayLauncherViewModel$createPaymentDataRequest$12, 4, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        googlePayLauncherViewModel = this;
                        if (obj == null) {
                        }
                    } else if (args instanceof GooglePayLauncherContract.SetupIntentArgs) {
                        StripeRepository stripeRepository2 = this.stripeRepository;
                        String clientSecret2 = args.getClientSecret();
                        ApiRequest.Options options2 = this.requestOptions;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.L$0 = this;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.L$1 = args;
                        googlePayLauncherViewModel$createPaymentDataRequest$12.label = 2;
                        obj = StripeRepository.retrieveSetupIntent$default(stripeRepository2, clientSecret2, options2, null, googlePayLauncherViewModel$createPaymentDataRequest$12, 4, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        googlePayLauncherViewModel = this;
                        if (obj != null) {
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (i == 1) {
                    args = (GooglePayLauncherContract.Args) googlePayLauncherViewModel$createPaymentDataRequest$12.L$1;
                    googlePayLauncherViewModel = (GooglePayLauncherViewModel) googlePayLauncherViewModel$createPaymentDataRequest$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj == null) {
                        PaymentIntent paymentIntent = (PaymentIntent) obj;
                        PaymentIntent paymentIntent2 = paymentIntent;
                        String currency = paymentIntent.getCurrency();
                        if (currency == null) {
                            currency = "";
                        }
                        createTransactionInfo$payments_core_release = googlePayLauncherViewModel.createTransactionInfo$payments_core_release(paymentIntent2, currency);
                    } else {
                        throw new IllegalArgumentException("Could not retrieve PaymentIntent.".toString());
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    args = (GooglePayLauncherContract.Args) googlePayLauncherViewModel$createPaymentDataRequest$12.L$1;
                    googlePayLauncherViewModel = (GooglePayLauncherViewModel) googlePayLauncherViewModel$createPaymentDataRequest$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj != null) {
                        throw new IllegalArgumentException("Could not retrieve SetupIntent.".toString());
                    }
                    createTransactionInfo$payments_core_release = googlePayLauncherViewModel.createTransactionInfo$payments_core_release((SetupIntent) obj, ((GooglePayLauncherContract.SetupIntentArgs) args).getCurrencyCode$payments_core_release());
                }
                GooglePayJsonFactory.TransactionInfo transactionInfo = createTransactionInfo$payments_core_release;
                GooglePayJsonFactory googlePayJsonFactory = googlePayLauncherViewModel.googlePayJsonFactory;
                GooglePayJsonFactory.MerchantInfo merchantInfo = new GooglePayJsonFactory.MerchantInfo(args.getConfig().getMerchantName());
                boolean isRequired$payments_core_release = args.getConfig().getBillingAddressConfig().isRequired$payments_core_release();
                i2 = WhenMappings.$EnumSwitchMapping$0[args.getConfig().getBillingAddressConfig().getFormat$payments_core_release().ordinal()];
                if (i2 != 1) {
                    format = GooglePayJsonFactory.BillingAddressParameters.Format.Min;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    format = GooglePayJsonFactory.BillingAddressParameters.Format.Full;
                }
                return GooglePayJsonFactory.createPaymentDataRequest$default(googlePayJsonFactory, transactionInfo, new GooglePayJsonFactory.BillingAddressParameters(isRequired$payments_core_release, format, args.getConfig().getBillingAddressConfig().isPhoneNumberRequired$payments_core_release()), null, args.getConfig().isEmailRequired(), merchantInfo, 4, null);
            }
        }
        googlePayLauncherViewModel$createPaymentDataRequest$1 = new GooglePayLauncherViewModel$createPaymentDataRequest$1(this, continuation);
        GooglePayLauncherViewModel$createPaymentDataRequest$1 googlePayLauncherViewModel$createPaymentDataRequest$122 = googlePayLauncherViewModel$createPaymentDataRequest$1;
        Object obj2 = googlePayLauncherViewModel$createPaymentDataRequest$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = googlePayLauncherViewModel$createPaymentDataRequest$122.label;
        if (i != 0) {
        }
        GooglePayJsonFactory.TransactionInfo transactionInfo2 = createTransactionInfo$payments_core_release;
        GooglePayJsonFactory googlePayJsonFactory2 = googlePayLauncherViewModel.googlePayJsonFactory;
        GooglePayJsonFactory.MerchantInfo merchantInfo2 = new GooglePayJsonFactory.MerchantInfo(args.getConfig().getMerchantName());
        boolean isRequired$payments_core_release2 = args.getConfig().getBillingAddressConfig().isRequired$payments_core_release();
        i2 = WhenMappings.$EnumSwitchMapping$0[args.getConfig().getBillingAddressConfig().getFormat$payments_core_release().ordinal()];
        if (i2 != 1) {
        }
        return GooglePayJsonFactory.createPaymentDataRequest$default(googlePayJsonFactory2, transactionInfo2, new GooglePayJsonFactory.BillingAddressParameters(isRequired$payments_core_release2, format, args.getConfig().getBillingAddressConfig().isPhoneNumberRequired$payments_core_release()), null, args.getConfig().isEmailRequired(), merchantInfo2, 4, null);
    }

    public final GooglePayJsonFactory.TransactionInfo createTransactionInfo$payments_core_release(StripeIntent stripeIntent, String currencyCode) {
        Intrinsics.checkNotNullParameter(stripeIntent, "stripeIntent");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        if (stripeIntent instanceof PaymentIntent) {
            GooglePayJsonFactory.TransactionInfo.TotalPriceStatus totalPriceStatus = GooglePayJsonFactory.TransactionInfo.TotalPriceStatus.Final;
            String merchantCountryCode = this.args.getConfig().getMerchantCountryCode();
            String id = stripeIntent.getId();
            Long amount = ((PaymentIntent) stripeIntent).getAmount();
            return new GooglePayJsonFactory.TransactionInfo(currencyCode, totalPriceStatus, merchantCountryCode, id, amount == null ? null : Integer.valueOf((int) amount.longValue()), null, GooglePayJsonFactory.TransactionInfo.CheckoutOption.CompleteImmediatePurchase, 32, null);
        }
        if (stripeIntent instanceof SetupIntent) {
            return new GooglePayJsonFactory.TransactionInfo(currencyCode, GooglePayJsonFactory.TransactionInfo.TotalPriceStatus.Estimated, this.args.getConfig().getMerchantCountryCode(), stripeIntent.getId(), 0, null, GooglePayJsonFactory.TransactionInfo.CheckoutOption.Default, 32, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createLoadPaymentDataTask(Continuation<? super Task<PaymentData>> continuation) {
        GooglePayLauncherViewModel$createLoadPaymentDataTask$1 googlePayLauncherViewModel$createLoadPaymentDataTask$1;
        Object obj;
        int i;
        GooglePayLauncherViewModel googlePayLauncherViewModel;
        PaymentsClient paymentsClient;
        if (continuation instanceof GooglePayLauncherViewModel$createLoadPaymentDataTask$1) {
            googlePayLauncherViewModel$createLoadPaymentDataTask$1 = (GooglePayLauncherViewModel$createLoadPaymentDataTask$1) continuation;
            if ((googlePayLauncherViewModel$createLoadPaymentDataTask$1.label & Integer.MIN_VALUE) != 0) {
                googlePayLauncherViewModel$createLoadPaymentDataTask$1.label -= Integer.MIN_VALUE;
                obj = googlePayLauncherViewModel$createLoadPaymentDataTask$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = googlePayLauncherViewModel$createLoadPaymentDataTask$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    googlePayLauncherViewModel$createLoadPaymentDataTask$1.L$0 = this;
                    googlePayLauncherViewModel$createLoadPaymentDataTask$1.label = 1;
                    obj = isReadyToPay(googlePayLauncherViewModel$createLoadPaymentDataTask$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    googlePayLauncherViewModel = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            paymentsClient = (PaymentsClient) googlePayLauncherViewModel$createLoadPaymentDataTask$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            Task<PaymentData> loadPaymentData = paymentsClient.loadPaymentData(PaymentDataRequest.fromJson(((JSONObject) obj).toString()));
                            Intrinsics.checkNotNullExpressionValue(loadPaymentData, "paymentsClient.loadPayme…)\n            )\n        )");
                            return loadPaymentData;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    googlePayLauncherViewModel = (GooglePayLauncherViewModel) googlePayLauncherViewModel$createLoadPaymentDataTask$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    throw new IllegalStateException("Google Pay is unavailable.".toString());
                }
                PaymentsClient paymentsClient2 = googlePayLauncherViewModel.paymentsClient;
                GooglePayLauncherContract.Args args = googlePayLauncherViewModel.args;
                googlePayLauncherViewModel$createLoadPaymentDataTask$1.L$0 = paymentsClient2;
                googlePayLauncherViewModel$createLoadPaymentDataTask$1.label = 2;
                Object createPaymentDataRequest = googlePayLauncherViewModel.createPaymentDataRequest(args, googlePayLauncherViewModel$createLoadPaymentDataTask$1);
                if (createPaymentDataRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                paymentsClient = paymentsClient2;
                obj = createPaymentDataRequest;
                Task<PaymentData> loadPaymentData2 = paymentsClient.loadPaymentData(PaymentDataRequest.fromJson(((JSONObject) obj).toString()));
                Intrinsics.checkNotNullExpressionValue(loadPaymentData2, "paymentsClient.loadPayme…)\n            )\n        )");
                return loadPaymentData2;
            }
        }
        googlePayLauncherViewModel$createLoadPaymentDataTask$1 = new GooglePayLauncherViewModel$createLoadPaymentDataTask$1(this, continuation);
        obj = googlePayLauncherViewModel$createLoadPaymentDataTask$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = googlePayLauncherViewModel$createLoadPaymentDataTask$1.label;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final Object confirmStripeIntent(AuthActivityStarterHost authActivityStarterHost, PaymentMethodCreateParams paymentMethodCreateParams, Continuation<? super Unit> continuation) {
        ConfirmSetupIntentParams create$default;
        GooglePayLauncherContract.Args args = this.args;
        if (args instanceof GooglePayLauncherContract.PaymentIntentArgs) {
            create$default = ConfirmPaymentIntentParams.Companion.createWithPaymentMethodCreateParams$default(ConfirmPaymentIntentParams.INSTANCE, paymentMethodCreateParams, this.args.getClientSecret(), null, null, null, null, null, null, 252, null);
        } else if (args instanceof GooglePayLauncherContract.SetupIntentArgs) {
            create$default = ConfirmSetupIntentParams.Companion.create$default(ConfirmSetupIntentParams.INSTANCE, paymentMethodCreateParams, this.args.getClientSecret(), (MandateDataParams) null, (String) null, 12, (Object) null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Object startConfirmAndAuth = this.paymentController.startConfirmAndAuth(authActivityStarterHost, create$default, this.requestOptions, continuation);
        return startConfirmAndAuth == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? startConfirmAndAuth : Unit.INSTANCE;
    }

    public final void onConfirmResult(int requestCode, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GooglePayLauncherViewModel$onConfirmResult$1(this, requestCode, data, null), 3, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:(2:11|12)(2:20|21))(2:22|23))(3:24|25|(3:27|(1:29)|23)(2:30|(3:32|(1:34)|12)(2:35|36)))|13|14|(1:19)(2:16|17)))|39|6|7|(0)(0)|13|14|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
    
        r7 = kotlin.Result.INSTANCE;
        r6 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r6));
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getResultFromConfirmation$payments_core_release(int i, Intent intent, Continuation<? super GooglePayLauncher.Result> continuation) {
        GooglePayLauncherViewModel$getResultFromConfirmation$1 googlePayLauncherViewModel$getResultFromConfirmation$1;
        int i2;
        GooglePayLauncher.Result.Completed completed;
        if (continuation instanceof GooglePayLauncherViewModel$getResultFromConfirmation$1) {
            googlePayLauncherViewModel$getResultFromConfirmation$1 = (GooglePayLauncherViewModel$getResultFromConfirmation$1) continuation;
            if ((googlePayLauncherViewModel$getResultFromConfirmation$1.label & Integer.MIN_VALUE) != 0) {
                googlePayLauncherViewModel$getResultFromConfirmation$1.label -= Integer.MIN_VALUE;
                Object obj = googlePayLauncherViewModel$getResultFromConfirmation$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = googlePayLauncherViewModel$getResultFromConfirmation$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    GooglePayLauncherViewModel googlePayLauncherViewModel = this;
                    if (this.paymentController.shouldHandlePaymentResult(i, intent)) {
                        PaymentController paymentController = this.paymentController;
                        googlePayLauncherViewModel$getResultFromConfirmation$1.label = 1;
                        if (paymentController.getPaymentIntentResult(intent, googlePayLauncherViewModel$getResultFromConfirmation$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = GooglePayLauncher.Result.Completed.INSTANCE;
                    } else if (this.paymentController.shouldHandleSetupResult(i, intent)) {
                        PaymentController paymentController2 = this.paymentController;
                        googlePayLauncherViewModel$getResultFromConfirmation$1.label = 2;
                        if (paymentController2.getSetupIntentResult(intent, googlePayLauncherViewModel$getResultFromConfirmation$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completed = GooglePayLauncher.Result.Completed.INSTANCE;
                    } else {
                        throw new IllegalStateException("Unexpected confirmation result.");
                    }
                } else if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                    completed = GooglePayLauncher.Result.Completed.INSTANCE;
                } else if (i2 == 2) {
                    ResultKt.throwOnFailure(obj);
                    completed = GooglePayLauncher.Result.Completed.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object m4812constructorimpl = Result.m4812constructorimpl(completed);
                Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                return m4815exceptionOrNullimpl != null ? m4812constructorimpl : new GooglePayLauncher.Result.Failed(m4815exceptionOrNullimpl);
            }
        }
        googlePayLauncherViewModel$getResultFromConfirmation$1 = new GooglePayLauncherViewModel$getResultFromConfirmation$1(this, continuation);
        Object obj2 = googlePayLauncherViewModel$getResultFromConfirmation$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = googlePayLauncherViewModel$getResultFromConfirmation$1.label;
        if (i2 != 0) {
        }
        Object m4812constructorimpl2 = Result.m4812constructorimpl(completed);
        Throwable m4815exceptionOrNullimpl2 = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
        if (m4815exceptionOrNullimpl2 != null) {
        }
    }

    /* compiled from: GooglePayLauncherViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ'\u0010\u000b\u001a\u0002H\f\"\n\b\u0000\u0010\f*\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0016¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/stripe/android/googlepaylauncher/GooglePayLauncherViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "application", "Landroid/app/Application;", "args", "Lcom/stripe/android/googlepaylauncher/GooglePayLauncherContract$Args;", NamedConstantsKt.ENABLE_LOGGING, "", "workContext", "Lkotlin/coroutines/CoroutineContext;", "(Landroid/app/Application;Lcom/stripe/android/googlepaylauncher/GooglePayLauncherContract$Args;ZLkotlin/coroutines/CoroutineContext;)V", "create", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Factory implements ViewModelProvider.Factory {
        private final Application application;
        private final GooglePayLauncherContract.Args args;
        private final boolean enableLogging;
        private final CoroutineContext workContext;

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        public Factory(Application application, GooglePayLauncherContract.Args args, boolean z, CoroutineContext workContext) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(workContext, "workContext");
            this.application = application;
            this.args = args;
            this.enableLogging = z;
            this.workContext = workContext;
        }

        public /* synthetic */ Factory(Application application, GooglePayLauncherContract.Args args, boolean z, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(application, args, (i & 4) != 0 ? false : z, (i & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            GooglePayEnvironment environment = this.args.getConfig().getEnvironment();
            Logger companion = Logger.INSTANCE.getInstance(this.enableLogging);
            PaymentConfiguration companion2 = PaymentConfiguration.INSTANCE.getInstance(this.application);
            final String publishableKey = companion2.getPublishableKey();
            String stripeAccountId = companion2.getStripeAccountId();
            Set of = SetsKt.setOf(GooglePayLauncher.PRODUCT_USAGE);
            AppInfo appInfo = null;
            StripeNetworkClient stripeNetworkClient = null;
            AnalyticsRequestExecutor analyticsRequestExecutor = null;
            FraudDetectionDataRepository fraudDetectionDataRepository = null;
            Object[] objArr = 0 == true ? 1 : 0;
            StripeApiRepository stripeApiRepository = new StripeApiRepository(this.application, new Function0<String>() { // from class: com.stripe.android.googlepaylauncher.GooglePayLauncherViewModel$Factory$create$stripeRepository$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return publishableKey;
                }
            }, appInfo, companion, this.workContext, of, stripeNetworkClient, analyticsRequestExecutor, fraudDetectionDataRepository, new PaymentAnalyticsRequestFactory(this.application, publishableKey, (Set<String>) of), null, objArr, null, null, 15812, null);
            StripeApiRepository stripeApiRepository2 = stripeApiRepository;
            return new GooglePayLauncherViewModel(new PaymentsClientFactory(this.application).create(environment), new ApiRequest.Options(publishableKey, stripeAccountId, null, 4, null), this.args, stripeApiRepository2, new StripePaymentController(this.application, new Function0<String>() { // from class: com.stripe.android.googlepaylauncher.GooglePayLauncherViewModel$Factory$create$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return publishableKey;
                }
            }, stripeApiRepository2, this.enableLogging, this.workContext, null, null, null, null, 480, null), new GooglePayJsonFactory(new com.stripe.android.GooglePayConfig(publishableKey, stripeAccountId), this.args.getConfig().isJcbEnabled$payments_core_release()), new DefaultGooglePayRepository(this.application, this.args.getConfig().getEnvironment(), GooglePayConfigConversionKtxKt.convert(this.args.getConfig().getBillingAddressConfig()), this.args.getConfig().getExistingPaymentMethodRequired(), companion));
        }
    }
}
