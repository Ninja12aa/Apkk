package com.grupopakar.zapateriaspakarapp.ui.dialog;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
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

/* compiled from: ProductDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1", f = "ProductDialog.kt", i = {}, l = {336, 348}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductDialogKt$ProductDialog$18$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    ProductDialogKt$ProductDialog$18$1(DataStoreManager dataStoreManager, ProductViewModel productViewModel, NavigationViewModel navigationViewModel, String str, State<BagState> state, MutableState<Integer> mutableState, MutableState<SizeDTO> mutableState2, Function0<Unit> function0, State<Double> state2, Continuation<? super ProductDialogKt$ProductDialog$18$1> continuation) {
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
        return new ProductDialogKt$ProductDialog$18$1(this.$dataStoreManager, this.$productViewModel, this.$navigationViewModel, this.$llave, this.$stateBag$delegate, this.$cantidad$delegate, this.$tallaSeleccionada$delegate, this.$navigateBag, this.$total$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDialogKt$ProductDialog$18$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState ProductDialog$lambda$10;
        int ProductDialog$lambda$7;
        SizeDTO ProductDialog$lambda$13;
        int ProductDialog$lambda$72;
        BagState ProductDialog$lambda$102;
        BagState ProductDialog$lambda$103;
        SizeDTO ProductDialog$lambda$132;
        BagState ProductDialog$lambda$104;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProductDialog$lambda$10 = ProductDialogKt.ProductDialog$lambda$10(this.$stateBag$delegate);
            if (ProductDialog$lambda$10.getSuccesBagAdd() != null) {
                DataStoreManager dataStoreManager = this.$dataStoreManager;
                ProductDialog$lambda$7 = ProductDialogKt.ProductDialog$lambda$7(this.$cantidad$delegate);
                Integer boxInt = Boxing.boxInt(ProductDialog$lambda$7);
                ProductDialog$lambda$13 = ProductDialogKt.ProductDialog$lambda$13(this.$tallaSeleccionada$delegate);
                double precio = ProductDialog$lambda$13 != null ? ProductDialog$lambda$13.getPrecio() : 0.0d;
                ProductDialog$lambda$72 = ProductDialogKt.ProductDialog$lambda$7(this.$cantidad$delegate);
                this.label = 1;
                if (dataStoreManager.setDataBag(boxInt, Boxing.boxDouble(precio * ProductDialog$lambda$72), Strings.accion_add, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ProductDialog$lambda$102 = ProductDialogKt.ProductDialog$lambda$10(this.$stateBag$delegate);
            if (ProductDialog$lambda$102.getSuccesBagAddStore() != null) {
                DataStoreManager dataStoreManager2 = this.$dataStoreManager;
                ProductDialog$lambda$103 = ProductDialogKt.ProductDialog$lambda$10(this.$stateBag$delegate);
                BagDTO succesBagAddStore = ProductDialog$lambda$103.getSuccesBagAddStore();
                Intrinsics.checkNotNull(succesBagAddStore);
                Integer boxInt2 = Boxing.boxInt(succesBagAddStore.getCantidad());
                ProductDialog$lambda$132 = ProductDialogKt.ProductDialog$lambda$13(this.$tallaSeleccionada$delegate);
                if (ProductDialog$lambda$132 != null) {
                    d = ProductDialog$lambda$132.getPrecio();
                }
                ProductDialog$lambda$104 = ProductDialogKt.ProductDialog$lambda$10(this.$stateBag$delegate);
                Intrinsics.checkNotNull(ProductDialog$lambda$104.getSuccesBagAddStore());
                this.label = 2;
                if (dataStoreManager2.setDataBag(boxInt2, Boxing.boxDouble(d * r7.getCantidad()), Strings.accion_add, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                final Function0<Unit> function0 = this.$navigateBag;
                final State<BagState> state = this.$stateBag$delegate;
                final State<Double> state2 = this.$total$delegate;
                navigationViewModel.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(-1456059580, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit invokeSuspend$lambda$5;
                        invokeSuspend$lambda$5 = ProductDialogKt$ProductDialog$18$1.invokeSuspend$lambda$5(Function0.this, state, state2, (Composer) obj2, ((Integer) obj3).intValue());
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
            NavigationViewModel navigationViewModel2 = this.$navigationViewModel;
            final Function0 function02 = this.$navigateBag;
            final State state3 = this.$stateBag$delegate;
            final State state22 = this.$total$delegate;
            navigationViewModel2.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(-1456059580, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit invokeSuspend$lambda$5;
                    invokeSuspend$lambda$5 = ProductDialogKt$ProductDialog$18$1.invokeSuspend$lambda$5(Function0.this, state3, state22, (Composer) obj2, ((Integer) obj3).intValue());
                    return invokeSuspend$lambda$5;
                }
            }));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.$productViewModel.getProductSizes(this.$navigationViewModel, this.$llave);
        NavigationViewModel navigationViewModel3 = this.$navigationViewModel;
        final Function0<Unit> function03 = this.$navigateBag;
        final State<BagState> state4 = this.$stateBag$delegate;
        final State<Double> state5 = this.$total$delegate;
        navigationViewModel3.showBottomSheet(ComposableLambdaKt.composableLambdaInstance(-961615027, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Unit invokeSuspend$lambda$2;
                invokeSuspend$lambda$2 = ProductDialogKt$ProductDialog$18$1.invokeSuspend$lambda$2(Function0.this, state4, state5, (Composer) obj2, ((Integer) obj3).intValue());
                return invokeSuspend$lambda$2;
            }
        }));
        ProductDialog$lambda$102 = ProductDialogKt.ProductDialog$lambda$10(this.$stateBag$delegate);
        if (ProductDialog$lambda$102.getSuccesBagAddStore() != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(final Function0 function0, State state, State state2, Composer composer, int i) {
        BagState ProductDialog$lambda$10;
        double ProductDialog$lambda$21;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-961615027, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialog.<anonymous>.<anonymous>.<anonymous> (ProductDialog.kt:338)");
            }
            ProductDialog$lambda$10 = ProductDialogKt.ProductDialog$lambda$10(state);
            BagDTO succesBagAdd = ProductDialog$lambda$10.getSuccesBagAdd();
            Intrinsics.checkNotNull(succesBagAdd);
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$2$lambda$1$lambda$0;
                        invokeSuspend$lambda$2$lambda$1$lambda$0 = ProductDialogKt$ProductDialog$18$1.invokeSuspend$lambda$2$lambda$1$lambda$0(Function0.this);
                        return invokeSuspend$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ProductDialog$lambda$21 = ProductDialogKt.ProductDialog$lambda$21(state2);
            ProductAddedDialogKt.ProductAddedDialog(succesBagAdd, (Function0) rememberedValue, ProductDialog$lambda$21, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5(final Function0 function0, State state, State state2, Composer composer, int i) {
        BagState ProductDialog$lambda$10;
        double ProductDialog$lambda$21;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1456059580, i, -1, "com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialog.<anonymous>.<anonymous>.<anonymous> (ProductDialog.kt:353)");
            }
            ProductDialog$lambda$10 = ProductDialogKt.ProductDialog$lambda$10(state);
            BagDTO succesBagAddStore = ProductDialog$lambda$10.getSuccesBagAddStore();
            Intrinsics.checkNotNull(succesBagAddStore);
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.dialog.ProductDialogKt$ProductDialog$18$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$5$lambda$4$lambda$3;
                        invokeSuspend$lambda$5$lambda$4$lambda$3 = ProductDialogKt$ProductDialog$18$1.invokeSuspend$lambda$5$lambda$4$lambda$3(Function0.this);
                        return invokeSuspend$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ProductDialog$lambda$21 = ProductDialogKt.ProductDialog$lambda$21(state2);
            ProductAddedDialogKt.ProductAddedDialog(succesBagAddStore, (Function0) rememberedValue, ProductDialog$lambda$21, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5$lambda$4$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
