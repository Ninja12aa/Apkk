package com.stripe.android;

import android.content.Intent;
import com.stripe.android.core.exception.APIConnectionException;
import com.stripe.android.core.exception.APIException;
import com.stripe.android.core.exception.InvalidRequestException;
import com.stripe.android.core.exception.StripeException;
import com.stripe.android.core.model.StripeModel;
import com.stripe.android.exception.AuthenticationException;
import com.stripe.android.exception.CardException;
import com.stripe.android.model.AccountParams;
import com.stripe.android.model.BankAccountTokenParams;
import com.stripe.android.model.CardParams;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.ConfirmSetupIntentParams;
import com.stripe.android.model.CvcTokenParams;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.model.PersonTokenParams;
import com.stripe.android.model.PiiTokenParams;
import com.stripe.android.model.RadarSession;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.Source;
import com.stripe.android.model.SourceParams;
import com.stripe.android.model.StripeFile;
import com.stripe.android.model.StripeFileParams;
import com.stripe.android.model.Token;
import com.stripe.android.model.WeChatPayNextAction;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.payments.core.injection.NamedConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StripeKtx.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a*\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0004H\u0082\b¢\u0006\u0002\u0010\u0005\u001a3\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a1\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010\u0012\u001a)\u0010\u0013\u001a\u00020\u0014*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\u0018*\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010\u001b\u001a)\u0010\u001c\u001a\u00020\u001d*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010\u0016\u001a5\u0010\u001e\u001a\u00020\u001f*\u00020\u000b2\u0006\u0010 \u001a\u00020!2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010\"\u001a5\u0010#\u001a\u00020\u001f*\u00020\u000b2\u0006\u0010$\u001a\u00020%2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010&\u001a5\u0010'\u001a\u00020\u001f*\u00020\u000b2\u0006\u0010(\u001a\u00020)2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010*\u001a7\u0010+\u001a\u00020\u001f*\u00020\u000b2\b\b\u0001\u0010,\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010-\u001a5\u0010.\u001a\u00020/*\u00020\u000b2\u0006\u00100\u001a\u0002012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u00102\u001a5\u00103\u001a\u000204*\u00020\u000b2\u0006\u00105\u001a\u0002062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u00107\u001a5\u00108\u001a\u00020\u001f*\u00020\u000b2\u0006\u00109\u001a\u00020:2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010;\u001a5\u0010<\u001a\u00020\u001f*\u00020\u000b2\u0006\u0010=\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010-\u001a\u0015\u0010>\u001a\u00020?*\u00020\u000bH\u0086@ø\u0001\u0001¢\u0006\u0002\u0010@\u001a5\u0010A\u001a\u00020B*\u00020\u000b2\u0006\u0010C\u001a\u00020D2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010E\u001a%\u0010F\u001a\u00020B*\u00020\u000b2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0086@ø\u0001\u0001¢\u0006\u0002\u0010K\u001a%\u0010L\u001a\u00020\n*\u00020\u000b2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0086@ø\u0001\u0001¢\u0006\u0002\u0010K\u001a%\u0010M\u001a\u00020N*\u00020\u000b2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0086@ø\u0001\u0001¢\u0006\u0002\u0010K\u001a)\u0010O\u001a\u00020\u0014*\u00020\u000b2\u0006\u0010P\u001a\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010Q\u001a)\u0010R\u001a\u00020\u0018*\u00020\u000b2\u0006\u0010P\u001a\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010Q\u001a5\u0010S\u001a\u00020B*\u00020\u000b2\b\b\u0001\u0010T\u001a\u00020\u00112\b\b\u0001\u0010P\u001a\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0001¢\u0006\u0002\u0010-\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006U"}, d2 = {"runApiRequest", "ApiObject", "Lcom/stripe/android/core/model/StripeModel;", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Lcom/stripe/android/core/model/StripeModel;", "isValidParam", "", "(ZLkotlin/jvm/functions/Function0;)Lcom/stripe/android/core/model/StripeModel;", "confirmAlipayPayment", "Lcom/stripe/android/PaymentIntentResult;", "Lcom/stripe/android/Stripe;", "confirmPaymentIntentParams", "Lcom/stripe/android/model/ConfirmPaymentIntentParams;", "authenticator", "Lcom/stripe/android/AlipayAuthenticator;", NamedConstantsKt.STRIPE_ACCOUNT_ID, "", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/ConfirmPaymentIntentParams;Lcom/stripe/android/AlipayAuthenticator;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentIntent", "Lcom/stripe/android/model/PaymentIntent;", "idempotencyKey", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/ConfirmPaymentIntentParams;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmSetupIntent", "Lcom/stripe/android/model/SetupIntent;", "confirmSetupIntentParams", "Lcom/stripe/android/model/ConfirmSetupIntentParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/ConfirmSetupIntentParams;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmWeChatPayPayment", "Lcom/stripe/android/model/WeChatPayNextAction;", "createAccountToken", "Lcom/stripe/android/model/Token;", "accountParams", "Lcom/stripe/android/model/AccountParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/AccountParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBankAccountToken", "bankAccountTokenParams", "Lcom/stripe/android/model/BankAccountTokenParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/BankAccountTokenParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCardToken", "cardParams", "Lcom/stripe/android/model/CardParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/CardParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCvcUpdateToken", "cvc", "(Lcom/stripe/android/Stripe;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createFile", "Lcom/stripe/android/model/StripeFile;", "fileParams", "Lcom/stripe/android/model/StripeFileParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/StripeFileParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentMethod", "Lcom/stripe/android/model/PaymentMethod;", "paymentMethodCreateParams", "Lcom/stripe/android/model/PaymentMethodCreateParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/PaymentMethodCreateParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPersonToken", "params", "Lcom/stripe/android/model/PersonTokenParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/PersonTokenParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPiiToken", "personalId", "createRadarSession", "Lcom/stripe/android/model/RadarSession;", "(Lcom/stripe/android/Stripe;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSource", "Lcom/stripe/android/model/Source;", "sourceParams", "Lcom/stripe/android/model/SourceParams;", "(Lcom/stripe/android/Stripe;Lcom/stripe/android/model/SourceParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthenticateSourceResult", "requestCode", "", "data", "Landroid/content/Intent;", "(Lcom/stripe/android/Stripe;ILandroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentIntentResult", "getSetupIntentResult", "Lcom/stripe/android/SetupIntentResult;", "retrievePaymentIntent", "clientSecret", "(Lcom/stripe/android/Stripe;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveSetupIntent", "retrieveSource", "sourceId", "payments-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StripeKtxKt {
    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        r11 = kotlin.Result.INSTANCE;
        r10 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r10));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x0026, B:11:0x0052, B:13:0x0056, B:21:0x005d, B:22:0x006a, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x0026, B:11:0x0052, B:13:0x0056, B:21:0x005d, B:22:0x006a, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object confirmAlipayPayment(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, AlipayAuthenticator alipayAuthenticator, String str, Continuation<? super PaymentIntentResult> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$confirmAlipayPayment$1 stripeKtxKt$confirmAlipayPayment$1;
        int i;
        PaymentIntentResult paymentIntentResult;
        if (continuation instanceof StripeKtxKt$confirmAlipayPayment$1) {
            stripeKtxKt$confirmAlipayPayment$1 = (StripeKtxKt$confirmAlipayPayment$1) continuation;
            if ((stripeKtxKt$confirmAlipayPayment$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$confirmAlipayPayment$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$confirmAlipayPayment$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$confirmAlipayPayment$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    PaymentController paymentController = stripe.getPaymentController();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str, null, 4, null);
                    stripeKtxKt$confirmAlipayPayment$1.label = 1;
                    obj = paymentController.confirmAndAuthenticateAlipay(confirmPaymentIntentParams, alipayAuthenticator, options, stripeKtxKt$confirmAlipayPayment$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                paymentIntentResult = (PaymentIntentResult) obj;
                if (paymentIntentResult == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(paymentIntentResult);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse PaymentIntentResult.".toString());
            }
        }
        stripeKtxKt$confirmAlipayPayment$1 = new StripeKtxKt$confirmAlipayPayment$1(continuation);
        Object obj2 = stripeKtxKt$confirmAlipayPayment$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$confirmAlipayPayment$1.label;
        if (i != 0) {
        }
        paymentIntentResult = (PaymentIntentResult) obj2;
        if (paymentIntentResult == null) {
        }
    }

    public static /* synthetic */ Object confirmAlipayPayment$default(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, AlipayAuthenticator alipayAuthenticator, String str, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 4) != 0) {
            str = stripe.getStripeAccountId();
        }
        return confirmAlipayPayment(stripe, confirmPaymentIntentParams, alipayAuthenticator, str, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createPaymentMethod(Stripe stripe, PaymentMethodCreateParams paymentMethodCreateParams, String str, String str2, Continuation<? super PaymentMethod> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createPaymentMethod$1 stripeKtxKt$createPaymentMethod$1;
        int i;
        PaymentMethod paymentMethod;
        if (continuation instanceof StripeKtxKt$createPaymentMethod$1) {
            stripeKtxKt$createPaymentMethod$1 = (StripeKtxKt$createPaymentMethod$1) continuation;
            if ((stripeKtxKt$createPaymentMethod$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createPaymentMethod$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createPaymentMethod$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createPaymentMethod$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createPaymentMethod$1.label = 1;
                    obj = stripeRepository.createPaymentMethod(paymentMethodCreateParams, options, stripeKtxKt$createPaymentMethod$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                paymentMethod = (PaymentMethod) obj;
                if (paymentMethod == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(paymentMethod);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse PaymentMethod.".toString());
            }
        }
        stripeKtxKt$createPaymentMethod$1 = new StripeKtxKt$createPaymentMethod$1(continuation);
        Object obj2 = stripeKtxKt$createPaymentMethod$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createPaymentMethod$1.label;
        if (i != 0) {
        }
        paymentMethod = (PaymentMethod) obj2;
        if (paymentMethod == null) {
        }
    }

    public static /* synthetic */ Object createPaymentMethod$default(Stripe stripe, PaymentMethodCreateParams paymentMethodCreateParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createPaymentMethod(stripe, paymentMethodCreateParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createSource(Stripe stripe, SourceParams sourceParams, String str, String str2, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createSource$1 stripeKtxKt$createSource$1;
        int i;
        Source source;
        if (continuation instanceof StripeKtxKt$createSource$1) {
            stripeKtxKt$createSource$1 = (StripeKtxKt$createSource$1) continuation;
            if ((stripeKtxKt$createSource$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createSource$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createSource$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createSource$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createSource$1.label = 1;
                    obj = stripeRepository.createSource$payments_core_release(sourceParams, options, stripeKtxKt$createSource$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                source = (Source) obj;
                if (source == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(source);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Source.".toString());
            }
        }
        stripeKtxKt$createSource$1 = new StripeKtxKt$createSource$1(continuation);
        Object obj2 = stripeKtxKt$createSource$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createSource$1.label;
        if (i != 0) {
        }
        source = (Source) obj2;
        if (source == null) {
        }
    }

    public static /* synthetic */ Object createSource$default(Stripe stripe, SourceParams sourceParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createSource(stripe, sourceParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createAccountToken(Stripe stripe, AccountParams accountParams, String str, String str2, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createAccountToken$1 stripeKtxKt$createAccountToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createAccountToken$1) {
            stripeKtxKt$createAccountToken$1 = (StripeKtxKt$createAccountToken$1) continuation;
            if ((stripeKtxKt$createAccountToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createAccountToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createAccountToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createAccountToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createAccountToken$1.label = 1;
                    obj = stripe.getStripeRepository().createToken$payments_core_release(accountParams, options, stripeKtxKt$createAccountToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createAccountToken$1 = new StripeKtxKt$createAccountToken$1(continuation);
        Object obj2 = stripeKtxKt$createAccountToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createAccountToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createAccountToken$default(Stripe stripe, AccountParams accountParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createAccountToken(stripe, accountParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createBankAccountToken(Stripe stripe, BankAccountTokenParams bankAccountTokenParams, String str, String str2, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createBankAccountToken$1 stripeKtxKt$createBankAccountToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createBankAccountToken$1) {
            stripeKtxKt$createBankAccountToken$1 = (StripeKtxKt$createBankAccountToken$1) continuation;
            if ((stripeKtxKt$createBankAccountToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createBankAccountToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createBankAccountToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createBankAccountToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createBankAccountToken$1.label = 1;
                    obj = stripe.getStripeRepository().createToken$payments_core_release(bankAccountTokenParams, options, stripeKtxKt$createBankAccountToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createBankAccountToken$1 = new StripeKtxKt$createBankAccountToken$1(continuation);
        Object obj2 = stripeKtxKt$createBankAccountToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createBankAccountToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createBankAccountToken$default(Stripe stripe, BankAccountTokenParams bankAccountTokenParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createBankAccountToken(stripe, bankAccountTokenParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0026, B:11:0x0054, B:13:0x0058, B:21:0x005f, B:22:0x006c, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0026, B:11:0x0054, B:13:0x0058, B:21:0x005f, B:22:0x006c, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createPiiToken(Stripe stripe, String str, String str2, String str3, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createPiiToken$1 stripeKtxKt$createPiiToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createPiiToken$1) {
            stripeKtxKt$createPiiToken$1 = (StripeKtxKt$createPiiToken$1) continuation;
            if ((stripeKtxKt$createPiiToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createPiiToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createPiiToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createPiiToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    PiiTokenParams piiTokenParams = new PiiTokenParams(str);
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str3, str2);
                    stripeKtxKt$createPiiToken$1.label = 1;
                    obj = stripeRepository.createToken$payments_core_release(piiTokenParams, options, stripeKtxKt$createPiiToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createPiiToken$1 = new StripeKtxKt$createPiiToken$1(continuation);
        Object obj2 = stripeKtxKt$createPiiToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createPiiToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createPiiToken$default(Stripe stripe, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = stripe.getStripeAccountId();
        }
        return createPiiToken(stripe, str, str2, str3, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createCardToken(Stripe stripe, CardParams cardParams, String str, String str2, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, CardException {
        StripeKtxKt$createCardToken$1 stripeKtxKt$createCardToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createCardToken$1) {
            stripeKtxKt$createCardToken$1 = (StripeKtxKt$createCardToken$1) continuation;
            if ((stripeKtxKt$createCardToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createCardToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createCardToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createCardToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createCardToken$1.label = 1;
                    obj = stripe.getStripeRepository().createToken$payments_core_release(cardParams, options, stripeKtxKt$createCardToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createCardToken$1 = new StripeKtxKt$createCardToken$1(continuation);
        Object obj2 = stripeKtxKt$createCardToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createCardToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createCardToken$default(Stripe stripe, CardParams cardParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, CardException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createCardToken(stripe, cardParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0026, B:11:0x0054, B:13:0x0058, B:21:0x005f, B:22:0x006c, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0026, B:11:0x0054, B:13:0x0058, B:21:0x005f, B:22:0x006c, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createCvcUpdateToken(Stripe stripe, String str, String str2, String str3, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createCvcUpdateToken$1 stripeKtxKt$createCvcUpdateToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createCvcUpdateToken$1) {
            stripeKtxKt$createCvcUpdateToken$1 = (StripeKtxKt$createCvcUpdateToken$1) continuation;
            if ((stripeKtxKt$createCvcUpdateToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createCvcUpdateToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createCvcUpdateToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createCvcUpdateToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    CvcTokenParams cvcTokenParams = new CvcTokenParams(str);
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str3, str2);
                    stripeKtxKt$createCvcUpdateToken$1.label = 1;
                    obj = stripeRepository.createToken$payments_core_release(cvcTokenParams, options, stripeKtxKt$createCvcUpdateToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createCvcUpdateToken$1 = new StripeKtxKt$createCvcUpdateToken$1(continuation);
        Object obj2 = stripeKtxKt$createCvcUpdateToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createCvcUpdateToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createCvcUpdateToken$default(Stripe stripe, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = stripe.getStripeAccountId();
        }
        return createCvcUpdateToken(stripe, str, str2, str3, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:10:0x0026, B:11:0x004f, B:13:0x0053, B:21:0x005a, B:22:0x0067, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createPersonToken(Stripe stripe, PersonTokenParams personTokenParams, String str, String str2, Continuation<? super Token> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createPersonToken$1 stripeKtxKt$createPersonToken$1;
        int i;
        Token token;
        if (continuation instanceof StripeKtxKt$createPersonToken$1) {
            stripeKtxKt$createPersonToken$1 = (StripeKtxKt$createPersonToken$1) continuation;
            if ((stripeKtxKt$createPersonToken$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createPersonToken$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createPersonToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createPersonToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createPersonToken$1.label = 1;
                    obj = stripe.getStripeRepository().createToken$payments_core_release(personTokenParams, options, stripeKtxKt$createPersonToken$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                token = (Token) obj;
                if (token == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(token);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Token.".toString());
            }
        }
        stripeKtxKt$createPersonToken$1 = new StripeKtxKt$createPersonToken$1(continuation);
        Object obj2 = stripeKtxKt$createPersonToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createPersonToken$1.label;
        if (i != 0) {
        }
        token = (Token) obj2;
        if (token == null) {
        }
    }

    public static /* synthetic */ Object createPersonToken$default(Stripe stripe, PersonTokenParams personTokenParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createPersonToken(stripe, personTokenParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0026, B:11:0x004d, B:13:0x0051, B:21:0x0058, B:22:0x0065, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createFile(Stripe stripe, StripeFileParams stripeFileParams, String str, String str2, Continuation<? super StripeFile> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, CardException {
        StripeKtxKt$createFile$1 stripeKtxKt$createFile$1;
        int i;
        StripeFile stripeFile;
        if (continuation instanceof StripeKtxKt$createFile$1) {
            stripeKtxKt$createFile$1 = (StripeKtxKt$createFile$1) continuation;
            if ((stripeKtxKt$createFile$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createFile$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createFile$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createFile$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, str);
                    stripeKtxKt$createFile$1.label = 1;
                    obj = stripeRepository.createFile$payments_core_release(stripeFileParams, options, stripeKtxKt$createFile$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                stripeFile = (StripeFile) obj;
                if (stripeFile == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(stripeFile);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse StripeFile.".toString());
            }
        }
        stripeKtxKt$createFile$1 = new StripeKtxKt$createFile$1(continuation);
        Object obj2 = stripeKtxKt$createFile$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createFile$1.label;
        if (i != 0) {
        }
        stripeFile = (StripeFile) obj2;
        if (stripeFile == null) {
        }
    }

    public static /* synthetic */ Object createFile$default(Stripe stripe, StripeFileParams stripeFileParams, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, CardException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return createFile(stripe, stripeFileParams, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        r11 = kotlin.Result.INSTANCE;
        r10 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r10));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:10:0x0026, B:11:0x0055, B:13:0x0059, B:21:0x0060, B:22:0x006d, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:10:0x0026, B:11:0x0055, B:13:0x0059, B:21:0x0060, B:22:0x006d, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object createRadarSession(Stripe stripe, Continuation<? super RadarSession> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$createRadarSession$1 stripeKtxKt$createRadarSession$1;
        int i;
        RadarSession radarSession;
        if (continuation instanceof StripeKtxKt$createRadarSession$1) {
            stripeKtxKt$createRadarSession$1 = (StripeKtxKt$createRadarSession$1) continuation;
            if ((stripeKtxKt$createRadarSession$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$createRadarSession$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$createRadarSession$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$createRadarSession$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), stripe.getStripeAccountId(), null, 4, null);
                    stripeKtxKt$createRadarSession$1.label = 1;
                    obj = stripeRepository.createRadarSession$payments_core_release(options, stripeKtxKt$createRadarSession$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                radarSession = (RadarSession) obj;
                if (radarSession == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(radarSession);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse RadarSession.".toString());
            }
        }
        stripeKtxKt$createRadarSession$1 = new StripeKtxKt$createRadarSession$1(continuation);
        Object obj2 = stripeKtxKt$createRadarSession$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$createRadarSession$1.label;
        if (i != 0) {
        }
        radarSession = (RadarSession) obj2;
        if (radarSession == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        r13 = kotlin.Result.INSTANCE;
        r12 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r12));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:10:0x0027, B:11:0x0057, B:13:0x005b, B:21:0x0062, B:22:0x006f, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:10:0x0027, B:11:0x0057, B:13:0x005b, B:21:0x0062, B:22:0x006f, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object retrievePaymentIntent(Stripe stripe, String str, String str2, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$retrievePaymentIntent$1 stripeKtxKt$retrievePaymentIntent$1;
        int i;
        PaymentIntent paymentIntent;
        if (continuation instanceof StripeKtxKt$retrievePaymentIntent$1) {
            stripeKtxKt$retrievePaymentIntent$1 = (StripeKtxKt$retrievePaymentIntent$1) continuation;
            if ((stripeKtxKt$retrievePaymentIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$retrievePaymentIntent$1.label -= Integer.MIN_VALUE;
                StripeKtxKt$retrievePaymentIntent$1 stripeKtxKt$retrievePaymentIntent$12 = stripeKtxKt$retrievePaymentIntent$1;
                Object obj = stripeKtxKt$retrievePaymentIntent$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$retrievePaymentIntent$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, null, 4, null);
                    stripeKtxKt$retrievePaymentIntent$12.label = 1;
                    obj = StripeRepository.retrievePaymentIntent$default(stripeRepository, str, options, null, stripeKtxKt$retrievePaymentIntent$12, 4, null);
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
                if (paymentIntent == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(paymentIntent);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse PaymentIntent.".toString());
            }
        }
        stripeKtxKt$retrievePaymentIntent$1 = new StripeKtxKt$retrievePaymentIntent$1(continuation);
        StripeKtxKt$retrievePaymentIntent$1 stripeKtxKt$retrievePaymentIntent$122 = stripeKtxKt$retrievePaymentIntent$1;
        Object obj2 = stripeKtxKt$retrievePaymentIntent$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$retrievePaymentIntent$122.label;
        if (i != 0) {
        }
        paymentIntent = (PaymentIntent) obj2;
        if (paymentIntent == null) {
        }
    }

    public static /* synthetic */ Object retrievePaymentIntent$default(Stripe stripe, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return retrievePaymentIntent(stripe, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        r13 = kotlin.Result.INSTANCE;
        r12 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r12));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:10:0x0027, B:11:0x0057, B:13:0x005b, B:21:0x0062, B:22:0x006f, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:10:0x0027, B:11:0x0057, B:13:0x005b, B:21:0x0062, B:22:0x006f, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object retrieveSetupIntent(Stripe stripe, String str, String str2, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$retrieveSetupIntent$1 stripeKtxKt$retrieveSetupIntent$1;
        int i;
        SetupIntent setupIntent;
        if (continuation instanceof StripeKtxKt$retrieveSetupIntent$1) {
            stripeKtxKt$retrieveSetupIntent$1 = (StripeKtxKt$retrieveSetupIntent$1) continuation;
            if ((stripeKtxKt$retrieveSetupIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$retrieveSetupIntent$1.label -= Integer.MIN_VALUE;
                StripeKtxKt$retrieveSetupIntent$1 stripeKtxKt$retrieveSetupIntent$12 = stripeKtxKt$retrieveSetupIntent$1;
                Object obj = stripeKtxKt$retrieveSetupIntent$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$retrieveSetupIntent$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str2, null, 4, null);
                    stripeKtxKt$retrieveSetupIntent$12.label = 1;
                    obj = StripeRepository.retrieveSetupIntent$default(stripeRepository, str, options, null, stripeKtxKt$retrieveSetupIntent$12, 4, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                setupIntent = (SetupIntent) obj;
                if (setupIntent == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(setupIntent);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse SetupIntent.".toString());
            }
        }
        stripeKtxKt$retrieveSetupIntent$1 = new StripeKtxKt$retrieveSetupIntent$1(continuation);
        StripeKtxKt$retrieveSetupIntent$1 stripeKtxKt$retrieveSetupIntent$122 = stripeKtxKt$retrieveSetupIntent$1;
        Object obj2 = stripeKtxKt$retrieveSetupIntent$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$retrieveSetupIntent$122.label;
        if (i != 0) {
        }
        setupIntent = (SetupIntent) obj2;
        if (setupIntent == null) {
        }
    }

    public static /* synthetic */ Object retrieveSetupIntent$default(Stripe stripe, String str, String str2, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str2 = stripe.getStripeAccountId();
        }
        return retrieveSetupIntent(stripe, str, str2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        r11 = kotlin.Result.INSTANCE;
        r10 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r10));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x0026, B:11:0x0052, B:13:0x0056, B:21:0x005d, B:22:0x006a, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:10:0x0026, B:11:0x0052, B:13:0x0056, B:21:0x005d, B:22:0x006a, B:26:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object retrieveSource(Stripe stripe, String str, String str2, String str3, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$retrieveSource$1 stripeKtxKt$retrieveSource$1;
        int i;
        Source source;
        if (continuation instanceof StripeKtxKt$retrieveSource$1) {
            stripeKtxKt$retrieveSource$1 = (StripeKtxKt$retrieveSource$1) continuation;
            if ((stripeKtxKt$retrieveSource$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$retrieveSource$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$retrieveSource$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$retrieveSource$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str3, null, 4, null);
                    stripeKtxKt$retrieveSource$1.label = 1;
                    obj = stripeRepository.retrieveSource$payments_core_release(str, str2, options, stripeKtxKt$retrieveSource$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                source = (Source) obj;
                if (source == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(source);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse Source.".toString());
            }
        }
        stripeKtxKt$retrieveSource$1 = new StripeKtxKt$retrieveSource$1(continuation);
        Object obj2 = stripeKtxKt$retrieveSource$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$retrieveSource$1.label;
        if (i != 0) {
        }
        source = (Source) obj2;
        if (source == null) {
        }
    }

    public static /* synthetic */ Object retrieveSource$default(Stripe stripe, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 4) != 0) {
            str3 = stripe.getStripeAccountId();
        }
        return retrieveSource(stripe, str, str2, str3, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r8 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:10:0x0027, B:11:0x0056, B:13:0x005a, B:21:0x0061, B:22:0x006e, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:10:0x0027, B:11:0x0056, B:13:0x005a, B:21:0x0061, B:22:0x006e, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object confirmSetupIntent(Stripe stripe, ConfirmSetupIntentParams confirmSetupIntentParams, String str, Continuation<? super SetupIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$confirmSetupIntent$1 stripeKtxKt$confirmSetupIntent$1;
        int i;
        SetupIntent setupIntent;
        if (continuation instanceof StripeKtxKt$confirmSetupIntent$1) {
            stripeKtxKt$confirmSetupIntent$1 = (StripeKtxKt$confirmSetupIntent$1) continuation;
            if ((stripeKtxKt$confirmSetupIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$confirmSetupIntent$1.label -= Integer.MIN_VALUE;
                StripeKtxKt$confirmSetupIntent$1 stripeKtxKt$confirmSetupIntent$12 = stripeKtxKt$confirmSetupIntent$1;
                Object obj = stripeKtxKt$confirmSetupIntent$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$confirmSetupIntent$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), stripe.getStripeAccountId(), str);
                    stripeKtxKt$confirmSetupIntent$12.label = 1;
                    obj = StripeRepository.confirmSetupIntent$payments_core_release$default(stripeRepository, confirmSetupIntentParams, options, null, stripeKtxKt$confirmSetupIntent$12, 4, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                setupIntent = (SetupIntent) obj;
                if (setupIntent == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(setupIntent);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse SetupIntent.".toString());
            }
        }
        stripeKtxKt$confirmSetupIntent$1 = new StripeKtxKt$confirmSetupIntent$1(continuation);
        StripeKtxKt$confirmSetupIntent$1 stripeKtxKt$confirmSetupIntent$122 = stripeKtxKt$confirmSetupIntent$1;
        Object obj2 = stripeKtxKt$confirmSetupIntent$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$confirmSetupIntent$122.label;
        if (i != 0) {
        }
        setupIntent = (SetupIntent) obj2;
        if (setupIntent == null) {
        }
    }

    public static /* synthetic */ Object confirmSetupIntent$default(Stripe stripe, ConfirmSetupIntentParams confirmSetupIntentParams, String str, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        return confirmSetupIntent(stripe, confirmSetupIntentParams, str, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(1:24))|11|12|(1:14)(2:16|17)))|27|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        r11 = kotlin.Result.INSTANCE;
        r10 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r10));
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object confirmWeChatPayPayment(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, String str, Continuation<? super WeChatPayNextAction> continuation) {
        StripeKtxKt$confirmWeChatPayPayment$1 stripeKtxKt$confirmWeChatPayPayment$1;
        int i;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeKtxKt$confirmWeChatPayPayment$1) {
            stripeKtxKt$confirmWeChatPayPayment$1 = (StripeKtxKt$confirmWeChatPayPayment$1) continuation;
            if ((stripeKtxKt$confirmWeChatPayPayment$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$confirmWeChatPayPayment$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$confirmWeChatPayPayment$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$confirmWeChatPayPayment$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    PaymentController paymentController = stripe.getPaymentController();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), str, null, 4, null);
                    stripeKtxKt$confirmWeChatPayPayment$1.label = 1;
                    obj = paymentController.confirmWeChatPay(confirmPaymentIntentParams, options, stripeKtxKt$confirmWeChatPayPayment$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Object m4812constructorimpl = Result.m4812constructorimpl((WeChatPayNextAction) obj);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    return m4812constructorimpl;
                }
                throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
            }
        }
        stripeKtxKt$confirmWeChatPayPayment$1 = new StripeKtxKt$confirmWeChatPayPayment$1(continuation);
        Object obj2 = stripeKtxKt$confirmWeChatPayPayment$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$confirmWeChatPayPayment$1.label;
        if (i != 0) {
        }
        Object m4812constructorimpl2 = Result.m4812constructorimpl((WeChatPayNextAction) obj2);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    public static /* synthetic */ Object confirmWeChatPayPayment$default(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = stripe.getStripeAccountId();
        }
        return confirmWeChatPayPayment(stripe, confirmPaymentIntentParams, str, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(3:13|14|(2:16|17)(2:19|20))(2:21|22)))|31|6|7|(0)(0)|11|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r8 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:10:0x0027, B:11:0x0056, B:13:0x005a, B:21:0x0061, B:22:0x006e, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:10:0x0027, B:11:0x0056, B:13:0x005a, B:21:0x0061, B:22:0x006e, B:26:0x0036), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object confirmPaymentIntent(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, String str, Continuation<? super PaymentIntent> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$confirmPaymentIntent$1 stripeKtxKt$confirmPaymentIntent$1;
        int i;
        PaymentIntent paymentIntent;
        if (continuation instanceof StripeKtxKt$confirmPaymentIntent$1) {
            stripeKtxKt$confirmPaymentIntent$1 = (StripeKtxKt$confirmPaymentIntent$1) continuation;
            if ((stripeKtxKt$confirmPaymentIntent$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$confirmPaymentIntent$1.label -= Integer.MIN_VALUE;
                StripeKtxKt$confirmPaymentIntent$1 stripeKtxKt$confirmPaymentIntent$12 = stripeKtxKt$confirmPaymentIntent$1;
                Object obj = stripeKtxKt$confirmPaymentIntent$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripeKtxKt$confirmPaymentIntent$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion = Result.INSTANCE;
                    StripeRepository stripeRepository = stripe.getStripeRepository();
                    ApiRequest.Options options = new ApiRequest.Options(stripe.getPublishableKey(), stripe.getStripeAccountId(), str);
                    stripeKtxKt$confirmPaymentIntent$12.label = 1;
                    obj = StripeRepository.confirmPaymentIntent$payments_core_release$default(stripeRepository, confirmPaymentIntentParams, options, null, stripeKtxKt$confirmPaymentIntent$12, 4, null);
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
                if (paymentIntent == null) {
                    Object m4812constructorimpl = Result.m4812constructorimpl(paymentIntent);
                    Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl == null) {
                        return (StripeModel) m4812constructorimpl;
                    }
                    throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
                }
                throw new IllegalArgumentException("Failed to parse PaymentIntent.".toString());
            }
        }
        stripeKtxKt$confirmPaymentIntent$1 = new StripeKtxKt$confirmPaymentIntent$1(continuation);
        StripeKtxKt$confirmPaymentIntent$1 stripeKtxKt$confirmPaymentIntent$122 = stripeKtxKt$confirmPaymentIntent$1;
        Object obj2 = stripeKtxKt$confirmPaymentIntent$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripeKtxKt$confirmPaymentIntent$122.label;
        if (i != 0) {
        }
        paymentIntent = (PaymentIntent) obj2;
        if (paymentIntent == null) {
        }
    }

    public static /* synthetic */ Object confirmPaymentIntent$default(Stripe stripe, ConfirmPaymentIntentParams confirmPaymentIntentParams, String str, Continuation continuation, int i, Object obj) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        if ((i & 2) != 0) {
            str = null;
        }
        return confirmPaymentIntent(stripe, confirmPaymentIntentParams, str, continuation);
    }

    private static final /* synthetic */ <ApiObject extends StripeModel> ApiObject runApiRequest(Function0<? extends ApiObject> function0) {
        Object m4812constructorimpl;
        ApiObject invoke;
        try {
            Result.Companion companion = Result.INSTANCE;
            invoke = function0.invoke();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        if (invoke != null) {
            m4812constructorimpl = Result.m4812constructorimpl(invoke);
            Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
            if (m4815exceptionOrNullimpl == null) {
                return (ApiObject) m4812constructorimpl;
            }
            throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
        }
        StringBuilder sb = new StringBuilder("Failed to parse ");
        Intrinsics.reifiedOperationMarker(4, "ApiObject");
        sb.append((Object) StripeModel.class.getSimpleName());
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(2:24|(1:26))(2:27|28))|11|12|(2:14|15)(2:17|18)))|31|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getPaymentIntentResult(Stripe stripe, int i, Intent intent, Continuation<? super PaymentIntentResult> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$getPaymentIntentResult$1 stripeKtxKt$getPaymentIntentResult$1;
        int i2;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeKtxKt$getPaymentIntentResult$1) {
            stripeKtxKt$getPaymentIntentResult$1 = (StripeKtxKt$getPaymentIntentResult$1) continuation;
            if ((stripeKtxKt$getPaymentIntentResult$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$getPaymentIntentResult$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$getPaymentIntentResult$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = stripeKtxKt$getPaymentIntentResult$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean isPaymentResult = stripe.isPaymentResult(i, intent);
                    Result.Companion companion = Result.INSTANCE;
                    if (isPaymentResult) {
                        PaymentController paymentController = stripe.getPaymentController();
                        stripeKtxKt$getPaymentIntentResult$1.label = 1;
                        obj = paymentController.getPaymentIntentResult(intent, stripeKtxKt$getPaymentIntentResult$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new IllegalArgumentException("Incorrect requestCode and data for PaymentIntentResult.".toString());
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Object m4812constructorimpl = Result.m4812constructorimpl((PaymentIntentResult) obj);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    return (StripeModel) m4812constructorimpl;
                }
                throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
            }
        }
        stripeKtxKt$getPaymentIntentResult$1 = new StripeKtxKt$getPaymentIntentResult$1(continuation);
        Object obj2 = stripeKtxKt$getPaymentIntentResult$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = stripeKtxKt$getPaymentIntentResult$1.label;
        if (i2 != 0) {
        }
        Object m4812constructorimpl2 = Result.m4812constructorimpl((PaymentIntentResult) obj2);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(2:24|(1:26))(2:27|28))|11|12|(2:14|15)(2:17|18)))|31|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getSetupIntentResult(Stripe stripe, int i, Intent intent, Continuation<? super SetupIntentResult> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException, IllegalArgumentException {
        StripeKtxKt$getSetupIntentResult$1 stripeKtxKt$getSetupIntentResult$1;
        int i2;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeKtxKt$getSetupIntentResult$1) {
            stripeKtxKt$getSetupIntentResult$1 = (StripeKtxKt$getSetupIntentResult$1) continuation;
            if ((stripeKtxKt$getSetupIntentResult$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$getSetupIntentResult$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$getSetupIntentResult$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = stripeKtxKt$getSetupIntentResult$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean isSetupResult = stripe.isSetupResult(i, intent);
                    Result.Companion companion = Result.INSTANCE;
                    if (isSetupResult) {
                        PaymentController paymentController = stripe.getPaymentController();
                        stripeKtxKt$getSetupIntentResult$1.label = 1;
                        obj = paymentController.getSetupIntentResult(intent, stripeKtxKt$getSetupIntentResult$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new IllegalArgumentException("Incorrect requestCode and data for SetupIntentResult.".toString());
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Object m4812constructorimpl = Result.m4812constructorimpl((SetupIntentResult) obj);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    return (StripeModel) m4812constructorimpl;
                }
                throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
            }
        }
        stripeKtxKt$getSetupIntentResult$1 = new StripeKtxKt$getSetupIntentResult$1(continuation);
        Object obj2 = stripeKtxKt$getSetupIntentResult$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = stripeKtxKt$getSetupIntentResult$1.label;
        if (i2 != 0) {
        }
        Object m4812constructorimpl2 = Result.m4812constructorimpl((SetupIntentResult) obj2);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(2:24|(1:26))(2:27|28))|11|12|(2:14|15)(2:17|18)))|31|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r4 = kotlin.Result.m4812constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getAuthenticateSourceResult(Stripe stripe, int i, Intent intent, Continuation<? super Source> continuation) throws AuthenticationException, InvalidRequestException, APIConnectionException, APIException {
        StripeKtxKt$getAuthenticateSourceResult$1 stripeKtxKt$getAuthenticateSourceResult$1;
        int i2;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof StripeKtxKt$getAuthenticateSourceResult$1) {
            stripeKtxKt$getAuthenticateSourceResult$1 = (StripeKtxKt$getAuthenticateSourceResult$1) continuation;
            if ((stripeKtxKt$getAuthenticateSourceResult$1.label & Integer.MIN_VALUE) != 0) {
                stripeKtxKt$getAuthenticateSourceResult$1.label -= Integer.MIN_VALUE;
                Object obj = stripeKtxKt$getAuthenticateSourceResult$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = stripeKtxKt$getAuthenticateSourceResult$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean isAuthenticateSourceResult = stripe.isAuthenticateSourceResult(i, intent);
                    Result.Companion companion = Result.INSTANCE;
                    if (isAuthenticateSourceResult) {
                        PaymentController paymentController = stripe.getPaymentController();
                        stripeKtxKt$getAuthenticateSourceResult$1.label = 1;
                        obj = paymentController.getAuthenticateSourceResult(intent, stripeKtxKt$getAuthenticateSourceResult$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new IllegalArgumentException("Incorrect requestCode and data for Source.".toString());
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Object m4812constructorimpl = Result.m4812constructorimpl((Source) obj);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    return (StripeModel) m4812constructorimpl;
                }
                throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
            }
        }
        stripeKtxKt$getAuthenticateSourceResult$1 = new StripeKtxKt$getAuthenticateSourceResult$1(continuation);
        Object obj2 = stripeKtxKt$getAuthenticateSourceResult$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = stripeKtxKt$getAuthenticateSourceResult$1.label;
        if (i2 != 0) {
        }
        Object m4812constructorimpl2 = Result.m4812constructorimpl((Source) obj2);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl2);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    public static final /* synthetic */ <ApiObject extends StripeModel> ApiObject runApiRequest(boolean z, Function0<? extends ApiObject> block) {
        Object m4812constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        if (z) {
            m4812constructorimpl = Result.m4812constructorimpl(block.invoke());
            Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
            if (m4815exceptionOrNullimpl == null) {
                return (ApiObject) m4812constructorimpl;
            }
            throw StripeException.INSTANCE.create(m4815exceptionOrNullimpl);
        }
        StringBuilder sb = new StringBuilder("Incorrect requestCode and data for ");
        Intrinsics.reifiedOperationMarker(4, "ApiObject");
        sb.append((Object) StripeModel.class.getSimpleName());
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }
}
