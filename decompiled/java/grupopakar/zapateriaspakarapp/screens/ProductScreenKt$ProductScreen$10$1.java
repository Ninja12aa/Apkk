package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$10$1", f = "ProductScreen.kt", i = {}, l = {566, 571}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ MutableState<Boolean> $purchaseNow$delegate;
    final /* synthetic */ Screen $screen;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$10$1(Screen screen, BagViewModel bagViewModel, DataStoreManager dataStoreManager, MutableState<Boolean> mutableState, Continuation<? super ProductScreenKt$ProductScreen$10$1> continuation) {
        super(2, continuation);
        this.$screen = screen;
        this.$bagViewModel = bagViewModel;
        this.$dataStoreManager = dataStoreManager;
        this.$purchaseNow$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$10$1(this.$screen, this.$bagViewModel, this.$dataStoreManager, this.$purchaseNow$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0119 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$screen == Screen.PRODUCT) {
                if (PurchaseModel.INSTANCE.getIdOrderPurchaseNow().length() > 0) {
                    if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSendNow(), Strings.lb_domicilio)) {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, false);
                    } else {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, true);
                    }
                }
                if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_tienda) && (PurchaseModel.INSTANCE.getAddressStore().length() == 0 || PurchaseModel.INSTANCE.getQtyBag() < 1)) {
                    this.label = 1;
                    if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, null, this, 16646143, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (PurchaseModel.INSTANCE.getTypeSendNow().length() > 0) {
                    ProductScreenKt.ProductScreen$lambda$32(this.$purchaseNow$delegate, false);
                    this.label = 2;
                    if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, this, 16515071, null) == coroutine_suspended) {
                    }
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            if (PurchaseModel.INSTANCE.getTypeSendNow().length() > 0 && PurchaseModel.INSTANCE.getIdStore().length() == 0) {
                ProductScreenKt.ProductScreen$lambda$32(this.$purchaseNow$delegate, false);
                this.label = 2;
                if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, this, 16515071, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
