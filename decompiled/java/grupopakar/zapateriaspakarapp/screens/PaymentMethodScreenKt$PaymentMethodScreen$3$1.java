package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$3$1", f = "PaymentMethodScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PaymentMethodScreenKt$PaymentMethodScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ String $idStore;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<BagState> $state$delegate;
    final /* synthetic */ String $typeSend;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentMethodScreenKt$PaymentMethodScreen$3$1(String str, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str2, State<BagState> state, Continuation<? super PaymentMethodScreenKt$PaymentMethodScreen$3$1> continuation) {
        super(2, continuation);
        this.$typeSend = str;
        this.$bagViewModel = bagViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$idStore = str2;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMethodScreenKt$PaymentMethodScreen$3$1(this.$typeSend, this.$bagViewModel, this.$navigationViewModel, this.$idStore, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentMethodScreenKt$PaymentMethodScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagState PaymentMethodScreen$lambda$4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentMethodScreen$lambda$4 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
            if (PaymentMethodScreen$lambda$4.getPaymentMethod().isEmpty()) {
                if (Intrinsics.areEqual(this.$typeSend, Strings.lb_domicilio)) {
                    this.$bagViewModel.getPaymentMethod(this.$navigationViewModel, Strings.id_Almacen_Pakar, false);
                } else if (Intrinsics.areEqual(this.$typeSend, Strings.lb_tienda) && this.$idStore.length() > 0) {
                    this.$bagViewModel.getPaymentMethod(this.$navigationViewModel, this.$idStore, true);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
