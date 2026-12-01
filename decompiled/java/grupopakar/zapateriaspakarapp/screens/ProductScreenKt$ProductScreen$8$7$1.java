package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$7$1", f = "ProductScreen.kt", i = {}, l = {476, 478}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$8$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ MutableState<Integer> $cantidad$delegate;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Function1<String, Unit> $navigateAddressSelect;
    final /* synthetic */ Function2<BagDTO, Boolean, Unit> $navigateStores;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<ProductDTO> $producto$delegate;
    final /* synthetic */ MutableState<Boolean> $purchaseNow$delegate;
    final /* synthetic */ MutableState<SizeDTO> $tallaSeleccionada$delegate;
    final /* synthetic */ MutableState<String> $typeSend$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProductScreenKt$ProductScreen$8$7$1(DataStoreManager dataStoreManager, NavigationViewModel navigationViewModel, BagViewModel bagViewModel, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, MutableState<ProductDTO> mutableState4, MutableState<SizeDTO> mutableState5, MutableState<String> mutableState6, Function2<? super BagDTO, ? super Boolean, Unit> function2, Function1<? super String, Unit> function1, Continuation<? super ProductScreenKt$ProductScreen$8$7$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$navigationViewModel = navigationViewModel;
        this.$bagViewModel = bagViewModel;
        this.$typeSend$delegate = mutableState;
        this.$purchaseNow$delegate = mutableState2;
        this.$cantidad$delegate = mutableState3;
        this.$producto$delegate = mutableState4;
        this.$tallaSeleccionada$delegate = mutableState5;
        this.$user$delegate = mutableState6;
        this.$navigateStores = function2;
        this.$navigateAddressSelect = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$8$7$1(this.$dataStoreManager, this.$navigationViewModel, this.$bagViewModel, this.$typeSend$delegate, this.$purchaseNow$delegate, this.$cantidad$delegate, this.$producto$delegate, this.$tallaSeleccionada$delegate, this.$user$delegate, this.$navigateStores, this.$navigateAddressSelect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$8$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String ProductScreen$lambda$25;
        boolean ProductScreen$lambda$31;
        String ProductScreen$lambda$252;
        int ProductScreen$lambda$15;
        ProductDTO ProductScreen$lambda$103$lambda$39;
        Object dataStore$default;
        String ProductScreen$lambda$253;
        Object dataStore$default2;
        SizeDTO ProductScreen$lambda$19;
        SizeDTO ProductScreen$lambda$192;
        ProductDTO ProductScreen$lambda$103$lambda$392;
        int ProductScreen$lambda$152;
        String ProductScreen$lambda$13;
        String ProductScreen$lambda$254;
        boolean ProductScreen$lambda$312;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProductScreen$lambda$25 = ProductScreenKt.ProductScreen$lambda$25(this.$typeSend$delegate);
            if (ProductScreen$lambda$25.length() > 0) {
                ProductScreen$lambda$31 = ProductScreenKt.ProductScreen$lambda$31(this.$purchaseNow$delegate);
                if (ProductScreen$lambda$31) {
                    ProductScreen$lambda$252 = ProductScreenKt.ProductScreen$lambda$25(this.$typeSend$delegate);
                    ProductScreen$lambda$15 = ProductScreenKt.ProductScreen$lambda$15(this.$cantidad$delegate);
                    double d = ProductScreen$lambda$15;
                    ProductScreen$lambda$103$lambda$39 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
                    double precio = d * ProductScreen$lambda$103$lambda$39.getPrecio();
                    this.label = 2;
                    dataStore$default = DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxDouble(precio), null, ProductScreen$lambda$252, null, null, null, null, null, this, 16449535, null);
                    if (dataStore$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    DataStoreManager dataStoreManager = this.$dataStoreManager;
                    ProductScreen$lambda$253 = ProductScreenKt.ProductScreen$lambda$25(this.$typeSend$delegate);
                    this.label = 1;
                    dataStore$default2 = DataStoreManager.setDataStore$default(dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ProductScreen$lambda$253, null, null, null, null, null, null, this, 16646143, null);
                    if (dataStore$default2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            dataStore$default2 = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            dataStore$default = obj;
        }
        ProductScreen$lambda$19 = ProductScreenKt.ProductScreen$lambda$19(this.$tallaSeleccionada$delegate);
        if (ProductScreen$lambda$19 != null) {
            NavigationViewModel navigationViewModel = this.$navigationViewModel;
            BagViewModel bagViewModel = this.$bagViewModel;
            DataStoreManager dataStoreManager2 = this.$dataStoreManager;
            ProductScreen$lambda$192 = ProductScreenKt.ProductScreen$lambda$19(this.$tallaSeleccionada$delegate);
            Intrinsics.checkNotNull(ProductScreen$lambda$192);
            ProductScreen$lambda$103$lambda$392 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
            ProductScreen$lambda$152 = ProductScreenKt.ProductScreen$lambda$15(this.$cantidad$delegate);
            ProductScreen$lambda$13 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
            ProductScreen$lambda$254 = ProductScreenKt.ProductScreen$lambda$25(this.$typeSend$delegate);
            ProductScreen$lambda$312 = ProductScreenKt.ProductScreen$lambda$31(this.$purchaseNow$delegate);
            final Function2<BagDTO, Boolean, Unit> function2 = this.$navigateStores;
            Function2 function22 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$7$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = ProductScreenKt$ProductScreen$8$7$1.invokeSuspend$lambda$0(Function2.this, (BagDTO) obj2, ((Boolean) obj3).booleanValue());
                    return invokeSuspend$lambda$0;
                }
            };
            final Function1<String, Unit> function1 = this.$navigateAddressSelect;
            ProductScreenKt.addBag(navigationViewModel, bagViewModel, dataStoreManager2, ProductScreen$lambda$192, ProductScreen$lambda$103$lambda$392, ProductScreen$lambda$152, ProductScreen$lambda$13, ProductScreen$lambda$254, ProductScreen$lambda$312, function22, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$7$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit invokeSuspend$lambda$1;
                    invokeSuspend$lambda$1 = ProductScreenKt$ProductScreen$8$7$1.invokeSuspend$lambda$1(Function1.this, (String) obj2);
                    return invokeSuspend$lambda$1;
                }
            }, (r25 & 2048) != 0 ? false : false);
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
    public static final Unit invokeSuspend$lambda$1(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
