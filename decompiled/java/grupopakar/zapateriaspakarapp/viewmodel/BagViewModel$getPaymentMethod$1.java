package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$getPaymentMethod$1", f = "BagViewModel.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$getPaymentMethod$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idStore;
    final /* synthetic */ PaymentMethodDTO $methodCE;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ boolean $sendStore;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$getPaymentMethod$1(BagViewModel bagViewModel, String str, boolean z, PaymentMethodDTO paymentMethodDTO, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$getPaymentMethod$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$idStore = str;
        this.$sendStore = z;
        this.$methodCE = paymentMethodDTO;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$getPaymentMethod$1(this.this$0, this.$idStore, this.$sendStore, this.$methodCE, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$getPaymentMethod$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        BagState copy;
        BagRepository bagRepository;
        Object paymentMethod;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        BagState copy2;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        BagState copy3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bagRepository = this.this$0.access;
                this.label = 1;
                paymentMethod = bagRepository.getPaymentMethod(this.$idStore, this);
                if (paymentMethod == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                paymentMethod = obj;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) paymentMethod) {
                if (((PaymentMethodDTO) obj2).getActivo()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (this.$sendStore) {
                mutableStateFlow5 = this.this$0._state;
                mutableStateFlow6 = this.this$0._state;
                copy3 = r7.copy((r37 & 1) != 0 ? r7.paymentMethod : CollectionsKt.plus((Collection<? extends PaymentMethodDTO>) arrayList2, this.$methodCE), (r37 & 2) != 0 ? r7.bagProducts : null, (r37 & 4) != 0 ? r7.productGeneral : null, (r37 & 8) != 0 ? r7.succesBagAdd : null, (r37 & 16) != 0 ? r7.succesBagAddStore : null, (r37 & 32) != 0 ? r7.successConfirmOrder : null, (r37 & 64) != 0 ? r7.purchaseHistorial : null, (r37 & 128) != 0 ? r7.purchaseDetail : null, (r37 & 256) != 0 ? r7.paymentHistory : null, (r37 & 512) != 0 ? r7.linkMercadoPago : null, (r37 & 1024) != 0 ? r7.linkPayPal : null, (r37 & 2048) != 0 ? r7.linkAplazo : null, (r37 & 4096) != 0 ? r7.linkKueski : null, (r37 & 8192) != 0 ? r7.linkSantander : null, (r37 & 16384) != 0 ? r7.totalBag : null, (r37 & 32768) != 0 ? r7.validateStatusOrder : null, (r37 & 65536) != 0 ? r7.progressBar : false, (r37 & 131072) != 0 ? r7.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow6.getValue()).isNewLink : false);
                mutableStateFlow5.setValue(copy3);
            } else {
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                copy2 = r5.copy((r37 & 1) != 0 ? r5.paymentMethod : arrayList2, (r37 & 2) != 0 ? r5.bagProducts : null, (r37 & 4) != 0 ? r5.productGeneral : null, (r37 & 8) != 0 ? r5.succesBagAdd : null, (r37 & 16) != 0 ? r5.succesBagAddStore : null, (r37 & 32) != 0 ? r5.successConfirmOrder : null, (r37 & 64) != 0 ? r5.purchaseHistorial : null, (r37 & 128) != 0 ? r5.purchaseDetail : null, (r37 & 256) != 0 ? r5.paymentHistory : null, (r37 & 512) != 0 ? r5.linkMercadoPago : null, (r37 & 1024) != 0 ? r5.linkPayPal : null, (r37 & 2048) != 0 ? r5.linkAplazo : null, (r37 & 4096) != 0 ? r5.linkKueski : null, (r37 & 8192) != 0 ? r5.linkSantander : null, (r37 & 16384) != 0 ? r5.totalBag : null, (r37 & 32768) != 0 ? r5.validateStatusOrder : null, (r37 & 65536) != 0 ? r5.progressBar : false, (r37 & 131072) != 0 ? r5.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow4.getValue()).isNewLink : false);
                mutableStateFlow3.setValue(copy2);
            }
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r37 & 1) != 0 ? r4.paymentMethod : CollectionsKt.listOf(this.$methodCE), (r37 & 2) != 0 ? r4.bagProducts : null, (r37 & 4) != 0 ? r4.productGeneral : null, (r37 & 8) != 0 ? r4.succesBagAdd : null, (r37 & 16) != 0 ? r4.succesBagAddStore : null, (r37 & 32) != 0 ? r4.successConfirmOrder : null, (r37 & 64) != 0 ? r4.purchaseHistorial : null, (r37 & 128) != 0 ? r4.purchaseDetail : null, (r37 & 256) != 0 ? r4.paymentHistory : null, (r37 & 512) != 0 ? r4.linkMercadoPago : null, (r37 & 1024) != 0 ? r4.linkPayPal : null, (r37 & 2048) != 0 ? r4.linkAplazo : null, (r37 & 4096) != 0 ? r4.linkKueski : null, (r37 & 8192) != 0 ? r4.linkSantander : null, (r37 & 16384) != 0 ? r4.totalBag : null, (r37 & 32768) != 0 ? r4.validateStatusOrder : null, (r37 & 65536) != 0 ? r4.progressBar : false, (r37 & 131072) != 0 ? r4.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow2.getValue()).isNewLink : false);
            mutableStateFlow.setValue(copy);
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
