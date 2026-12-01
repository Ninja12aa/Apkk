package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$getTotalBag$1", f = "BagViewModel.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$getTotalBag$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idOrder;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$getTotalBag$1(BagViewModel bagViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$getTotalBag$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$idOrder = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$getTotalBag$1(this.this$0, this.$idOrder, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$getTotalBag$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object totalBag;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        BagState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bagRepository = this.this$0.access;
                this.label = 1;
                totalBag = bagRepository.getTotalBag(this.$idOrder, this);
                if (totalBag == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                totalBag = obj;
            }
            double doubleValue = ((Number) totalBag).doubleValue();
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r5.copy((r37 & 1) != 0 ? r5.paymentMethod : null, (r37 & 2) != 0 ? r5.bagProducts : null, (r37 & 4) != 0 ? r5.productGeneral : null, (r37 & 8) != 0 ? r5.succesBagAdd : null, (r37 & 16) != 0 ? r5.succesBagAddStore : null, (r37 & 32) != 0 ? r5.successConfirmOrder : null, (r37 & 64) != 0 ? r5.purchaseHistorial : null, (r37 & 128) != 0 ? r5.purchaseDetail : null, (r37 & 256) != 0 ? r5.paymentHistory : null, (r37 & 512) != 0 ? r5.linkMercadoPago : null, (r37 & 1024) != 0 ? r5.linkPayPal : null, (r37 & 2048) != 0 ? r5.linkAplazo : null, (r37 & 4096) != 0 ? r5.linkKueski : null, (r37 & 8192) != 0 ? r5.linkSantander : null, (r37 & 16384) != 0 ? r5.totalBag : Boxing.boxDouble(doubleValue), (r37 & 32768) != 0 ? r5.validateStatusOrder : null, (r37 & 65536) != 0 ? r5.progressBar : false, (r37 & 131072) != 0 ? r5.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow2.getValue()).isNewLink : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
