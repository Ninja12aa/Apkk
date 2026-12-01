package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import java.util.List;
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

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$getAddresses$1", f = "UserViewModel.kt", i = {}, l = {175, 177}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$getAddresses$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$getAddresses$1(UserViewModel userViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super UserViewModel$getAddresses$1> continuation) {
        super(2, continuation);
        this.this$0 = userViewModel;
        this.$idUser = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$getAddresses$1(this.this$0, this.$idUser, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$getAddresses$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        Object showProgressBar;
        UserRepository userRepository;
        Object addresses;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        UserState copy2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r38 & 1) != 0 ? r4.loyaltyStatus : null, (r38 & 2) != 0 ? r4.userGeneral : null, (r38 & 4) != 0 ? r4.userAddresses : null, (r38 & 8) != 0 ? r4.validateMember : null, (r38 & 16) != 0 ? r4.favorites : null, (r38 & 32) != 0 ? r4.successRevocery : null, (r38 & 64) != 0 ? r4.responseChat : null, (r38 & 128) != 0 ? r4.success : null, (r38 & 256) != 0 ? r4.successDeleteUser : null, (r38 & 512) != 0 ? r4.successChangePass : null, (r38 & 1024) != 0 ? r4.successColorAdd : null, (r38 & 2048) != 0 ? r4.errorScreen : null, (r38 & 4096) != 0 ? r4.progressBar : false, (r38 & 8192) != 0 ? r4.historyPoints : null, (r38 & 16384) != 0 ? r4.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r4.colony : null, (r38 & 65536) != 0 ? r4.countHistory : 0, (r38 & 131072) != 0 ? r4.noMoreResults : false, (r38 & 262144) != 0 ? r4.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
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
                addresses = obj;
                List list = (List) addresses;
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                copy2 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : list, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow4.getValue()).showBases : false);
                mutableStateFlow3.setValue(copy2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        userRepository = this.this$0.access;
        this.label = 2;
        addresses = userRepository.getAddresses(this.$idUser, this);
        if (addresses == coroutine_suspended) {
            return coroutine_suspended;
        }
        List list2 = (List) addresses;
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        copy2 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : list2, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow4.getValue()).showBases : false);
        mutableStateFlow3.setValue(copy2);
        return Unit.INSTANCE;
    }
}
