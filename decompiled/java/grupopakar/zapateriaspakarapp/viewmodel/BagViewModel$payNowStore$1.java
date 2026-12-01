package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageAddBagDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$payNowStore$1", f = "BagViewModel.kt", i = {1}, l = {134, 136}, m = "invokeSuspend", n = {"messageAddBagDTO"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class BagViewModel$payNowStore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagDTO $bagDTO;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idStore;
    final /* synthetic */ Function2<String, String, Unit> $navigatePaymentMethod;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BagViewModel$payNowStore$1(BagViewModel bagViewModel, BagDTO bagDTO, String str, DataStoreManager dataStoreManager, NavigationViewModel navigationViewModel, Function2<? super String, ? super String, Unit> function2, Continuation<? super BagViewModel$payNowStore$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$bagDTO = bagDTO;
        this.$idStore = str;
        this.$dataStoreManager = dataStoreManager;
        this.$navigationViewModel = navigationViewModel;
        this.$navigatePaymentMethod = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$payNowStore$1(this.this$0, this.$bagDTO, this.$idStore, this.$dataStoreManager, this.$navigationViewModel, this.$navigatePaymentMethod, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$payNowStore$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object payNowStore;
        MessageAddBagDTO messageAddBagDTO;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            bagRepository = this.this$0.access;
            this.label = 1;
            payNowStore = bagRepository.payNowStore(this.$bagDTO, this.$idStore, this);
            if (payNowStore == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                messageAddBagDTO = (MessageAddBagDTO) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.$navigationViewModel.hideBottomSheet();
                this.$navigatePaymentMethod.invoke(messageAddBagDTO.getMensaje(), this.$idStore);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            payNowStore = obj;
        }
        MessageAddBagDTO messageAddBagDTO2 = (MessageAddBagDTO) payNowStore;
        if (messageAddBagDTO2.getMensaje().length() > 0) {
            this.L$0 = messageAddBagDTO2;
            this.label = 2;
            if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, messageAddBagDTO2.getMensaje(), null, null, null, null, null, null, null, null, null, null, null, null, this, 16775167, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageAddBagDTO = messageAddBagDTO2;
            this.$navigationViewModel.hideBottomSheet();
            this.$navigatePaymentMethod.invoke(messageAddBagDTO.getMensaje(), this.$idStore);
            return Unit.INSTANCE;
        }
        this.$navigationViewModel.hideBottomSheet();
        this.$navigationViewModel.showMessage(Strings.lb_productos_no_agregados, SnackbarType.WARNING);
        return Unit.INSTANCE;
    }
}
