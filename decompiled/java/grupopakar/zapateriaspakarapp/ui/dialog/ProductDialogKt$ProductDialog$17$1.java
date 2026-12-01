package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$17$1", f = "ProductDialog.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$17$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ MutableState<Integer> $cantidad$delegate;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Function2<BagDTO, Boolean, Unit> $navigateStores;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<ProductDTO> $product$delegate;
    final /* synthetic */ MutableState<SizeDTO> $tallaSeleccionada$delegate;
    final /* synthetic */ MutableState<String> $typeSend$delegate;
    final /* synthetic */ String $user;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProductDialogKt$ProductDialog$17$1(DataStoreManager dataStoreManager, NavigationViewModel navigationViewModel, BagViewModel bagViewModel, String str, MutableState<String> mutableState, MutableState<SizeDTO> mutableState2, MutableState<ProductDTO> mutableState3, MutableState<Integer> mutableState4, Function2<? super BagDTO, ? super Boolean, Unit> function2, Continuation<? super ProductDialogKt$ProductDialog$17$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$navigationViewModel = navigationViewModel;
        this.$bagViewModel = bagViewModel;
        this.$user = str;
        this.$typeSend$delegate = mutableState;
        this.$tallaSeleccionada$delegate = mutableState2;
        this.$product$delegate = mutableState3;
        this.$cantidad$delegate = mutableState4;
        this.$navigateStores = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDialogKt$ProductDialog$17$1(this.$dataStoreManager, this.$navigationViewModel, this.$bagViewModel, this.$user, this.$typeSend$delegate, this.$tallaSeleccionada$delegate, this.$product$delegate, this.$cantidad$delegate, this.$navigateStores, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$17$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String ProductDialog$lambda$16;
        String ProductDialog$lambda$162;
        SizeDTO ProductDialog$lambda$13;
        SizeDTO ProductDialog$lambda$132;
        ProductDTO ProductDialog$lambda$26;
        int ProductDialog$lambda$7;
        String ProductDialog$lambda$163;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProductDialog$lambda$16 = ProductDialogKt.ProductDialog$lambda$16(this.$typeSend$delegate);
            if (ProductDialog$lambda$16.length() > 0) {
                DataStoreManager dataStoreManager = this.$dataStoreManager;
                ProductDialog$lambda$162 = ProductDialogKt.ProductDialog$lambda$16(this.$typeSend$delegate);
                this.label = 1;
                if (DataStoreManager.setDataStore$default(dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ProductDialog$lambda$162, null, null, null, null, null, null, this, 16646143, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProductDialog$lambda$13 = ProductDialogKt.ProductDialog$lambda$13(this.$tallaSeleccionada$delegate);
        if (ProductDialog$lambda$13 != null) {
            NavigationViewModel navigationViewModel = this.$navigationViewModel;
            BagViewModel bagViewModel = this.$bagViewModel;
            DataStoreManager dataStoreManager2 = this.$dataStoreManager;
            ProductDialog$lambda$132 = ProductDialogKt.ProductDialog$lambda$13(this.$tallaSeleccionada$delegate);
            Intrinsics.checkNotNull(ProductDialog$lambda$132);
            ProductDialog$lambda$26 = ProductDialogKt.ProductDialog$lambda$26(this.$product$delegate);
            Intrinsics.checkNotNull(ProductDialog$lambda$26);
            ProductDialog$lambda$7 = ProductDialogKt.ProductDialog$lambda$7(this.$cantidad$delegate);
            String str = this.$user;
            ProductDialog$lambda$163 = ProductDialogKt.ProductDialog$lambda$16(this.$typeSend$delegate);
            final Function2<BagDTO, Boolean, Unit> function2 = this.$navigateStores;
            ProductScreenKt.addBag(navigationViewModel, bagViewModel, dataStoreManager2, ProductDialog$lambda$132, ProductDialog$lambda$26, ProductDialog$lambda$7, str, ProductDialog$lambda$163, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$17$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = ProductDialogKt$ProductDialog$17$1.invokeSuspend$lambda$0(Function2.this, (BagDTO) obj2, ((Boolean) obj3).booleanValue());
                    return invokeSuspend$lambda$0;
                }
            }, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$17$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit invokeSuspend$lambda$1;
                    invokeSuspend$lambda$1 = ProductDialogKt$ProductDialog$17$1.invokeSuspend$lambda$1((String) obj2);
                    return invokeSuspend$lambda$1;
                }
            }, true);
        }
        this.$typeSend$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function2 function2, BagDTO bagDTO, boolean z) {
        function2.invoke(bagDTO, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(String str) {
        return Unit.INSTANCE;
    }
}
