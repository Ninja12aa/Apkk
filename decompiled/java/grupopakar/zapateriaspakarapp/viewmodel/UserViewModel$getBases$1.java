package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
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
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$getBases$1", f = "UserViewModel.kt", i = {}, l = {598}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$getBases$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$getBases$1(UserViewModel userViewModel, NavigationViewModel navigationViewModel, Continuation<? super UserViewModel$getBases$1> continuation) {
        super(2, continuation);
        this.this$0 = userViewModel;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$getBases$1(this.this$0, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$getBases$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        UserState copy2;
        UserRepository userRepository;
        Object bases;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        UserState copy3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                copy2 = r5.copy((r38 & 1) != 0 ? r5.loyaltyStatus : null, (r38 & 2) != 0 ? r5.userGeneral : null, (r38 & 4) != 0 ? r5.userAddresses : null, (r38 & 8) != 0 ? r5.validateMember : null, (r38 & 16) != 0 ? r5.favorites : null, (r38 & 32) != 0 ? r5.successRevocery : null, (r38 & 64) != 0 ? r5.responseChat : null, (r38 & 128) != 0 ? r5.success : null, (r38 & 256) != 0 ? r5.successDeleteUser : null, (r38 & 512) != 0 ? r5.successChangePass : null, (r38 & 1024) != 0 ? r5.successColorAdd : null, (r38 & 2048) != 0 ? r5.errorScreen : null, (r38 & 4096) != 0 ? r5.progressBar : true, (r38 & 8192) != 0 ? r5.historyPoints : null, (r38 & 16384) != 0 ? r5.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r5.colony : null, (r38 & 65536) != 0 ? r5.countHistory : 0, (r38 & 131072) != 0 ? r5.noMoreResults : false, (r38 & 262144) != 0 ? r5.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow4.getValue()).showBases : false);
                mutableStateFlow3.setValue(copy2);
                userRepository = this.this$0.access;
                this.label = 1;
                bases = userRepository.getBases(Strings.constante_bases, this);
                if (bases == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                bases = obj;
            }
            String str = (String) bases;
            mutableStateFlow5 = this.this$0._state;
            mutableStateFlow6 = this.this$0._state;
            copy3 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : str, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow6.getValue()).showBases : true);
            mutableStateFlow5.setValue(copy3);
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r38 & 1) != 0 ? r4.loyaltyStatus : null, (r38 & 2) != 0 ? r4.userGeneral : null, (r38 & 4) != 0 ? r4.userAddresses : null, (r38 & 8) != 0 ? r4.validateMember : null, (r38 & 16) != 0 ? r4.favorites : null, (r38 & 32) != 0 ? r4.successRevocery : null, (r38 & 64) != 0 ? r4.responseChat : null, (r38 & 128) != 0 ? r4.success : null, (r38 & 256) != 0 ? r4.successDeleteUser : null, (r38 & 512) != 0 ? r4.successChangePass : null, (r38 & 1024) != 0 ? r4.successColorAdd : null, (r38 & 2048) != 0 ? r4.errorScreen : null, (r38 & 4096) != 0 ? r4.progressBar : false, (r38 & 8192) != 0 ? r4.historyPoints : null, (r38 & 16384) != 0 ? r4.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r4.colony : null, (r38 & 65536) != 0 ? r4.countHistory : 0, (r38 & 131072) != 0 ? r4.noMoreResults : false, (r38 & 262144) != 0 ? r4.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
            mutableStateFlow.setValue(copy);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
