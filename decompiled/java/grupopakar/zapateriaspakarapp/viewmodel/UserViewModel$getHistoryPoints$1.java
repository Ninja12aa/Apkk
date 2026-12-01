package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$getHistoryPoints$1", f = "UserViewModel.kt", i = {1}, l = {494, 506}, m = "invokeSuspend", n = {"e"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$getHistoryPoints$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ boolean $reset;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$getHistoryPoints$1(boolean z, UserViewModel userViewModel, String str, Continuation<? super UserViewModel$getHistoryPoints$1> continuation) {
        super(2, continuation);
        this.$reset = z;
        this.this$0 = userViewModel;
        this.$idUser = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$getHistoryPoints$1(this.$reset, this.this$0, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$getHistoryPoints$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        MutableStateFlow mutableStateFlow3;
        UserRepository userRepository;
        MutableStateFlow mutableStateFlow4;
        Object historyPoints;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        UserState copy2;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        MutableStateFlow mutableStateFlow9;
        List plus;
        MutableStateFlow mutableStateFlow10;
        UserState copy3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r6.copy((r38 & 1) != 0 ? r6.loyaltyStatus : null, (r38 & 2) != 0 ? r6.userGeneral : null, (r38 & 4) != 0 ? r6.userAddresses : null, (r38 & 8) != 0 ? r6.validateMember : null, (r38 & 16) != 0 ? r6.favorites : null, (r38 & 32) != 0 ? r6.successRevocery : null, (r38 & 64) != 0 ? r6.responseChat : null, (r38 & 128) != 0 ? r6.success : null, (r38 & 256) != 0 ? r6.successDeleteUser : null, (r38 & 512) != 0 ? r6.successChangePass : null, (r38 & 1024) != 0 ? r6.successColorAdd : null, (r38 & 2048) != 0 ? r6.errorScreen : null, (r38 & 4096) != 0 ? r6.progressBar : false, (r38 & 8192) != 0 ? r6.historyPoints : null, (r38 & 16384) != 0 ? r6.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r6.colony : null, (r38 & 65536) != 0 ? r6.countHistory : 0, (r38 & 131072) != 0 ? r6.noMoreResults : true, (r38 & 262144) != 0 ? r6.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
            mutableStateFlow.setValue(copy);
            this.L$0 = SpillingKt.nullOutSpilledVariable(e);
            this.label = 2;
            if (UserViewModel.clearMessageToast$default(this.this$0, 0L, this, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$reset) {
                mutableStateFlow5 = this.this$0._state;
                mutableStateFlow6 = this.this$0._state;
                copy2 = r6.copy((r38 & 1) != 0 ? r6.loyaltyStatus : null, (r38 & 2) != 0 ? r6.userGeneral : null, (r38 & 4) != 0 ? r6.userAddresses : null, (r38 & 8) != 0 ? r6.validateMember : null, (r38 & 16) != 0 ? r6.favorites : null, (r38 & 32) != 0 ? r6.successRevocery : null, (r38 & 64) != 0 ? r6.responseChat : null, (r38 & 128) != 0 ? r6.success : null, (r38 & 256) != 0 ? r6.successDeleteUser : null, (r38 & 512) != 0 ? r6.successChangePass : null, (r38 & 1024) != 0 ? r6.successColorAdd : null, (r38 & 2048) != 0 ? r6.errorScreen : null, (r38 & 4096) != 0 ? r6.progressBar : false, (r38 & 8192) != 0 ? r6.historyPoints : CollectionsKt.emptyList(), (r38 & 16384) != 0 ? r6.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r6.colony : null, (r38 & 65536) != 0 ? r6.countHistory : 1, (r38 & 131072) != 0 ? r6.noMoreResults : false, (r38 & 262144) != 0 ? r6.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow6.getValue()).showBases : false);
                mutableStateFlow5.setValue(copy2);
            }
            mutableStateFlow3 = this.this$0._state;
            if (((UserState) mutableStateFlow3.getValue()).getNoMoreResults()) {
                return Unit.INSTANCE;
            }
            userRepository = this.this$0.access;
            String str = this.$idUser;
            mutableStateFlow4 = this.this$0._state;
            this.label = 1;
            historyPoints = userRepository.getHistoryPoints(str, ((UserState) mutableStateFlow4.getValue()).getCountHistory(), 20, this);
            if (historyPoints == coroutine_suspended) {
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
            historyPoints = obj;
        }
        List list = (List) historyPoints;
        mutableStateFlow7 = this.this$0._state;
        mutableStateFlow8 = this.this$0._state;
        UserState userState = (UserState) mutableStateFlow8.getValue();
        if (this.$reset) {
            plus = list;
        } else {
            mutableStateFlow9 = this.this$0._state;
            List<PointsHistoryDTO> historyPoints2 = ((UserState) mutableStateFlow9.getValue()).getHistoryPoints();
            if (historyPoints2 == null) {
                historyPoints2 = CollectionsKt.emptyList();
            }
            plus = CollectionsKt.plus((Collection) historyPoints2, (Iterable) list);
        }
        mutableStateFlow10 = this.this$0._state;
        copy3 = userState.copy((r38 & 1) != 0 ? userState.loyaltyStatus : null, (r38 & 2) != 0 ? userState.userGeneral : null, (r38 & 4) != 0 ? userState.userAddresses : null, (r38 & 8) != 0 ? userState.validateMember : null, (r38 & 16) != 0 ? userState.favorites : null, (r38 & 32) != 0 ? userState.successRevocery : null, (r38 & 64) != 0 ? userState.responseChat : null, (r38 & 128) != 0 ? userState.success : null, (r38 & 256) != 0 ? userState.successDeleteUser : null, (r38 & 512) != 0 ? userState.successChangePass : null, (r38 & 1024) != 0 ? userState.successColorAdd : null, (r38 & 2048) != 0 ? userState.errorScreen : null, (r38 & 4096) != 0 ? userState.progressBar : false, (r38 & 8192) != 0 ? userState.historyPoints : plus, (r38 & 16384) != 0 ? userState.successRegisterLoyalty : null, (r38 & 32768) != 0 ? userState.colony : null, (r38 & 65536) != 0 ? userState.countHistory : ((UserState) mutableStateFlow10.getValue()).getCountHistory() + 1, (r38 & 131072) != 0 ? userState.noMoreResults : list.isEmpty(), (r38 & 262144) != 0 ? userState.basesPromo : null, (r38 & 524288) != 0 ? userState.showBases : false);
        mutableStateFlow7.setValue(copy3);
        return Unit.INSTANCE;
    }
}
