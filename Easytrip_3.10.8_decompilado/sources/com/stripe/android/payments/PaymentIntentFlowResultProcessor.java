package com.stripe.android.payments;

import android.content.Context;
import com.stripe.android.PaymentIntentResult;
import com.stripe.android.core.Logger;
import com.stripe.android.core.injection.IOContext;
import com.stripe.android.core.networking.RetryDelaySupplier;
import com.stripe.android.exception.MaxRetryReachedException;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.StripeRepository;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* compiled from: PaymentFlowResultProcessor.kt */
@Singleton
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\b\u0001\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J+\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0014J!\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010 J1\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/stripe/android/payments/PaymentIntentFlowResultProcessor;", "Lcom/stripe/android/payments/PaymentFlowResultProcessor;", "Lcom/stripe/android/model/PaymentIntent;", "Lcom/stripe/android/PaymentIntentResult;", "context", "Landroid/content/Context;", "publishableKeyProvider", "Lkotlin/Function0;", "", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", "logger", "Lcom/stripe/android/core/Logger;", "workContext", "Lkotlin/coroutines/CoroutineContext;", "retryDelaySupplier", "Lcom/stripe/android/core/networking/RetryDelaySupplier;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lcom/stripe/android/networking/StripeRepository;Lcom/stripe/android/core/Logger;Lkotlin/coroutines/CoroutineContext;Lcom/stripe/android/core/networking/RetryDelaySupplier;)V", "getRetryDelaySupplier", "()Lcom/stripe/android/core/networking/RetryDelaySupplier;", "cancelStripeIntentSource", "stripeIntent", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "sourceId", "(Lcom/stripe/android/model/PaymentIntent;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createStripeIntentResult", "outcomeFromFlow", "", "failureMessage", "refreshStripeIntentUntilTerminalState", "clientSecret", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveStripeIntent", "expandFields", "", "(Ljava/lang/String;Lcom/stripe/android/networking/ApiRequest$Options;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaymentIntentFlowResultProcessor extends PaymentFlowResultProcessor<PaymentIntent, PaymentIntentResult> {
    public static final int MAX_RETRIES = 3;
    private final RetryDelaySupplier retryDelaySupplier;

    public final RetryDelaySupplier getRetryDelaySupplier() {
        return this.retryDelaySupplier;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PaymentIntentFlowResultProcessor(Context context, @Named("publishableKey") final Function0<String> publishableKeyProvider, StripeRepository stripeRepository, Logger logger, @IOContext CoroutineContext workContext, RetryDelaySupplier retryDelaySupplier) {
        super(context, new Provider() { // from class: com.stripe.android.payments.PaymentIntentFlowResultProcessor$$ExternalSyntheticLambda0
            @Override // javax.inject.Provider
            public final Object get() {
                String m4546_init_$lambda0;
                m4546_init_$lambda0 = PaymentIntentFlowResultProcessor.m4546_init_$lambda0(Function0.this);
                return m4546_init_$lambda0;
            }
        }, stripeRepository, logger, workContext, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishableKeyProvider, "publishableKeyProvider");
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(retryDelaySupplier, "retryDelaySupplier");
        this.retryDelaySupplier = retryDelaySupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-0, reason: not valid java name */
    public static final String m4546_init_$lambda0(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (String) tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.stripe.android.payments.PaymentFlowResultProcessor
    public Object retrieveStripeIntent(String str, ApiRequest.Options options, List<String> list, Continuation<? super PaymentIntent> continuation) {
        return getStripeRepository().retrievePaymentIntent(str, options, list, continuation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00bf -> B:12:0x00c2). Please report as a decompilation issue!!! */
    @Override // com.stripe.android.payments.PaymentFlowResultProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refreshStripeIntentUntilTerminalState(String str, ApiRequest.Options options, Continuation<? super PaymentIntent> continuation) {
        PaymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1 paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1;
        Object obj;
        int i;
        PaymentIntentFlowResultProcessor paymentIntentFlowResultProcessor;
        String str2;
        int i2;
        PaymentIntent paymentIntent;
        if (continuation instanceof PaymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1) {
            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1 = (PaymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1) continuation;
            if ((paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label & Integer.MIN_VALUE) != 0) {
                paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label -= Integer.MIN_VALUE;
                obj = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    StripeRepository stripeRepository = getStripeRepository();
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0 = this;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1 = str;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2 = options;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0 = 3;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label = 1;
                    obj = stripeRepository.refreshPaymentIntent$payments_core_release(str, options, paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    paymentIntentFlowResultProcessor = this;
                    str2 = str;
                    i2 = 3;
                } else if (i == 1) {
                    i2 = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0;
                    options = (ApiRequest.Options) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2;
                    str2 = (String) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1;
                    paymentIntentFlowResultProcessor = (PaymentIntentFlowResultProcessor) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    i2 = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0;
                    options = (ApiRequest.Options) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2;
                    str2 = (String) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1;
                    paymentIntentFlowResultProcessor = (PaymentIntentFlowResultProcessor) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    StripeRepository stripeRepository2 = paymentIntentFlowResultProcessor.getStripeRepository();
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0 = paymentIntentFlowResultProcessor;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1 = str2;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2 = options;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0 = i2;
                    paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label = 3;
                    obj = stripeRepository2.refreshPaymentIntent$payments_core_release(str2, options, paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1);
                    if (obj == coroutine_suspended) {
                    }
                    if (obj != null) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0;
                    options = (ApiRequest.Options) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2;
                    str2 = (String) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1;
                    paymentIntentFlowResultProcessor = (PaymentIntentFlowResultProcessor) paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj != null) {
                        paymentIntent = (PaymentIntent) obj;
                        i2--;
                        if (!paymentIntent.requiresAction() && i2 > 1) {
                            long delayMillis = paymentIntentFlowResultProcessor.getRetryDelaySupplier().getDelayMillis(3, i2);
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0 = paymentIntentFlowResultProcessor;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1 = str2;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2 = options;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0 = i2;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label = 2;
                            if (DelayKt.delay(delayMillis, paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            StripeRepository stripeRepository22 = paymentIntentFlowResultProcessor.getStripeRepository();
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$0 = paymentIntentFlowResultProcessor;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$1 = str2;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.L$2 = options;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.I$0 = i2;
                            paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label = 3;
                            obj = stripeRepository22.refreshPaymentIntent$payments_core_release(str2, options, paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (obj != null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                        } else {
                            if (paymentIntent.requiresAction()) {
                                return paymentIntent;
                            }
                            throw new MaxRetryReachedException(null, 1, null);
                        }
                    }
                }
                if (obj == null) {
                    paymentIntent = (PaymentIntent) obj;
                    if (!paymentIntent.requiresAction()) {
                    }
                    if (paymentIntent.requiresAction()) {
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        }
        paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1 = new PaymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1(this, continuation);
        obj = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = paymentIntentFlowResultProcessor$refreshStripeIntentUntilTerminalState$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.stripe.android.payments.PaymentFlowResultProcessor
    public Object cancelStripeIntentSource(PaymentIntent paymentIntent, ApiRequest.Options options, String str, Continuation<? super PaymentIntent> continuation) {
        StripeRepository stripeRepository = getStripeRepository();
        String id = paymentIntent.getId();
        if (id == null) {
            id = "";
        }
        return stripeRepository.cancelPaymentIntentSource$payments_core_release(id, str, options, continuation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.stripe.android.payments.PaymentFlowResultProcessor
    public PaymentIntentResult createStripeIntentResult(PaymentIntent stripeIntent, int outcomeFromFlow, String failureMessage) {
        Intrinsics.checkNotNullParameter(stripeIntent, "stripeIntent");
        return new PaymentIntentResult(stripeIntent, outcomeFromFlow, failureMessage);
    }
}
