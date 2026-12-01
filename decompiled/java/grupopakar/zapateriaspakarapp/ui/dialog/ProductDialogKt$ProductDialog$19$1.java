package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$19$1", f = "ProductDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$19$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ProductState> $state$delegate;
    final /* synthetic */ State<AppUiState> $stateNav$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductDialogKt$ProductDialog$19$1(State<AppUiState> state, State<ProductState> state2, Continuation<? super ProductDialogKt$ProductDialog$19$1> continuation) {
        super(2, continuation);
        this.$stateNav$delegate = state;
        this.$state$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDialogKt$ProductDialog$19$1(this.$stateNav$delegate, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$19$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppUiState ProductDialog$lambda$11;
        ProductState ProductDialog$lambda$9;
        ProductState ProductDialog$lambda$92;
        ProductState ProductDialog$lambda$93;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductDialog$lambda$11 = ProductDialogKt.ProductDialog$lambda$11(this.$stateNav$delegate);
            if (!ProductDialog$lambda$11.getShowBottomDialog()) {
                ProductDialog$lambda$9 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                ProductDialog$lambda$9.setProductGeneral(null);
                ProductDialog$lambda$92 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                ProductDialog$lambda$92.setProductSizes(null);
                ProductDialog$lambda$93 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                ProductDialog$lambda$93.setProductShots(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
