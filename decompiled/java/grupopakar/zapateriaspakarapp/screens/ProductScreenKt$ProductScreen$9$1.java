package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import com.grupopakar.zapateriaspakarapp.ui.dialog.ProductAddedDialogKt;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1", f = "ProductScreen.kt", i = {}, l = {522, 537}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $cantidad$delegate;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $llave;
    final /* synthetic */ Function0<Unit> $navigateBag;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ ProductViewModel $productViewModel;
    final /* synthetic */ State<BagState> $stateBag$delegate;
    final /* synthetic */ MutableState<SizeDTO> $tallaSeleccionada$delegate;
    final /* synthetic */ State<Double> $total$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$9$1(DataStoreManager dataStoreManager, ProductViewModel productViewModel, NavigationViewModel navigationViewModel, String str, State<BagState> state, MutableState<Integer> mutableState, MutableState<SizeDTO> mutableState2, Function0<Unit> function0, State<Double> state2, Continuation<? super ProductScreenKt$ProductScreen$9$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$productViewModel = productViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$llave = str;
        this.$stateBag$delegate = state;
        this.$cantidad$delegate = mutableState;
        this.$tallaSeleccionada$delegate = mutableState2;
        this.$navigateBag = function0;
        this.$total$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$9$1(this.$dataStoreManager, this.$productViewModel, this.$navigationViewModel, this.$llave, this.$stateBag$delegate, this.$cantidad$delegate, this.$tallaSeleccionada$delegate, this.$navigateBag, this.$total$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState ProductScreen$lambda$7;
        int ProductScreen$lambda$15;
        SizeDTO ProductScreen$lambda$19;
        int ProductScreen$lambda$152;
        BagState ProductScreen$lambda$72;
        BagState ProductScreen$lambda$73;
        SizeDTO ProductScreen$lambda$192;
        BagState ProductScreen$lambda$74;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProductScreen$lambda$7 = ProductScreenKt.ProductScreen$lambda$7(this.$stateBag$delegate);
            if (ProductScreen$lambda$7.getSuccesBagAdd() != null) {
                DataStoreManager dataStoreManager = this.$dataStoreManager;
                ProductScreen$lambda$15 = ProductScreenKt.ProductScreen$lambda$15(this.$cantidad$delegate);
                Integer boxInt = Boxing.boxInt(ProductScreen$lambda$15);
                ProductScreen$lambda$19 = ProductScreenKt.ProductScreen$lambda$19(this.$tallaSeleccionada$delegate);
                double precio = ProductScreen$lambda$19 != null ? ProductScreen$lambda$19.getPrecio() : 0.0d;
                ProductScreen$lambda$152 = ProductScreenKt.ProductScreen$lambda$15(this.$cantidad$delegate);
                this.label = 1;
                if (dataStoreManager.setDataBag(boxInt, Boxing.boxDouble(precio * ProductScreen$lambda$152), Strings.accion_add, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ProductScreen$lambda$72 = ProductScreenKt.ProductScreen$lambda$7(this.$stateBag$delegate);
            if (ProductScreen$lambda$72.getSuccesBagAddStore() != null) {
                DataStoreManager dataStoreManager2 = this.$dataStoreManager;
                ProductScreen$lambda$73 = ProductScreenKt.ProductScreen$lambda$7(this.$stateBag$delegate);
                BagDTO succesBagAddStore = ProductScreen$lambda$73.getSuccesBagAddStore();
                Intrinsics.checkNotNull(succesBagAddStore);
                Integer boxInt2 = Boxing.boxInt(succesBagAddStore.getCantidad());
                ProductScreen$lambda$192 = ProductScreenKt.ProductScreen$lambda$19(this.$tallaSeleccionada$delegate);
                if (ProductScreen$lambda$192 != null) {
                    d = ProductScreen$lambda$192.getPrecio();
                }
                ProductScreen$lambda$74 = ProductScreenKt.ProductScreen$lambda$7(this.$stateBag$delegate);
                Intrinsics.checkNotNull(ProductScreen$lambda$74.getSuccesBagAddStore());
                this.label = 2;
                if (dataStoreManager2.setDataBag(boxInt2, Boxing.boxDouble(d * r7.getCantidad()), Strings.accion_add, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                final NavigationViewModel navigationViewModel = this.$navigationViewModel;
                final Function0<Unit> function0 = this.$navigateBag;
                final State<BagState> state = this.$stateBag$delegate;
                final State<Double> state2 = this.$total$delegate;
                navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(627930941, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit invokeSuspend$lambda$5;
                        invokeSuspend$lambda$5 = ProductScreenKt$ProductScreen$9$1.invokeSuspend$lambda$5(NavigationViewModel.this, function0, state, state2, (Composer) obj2, ((Integer) obj3).intValue());
                        return invokeSuspend$lambda$5;
                    }
                }));
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final NavigationViewModel navigationViewModel2 = this.$navigationViewModel;
            final Function0 function02 = this.$navigateBag;
            final State state3 = this.$stateBag$delegate;
            final State state22 = this.$total$delegate;
            navigationViewModel2.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(627930941, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit invokeSuspend$lambda$5;
                    invokeSuspend$lambda$5 = ProductScreenKt$ProductScreen$9$1.invokeSuspend$lambda$5(NavigationViewModel.this, function02, state3, state22, (Composer) obj2, ((Integer) obj3).intValue());
                    return invokeSuspend$lambda$5;
                }
            }));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.$productViewModel.getProductSizes(this.$navigationViewModel, this.$llave);
        final NavigationViewModel navigationViewModel3 = this.$navigationViewModel;
        final Function0<Unit> function03 = this.$navigateBag;
        final State<BagState> state4 = this.$stateBag$delegate;
        final State<Double> state5 = this.$total$delegate;
        navigationViewModel3.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(2087985862, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit invokeSuspend$lambda$2;
                invokeSuspend$lambda$2 = ProductScreenKt$ProductScreen$9$1.invokeSuspend$lambda$2(NavigationViewModel.this, function03, state4, state5, (Composer) obj2, ((Integer) obj3).intValue());
                return invokeSuspend$lambda$2;
            }
        }));
        ProductScreen$lambda$72 = ProductScreenKt.ProductScreen$lambda$7(this.$stateBag$delegate);
        if (ProductScreen$lambda$72.getSuccesBagAddStore() != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(final NavigationViewModel navigationViewModel, final Function0 function0, State state, State state2, Composer composer, int i) {
        BagState ProductScreen$lambda$7;
        double ProductScreen$lambda$9;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2087985862, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:524)");
            }
            ProductScreen$lambda$7 = ProductScreenKt.ProductScreen$lambda$7(state);
            BagDTO succesBagAdd = ProductScreen$lambda$7.getSuccesBagAdd();
            Intrinsics.checkNotNull(succesBagAdd);
            boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$2$lambda$1$lambda$0;
                        invokeSuspend$lambda$2$lambda$1$lambda$0 = ProductScreenKt$ProductScreen$9$1.invokeSuspend$lambda$2$lambda$1$lambda$0(NavigationViewModel.this, function0);
                        return invokeSuspend$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ProductScreen$lambda$9 = ProductScreenKt.ProductScreen$lambda$9(state2);
            ProductAddedDialogKt.ProductAddedDialog(succesBagAdd, (Function0) rememberedValue, ProductScreen$lambda$9, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1$lambda$0(NavigationViewModel navigationViewModel, Function0 function0) {
        navigationViewModel.hideBottomSheet();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5(final NavigationViewModel navigationViewModel, final Function0 function0, State state, State state2, Composer composer, int i) {
        BagState ProductScreen$lambda$7;
        double ProductScreen$lambda$9;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(627930941, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductScreen.<anonymous>.<anonymous>.<anonymous> (ProductScreen.kt:542)");
            }
            ProductScreen$lambda$7 = ProductScreenKt.ProductScreen$lambda$7(state);
            BagDTO succesBagAddStore = ProductScreen$lambda$7.getSuccesBagAddStore();
            Intrinsics.checkNotNull(succesBagAddStore);
            boolean changedInstance = composer.changedInstance(navigationViewModel) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$9$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$5$lambda$4$lambda$3;
                        invokeSuspend$lambda$5$lambda$4$lambda$3 = ProductScreenKt$ProductScreen$9$1.invokeSuspend$lambda$5$lambda$4$lambda$3(NavigationViewModel.this, function0);
                        return invokeSuspend$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ProductScreen$lambda$9 = ProductScreenKt.ProductScreen$lambda$9(state2);
            ProductAddedDialogKt.ProductAddedDialog(succesBagAddStore, (Function0) rememberedValue, ProductScreen$lambda$9, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3(NavigationViewModel navigationViewModel, Function0 function0) {
        navigationViewModel.hideBottomSheet();
        function0.invoke();
        return Unit.INSTANCE;
    }
}
