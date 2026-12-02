package com.stripe.android.payments;

import androidx.exifinterface.media.ExifInterface;
import com.stripe.android.core.Logger;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.payments.PaymentFlowResult;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [S] */
/* compiled from: PaymentFlowResultProcessor.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0010\b\u0001\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "Lcom/stripe/android/model/StripeIntent;", "Lcom/stripe/android/StripeIntentResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.payments.PaymentFlowResultProcessor$processResult$2", f = "PaymentFlowResultProcessor.kt", i = {0, 0, 1, 2}, l = {52, 60, 72}, m = "invokeSuspend", n = {"result", "requestOptions", "result", "result"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes5.dex */
public final class PaymentFlowResultProcessor$processResult$2<S> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super S>, Object> {
    final /* synthetic */ PaymentFlowResult.Unvalidated $unvalidatedResult;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PaymentFlowResultProcessor<T, S> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaymentFlowResultProcessor$processResult$2(PaymentFlowResult.Unvalidated unvalidated, PaymentFlowResultProcessor<T, ? extends S> paymentFlowResultProcessor, Continuation<? super PaymentFlowResultProcessor$processResult$2> continuation) {
        super(2, continuation);
        this.$unvalidatedResult = unvalidated;
        this.this$0 = paymentFlowResultProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentFlowResultProcessor$processResult$2(this.$unvalidatedResult, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super S> continuation) {
        return ((PaymentFlowResultProcessor$processResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ApiRequest.Options options;
        Provider provider;
        PaymentFlowResult.Validated validated;
        StripeIntent stripeIntent;
        boolean shouldRefreshIntent;
        boolean shouldCancelIntentSource;
        Logger logger;
        PaymentFlowResult.Validated validated2;
        PaymentFlowFailureMessageFactory paymentFlowFailureMessageFactory;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentFlowResult.Validated validate$payments_core_release = this.$unvalidatedResult.validate$payments_core_release();
            provider = ((PaymentFlowResultProcessor) this.this$0).publishableKeyProvider;
            Object obj2 = provider.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "publishableKeyProvider.get()");
            options = new ApiRequest.Options((String) obj2, validate$payments_core_release.getStripeAccountId$payments_core_release(), null, 4, null);
            this.L$0 = validate$payments_core_release;
            this.L$1 = options;
            this.label = 1;
            Object retrieveStripeIntent = this.this$0.retrieveStripeIntent(validate$payments_core_release.getClientSecret(), options, PaymentFlowResultProcessor.INSTANCE.getEXPAND_PAYMENT_METHOD(), this);
            if (retrieveStripeIntent == coroutine_suspended) {
                return coroutine_suspended;
            }
            validated = validate$payments_core_release;
            obj = retrieveStripeIntent;
        } else {
            if (i != 1) {
                if (i == 2) {
                    validated2 = (PaymentFlowResult.Validated) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    stripeIntent = (StripeIntent) obj;
                    validated = validated2;
                    PaymentFlowResultProcessor<T, S> paymentFlowResultProcessor = this.this$0;
                    int flowOutcome$payments_core_release = validated.getFlowOutcome$payments_core_release();
                    paymentFlowFailureMessageFactory = ((PaymentFlowResultProcessor) paymentFlowResultProcessor).failureMessageFactory;
                    return paymentFlowResultProcessor.createStripeIntentResult(stripeIntent, flowOutcome$payments_core_release, paymentFlowFailureMessageFactory.create(stripeIntent, validated.getFlowOutcome$payments_core_release()));
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                validated2 = (PaymentFlowResult.Validated) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (obj != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                stripeIntent = (StripeIntent) obj;
                validated = validated2;
                PaymentFlowResultProcessor<T, S> paymentFlowResultProcessor2 = this.this$0;
                int flowOutcome$payments_core_release2 = validated.getFlowOutcome$payments_core_release();
                paymentFlowFailureMessageFactory = ((PaymentFlowResultProcessor) paymentFlowResultProcessor2).failureMessageFactory;
                return paymentFlowResultProcessor2.createStripeIntentResult(stripeIntent, flowOutcome$payments_core_release2, paymentFlowFailureMessageFactory.create(stripeIntent, validated.getFlowOutcome$payments_core_release()));
            }
            options = (ApiRequest.Options) this.L$1;
            validated = (PaymentFlowResult.Validated) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        PaymentFlowResultProcessor<T, S> paymentFlowResultProcessor3 = this.this$0;
        stripeIntent = (StripeIntent) obj;
        shouldRefreshIntent = paymentFlowResultProcessor3.shouldRefreshIntent(stripeIntent, validated.getFlowOutcome$payments_core_release());
        if (!shouldRefreshIntent) {
            shouldCancelIntentSource = paymentFlowResultProcessor3.shouldCancelIntentSource(stripeIntent, validated.getCanCancelSource$payments_core_release());
            if (shouldCancelIntentSource) {
                String sourceId$payments_core_release = validated.getSourceId$payments_core_release();
                if (sourceId$payments_core_release == null) {
                    sourceId$payments_core_release = "";
                }
                logger = ((PaymentFlowResultProcessor) paymentFlowResultProcessor3).logger;
                logger.debug("Canceling source '" + sourceId$payments_core_release + "' for '" + ((Object) stripeIntent.getClass().getSimpleName()) + '\'');
                this.L$0 = validated;
                this.L$1 = null;
                this.label = 3;
                obj = paymentFlowResultProcessor3.cancelStripeIntentSource(stripeIntent, options, sourceId$payments_core_release, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                validated2 = validated;
                if (obj != null) {
                }
            }
            PaymentFlowResultProcessor<T, S> paymentFlowResultProcessor22 = this.this$0;
            int flowOutcome$payments_core_release22 = validated.getFlowOutcome$payments_core_release();
            paymentFlowFailureMessageFactory = ((PaymentFlowResultProcessor) paymentFlowResultProcessor22).failureMessageFactory;
            return paymentFlowResultProcessor22.createStripeIntentResult(stripeIntent, flowOutcome$payments_core_release22, paymentFlowFailureMessageFactory.create(stripeIntent, validated.getFlowOutcome$payments_core_release()));
        }
        String clientSecret = validated.getClientSecret();
        this.L$0 = validated;
        this.L$1 = null;
        this.label = 2;
        obj = paymentFlowResultProcessor3.refreshStripeIntentUntilTerminalState(clientSecret, options, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        validated2 = validated;
        stripeIntent = (StripeIntent) obj;
        validated = validated2;
        PaymentFlowResultProcessor<T, S> paymentFlowResultProcessor222 = this.this$0;
        int flowOutcome$payments_core_release222 = validated.getFlowOutcome$payments_core_release();
        paymentFlowFailureMessageFactory = ((PaymentFlowResultProcessor) paymentFlowResultProcessor222).failureMessageFactory;
        return paymentFlowResultProcessor222.createStripeIntentResult(stripeIntent, flowOutcome$payments_core_release222, paymentFlowFailureMessageFactory.create(stripeIntent, validated.getFlowOutcome$payments_core_release()));
    }
}
