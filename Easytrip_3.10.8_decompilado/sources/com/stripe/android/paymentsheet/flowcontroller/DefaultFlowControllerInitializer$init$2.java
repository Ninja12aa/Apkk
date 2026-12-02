package com.stripe.android.paymentsheet.flowcontroller;

import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.flowcontroller.FlowControllerInitializer;
import com.stripe.android.paymentsheet.model.ClientSecret;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DefaultFlowControllerInitializer.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/stripe/android/paymentsheet/flowcontroller/FlowControllerInitializer$InitResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.flowcontroller.DefaultFlowControllerInitializer$init$2", f = "DefaultFlowControllerInitializer.kt", i = {1}, l = {41, 43, 49}, m = "invokeSuspend", n = {"isGooglePayReady"}, s = {"Z$0"})
/* loaded from: classes5.dex */
final class DefaultFlowControllerInitializer$init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FlowControllerInitializer.InitResult>, Object> {
    final /* synthetic */ ClientSecret $clientSecret;
    final /* synthetic */ PaymentSheet.Configuration $paymentSheetConfiguration;
    boolean Z$0;
    int label;
    final /* synthetic */ DefaultFlowControllerInitializer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlowControllerInitializer$init$2(DefaultFlowControllerInitializer defaultFlowControllerInitializer, PaymentSheet.Configuration configuration, ClientSecret clientSecret, Continuation<? super DefaultFlowControllerInitializer$init$2> continuation) {
        super(2, continuation);
        this.this$0 = defaultFlowControllerInitializer;
        this.$paymentSheetConfiguration = configuration;
        this.$clientSecret = clientSecret;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultFlowControllerInitializer$init$2(this.this$0, this.$paymentSheetConfiguration, this.$clientSecret, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FlowControllerInitializer.InitResult> continuation) {
        return ((DefaultFlowControllerInitializer$init$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean booleanValue;
        FlowControllerInitializer.InitResult initResult;
        PaymentSheet.CustomerConfiguration customer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.isGooglePayReady(this.$paymentSheetConfiguration, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (FlowControllerInitializer.InitResult) obj;
                }
                booleanValue = this.Z$0;
                ResultKt.throwOnFailure(obj);
                initResult = (FlowControllerInitializer.InitResult) obj;
                if (initResult == null) {
                    return initResult;
                }
                this.label = 3;
                obj = this.this$0.createWithoutCustomer(this.$clientSecret, this.$paymentSheetConfiguration, booleanValue, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (FlowControllerInitializer.InitResult) obj;
            }
            ResultKt.throwOnFailure(obj);
        }
        booleanValue = ((Boolean) obj).booleanValue();
        PaymentSheet.Configuration configuration = this.$paymentSheetConfiguration;
        initResult = null;
        if (configuration != null && (customer = configuration.getCustomer()) != null) {
            DefaultFlowControllerInitializer defaultFlowControllerInitializer = this.this$0;
            ClientSecret clientSecret = this.$clientSecret;
            PaymentSheet.Configuration configuration2 = this.$paymentSheetConfiguration;
            this.Z$0 = booleanValue;
            this.label = 2;
            obj = defaultFlowControllerInitializer.createWithCustomer(clientSecret, customer, configuration2, booleanValue, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            initResult = (FlowControllerInitializer.InitResult) obj;
        }
        if (initResult == null) {
        }
    }
}
