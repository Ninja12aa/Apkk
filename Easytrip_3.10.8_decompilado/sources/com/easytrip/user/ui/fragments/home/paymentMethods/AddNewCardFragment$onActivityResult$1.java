package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.content.Intent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.fragment.FragmentKt;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.Event;
import com.bugsnag.android.OnErrorCallback;
import com.bugsnag.android.Severity;
import com.easytrip.user.R;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.google.gson.GsonBuilder;
import com.stripe.android.SetupIntentResult;
import com.stripe.android.Stripe;
import com.stripe.android.StripeKtxKt;
import com.stripe.android.model.SetupIntent;
import com.stripe.android.model.StripeIntent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddNewCardFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onActivityResult$1", f = "AddNewCardFragment.kt", i = {}, l = {TypedValues.AttributesType.TYPE_PIVOT_TARGET}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddNewCardFragment$onActivityResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $data;
    final /* synthetic */ int $requestCode;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AddNewCardFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewCardFragment$onActivityResult$1(AddNewCardFragment addNewCardFragment, int i, Intent intent, Continuation<? super AddNewCardFragment$onActivityResult$1> continuation) {
        super(2, continuation);
        this.this$0 = addNewCardFragment;
        this.$requestCode = i;
        this.$data = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AddNewCardFragment$onActivityResult$1 addNewCardFragment$onActivityResult$1 = new AddNewCardFragment$onActivityResult$1(this.this$0, this.$requestCode, this.$data, continuation);
        addNewCardFragment$onActivityResult$1.L$0 = obj;
        return addNewCardFragment$onActivityResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddNewCardFragment$onActivityResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m4812constructorimpl;
        Stripe stripe;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AddNewCardFragment addNewCardFragment = this.this$0;
                int i2 = this.$requestCode;
                Intent intent = this.$data;
                Result.Companion companion = Result.INSTANCE;
                stripe = addNewCardFragment.stripe;
                if (stripe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stripe");
                    stripe = null;
                }
                Intrinsics.checkNotNull(intent);
                this.label = 1;
                obj = StripeKtxKt.getSetupIntentResult(stripe, i2, intent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m4812constructorimpl = Result.m4812constructorimpl(((SetupIntentResult) obj).getIntent());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        final AddNewCardFragment addNewCardFragment2 = this.this$0;
        final Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
            addNewCardFragment2.endLoadingBehavior();
            String message = m4815exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = addNewCardFragment2.getString(R.string.error_request);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            addNewCardFragment2.showError(message);
            Bugsnag.notify(new Throwable(), new OnErrorCallback() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onActivityResult$1$$ExternalSyntheticLambda1
                @Override // com.bugsnag.android.OnErrorCallback
                public final boolean onError(Event event) {
                    boolean invokeSuspend$lambda$5$lambda$4;
                    invokeSuspend$lambda$5$lambda$4 = AddNewCardFragment$onActivityResult$1.invokeSuspend$lambda$5$lambda$4(m4815exceptionOrNullimpl, addNewCardFragment2, event);
                    return invokeSuspend$lambda$5$lambda$4;
                }
            });
        } else {
            SetupIntent setupIntent = (SetupIntent) m4812constructorimpl;
            final StripeIntent.Status status = setupIntent.getStatus();
            if (status != StripeIntent.Status.Succeeded) {
                addNewCardFragment2.endLoadingBehavior();
                String lastErrorMessage = setupIntent.getLastErrorMessage();
                if (lastErrorMessage == null) {
                    lastErrorMessage = addNewCardFragment2.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(lastErrorMessage, "getString(...)");
                }
                addNewCardFragment2.showError(lastErrorMessage);
                Bugsnag.notify(new Throwable(), new OnErrorCallback() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.AddNewCardFragment$onActivityResult$1$$ExternalSyntheticLambda0
                    @Override // com.bugsnag.android.OnErrorCallback
                    public final boolean onError(Event event) {
                        boolean invokeSuspend$lambda$3$lambda$2;
                        invokeSuspend$lambda$3$lambda$2 = AddNewCardFragment$onActivityResult$1.invokeSuspend$lambda$3$lambda$2(StripeIntent.Status.this, event);
                        return invokeSuspend$lambda$3$lambda$2;
                    }
                });
            } else {
                new GsonBuilder().setPrettyPrinting().create();
                addNewCardFragment2.endLoadingBehavior();
                String string = addNewCardFragment2.getString(R.string.print_tarjtea_agregada);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                addNewCardFragment2.showSuccess(string);
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(addNewCardFragment2.requireContext());
                Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                ParametersBuilder parametersBuilder = new ParametersBuilder();
                parametersBuilder.param("card_was_added", "Se agregó una tarjeta a formas de pago");
                firebaseAnalytics.logEvent("card_was_added", parametersBuilder.getZza());
                FragmentKt.findNavController(addNewCardFragment2).popBackStack();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$3$lambda$2(StripeIntent.Status status, Event event) {
        String str;
        if (status == null || (str = status.name()) == null) {
            str = "Not succedeed";
        }
        event.addMetadata("Error Stripe", "Stripe status: ", str);
        event.setSeverity(Severity.ERROR);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$5$lambda$4(Throwable th, AddNewCardFragment addNewCardFragment, Event event) {
        String message = th.getMessage();
        if (message == null) {
            message = addNewCardFragment.getString(R.string.error_request_report_bugsnag);
            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
        }
        event.addMetadata("Exception Stripe", "Description exception: ", message);
        event.setSeverity(Severity.ERROR);
        return true;
    }
}
