package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.PreferencesDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$6$1", f = "ProductDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ProductDTO> $product$delegate;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ State<ProductState> $state$delegate;
    final /* synthetic */ MutableState<SizeDTO> $tallaSeleccionada$delegate;
    final /* synthetic */ String $user;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductDialogKt$ProductDialog$6$1(String str, ProductViewModel productViewModel, State<ProductState> state, MutableState<ProductDTO> mutableState, MutableState<SizeDTO> mutableState2, Continuation<? super ProductDialogKt$ProductDialog$6$1> continuation) {
        super(2, continuation);
        this.$user = str;
        this.$productViewModel = productViewModel;
        this.$state$delegate = state;
        this.$product$delegate = mutableState;
        this.$tallaSeleccionada$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDialogKt$ProductDialog$6$1(this.$user, this.$productViewModel, this.$state$delegate, this.$product$delegate, this.$tallaSeleccionada$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductState ProductDialog$lambda$9;
        ProductState ProductDialog$lambda$92;
        ProductState ProductDialog$lambda$93;
        ProductState ProductDialog$lambda$94;
        ProductState ProductDialog$lambda$95;
        ProductState ProductDialog$lambda$96;
        ProductState ProductDialog$lambda$97;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProductDialog$lambda$9 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
            if (ProductDialog$lambda$9.getProductGeneral() != null) {
                MutableState<ProductDTO> mutableState = this.$product$delegate;
                ProductDialog$lambda$92 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                ProductDTO productGeneral = ProductDialog$lambda$92.getProductGeneral();
                Intrinsics.checkNotNull(productGeneral);
                mutableState.setValue(productGeneral);
                if (UserModel.INSTANCE.getIdUser().length() > 0) {
                    ProductDialog$lambda$95 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                    ProductDTO productGeneral2 = ProductDialog$lambda$95.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral2);
                    String nombreComercial = productGeneral2.getNombreComercial();
                    if (nombreComercial == null) {
                        nombreComercial = "";
                    }
                    String str = nombreComercial;
                    ProductDialog$lambda$96 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                    ProductDTO productGeneral3 = ProductDialog$lambda$96.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral3);
                    String tipo = productGeneral3.getTipo();
                    if (tipo == null) {
                        tipo = Strings.lb_otros;
                    }
                    String str2 = tipo;
                    ActionOriginPreferences actionOriginPreferences = ActionOriginPreferences.CK;
                    ProductDialog$lambda$97 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                    ProductDTO productGeneral4 = ProductDialog$lambda$97.getProductGeneral();
                    Intrinsics.checkNotNull(productGeneral4);
                    this.$productViewModel.savePreferences(new PreferencesDTO(str, str2, actionOriginPreferences, productGeneral4.getPrecio(), this.$user));
                }
                MutableState<SizeDTO> mutableState2 = this.$tallaSeleccionada$delegate;
                SizeDTO sizeDTO = null;
                if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                    ProductDialog$lambda$94 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                    List<SizeDTO> productSizes = ProductDialog$lambda$94.getProductSizes();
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
                    ProductDialog$lambda$93 = ProductDialogKt.ProductDialog$lambda$9(this.$state$delegate);
                    List<SizeDTO> productSizes2 = ProductDialog$lambda$93.getProductSizes();
                    if (productSizes2 != null) {
                        sizeDTO = (SizeDTO) CollectionsKt.firstOrNull((List) productSizes2);
                    }
                }
                mutableState2.setValue(sizeDTO);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
