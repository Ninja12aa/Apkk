package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel;
import java.util.Iterator;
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

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$5$1", f = "ProductScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ State<ProductState> $state$delegate;
    final /* synthetic */ MutableState<SizeDTO> $tallaSeleccionada$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$5$1(ListProductViewModel listProductViewModel, ProductViewModel productViewModel, State<ProductState> state, MutableState<String> mutableState, MutableState<SizeDTO> mutableState2, Continuation<? super ProductScreenKt$ProductScreen$5$1> continuation) {
        super(2, continuation);
        this.$listProductViewModel = listProductViewModel;
        this.$productViewModel = productViewModel;
        this.$state$delegate = state;
        this.$user$delegate = mutableState;
        this.$tallaSeleccionada$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$5$1(this.$listProductViewModel, this.$productViewModel, this.$state$delegate, this.$user$delegate, this.$tallaSeleccionada$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductState ProductScreen$lambda$6;
        String ProductScreen$lambda$13;
        ProductState ProductScreen$lambda$62;
        ProductState ProductScreen$lambda$63;
        ProductState ProductScreen$lambda$64;
        ProductState ProductScreen$lambda$65;
        ProductState ProductScreen$lambda$66;
        ProductState ProductScreen$lambda$67;
        ProductState ProductScreen$lambda$68;
        String ProductScreen$lambda$132;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductScreen$lambda$6 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
            if (ProductScreen$lambda$6.getProductGeneral() != null) {
                ListProductViewModel listProductViewModel = this.$listProductViewModel;
                ProductScreen$lambda$13 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
                ProductScreen$lambda$62 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                ProductDTO productGeneral = ProductScreen$lambda$62.getProductGeneral();
                Intrinsics.checkNotNull(productGeneral);
                String tipo = productGeneral.getTipo();
                Intrinsics.checkNotNull(tipo);
                ProductScreen$lambda$63 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                ProductDTO productGeneral2 = ProductScreen$lambda$63.getProductGeneral();
                Intrinsics.checkNotNull(productGeneral2);
                listProductViewModel.getProductOptions(ProductScreen$lambda$13, tipo, productGeneral2.getNombreColor());
                if (UserModel.INSTANCE.getIdUser().length() > 0) {
                    ListProductViewModel listProductViewModel2 = this.$listProductViewModel;
                    ProductViewModel productViewModel = this.$productViewModel;
                    ProductScreen$lambda$66 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral3 = ProductScreen$lambda$66.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral3);
                    String nombreComercial = productGeneral3.getNombreComercial();
                    if (nombreComercial == null) {
                        nombreComercial = "";
                    }
                    String str = nombreComercial;
                    ProductScreen$lambda$67 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral4 = ProductScreen$lambda$67.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral4);
                    String tipo2 = productGeneral4.getTipo();
                    if (tipo2 == null) {
                        tipo2 = Strings.lb_otros;
                    }
                    String str2 = tipo2;
                    ActionOriginPreferences actionOriginPreferences = ActionOriginPreferences.CK;
                    ProductScreen$lambda$68 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral5 = ProductScreen$lambda$68.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral5);
                    double precio = productGeneral5.getPrecio();
                    ProductScreen$lambda$132 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
                    listProductViewModel2.registerPreference(productViewModel, str, str2, actionOriginPreferences, precio, ProductScreen$lambda$132);
                }
                MutableState<SizeDTO> mutableState = this.$tallaSeleccionada$delegate;
                SizeDTO sizeDTO = null;
                if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                    ProductScreen$lambda$65 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    List<SizeDTO> productSizes = ProductScreen$lambda$65.getProductSizes();
                    if (productSizes != null) {
                        Iterator<T> it = productSizes.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((SizeDTO) next).getCantidad() > 0) {
                                sizeDTO = next;
                                break;
                            }
                        }
                        sizeDTO = sizeDTO;
                    }
                } else {
                    ProductScreen$lambda$64 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    List<SizeDTO> productSizes2 = ProductScreen$lambda$64.getProductSizes();
                    if (productSizes2 != null) {
                        sizeDTO = (SizeDTO) CollectionsKt.firstOrNull((List) productSizes2);
                    }
                }
                mutableState.setValue(sizeDTO);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
