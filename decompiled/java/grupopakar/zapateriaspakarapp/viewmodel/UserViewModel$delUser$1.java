package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$delUser$1", f = "UserViewModel.kt", i = {1}, l = {54, 57}, m = "invokeSuspend", n = {"successDeleteUser"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$delUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$delUser$1(NavigationViewModel navigationViewModel, UserViewModel userViewModel, String str, Continuation<? super UserViewModel$delUser$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$idUser = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$delUser$1(this.$navigationViewModel, this.this$0, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$delUser$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object delUser;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
            userRepository = this.this$0.access;
            this.label = 1;
            delUser = userRepository.delUser(this.$idUser, this);
            if (delUser == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            delUser = obj;
        }
        String str = (String) delUser;
        this.$navigationViewModel.showProgressBarDialog(false);
        mutableStateFlow = this.this$0._state;
        mutableStateFlow2 = this.this$0._state;
        copy = r5.copy((r38 & 1) != 0 ? r5.loyaltyStatus : null, (r38 & 2) != 0 ? r5.userGeneral : null, (r38 & 4) != 0 ? r5.userAddresses : null, (r38 & 8) != 0 ? r5.validateMember : null, (r38 & 16) != 0 ? r5.favorites : null, (r38 & 32) != 0 ? r5.successRevocery : null, (r38 & 64) != 0 ? r5.responseChat : null, (r38 & 128) != 0 ? r5.success : null, (r38 & 256) != 0 ? r5.successDeleteUser : str, (r38 & 512) != 0 ? r5.successChangePass : null, (r38 & 1024) != 0 ? r5.successColorAdd : null, (r38 & 2048) != 0 ? r5.errorScreen : null, (r38 & 4096) != 0 ? r5.progressBar : false, (r38 & 8192) != 0 ? r5.historyPoints : null, (r38 & 16384) != 0 ? r5.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r5.colony : null, (r38 & 65536) != 0 ? r5.countHistory : 0, (r38 & 131072) != 0 ? r5.noMoreResults : false, (r38 & 262144) != 0 ? r5.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
        mutableStateFlow.setValue(copy);
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.label = 2;
        if (UserViewModel.clearMessageToast$default(this.this$0, 0L, this, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
