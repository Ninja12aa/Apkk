package com.grupopakar.zapateriaspakarapp.ui.dialog;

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

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$14$1", f = "ProductDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$14$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<Boolean> $showDialogTypeSend$delegate;
    final /* synthetic */ MutableState<Boolean> $showOption$delegate;
    final /* synthetic */ State<LisProductState> $stateProducts$delegate;
    final /* synthetic */ MutableState<String> $typeSend$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductDialogKt$ProductDialog$14$1(NavigationViewModel navigationViewModel, State<LisProductState> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ProductDialogKt$ProductDialog$14$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$stateProducts$delegate = state;
        this.$showOption$delegate = mutableState;
        this.$typeSend$delegate = mutableState2;
        this.$showDialogTypeSend$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDialogKt$ProductDialog$14$1(this.$navigationViewModel, this.$stateProducts$delegate, this.$showOption$delegate, this.$typeSend$delegate, this.$showDialogTypeSend$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$14$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState ProductDialog$lambda$32;
        LisProductState ProductDialog$lambda$322;
        boolean ProductDialog$lambda$19;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductDialog$lambda$32 = ProductDialogKt.ProductDialog$lambda$32(this.$stateProducts$delegate);
            if (ProductDialog$lambda$32.getAddBagBoolean()) {
                if (PurchaseModel.INSTANCE.getTypeSend().length() <= 0) {
                    ProductDialogKt.ProductDialog$lambda$31(this.$showDialogTypeSend$delegate, true);
                } else {
                    String typeSend = PurchaseModel.INSTANCE.getTypeSend();
                    if (Intrinsics.areEqual(typeSend, Strings.lb_domicilio)) {
                        ProductDialog$lambda$19 = ProductDialogKt.ProductDialog$lambda$19(this.$showOption$delegate);
                        if (!ProductDialog$lambda$19) {
                            this.$navigationViewModel.showMessage(Strings.mensaje_termina_compra, SnackbarType.WARNING);
                        } else {
                            this.$typeSend$delegate.setValue(PurchaseModel.INSTANCE.getTypeSend());
                        }
                    } else if (Intrinsics.areEqual(typeSend, Strings.lb_tienda)) {
                        this.$typeSend$delegate.setValue(PurchaseModel.INSTANCE.getTypeSend());
                    }
                }
            }
            ProductDialog$lambda$322 = ProductDialogKt.ProductDialog$lambda$32(this.$stateProducts$delegate);
            ProductDialog$lambda$322.setAddBagBoolean(false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
