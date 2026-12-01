package com.grupopakar.zapateriaspakarapp.screens;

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

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HomeScreenKt$HomeScreen$8$1", f = "HomeScreen.kt", i = {}, l = {153, 163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HomeScreenKt$HomeScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataUser;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$8$1(BagViewModel bagViewModel, DataStoreManager dataStoreManager, Continuation<? super HomeScreenKt$HomeScreen$8$1> continuation) {
        super(2, continuation);
        this.$bagViewModel = bagViewModel;
        this.$dataUser = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$8$1(this.$bagViewModel, this.$dataUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeScreenKt$HomeScreen$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (PurchaseModel.INSTANCE.getIdOrderPurchaseNow().length() > 0) {
                if (PurchaseModel.INSTANCE.getTypeSendNow().length() > 0) {
                    if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSendNow(), Strings.lb_domicilio)) {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, false);
                    } else {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchaseNow(), true, true);
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    this.label = 1;
                    if (DataStoreManager.setDataStore$default(this.$dataUser, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, this, 16775167, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (PurchaseModel.INSTANCE.getIdOrderPurchase().length() > 0) {
                if (PurchaseModel.INSTANCE.getTypeSend().length() > 0) {
                    if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchase(), false, false);
                    } else {
                        this.$bagViewModel.validateStatusOrder(PurchaseModel.INSTANCE.getIdOrderPurchase(), false, true);
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    this.label = 2;
                    if (DataStoreManager.setDataStore$default(this.$dataUser, null, null, null, null, null, null, null, null, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776191, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
