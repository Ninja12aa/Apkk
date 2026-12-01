package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1", f = "ProductScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ MutableState<ProductDTO> $producto$delegate;
    final /* synthetic */ State<ProductState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1(ProductViewModel productViewModel, NavigationViewModel navigationViewModel, ListProductViewModel listProductViewModel, MutableState<ProductDTO> mutableState, MutableState<String> mutableState2, State<ProductState> state, Continuation<? super ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1> continuation) {
        super(2, continuation);
        this.$productViewModel = productViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$listProductViewModel = listProductViewModel;
        this.$producto$delegate = mutableState;
        this.$user$delegate = mutableState2;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1(this.$productViewModel, this.$navigationViewModel, this.$listProductViewModel, this.$producto$delegate, this.$user$delegate, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$8$1$1$1$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductDTO ProductScreen$lambda$103$lambda$39;
        String ProductScreen$lambda$13;
        ProductDTO ProductScreen$lambda$103$lambda$392;
        ProductDTO ProductScreen$lambda$103$lambda$393;
        ProductState ProductScreen$lambda$6;
        ProductState ProductScreen$lambda$62;
        ProductState ProductScreen$lambda$63;
        String ProductScreen$lambda$132;
        ProductDTO ProductScreen$lambda$103$lambda$394;
        String ProductScreen$lambda$133;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductScreen$lambda$103$lambda$39 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
            if (!ProductScreen$lambda$103$lambda$39.getEsFavorito()) {
                ProductScreen$lambda$13 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
                ProductScreen$lambda$103$lambda$392 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
                String llave = ProductScreen$lambda$103$lambda$392.getLlave();
                ProductScreen$lambda$103$lambda$393 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
                this.$productViewModel.addFavorites(this.$navigationViewModel, new FavoriteDTO(ProductScreen$lambda$13, llave, ProductScreen$lambda$103$lambda$393.getCodigo()));
                if (UserModel.INSTANCE.getIdUser().length() > 0) {
                    ListProductViewModel listProductViewModel = this.$listProductViewModel;
                    ProductViewModel productViewModel = this.$productViewModel;
                    ProductScreen$lambda$6 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral = ProductScreen$lambda$6.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral);
                    String nombreComercial = productGeneral.getNombreComercial();
                    if (nombreComercial == null) {
                        nombreComercial = "";
                    }
                    String str = nombreComercial;
                    ProductScreen$lambda$62 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral2 = ProductScreen$lambda$62.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral2);
                    String tipo = productGeneral2.getTipo();
                    if (tipo == null) {
                        tipo = Strings.lb_otros;
                    }
                    String str2 = tipo;
                    ActionOriginPreferences actionOriginPreferences = ActionOriginPreferences.FV;
                    ProductScreen$lambda$63 = ProductScreenKt.ProductScreen$lambda$6(this.$state$delegate);
                    ProductDTO productGeneral3 = ProductScreen$lambda$63.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral3);
                    double precio = productGeneral3.getPrecio();
                    ProductScreen$lambda$132 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
                    listProductViewModel.registerPreference(productViewModel, str, str2, actionOriginPreferences, precio, ProductScreen$lambda$132);
                }
            } else {
                ProductViewModel productViewModel2 = this.$productViewModel;
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                ProductScreen$lambda$103$lambda$394 = ProductScreenKt.ProductScreen$lambda$103$lambda$39(this.$producto$delegate);
                String llave2 = ProductScreen$lambda$103$lambda$394.getLlave();
                ProductScreen$lambda$133 = ProductScreenKt.ProductScreen$lambda$13(this.$user$delegate);
                productViewModel2.deleteFavorites(navigationViewModel, llave2, ProductScreen$lambda$133);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
