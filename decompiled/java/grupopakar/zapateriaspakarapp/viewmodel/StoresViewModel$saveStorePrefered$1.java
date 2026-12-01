package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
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

/* compiled from: StoresViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.StoresViewModel$saveStorePrefered$1", f = "StoresViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class StoresViewModel$saveStorePrefered$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $addressStore;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idStore;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoresViewModel$saveStorePrefered$1(DataStoreManager dataStoreManager, String str, String str2, NavigationViewModel navigationViewModel, Continuation<? super StoresViewModel$saveStorePrefered$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$idStore = str;
        this.$addressStore = str2;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoresViewModel$saveStorePrefered$1(this.$dataStoreManager, this.$idStore, this.$addressStore, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StoresViewModel$saveStorePrefered$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.$idStore, this.$addressStore, null, null, null, this, 15204351, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$navigationViewModel.hideBottomSheet();
        this.$navigationViewModel.showMessage(Strings.lb_seleccion_guardada, SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
