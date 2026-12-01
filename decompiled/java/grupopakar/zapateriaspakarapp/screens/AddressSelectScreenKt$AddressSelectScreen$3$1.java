package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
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
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: AddressSelectScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AddressSelectScreenKt$AddressSelectScreen$3$1", f = "AddressSelectScreen.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AddressSelectScreenKt$AddressSelectScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ MutableState<String> $idUser$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<Integer> $selectedDireccionId$delegate;
    final /* synthetic */ UserViewModel $userViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddressSelectScreenKt$AddressSelectScreen$3$1(DataStoreManager dataStoreManager, UserViewModel userViewModel, NavigationViewModel navigationViewModel, MutableState<String> mutableState, MutableState<Integer> mutableState2, MutableState<String> mutableState3, Continuation<? super AddressSelectScreenKt$AddressSelectScreen$3$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$userViewModel = userViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$cp$delegate = mutableState;
        this.$selectedDireccionId$delegate = mutableState2;
        this.$idUser$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressSelectScreenKt$AddressSelectScreen$3$1(this.$dataStoreManager, this.$userViewModel, this.$navigationViewModel, this.$cp$delegate, this.$selectedDireccionId$delegate, this.$idUser$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddressSelectScreenKt$AddressSelectScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AddressSelectScreen$lambda$9;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$cp$delegate.setValue(UserModel.INSTANCE.getCp());
            this.label = 1;
            obj = FlowKt.firstOrNull(this.$dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getDIRECCION(), Boxing.boxInt(0)), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Integer num = (Integer) obj;
        if (num != null && num.intValue() > 0) {
            this.$selectedDireccionId$delegate.setValue(num);
        }
        UserViewModel userViewModel = this.$userViewModel;
        NavigationViewModel navigationViewModel = this.$navigationViewModel;
        AddressSelectScreen$lambda$9 = AddressSelectScreenKt.AddressSelectScreen$lambda$9(this.$idUser$delegate);
        userViewModel.getAddresses(navigationViewModel, AddressSelectScreen$lambda$9);
        return Unit.INSTANCE;
    }
}
