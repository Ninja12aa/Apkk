package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$5$1", f = "ProductDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $codigo;
    final /* synthetic */ String $imagen;
    final /* synthetic */ MutableState<List<String>> $lista$delegate;
    final /* synthetic */ String $llave;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ State<ProductState> $state$delegate;
    final /* synthetic */ String $user;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductDialogKt$ProductDialog$5$1(ProductViewModel productViewModel, NavigationViewModel navigationViewModel, String str, String str2, String str3, String str4, State<ProductState> state, MutableState<List<String>> mutableState, Continuation<? super ProductDialogKt$ProductDialog$5$1> continuation) {
        super(2, continuation);
        this.$productViewModel = productViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$llave = str;
        this.$user = str2;
        this.$codigo = str3;
        this.$imagen = str4;
        this.$state$delegate = state;
        this.$lista$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDialogKt$ProductDialog$5$1(this.$productViewModel, this.$navigationViewModel, this.$llave, this.$user, this.$codigo, this.$imagen, this.$state$delegate, this.$lista$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductState ProductDialog$lambda$9;
        List listOf;
        ProductState ProductDialog$lambda$92;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$productViewModel.getProductGeneral(this.$navigationViewModel, this.$llave, this.$user);
        this.$productViewModel.getProductSizes(this.$navigationViewModel, this.$llave);
        this.$productViewModel.getProductShots(this.$llave, this.$codigo);
        MutableState<List<String>> mutableState = this.$lista$delegate;
        ProductDialog$lambda$9 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
        if (ProductDialog$lambda$9.getProductShots() != null) {
            List listOf2 = CollectionsKt.listOf(this.$imagen);
            ProductDialog$lambda$92 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
            List<String> productShots = ProductDialog$lambda$92.getProductShots();
            Intrinsics.checkNotNull(productShots);
            listOf = CollectionsKt.plus((Collection) listOf2, (Iterable) productShots);
        } else {
            listOf = CollectionsKt.listOf(this.$imagen);
        }
        mutableState.setValue(listOf);
        return Unit.INSTANCE;
    }
}
