package com.stripe.android.payments.core.authentication.threeds2;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.stripe.android.StripePaymentController;
import com.stripe.android.auth.PaymentBrowserAuthContract;
import com.stripe.android.core.exception.StripeException;
import com.stripe.android.core.injection.IOContext;
import com.stripe.android.core.networking.AnalyticsRequestExecutor;
import com.stripe.android.model.Stripe3ds2AuthResult;
import com.stripe.android.model.Stripe3ds2Fingerprint;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.PaymentAnalyticsEvent;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.payments.PaymentFlowResult;
import com.stripe.android.payments.core.authentication.threeds2.NextStep;
import com.stripe.android.payments.core.authentication.threeds2.Stripe3ds2TransactionContract;
import com.stripe.android.payments.core.injection.NamedConstantsKt;
import com.stripe.android.stripe3ds2.service.StripeThreeDs2Service;
import com.stripe.android.stripe3ds2.transaction.ChallengeResult;
import com.stripe.android.stripe3ds2.transaction.InitChallengeArgs;
import com.stripe.android.stripe3ds2.transaction.InitChallengeRepository;
import com.stripe.android.stripe3ds2.transaction.InitChallengeResult;
import com.stripe.android.stripe3ds2.transaction.MessageVersionRegistry;
import com.stripe.android.stripe3ds2.transaction.Transaction;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: Stripe3ds2TransactionViewModel.kt */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001GBc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\u0019\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u0019\u0010#\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020%H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)H\u0002J3\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u000201H\u0081@ø\u0001\u0000¢\u0006\u0004\b2\u00103J1\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010 \u001a\u00020!2\u0006\u00105\u001a\u0002062\u0006\u00100\u001a\u000201H\u0082@ø\u0001\u0000¢\u0006\u0002\u00107J\u0019\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010<J\u0011\u0010=\u001a\u00020\u001fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010>J3\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020)2\u0006\u0010C\u001a\u000201H\u0081@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\b\u0010F\u001a\u00020\u001fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2TransactionViewModel;", "Landroidx/lifecycle/ViewModel;", "args", "Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2TransactionContract$Args;", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", "analyticsRequestExecutor", "Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;", "paymentAnalyticsRequestFactory", "Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;", "threeDs2Service", "Lcom/stripe/android/stripe3ds2/service/StripeThreeDs2Service;", "messageVersionRegistry", "Lcom/stripe/android/stripe3ds2/transaction/MessageVersionRegistry;", "challengeResultProcessor", "Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2ChallengeResultProcessor;", "initChallengeRepository", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeRepository;", "workContext", "Lkotlin/coroutines/CoroutineContext;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", NamedConstantsKt.IS_INSTANT_APP, "", "(Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2TransactionContract$Args;Lcom/stripe/android/networking/StripeRepository;Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;Lcom/stripe/android/stripe3ds2/service/StripeThreeDs2Service;Lcom/stripe/android/stripe3ds2/transaction/MessageVersionRegistry;Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2ChallengeResultProcessor;Lcom/stripe/android/stripe3ds2/transaction/InitChallengeRepository;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/SavedStateHandle;Z)V", "hasCompleted", "getHasCompleted", "()Z", "setHasCompleted", "(Z)V", "begin3ds2Auth", "Lcom/stripe/android/payments/core/authentication/threeds2/NextStep;", "stripe3ds2Fingerprint", "Lcom/stripe/android/model/Stripe3ds2Fingerprint;", "(Lcom/stripe/android/model/Stripe3ds2Fingerprint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initChallenge", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeResult;", "Lcom/stripe/android/stripe3ds2/transaction/InitChallengeArgs;", "(Lcom/stripe/android/stripe3ds2/transaction/InitChallengeArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "on3ds2AuthFallback", "fallbackRedirectUrl", "", "on3ds2AuthSuccess", "result", "Lcom/stripe/android/model/Stripe3ds2AuthResult;", "transaction", "Lcom/stripe/android/stripe3ds2/transaction/Transaction;", "sourceId", "timeout", "", "on3ds2AuthSuccess$payments_core_release", "(Lcom/stripe/android/model/Stripe3ds2AuthResult;Lcom/stripe/android/stripe3ds2/transaction/Transaction;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perform3ds2AuthenticationRequest", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "(Lcom/stripe/android/stripe3ds2/transaction/Transaction;Lcom/stripe/android/model/Stripe3ds2Fingerprint;Lcom/stripe/android/networking/ApiRequest$Options;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processChallengeResult", "Lcom/stripe/android/payments/PaymentFlowResult$Unvalidated;", "challengeResult", "Lcom/stripe/android/stripe3ds2/transaction/ChallengeResult;", "(Lcom/stripe/android/stripe3ds2/transaction/ChallengeResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start3ds2Flow", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startChallengeFlow", "Lcom/stripe/android/payments/core/authentication/threeds2/NextStep$StartChallenge;", "ares", "Lcom/stripe/android/model/Stripe3ds2AuthResult$Ares;", "maxTimeout", "startChallengeFlow$payments_core_release", "(Lcom/stripe/android/model/Stripe3ds2AuthResult$Ares;Lcom/stripe/android/stripe3ds2/transaction/Transaction;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startFrictionlessFlow", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Stripe3ds2TransactionViewModel extends ViewModel {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String KEY_HAS_COMPLETED = "key_next_step";
    private final AnalyticsRequestExecutor analyticsRequestExecutor;
    private final Stripe3ds2TransactionContract.Args args;
    private final Stripe3ds2ChallengeResultProcessor challengeResultProcessor;
    private boolean hasCompleted;
    private final InitChallengeRepository initChallengeRepository;
    private final boolean isInstantApp;
    private final MessageVersionRegistry messageVersionRegistry;
    private final PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
    private final SavedStateHandle savedStateHandle;
    private final StripeRepository stripeRepository;
    private final StripeThreeDs2Service threeDs2Service;
    private final CoroutineContext workContext;

    @Inject
    public Stripe3ds2TransactionViewModel(Stripe3ds2TransactionContract.Args args, StripeRepository stripeRepository, AnalyticsRequestExecutor analyticsRequestExecutor, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory, StripeThreeDs2Service threeDs2Service, MessageVersionRegistry messageVersionRegistry, Stripe3ds2ChallengeResultProcessor challengeResultProcessor, InitChallengeRepository initChallengeRepository, @IOContext CoroutineContext workContext, SavedStateHandle savedStateHandle, @Named("isInstantApp") boolean z) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        Intrinsics.checkNotNullParameter(threeDs2Service, "threeDs2Service");
        Intrinsics.checkNotNullParameter(messageVersionRegistry, "messageVersionRegistry");
        Intrinsics.checkNotNullParameter(challengeResultProcessor, "challengeResultProcessor");
        Intrinsics.checkNotNullParameter(initChallengeRepository, "initChallengeRepository");
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.args = args;
        this.stripeRepository = stripeRepository;
        this.analyticsRequestExecutor = analyticsRequestExecutor;
        this.paymentAnalyticsRequestFactory = paymentAnalyticsRequestFactory;
        this.threeDs2Service = threeDs2Service;
        this.messageVersionRegistry = messageVersionRegistry;
        this.challengeResultProcessor = challengeResultProcessor;
        this.initChallengeRepository = initChallengeRepository;
        this.workContext = workContext;
        this.savedStateHandle = savedStateHandle;
        this.isInstantApp = z;
        this.hasCompleted = savedStateHandle.contains(KEY_HAS_COMPLETED);
    }

    public final boolean getHasCompleted() {
        return this.hasCompleted;
    }

    public final void setHasCompleted(boolean z) {
        this.hasCompleted = z;
    }

    public final Object processChallengeResult(ChallengeResult challengeResult, Continuation<? super PaymentFlowResult.Unvalidated> continuation) {
        return this.challengeResultProcessor.process(challengeResult, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object start3ds2Flow(Continuation<? super NextStep> continuation) {
        Stripe3ds2TransactionViewModel$start3ds2Flow$1 stripe3ds2TransactionViewModel$start3ds2Flow$1;
        int i;
        Stripe3ds2TransactionViewModel stripe3ds2TransactionViewModel;
        NextStep.Complete m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof Stripe3ds2TransactionViewModel$start3ds2Flow$1) {
            stripe3ds2TransactionViewModel$start3ds2Flow$1 = (Stripe3ds2TransactionViewModel$start3ds2Flow$1) continuation;
            if ((stripe3ds2TransactionViewModel$start3ds2Flow$1.label & Integer.MIN_VALUE) != 0) {
                stripe3ds2TransactionViewModel$start3ds2Flow$1.label -= Integer.MIN_VALUE;
                Object obj = stripe3ds2TransactionViewModel$start3ds2Flow$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripe3ds2TransactionViewModel$start3ds2Flow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.Auth3ds2Fingerprint, null, null, null, null, 30, null));
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Stripe3ds2TransactionViewModel stripe3ds2TransactionViewModel2 = this;
                        Stripe3ds2Fingerprint stripe3ds2Fingerprint = new Stripe3ds2Fingerprint(this.args.getNextActionData());
                        stripe3ds2TransactionViewModel$start3ds2Flow$1.L$0 = this;
                        stripe3ds2TransactionViewModel$start3ds2Flow$1.label = 1;
                        obj = begin3ds2Auth(stripe3ds2Fingerprint, stripe3ds2TransactionViewModel$start3ds2Flow$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripe3ds2TransactionViewModel = this;
                    } catch (Throwable th) {
                        th = th;
                        stripe3ds2TransactionViewModel = this;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                        stripe3ds2TransactionViewModel.savedStateHandle.set(KEY_HAS_COMPLETED, Boxing.boxBoolean(true));
                        stripe3ds2TransactionViewModel.setHasCompleted(true);
                        return m4812constructorimpl;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    stripe3ds2TransactionViewModel = (Stripe3ds2TransactionViewModel) stripe3ds2TransactionViewModel$start3ds2Flow$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion22 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                        stripe3ds2TransactionViewModel.savedStateHandle.set(KEY_HAS_COMPLETED, Boxing.boxBoolean(true));
                        stripe3ds2TransactionViewModel.setHasCompleted(true);
                        return m4812constructorimpl;
                    }
                }
                m4812constructorimpl = Result.m4812constructorimpl((NextStep) obj);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    stripe3ds2TransactionViewModel.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(stripe3ds2TransactionViewModel.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.Auth3ds2RequestParamsFailed, null, null, null, null, 30, null));
                    String str = null;
                    int i2 = 0;
                    m4812constructorimpl = new NextStep.Complete(new PaymentFlowResult.Unvalidated(str, i2, StripeException.INSTANCE.create(m4815exceptionOrNullimpl), false, null, null, null, 123, null));
                }
                stripe3ds2TransactionViewModel.savedStateHandle.set(KEY_HAS_COMPLETED, Boxing.boxBoolean(true));
                stripe3ds2TransactionViewModel.setHasCompleted(true);
                return m4812constructorimpl;
            }
        }
        stripe3ds2TransactionViewModel$start3ds2Flow$1 = new Stripe3ds2TransactionViewModel$start3ds2Flow$1(this, continuation);
        Object obj2 = stripe3ds2TransactionViewModel$start3ds2Flow$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripe3ds2TransactionViewModel$start3ds2Flow$1.label;
        if (i != 0) {
        }
        m4812constructorimpl = Result.m4812constructorimpl((NextStep) obj2);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
        stripe3ds2TransactionViewModel.savedStateHandle.set(KEY_HAS_COMPLETED, Boxing.boxBoolean(true));
        stripe3ds2TransactionViewModel.setHasCompleted(true);
        return m4812constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object begin3ds2Auth(Stripe3ds2Fingerprint stripe3ds2Fingerprint, Continuation<? super NextStep> continuation) {
        Stripe3ds2TransactionViewModel$begin3ds2Auth$1 stripe3ds2TransactionViewModel$begin3ds2Auth$1;
        int i;
        Stripe3ds2Fingerprint stripe3ds2Fingerprint2;
        Stripe3ds2TransactionViewModel stripe3ds2TransactionViewModel;
        Transaction transaction;
        int i2;
        ApiRequest.Options requestOptions;
        Stripe3ds2Fingerprint stripe3ds2Fingerprint3;
        int i3;
        Transaction transaction2;
        Object obj;
        Throwable m4815exceptionOrNullimpl;
        if (continuation instanceof Stripe3ds2TransactionViewModel$begin3ds2Auth$1) {
            stripe3ds2TransactionViewModel$begin3ds2Auth$1 = (Stripe3ds2TransactionViewModel$begin3ds2Auth$1) continuation;
            if ((stripe3ds2TransactionViewModel$begin3ds2Auth$1.label & Integer.MIN_VALUE) != 0) {
                stripe3ds2TransactionViewModel$begin3ds2Auth$1.label -= Integer.MIN_VALUE;
                Stripe3ds2TransactionViewModel$begin3ds2Auth$1 stripe3ds2TransactionViewModel$begin3ds2Auth$12 = stripe3ds2TransactionViewModel$begin3ds2Auth$1;
                Object obj2 = stripe3ds2TransactionViewModel$begin3ds2Auth$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = stripe3ds2TransactionViewModel$begin3ds2Auth$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Transaction createTransaction = this.threeDs2Service.createTransaction(this.args.getSdkTransactionId(), stripe3ds2Fingerprint.getDirectoryServerEncryption().getDirectoryServerId(), this.messageVersionRegistry.getCurrent(), this.args.getStripeIntent().getIsLiveMode(), stripe3ds2Fingerprint.getDirectoryServerName(), stripe3ds2Fingerprint.getDirectoryServerEncryption().getRootCerts(), stripe3ds2Fingerprint.getDirectoryServerEncryption().getDirectoryServerPublicKey(), stripe3ds2Fingerprint.getDirectoryServerEncryption().getKeyId(), this.args.getConfig().getUiCustomization$payments_core_release().getUiCustomization());
                    int timeout$payments_core_release = this.args.getConfig().getTimeout$payments_core_release();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Stripe3ds2TransactionViewModel stripe3ds2TransactionViewModel2 = this;
                        requestOptions = this.args.getRequestOptions();
                        stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$0 = this;
                        stripe3ds2Fingerprint2 = stripe3ds2Fingerprint;
                    } catch (Throwable th) {
                        th = th;
                        stripe3ds2Fingerprint2 = stripe3ds2Fingerprint;
                    }
                    try {
                        stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$1 = stripe3ds2Fingerprint2;
                        stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$2 = createTransaction;
                        stripe3ds2TransactionViewModel$begin3ds2Auth$12.I$0 = timeout$payments_core_release;
                        stripe3ds2TransactionViewModel$begin3ds2Auth$12.label = 1;
                        obj2 = perform3ds2AuthenticationRequest(createTransaction, stripe3ds2Fingerprint, requestOptions, timeout$payments_core_release, stripe3ds2TransactionViewModel$begin3ds2Auth$12);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stripe3ds2TransactionViewModel = this;
                        transaction = createTransaction;
                        i2 = timeout$payments_core_release;
                        stripe3ds2Fingerprint3 = stripe3ds2Fingerprint2;
                    } catch (Throwable th2) {
                        th = th2;
                        stripe3ds2TransactionViewModel = this;
                        transaction = createTransaction;
                        i2 = timeout$payments_core_release;
                        Result.Companion companion2 = Result.INSTANCE;
                        i3 = i2;
                        transaction2 = transaction;
                        stripe3ds2Fingerprint3 = stripe3ds2Fingerprint2;
                        obj = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(obj);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                        return (NextStep) obj2;
                    }
                    i2 = stripe3ds2TransactionViewModel$begin3ds2Auth$12.I$0;
                    transaction = (Transaction) stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$2;
                    stripe3ds2Fingerprint3 = (Stripe3ds2Fingerprint) stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$1;
                    stripe3ds2TransactionViewModel = (Stripe3ds2TransactionViewModel) stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                    } catch (Throwable th3) {
                        th = th3;
                        stripe3ds2Fingerprint2 = stripe3ds2Fingerprint3;
                        Result.Companion companion22 = Result.INSTANCE;
                        i3 = i2;
                        transaction2 = transaction;
                        stripe3ds2Fingerprint3 = stripe3ds2Fingerprint2;
                        obj = Result.m4812constructorimpl(ResultKt.createFailure(th));
                        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(obj);
                        if (m4815exceptionOrNullimpl != null) {
                        }
                    }
                }
                i3 = i2;
                transaction2 = transaction;
                obj = Result.m4812constructorimpl((Stripe3ds2AuthResult) obj2);
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(obj);
                if (m4815exceptionOrNullimpl != null) {
                    String source = stripe3ds2Fingerprint3.getSource();
                    stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$0 = null;
                    stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$1 = null;
                    stripe3ds2TransactionViewModel$begin3ds2Auth$12.L$2 = null;
                    stripe3ds2TransactionViewModel$begin3ds2Auth$12.label = 2;
                    obj2 = stripe3ds2TransactionViewModel.on3ds2AuthSuccess$payments_core_release((Stripe3ds2AuthResult) obj, transaction2, source, i3, stripe3ds2TransactionViewModel$begin3ds2Auth$12);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (NextStep) obj2;
                }
                return new NextStep.Complete(new PaymentFlowResult.Unvalidated(null, 0, StripeException.INSTANCE.create(m4815exceptionOrNullimpl), false, null, null, null, 123, null));
            }
        }
        stripe3ds2TransactionViewModel$begin3ds2Auth$1 = new Stripe3ds2TransactionViewModel$begin3ds2Auth$1(this, continuation);
        Stripe3ds2TransactionViewModel$begin3ds2Auth$1 stripe3ds2TransactionViewModel$begin3ds2Auth$122 = stripe3ds2TransactionViewModel$begin3ds2Auth$1;
        Object obj22 = stripe3ds2TransactionViewModel$begin3ds2Auth$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = stripe3ds2TransactionViewModel$begin3ds2Auth$122.label;
        if (i != 0) {
        }
        i3 = i2;
        transaction2 = transaction;
        obj = Result.m4812constructorimpl((Stripe3ds2AuthResult) obj22);
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(obj);
        if (m4815exceptionOrNullimpl != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object perform3ds2AuthenticationRequest(Transaction transaction, Stripe3ds2Fingerprint stripe3ds2Fingerprint, ApiRequest.Options options, int i, Continuation<? super Stripe3ds2AuthResult> continuation) {
        return BuildersKt.withContext(this.workContext, new Stripe3ds2TransactionViewModel$perform3ds2AuthenticationRequest$2(transaction, stripe3ds2Fingerprint, i, this, options, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object on3ds2AuthSuccess$payments_core_release(Stripe3ds2AuthResult stripe3ds2AuthResult, Transaction transaction, String str, int i, Continuation<? super NextStep> continuation) {
        Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1 stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1;
        int i2;
        String joinToString$default;
        if (continuation instanceof Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1) {
            stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1 = (Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1) continuation;
            if ((stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1.label & Integer.MIN_VALUE) != 0) {
                stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1.label -= Integer.MIN_VALUE;
                Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1 stripe3ds2TransactionViewModel$on3ds2AuthSuccess$12 = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1;
                Object obj = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$12.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    Stripe3ds2AuthResult.Ares ares = stripe3ds2AuthResult.getAres();
                    if (ares != null) {
                        if (ares.isChallenge()) {
                            stripe3ds2TransactionViewModel$on3ds2AuthSuccess$12.label = 1;
                            obj = startChallengeFlow$payments_core_release(ares, transaction, str, i, stripe3ds2TransactionViewModel$on3ds2AuthSuccess$12);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            return startFrictionlessFlow();
                        }
                    } else {
                        if (stripe3ds2AuthResult.getFallbackRedirectUrl() != null) {
                            return on3ds2AuthFallback(stripe3ds2AuthResult.getFallbackRedirectUrl());
                        }
                        Stripe3ds2AuthResult.ThreeDS2Error error = stripe3ds2AuthResult.getError();
                        String str2 = "Invalid 3DS2 authentication response";
                        if (error != null && (joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{Intrinsics.stringPlus("Code: ", error.getErrorCode()), Intrinsics.stringPlus("Detail: ", error.getErrorDetail()), Intrinsics.stringPlus("Description: ", error.getErrorDescription()), Intrinsics.stringPlus("Component: ", error.getErrorComponent())}), ", ", null, null, 0, null, null, 62, null)) != null) {
                            str2 = joinToString$default;
                        }
                        return new NextStep.Complete(new PaymentFlowResult.Unvalidated(null, 0, StripeException.INSTANCE.create(new RuntimeException(Intrinsics.stringPlus("Error encountered during 3DS2 authentication request. ", str2))), false, null, null, null, 123, null));
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (NextStep) obj;
            }
        }
        stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1 = new Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1(this, continuation);
        Stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1 stripe3ds2TransactionViewModel$on3ds2AuthSuccess$122 = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$1;
        Object obj2 = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = stripe3ds2TransactionViewModel$on3ds2AuthSuccess$122.label;
        if (i2 != 0) {
        }
        return (NextStep) obj2;
    }

    private final NextStep on3ds2AuthFallback(String fallbackRedirectUrl) {
        this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.Auth3ds2Fallback, null, null, null, null, 30, null));
        String id = this.args.getStripeIntent().getId();
        String str = id == null ? "" : id;
        int requestCode$payments_core_release = StripePaymentController.INSTANCE.getRequestCode$payments_core_release(this.args.getStripeIntent());
        String clientSecret = this.args.getStripeIntent().getClientSecret();
        return new NextStep.StartFallback(new PaymentBrowserAuthContract.Args(str, requestCode$payments_core_release, clientSecret == null ? "" : clientSecret, fallbackRedirectUrl, null, this.args.getEnableLogging(), null, this.args.getRequestOptions().getStripeAccount$payments_core_release(), true, false, null, this.args.getPublishableKey(), this.isInstantApp, 1600, null));
    }

    private final NextStep startFrictionlessFlow() {
        this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.Auth3ds2Frictionless, null, null, null, null, 30, null));
        return new NextStep.Complete(new PaymentFlowResult.Unvalidated(this.args.getStripeIntent().getClientSecret(), 0, null, false, null, null, this.args.getRequestOptions().getStripeAccount$payments_core_release(), 62, null));
    }

    public final Object initChallenge(InitChallengeArgs initChallengeArgs, Continuation<? super InitChallengeResult> continuation) {
        return this.initChallengeRepository.startChallenge(initChallengeArgs, continuation);
    }

    public final Object startChallengeFlow$payments_core_release(Stripe3ds2AuthResult.Ares ares, Transaction transaction, String str, int i, Continuation<? super NextStep.StartChallenge> continuation) {
        return BuildersKt.withContext(this.workContext, new Stripe3ds2TransactionViewModel$startChallengeFlow$2(ares, transaction, i, this, str, null), continuation);
    }

    /* compiled from: Stripe3ds2TransactionViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/payments/core/authentication/threeds2/Stripe3ds2TransactionViewModel$Companion;", "", "()V", "KEY_HAS_COMPLETED", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
