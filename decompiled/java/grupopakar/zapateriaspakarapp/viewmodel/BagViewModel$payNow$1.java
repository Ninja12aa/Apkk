package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$payNow$1", f = "BagViewModel.kt", i = {1}, l = {113, 114}, m = "invokeSuspend", n = {"idOrder"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class BagViewModel$payNow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagDTO $bagDTO;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Function1<String, Unit> $navigateAddressSelect;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BagViewModel$payNow$1(BagViewModel bagViewModel, BagDTO bagDTO, DataStoreManager dataStoreManager, Function1<? super String, Unit> function1, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$payNow$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$bagDTO = bagDTO;
        this.$dataStoreManager = dataStoreManager;
        this.$navigateAddressSelect = function1;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$payNow$1(this.this$0, this.$bagDTO, this.$dataStoreManager, this.$navigateAddressSelect, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$payNow$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object payNow;
        String str;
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
            payNow = bagRepository.payNow(this.$bagDTO, this);
            if (payNow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.$navigateAddressSelect.invoke(str);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            payNow = obj;
        }
        String str2 = (String) payNow;
        this.L$0 = str2;
        this.label = 2;
        if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, str2, null, null, null, null, Boxing.boxDouble(this.$bagDTO.getPrecio() * this.$bagDTO.getCantidad()), null, null, null, null, null, null, null, this, 16709631, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str2;
        this.$navigateAddressSelect.invoke(str);
        return Unit.INSTANCE;
    }
}
