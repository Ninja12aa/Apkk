package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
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

/* compiled from: PaymentMethodScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$7$1", f = "PaymentMethodScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PaymentMethodScreenKt$PaymentMethodScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ MutableState<Boolean> $hasVisited$delegate;
    final /* synthetic */ Screen $screen;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentMethodScreenKt$PaymentMethodScreen$7$1(Screen screen, BagViewModel bagViewModel, MutableState<Boolean> mutableState, Continuation<? super PaymentMethodScreenKt$PaymentMethodScreen$7$1> continuation) {
        super(2, continuation);
        this.$screen = screen;
        this.$bagViewModel = bagViewModel;
        this.$hasVisited$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMethodScreenKt$PaymentMethodScreen$7$1(this.$screen, this.$bagViewModel, this.$hasVisited$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentMethodScreenKt$PaymentMethodScreen$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean PaymentMethodScreen$lambda$10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$screen == Screen.PAYMENT_METHOD) {
            PaymentMethodScreen$lambda$10 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$10(this.$hasVisited$delegate);
            if (PaymentMethodScreen$lambda$10) {
                if (PurchaseModel.INSTANCE.getIdOrderPurchaseNow().length() > 0) {
                    if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSendNow(), Strings.lb_domicilio)) {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, false);
                    } else {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, true);
                    }
                } else if (PurchaseModel.INSTANCE.getIdOrderPurchase().length() > 0) {
                    if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchase(), false, false);
                    } else {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchase(), false, true);
                    }
                }
            }
            PaymentMethodScreenKt.PaymentMethodScreen$lambda$11(this.$hasVisited$delegate, true);
        }
        return Unit.INSTANCE;
    }
}
