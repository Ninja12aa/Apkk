package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$updateAddress$1", f = "BagViewModel.kt", i = {}, l = {488, 501}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$updateAddress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Integer $idAddress;
    final /* synthetic */ String $idOrder;
    final /* synthetic */ Function0<Unit> $navigatePaymentMethod;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$updateAddress$1(Integer num, String str, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, Function0<Unit> function0, DataStoreManager dataStoreManager, Continuation<? super BagViewModel$updateAddress$1> continuation) {
        super(2, continuation);
        this.$idAddress = num;
        this.$idOrder = str;
        this.this$0 = bagViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$navigatePaymentMethod = function0;
        this.$dataStoreManager = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$updateAddress$1(this.$idAddress, this.$idOrder, this.this$0, this.$navigationViewModel, this.$navigatePaymentMethod, this.$dataStoreManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$updateAddress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object updateAddress;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$navigationViewModel.showMessage(Strings.lb_seleccion_guardada, SnackbarType.SUCCESS);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            updateAddress = obj;
            this.$navigationViewModel.showMessage(((MessageDTO) updateAddress).getMensaje(), SnackbarType.SUCCESS);
            this.$navigatePaymentMethod.invoke();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Integer num = this.$idAddress;
        if (num != null && num.intValue() > 0) {
            if (this.$idOrder.length() > 0) {
                bagRepository = this.this$0.access;
                this.label = 1;
                updateAddress = bagRepository.updateAddress(this.$idOrder, this.$idAddress.intValue(), this);
                if (updateAddress == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$navigationViewModel.showMessage(((MessageDTO) updateAddress).getMensaje(), SnackbarType.SUCCESS);
                this.$navigatePaymentMethod.invoke();
                return Unit.INSTANCE;
            }
            this.label = 2;
            if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, this.$idAddress, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16777087, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.$navigationViewModel.showMessage(Strings.lb_seleccion_guardada, SnackbarType.SUCCESS);
            return Unit.INSTANCE;
        }
        this.$navigationViewModel.showMessage(Strings.lb_no_direccion_selec, SnackbarType.WARNING);
        return Unit.INSTANCE;
    }
}
