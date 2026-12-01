package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import java.util.List;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$getFavorites$1", f = "UserViewModel.kt", i = {2}, l = {245, 248, 252}, m = "invokeSuspend", n = {"e"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$getFavorites$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$getFavorites$1(UserViewModel userViewModel, String str, Continuation<? super UserViewModel$getFavorites$1> continuation) {
        super(2, continuation);
        this.this$0 = userViewModel;
        this.$idUser = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$getFavorites$1(this.this$0, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$getFavorites$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        Object showProgressBar;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        UserState copy2;
        UserRepository userRepository;
        Object favorites;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        UserState copy3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r6.copy((r38 & 1) != 0 ? r6.loyaltyStatus : null, (r38 & 2) != 0 ? r6.userGeneral : null, (r38 & 4) != 0 ? r6.userAddresses : null, (r38 & 8) != 0 ? r6.validateMember : null, (r38 & 16) != 0 ? r6.favorites : null, (r38 & 32) != 0 ? r6.successRevocery : null, (r38 & 64) != 0 ? r6.responseChat : null, (r38 & 128) != 0 ? r6.success : null, (r38 & 256) != 0 ? r6.successDeleteUser : null, (r38 & 512) != 0 ? r6.successChangePass : null, (r38 & 1024) != 0 ? r6.successColorAdd : null, (r38 & 2048) != 0 ? r6.errorScreen : e.getMessage(), (r38 & 4096) != 0 ? r6.progressBar : false, (r38 & 8192) != 0 ? r6.historyPoints : null, (r38 & 16384) != 0 ? r6.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r6.colony : null, (r38 & 65536) != 0 ? r6.countHistory : 0, (r38 & 131072) != 0 ? r6.noMoreResults : false, (r38 & 262144) != 0 ? r6.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
            mutableStateFlow.setValue(copy);
            this.L$0 = SpillingKt.nullOutSpilledVariable(e);
            this.label = 3;
            if (UserViewModel.clearMessageToast$default(this.this$0, 0L, this, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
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
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                favorites = obj;
                List list = (List) favorites;
                mutableStateFlow5 = this.this$0._state;
                mutableStateFlow6 = this.this$0._state;
                copy3 = r4.copy((r38 & 1) != 0 ? r4.loyaltyStatus : null, (r38 & 2) != 0 ? r4.userGeneral : null, (r38 & 4) != 0 ? r4.userAddresses : null, (r38 & 8) != 0 ? r4.validateMember : null, (r38 & 16) != 0 ? r4.favorites : list, (r38 & 32) != 0 ? r4.successRevocery : null, (r38 & 64) != 0 ? r4.responseChat : null, (r38 & 128) != 0 ? r4.success : null, (r38 & 256) != 0 ? r4.successDeleteUser : null, (r38 & 512) != 0 ? r4.successChangePass : null, (r38 & 1024) != 0 ? r4.successColorAdd : null, (r38 & 2048) != 0 ? r4.errorScreen : null, (r38 & 4096) != 0 ? r4.progressBar : false, (r38 & 8192) != 0 ? r4.historyPoints : null, (r38 & 16384) != 0 ? r4.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r4.colony : null, (r38 & 65536) != 0 ? r4.countHistory : 0, (r38 & 131072) != 0 ? r4.noMoreResults : false, (r38 & 262144) != 0 ? r4.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow6.getValue()).showBases : false);
                mutableStateFlow5.setValue(copy3);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        copy2 = r6.copy((r38 & 1) != 0 ? r6.loyaltyStatus : null, (r38 & 2) != 0 ? r6.userGeneral : null, (r38 & 4) != 0 ? r6.userAddresses : null, (r38 & 8) != 0 ? r6.validateMember : null, (r38 & 16) != 0 ? r6.favorites : null, (r38 & 32) != 0 ? r6.successRevocery : null, (r38 & 64) != 0 ? r6.responseChat : null, (r38 & 128) != 0 ? r6.success : null, (r38 & 256) != 0 ? r6.successDeleteUser : null, (r38 & 512) != 0 ? r6.successChangePass : null, (r38 & 1024) != 0 ? r6.successColorAdd : null, (r38 & 2048) != 0 ? r6.errorScreen : null, (r38 & 4096) != 0 ? r6.progressBar : false, (r38 & 8192) != 0 ? r6.historyPoints : null, (r38 & 16384) != 0 ? r6.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r6.colony : null, (r38 & 65536) != 0 ? r6.countHistory : 0, (r38 & 131072) != 0 ? r6.noMoreResults : false, (r38 & 262144) != 0 ? r6.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow4.getValue()).showBases : false);
        mutableStateFlow3.setValue(copy2);
        userRepository = this.this$0.access;
        this.label = 2;
        favorites = userRepository.getFavorites(this.$idUser, this);
        if (favorites == coroutine_suspended) {
            return coroutine_suspended;
        }
        List list2 = (List) favorites;
        mutableStateFlow5 = this.this$0._state;
        mutableStateFlow6 = this.this$0._state;
        copy3 = r4.copy((r38 & 1) != 0 ? r4.loyaltyStatus : null, (r38 & 2) != 0 ? r4.userGeneral : null, (r38 & 4) != 0 ? r4.userAddresses : null, (r38 & 8) != 0 ? r4.validateMember : null, (r38 & 16) != 0 ? r4.favorites : list2, (r38 & 32) != 0 ? r4.successRevocery : null, (r38 & 64) != 0 ? r4.responseChat : null, (r38 & 128) != 0 ? r4.success : null, (r38 & 256) != 0 ? r4.successDeleteUser : null, (r38 & 512) != 0 ? r4.successChangePass : null, (r38 & 1024) != 0 ? r4.successColorAdd : null, (r38 & 2048) != 0 ? r4.errorScreen : null, (r38 & 4096) != 0 ? r4.progressBar : false, (r38 & 8192) != 0 ? r4.historyPoints : null, (r38 & 16384) != 0 ? r4.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r4.colony : null, (r38 & 65536) != 0 ? r4.countHistory : 0, (r38 & 131072) != 0 ? r4.noMoreResults : false, (r38 & 262144) != 0 ? r4.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow6.getValue()).showBases : false);
        mutableStateFlow5.setValue(copy3);
        return Unit.INSTANCE;
    }
}
