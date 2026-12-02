package com.stripe.android.networking;

import com.stripe.android.AlipayAuthenticator;
import com.stripe.android.model.AlipayAuthResult;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.networking.ApiRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultAlipayRepository.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J)\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/stripe/android/networking/DefaultAlipayRepository;", "Lcom/stripe/android/networking/AlipayRepository;", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", "(Lcom/stripe/android/networking/StripeRepository;)V", "authenticate", "Lcom/stripe/android/model/AlipayAuthResult;", "paymentIntent", "Lcom/stripe/android/model/PaymentIntent;", "authenticator", "Lcom/stripe/android/AlipayAuthenticator;", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "(Lcom/stripe/android/model/PaymentIntent;Lcom/stripe/android/AlipayAuthenticator;Lcom/stripe/android/networking/ApiRequest$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefaultAlipayRepository implements AlipayRepository {

    @Deprecated
    private static final String ALIPAY_RESULT_FIELD = "resultStatus";
    private static final Companion Companion = new Companion(null);
    private final StripeRepository stripeRepository;

    public DefaultAlipayRepository(StripeRepository stripeRepository) {
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        this.stripeRepository = stripeRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.networking.AlipayRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object authenticate(PaymentIntent paymentIntent, AlipayAuthenticator alipayAuthenticator, ApiRequest.Options options, Continuation<? super AlipayAuthResult> continuation) {
        DefaultAlipayRepository$authenticate$1 defaultAlipayRepository$authenticate$1;
        int i;
        if (continuation instanceof DefaultAlipayRepository$authenticate$1) {
            defaultAlipayRepository$authenticate$1 = (DefaultAlipayRepository$authenticate$1) continuation;
            if ((defaultAlipayRepository$authenticate$1.label & Integer.MIN_VALUE) != 0) {
                defaultAlipayRepository$authenticate$1.label -= Integer.MIN_VALUE;
                Object obj = defaultAlipayRepository$authenticate$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultAlipayRepository$authenticate$1.label;
                int i2 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentMethod paymentMethod = paymentIntent.getPaymentMethod();
                    if (paymentMethod != null && !paymentMethod.liveMode) {
                        throw new IllegalArgumentException("Attempted to authenticate test mode PaymentIntent with the Alipay SDK.\nThe Alipay SDK does not support test mode payments.");
                    }
                    StripeIntent.NextActionData nextActionData = paymentIntent.getNextActionData();
                    if (nextActionData instanceof StripeIntent.NextActionData.AlipayRedirect) {
                        StripeIntent.NextActionData.AlipayRedirect alipayRedirect = (StripeIntent.NextActionData.AlipayRedirect) nextActionData;
                        String str = alipayAuthenticator.onAuthenticationRequest(alipayRedirect.getData()).get(ALIPAY_RESULT_FIELD);
                        if (str != null) {
                            int hashCode = str.hashCode();
                            if (hashCode != 1596796) {
                                if (hashCode != 1656379) {
                                    if (hashCode == 1745751 && str.equals(AlipayAuthResult.RESULT_CODE_SUCCESS)) {
                                        String authCompleteUrl = alipayRedirect.getAuthCompleteUrl();
                                        if (authCompleteUrl != null) {
                                            StripeRepository stripeRepository = this.stripeRepository;
                                            defaultAlipayRepository$authenticate$1.label = 1;
                                            obj = stripeRepository.retrieveObject$payments_core_release(authCompleteUrl, options, defaultAlipayRepository$authenticate$1);
                                            if (obj == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    }
                                } else if (str.equals(AlipayAuthResult.RESULT_CODE_CANCELLED)) {
                                    i2 = 3;
                                }
                            } else if (str.equals(AlipayAuthResult.RESULT_CODE_FAILED)) {
                                i2 = 2;
                            }
                            return new AlipayAuthResult(i2);
                        }
                        i2 = 0;
                        return new AlipayAuthResult(i2);
                    }
                    throw new RuntimeException("Unable to authenticate Payment Intent with Alipay SDK");
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new AlipayAuthResult(i2);
            }
        }
        defaultAlipayRepository$authenticate$1 = new DefaultAlipayRepository$authenticate$1(this, continuation);
        Object obj2 = defaultAlipayRepository$authenticate$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultAlipayRepository$authenticate$1.label;
        int i22 = 1;
        if (i != 0) {
        }
        return new AlipayAuthResult(i22);
    }

    /* compiled from: DefaultAlipayRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/networking/DefaultAlipayRepository$Companion;", "", "()V", "ALIPAY_RESULT_FIELD", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
