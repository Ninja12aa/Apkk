package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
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

/* compiled from: BagScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$BagScreen$4$4$1$1", f = "BagScreen.kt", i = {}, l = {154, 157, 160}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagScreenKt$BagScreen$4$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagScreenKt$BagScreen$4$4$1$1(BagViewModel bagViewModel, NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, MutableState<String> mutableState, Continuation<? super BagScreenKt$BagScreen$4$4$1$1> continuation) {
        super(2, continuation);
        this.$bagViewModel = bagViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$dataStoreManager = dataStoreManager;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagScreenKt$BagScreen$4$4$1$1(this.$bagViewModel, this.$navigationViewModel, this.$dataStoreManager, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagScreenKt$BagScreen$4$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String BagScreen$lambda$8;
        String BagScreen$lambda$82;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (PurchaseModel.INSTANCE.getTypeSend().length() > 0) {
                if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                    BagViewModel bagViewModel = this.$bagViewModel;
                    NavigationViewModel navigationViewModel = this.$navigationViewModel;
                    BagScreen$lambda$82 = BagScreenKt.BagScreen$lambda$8(this.$user$delegate);
                    bagViewModel.emptyBag(navigationViewModel, BagScreen$lambda$82);
                    this.label = 1;
                    if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, null, this, 16646143, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    BagViewModel bagViewModel2 = this.$bagViewModel;
                    NavigationViewModel navigationViewModel2 = this.$navigationViewModel;
                    BagScreen$lambda$8 = BagScreenKt.BagScreen$lambda$8(this.$user$delegate);
                    bagViewModel2.emptyBagStore(navigationViewModel2, BagScreen$lambda$8);
                    this.label = 2;
                    if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            this.label = 3;
            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            this.label = 3;
            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
            }
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            Unit unit2 = Unit.INSTANCE;
            this.label = 3;
            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
