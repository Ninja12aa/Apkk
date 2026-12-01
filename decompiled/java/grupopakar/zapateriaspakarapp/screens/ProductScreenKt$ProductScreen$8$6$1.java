package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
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

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$6$1", f = "ProductScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$8$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<Boolean> $purchaseNow$delegate;
    final /* synthetic */ MutableState<Boolean> $showDialogTypeSend$delegate;
    final /* synthetic */ MutableState<Boolean> $showOption$delegate;
    final /* synthetic */ State<LisProductState> $stateProducts$delegate;
    final /* synthetic */ MutableState<String> $typeSend$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$8$6$1(NavigationViewModel navigationViewModel, State<LisProductState> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super ProductScreenKt$ProductScreen$8$6$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$stateProducts$delegate = state;
        this.$showOption$delegate = mutableState;
        this.$typeSend$delegate = mutableState2;
        this.$showDialogTypeSend$delegate = mutableState3;
        this.$purchaseNow$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$8$6$1(this.$navigationViewModel, this.$stateProducts$delegate, this.$showOption$delegate, this.$typeSend$delegate, this.$showDialogTypeSend$delegate, this.$purchaseNow$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$8$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState ProductScreen$lambda$17;
        LisProductState ProductScreen$lambda$172;
        boolean ProductScreen$lambda$28;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductScreen$lambda$17 = ProductScreenKt.ProductScreen$lambda$17(this.$stateProducts$delegate);
            if (ProductScreen$lambda$17.getAddBagBoolean()) {
                if (PurchaseModel.INSTANCE.getTypeSend().length() <= 0) {
                    ProductScreenKt.ProductScreen$lambda$23(this.$showDialogTypeSend$delegate, true);
                } else {
                    String typeSend = PurchaseModel.INSTANCE.getTypeSend();
                    if (Intrinsics.areEqual(typeSend, Strings.lb_domicilio)) {
                        ProductScreen$lambda$28 = ProductScreenKt.ProductScreen$lambda$28(this.$showOption$delegate);
                        if (!ProductScreen$lambda$28) {
                            this.$navigationViewModel.showMessage(Strings.mensaje_termina_compra, SnackbarType.WARNING);
                        } else {
                            this.$typeSend$delegate.setValue(PurchaseModel.INSTANCE.getTypeSend());
                        }
                    } else if (Intrinsics.areEqual(typeSend, Strings.lb_tienda)) {
                        this.$typeSend$delegate.setValue(PurchaseModel.INSTANCE.getTypeSend());
                    }
                }
                ProductScreenKt.ProductScreen$lambda$32(this.$purchaseNow$delegate, false);
                ProductScreen$lambda$172 = ProductScreenKt.ProductScreen$lambda$17(this.$stateProducts$delegate);
                ProductScreen$lambda$172.setAddBagBoolean(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
