package com.stripe.android.paymentsheet.repositories;

import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.paymentsheet.model.ClientSecret;
import com.stripe.android.paymentsheet.model.PaymentIntentClientSecret;
import com.stripe.android.paymentsheet.model.SetupIntentClientSecret;
import com.stripe.android.paymentsheet.repositories.StripeIntentRepository;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StripeIntentRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/stripe/android/model/StripeIntent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.repositories.StripeIntentRepository$Api$get$2", f = "StripeIntentRepository.kt", i = {}, l = {56, 61, 73, 78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class StripeIntentRepository$Api$get$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StripeIntent>, Object> {
    final /* synthetic */ ClientSecret $clientSecret;
    int label;
    final /* synthetic */ StripeIntentRepository.Api this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StripeIntentRepository$Api$get$2(ClientSecret clientSecret, StripeIntentRepository.Api api, Continuation<? super StripeIntentRepository$Api$get$2> continuation) {
        super(2, continuation);
        this.$clientSecret = clientSecret;
        this.this$0 = api;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StripeIntentRepository$Api$get$2(this.$clientSecret, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StripeIntent> continuation) {
        return ((StripeIntentRepository$Api$get$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StripeIntent stripeIntent;
        Locale locale;
        StripeRepository stripeRepository;
        ApiRequest.Options requestOptions;
        Locale locale2;
        Locale locale3;
        StripeRepository stripeRepository2;
        ApiRequest.Options requestOptions2;
        StripeRepository stripeRepository3;
        ApiRequest.Options requestOptions3;
        StripeRepository stripeRepository4;
        ApiRequest.Options requestOptions4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ClientSecret clientSecret = this.$clientSecret;
            stripeIntent = null;
            if (clientSecret instanceof PaymentIntentClientSecret) {
                locale3 = this.this$0.locale;
                if (locale3 != null) {
                    StripeIntentRepository.Api api = this.this$0;
                    ClientSecret clientSecret2 = this.$clientSecret;
                    stripeRepository2 = api.stripeRepository;
                    String value = clientSecret2.getValue();
                    requestOptions2 = api.getRequestOptions();
                    this.label = 1;
                    obj = stripeRepository2.retrievePaymentIntentWithOrderedPaymentMethods(value, requestOptions2, locale3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stripeIntent = (PaymentIntent) obj;
                }
                if (stripeIntent == null) {
                }
                if (stripeIntent != null) {
                }
            } else {
                if (!(clientSecret instanceof SetupIntentClientSecret)) {
                    throw new NoWhenBranchMatchedException();
                }
                locale = this.this$0.locale;
                if (locale != null) {
                    StripeIntentRepository.Api api2 = this.this$0;
                    ClientSecret clientSecret3 = this.$clientSecret;
                    stripeRepository = api2.stripeRepository;
                    String value2 = clientSecret3.getValue();
                    requestOptions = api2.getRequestOptions();
                    locale2 = api2.locale;
                    this.label = 3;
                    obj = stripeRepository.retrieveSetupIntentWithOrderedPaymentMethods(value2, requestOptions, locale2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stripeIntent = (SetupIntent) obj;
                }
                if (stripeIntent == null) {
                }
                if (stripeIntent != null) {
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            stripeIntent = (PaymentIntent) obj;
            if (stripeIntent == null) {
                stripeRepository3 = this.this$0.stripeRepository;
                String value3 = this.$clientSecret.getValue();
                requestOptions3 = this.this$0.getRequestOptions();
                this.label = 2;
                obj = stripeRepository3.retrievePaymentIntent(value3, requestOptions3, CollectionsKt.listOf("payment_method"), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stripeIntent = (PaymentIntent) obj;
            }
            if (stripeIntent != null) {
            }
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                stripeIntent = (PaymentIntent) obj;
                if (stripeIntent != null) {
                    return stripeIntent;
                }
                throw new IllegalArgumentException("Could not parse PaymentIntent.".toString());
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                stripeIntent = (SetupIntent) obj;
                if (stripeIntent != null) {
                    return stripeIntent;
                }
                throw new IllegalArgumentException("Could not parse SetupIntent.".toString());
            }
            ResultKt.throwOnFailure(obj);
            stripeIntent = (SetupIntent) obj;
            if (stripeIntent == null) {
                stripeRepository4 = this.this$0.stripeRepository;
                String value4 = this.$clientSecret.getValue();
                requestOptions4 = this.this$0.getRequestOptions();
                this.label = 4;
                obj = stripeRepository4.retrieveSetupIntent(value4, requestOptions4, CollectionsKt.listOf("payment_method"), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stripeIntent = (SetupIntent) obj;
            }
            if (stripeIntent != null) {
            }
        }
    }
}
