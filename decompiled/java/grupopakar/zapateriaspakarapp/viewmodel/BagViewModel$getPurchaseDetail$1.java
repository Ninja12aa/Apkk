package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$getPurchaseDetail$1", f = "BagViewModel.kt", i = {}, l = {446}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$getPurchaseDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idOrder;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$getPurchaseDetail$1(BagViewModel bagViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$getPurchaseDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$idOrder = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$getPurchaseDetail$1(this.this$0, this.$idOrder, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$getPurchaseDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object purchaseDetail;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        BagState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bagRepository = this.this$0.access;
                this.label = 1;
                purchaseDetail = bagRepository.getPurchaseDetail(this.$idOrder, this);
                if (purchaseDetail == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                purchaseDetail = obj;
            }
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            BagState bagState = (BagState) mutableStateFlow2.getValue();
            mutableStateFlow3 = this.this$0._state;
            Map mutableMap = MapsKt.toMutableMap(((BagState) mutableStateFlow3.getValue()).getPurchaseDetail());
            mutableMap.put(this.$idOrder, (List) purchaseDetail);
            Unit unit = Unit.INSTANCE;
            copy = bagState.copy((r37 & 1) != 0 ? bagState.paymentMethod : null, (r37 & 2) != 0 ? bagState.bagProducts : null, (r37 & 4) != 0 ? bagState.productGeneral : null, (r37 & 8) != 0 ? bagState.succesBagAdd : null, (r37 & 16) != 0 ? bagState.succesBagAddStore : null, (r37 & 32) != 0 ? bagState.successConfirmOrder : null, (r37 & 64) != 0 ? bagState.purchaseHistorial : null, (r37 & 128) != 0 ? bagState.purchaseDetail : mutableMap, (r37 & 256) != 0 ? bagState.paymentHistory : null, (r37 & 512) != 0 ? bagState.linkMercadoPago : null, (r37 & 1024) != 0 ? bagState.linkPayPal : null, (r37 & 2048) != 0 ? bagState.linkAplazo : null, (r37 & 4096) != 0 ? bagState.linkKueski : null, (r37 & 8192) != 0 ? bagState.linkSantander : null, (r37 & 16384) != 0 ? bagState.totalBag : null, (r37 & 32768) != 0 ? bagState.validateStatusOrder : null, (r37 & 65536) != 0 ? bagState.progressBar : false, (r37 & 131072) != 0 ? bagState.selectMPayInvoicing : null, (r37 & 262144) != 0 ? bagState.isNewLink : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
