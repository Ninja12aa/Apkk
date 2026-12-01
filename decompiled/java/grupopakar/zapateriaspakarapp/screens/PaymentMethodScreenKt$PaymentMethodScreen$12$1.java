package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.enums.TypeMethodPayment;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$12$1", f = "PaymentMethodScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PaymentMethodScreenKt$PaymentMethodScreen$12$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ MutableState<Integer> $idAddressInvoicing$delegate;
    final /* synthetic */ String $idOrder;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<BagState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentMethodScreenKt$PaymentMethodScreen$12$1(NavigationViewModel navigationViewModel, BagViewModel bagViewModel, String str, MutableState<Integer> mutableState, State<BagState> state, Continuation<? super PaymentMethodScreenKt$PaymentMethodScreen$12$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$bagViewModel = bagViewModel;
        this.$idOrder = str;
        this.$idAddressInvoicing$delegate = mutableState;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMethodScreenKt$PaymentMethodScreen$12$1(this.$navigationViewModel, this.$bagViewModel, this.$idOrder, this.$idAddressInvoicing$delegate, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentMethodScreenKt$PaymentMethodScreen$12$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int PaymentMethodScreen$lambda$21;
        BagState PaymentMethodScreen$lambda$4;
        int PaymentMethodScreen$lambda$212;
        BagState PaymentMethodScreen$lambda$42;
        BagState PaymentMethodScreen$lambda$43;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentMethodScreen$lambda$21 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$21(this.$idAddressInvoicing$delegate);
            if (PaymentMethodScreen$lambda$21 > 0) {
                PaymentMethodScreen$lambda$4 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                if (PaymentMethodScreen$lambda$4.getSelectMPayInvoicing() != null) {
                    NavigationViewModel navigationViewModel = this.$navigationViewModel;
                    BagViewModel bagViewModel = this.$bagViewModel;
                    String str = this.$idOrder;
                    PaymentMethodScreen$lambda$212 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$21(this.$idAddressInvoicing$delegate);
                    PaymentMethodScreen$lambda$42 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    TypeMethodPayment selectMPayInvoicing = PaymentMethodScreen$lambda$42.getSelectMPayInvoicing();
                    Intrinsics.checkNotNull(selectMPayInvoicing);
                    PaymentMethodScreen$lambda$43 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    PaymentMethodScreenKt.getLinkWhithInvoincing(navigationViewModel, bagViewModel, str, PaymentMethodScreen$lambda$212, selectMPayInvoicing, PaymentMethodScreen$lambda$43.isNewLink());
                    this.$bagViewModel.selectTypeMethodPayment(null, false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
