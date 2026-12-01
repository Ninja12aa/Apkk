package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$getLinkKueski$1", f = "BagViewModel.kt", i = {}, l = {402, 404}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$getLinkKueski$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $idAddress;
    final /* synthetic */ String $idOrder;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ boolean $new;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$getLinkKueski$1(BagViewModel bagViewModel, String str, boolean z, int i, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$getLinkKueski$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$idOrder = str;
        this.$new = z;
        this.$idAddress = i;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$getLinkKueski$1(this.this$0, this.$idOrder, this.$new, this.$idAddress, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$getLinkKueski$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        BagState copy;
        Object showProgressBar;
        BagRepository bagRepository;
        Object linkKueski;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        BagState copy2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r37 & 1) != 0 ? r4.paymentMethod : null, (r37 & 2) != 0 ? r4.bagProducts : null, (r37 & 4) != 0 ? r4.productGeneral : null, (r37 & 8) != 0 ? r4.succesBagAdd : null, (r37 & 16) != 0 ? r4.succesBagAddStore : null, (r37 & 32) != 0 ? r4.successConfirmOrder : null, (r37 & 64) != 0 ? r4.purchaseHistorial : null, (r37 & 128) != 0 ? r4.purchaseDetail : null, (r37 & 256) != 0 ? r4.paymentHistory : null, (r37 & 512) != 0 ? r4.linkMercadoPago : null, (r37 & 1024) != 0 ? r4.linkPayPal : null, (r37 & 2048) != 0 ? r4.linkAplazo : null, (r37 & 4096) != 0 ? r4.linkKueski : null, (r37 & 8192) != 0 ? r4.linkSantander : null, (r37 & 16384) != 0 ? r4.totalBag : null, (r37 & 32768) != 0 ? r4.validateStatusOrder : null, (r37 & 65536) != 0 ? r4.progressBar : false, (r37 & 131072) != 0 ? r4.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow2.getValue()).isNewLink : false);
            mutableStateFlow.setValue(copy);
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            showProgressBar = this.this$0.showProgressBar(this);
            if (showProgressBar == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                linkKueski = obj;
                String str = (String) linkKueski;
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                copy2 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : str, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow4.getValue()).isNewLink : false);
                mutableStateFlow3.setValue(copy2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        bagRepository = this.this$0.access;
        this.label = 2;
        linkKueski = bagRepository.getLinkKueski(this.$idOrder, this.$new, this.$idAddress, this);
        if (linkKueski == coroutine_suspended) {
            return coroutine_suspended;
        }
        String str2 = (String) linkKueski;
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        copy2 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : str2, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow4.getValue()).isNewLink : false);
        mutableStateFlow3.setValue(copy2);
        return Unit.INSTANCE;
    }
}
