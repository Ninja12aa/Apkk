package com.grupopakar.zapateriaspakarapp.viewmodel;

import coil3.disk.DiskLruCache;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageAddBagDTO;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$addBagStore$1", f = "BagViewModel.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$addBagStore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagDTO $bagDTO;
    final /* synthetic */ String $idStore;
    final /* synthetic */ boolean $isDialog;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$addBagStore$1(BagViewModel bagViewModel, BagDTO bagDTO, String str, boolean z, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$addBagStore$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$bagDTO = bagDTO;
        this.$idStore = str;
        this.$isDialog = z;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$addBagStore$1(this.this$0, this.$bagDTO, this.$idStore, this.$isDialog, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$addBagStore$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object addBagStore;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        BagState copy;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        BagState copy2;
        String value;
        Integer intOrNull;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bagRepository = this.this$0.access;
                this.label = 1;
                addBagStore = bagRepository.addBagStore(this.$bagDTO, this.$idStore, this);
                if (addBagStore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                addBagStore = obj;
            }
            MessageAddBagDTO messageAddBagDTO = (MessageAddBagDTO) addBagStore;
            if (messageAddBagDTO.getMensaje().length() <= 0) {
                mutableStateFlow = this.this$0._state;
                mutableStateFlow2 = this.this$0._state;
                copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : this.$bagDTO, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? ((BagState) mutableStateFlow2.getValue()).isNewLink : false);
                mutableStateFlow.setValue(copy);
            } else if (Intrinsics.areEqual(messageAddBagDTO.getEstatus(), DiskLruCache.VERSION)) {
                int i2 = 0;
                MatchResult find$default = Regex.find$default(new Regex("\\d+"), messageAddBagDTO.getMensaje(), 0, 2, null);
                if (find$default != null && (value = find$default.getValue()) != null && (intOrNull = StringsKt.toIntOrNull(value)) != null) {
                    i2 = intOrNull.intValue();
                }
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                BagState bagState = (BagState) mutableStateFlow4.getValue();
                BagDTO bagDTO = this.$bagDTO;
                bagDTO.setCantidad(bagDTO.getCantidad() - i2);
                bagDTO.setMessageSuccess(messageAddBagDTO.getMensaje());
                Unit unit = Unit.INSTANCE;
                copy2 = bagState.copy((r37 & 1) != 0 ? bagState.paymentMethod : null, (r37 & 2) != 0 ? bagState.bagProducts : null, (r37 & 4) != 0 ? bagState.productGeneral : null, (r37 & 8) != 0 ? bagState.succesBagAdd : null, (r37 & 16) != 0 ? bagState.succesBagAddStore : bagDTO, (r37 & 32) != 0 ? bagState.successConfirmOrder : null, (r37 & 64) != 0 ? bagState.purchaseHistorial : null, (r37 & 128) != 0 ? bagState.purchaseDetail : null, (r37 & 256) != 0 ? bagState.paymentHistory : null, (r37 & 512) != 0 ? bagState.linkMercadoPago : null, (r37 & 1024) != 0 ? bagState.linkPayPal : null, (r37 & 2048) != 0 ? bagState.linkAplazo : null, (r37 & 4096) != 0 ? bagState.linkKueski : null, (r37 & 8192) != 0 ? bagState.linkSantander : null, (r37 & 16384) != 0 ? bagState.totalBag : null, (r37 & 32768) != 0 ? bagState.validateStatusOrder : null, (r37 & 65536) != 0 ? bagState.progressBar : false, (r37 & 131072) != 0 ? bagState.selectMPayInvoicing : null, (r37 & 262144) != 0 ? bagState.isNewLink : false);
                mutableStateFlow3.setValue(copy2);
            } else {
                if (this.$isDialog) {
                    this.$navigationViewModel.hideBottomSheet();
                }
                this.$navigationViewModel.showMessage(messageAddBagDTO.getMensaje(), SnackbarType.WARNING);
            }
        } catch (Exception e) {
            if (this.$isDialog) {
                this.$navigationViewModel.hideBottomSheet();
            }
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
