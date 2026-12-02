package com.stripe.android.payments.core.authentication.threeds2;

import androidx.activity.result.ActivityResultLauncher;
import com.stripe.android.auth.PaymentBrowserAuthContract;
import com.stripe.android.payments.core.authentication.threeds2.NextStep;
import com.stripe.android.stripe3ds2.transaction.ChallengeResult;
import com.stripe.android.stripe3ds2.transaction.InitChallengeResult;
import com.stripe.android.stripe3ds2.views.ChallengeViewArgs;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: Stripe3ds2TransactionActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.payments.core.authentication.threeds2.Stripe3ds2TransactionActivity$onCreate$3", f = "Stripe3ds2TransactionActivity.kt", i = {}, l = {108, 112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class Stripe3ds2TransactionActivity$onCreate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityResultLauncher<PaymentBrowserAuthContract.Args> $browserLauncher;
    final /* synthetic */ ActivityResultLauncher<ChallengeViewArgs> $challengeLauncher;
    final /* synthetic */ Function1<ChallengeResult, Job> $onChallengeResult;
    final /* synthetic */ Lazy<Stripe3ds2TransactionViewModel> $viewModel$delegate;
    int label;
    final /* synthetic */ Stripe3ds2TransactionActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Stripe3ds2TransactionActivity$onCreate$3(Stripe3ds2TransactionActivity stripe3ds2TransactionActivity, ActivityResultLauncher<ChallengeViewArgs> activityResultLauncher, Function1<? super ChallengeResult, ? extends Job> function1, ActivityResultLauncher<PaymentBrowserAuthContract.Args> activityResultLauncher2, Lazy<Stripe3ds2TransactionViewModel> lazy, Continuation<? super Stripe3ds2TransactionActivity$onCreate$3> continuation) {
        super(2, continuation);
        this.this$0 = stripe3ds2TransactionActivity;
        this.$challengeLauncher = activityResultLauncher;
        this.$onChallengeResult = function1;
        this.$browserLauncher = activityResultLauncher2;
        this.$viewModel$delegate = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Stripe3ds2TransactionActivity$onCreate$3(this.this$0, this.$challengeLauncher, this.$onChallengeResult, this.$browserLauncher, this.$viewModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Stripe3ds2TransactionActivity$onCreate$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Stripe3ds2TransactionViewModel m4552onCreate$lambda6;
        Stripe3ds2TransactionViewModel m4552onCreate$lambda62;
        InitChallengeResult initChallengeResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isFinishing()) {
                m4552onCreate$lambda6 = Stripe3ds2TransactionActivity.m4552onCreate$lambda6(this.$viewModel$delegate);
                this.label = 1;
                obj = m4552onCreate$lambda6.start3ds2Flow(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            initChallengeResult = (InitChallengeResult) obj;
            if (!(initChallengeResult instanceof InitChallengeResult.Start)) {
                this.$challengeLauncher.launch(((InitChallengeResult.Start) initChallengeResult).getChallengeViewArgs());
            } else if (initChallengeResult instanceof InitChallengeResult.End) {
                this.$onChallengeResult.invoke(((InitChallengeResult.End) initChallengeResult).getChallengeResult());
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        NextStep nextStep = (NextStep) obj;
        if (!(nextStep instanceof NextStep.StartChallenge)) {
            if (nextStep instanceof NextStep.StartFallback) {
                this.$browserLauncher.launch(((NextStep.StartFallback) nextStep).getArgs());
            } else if (nextStep instanceof NextStep.Complete) {
                this.this$0.finishWithResult(((NextStep.Complete) nextStep).getResult());
            }
            return Unit.INSTANCE;
        }
        m4552onCreate$lambda62 = Stripe3ds2TransactionActivity.m4552onCreate$lambda6(this.$viewModel$delegate);
        this.label = 2;
        obj = m4552onCreate$lambda62.initChallenge(((NextStep.StartChallenge) nextStep).getArgs(), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        initChallengeResult = (InitChallengeResult) obj;
        if (!(initChallengeResult instanceof InitChallengeResult.Start)) {
        }
        return Unit.INSTANCE;
    }
}
