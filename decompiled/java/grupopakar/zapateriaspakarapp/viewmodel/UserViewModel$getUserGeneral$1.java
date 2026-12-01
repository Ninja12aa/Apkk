package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$getUserGeneral$1", f = "UserViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$getUserGeneral$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$getUserGeneral$1(NavigationViewModel navigationViewModel, UserViewModel userViewModel, String str, Continuation<? super UserViewModel$getUserGeneral$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
        this.$idUser = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$getUserGeneral$1(this.$navigationViewModel, this.this$0, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$getUserGeneral$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object userGeneral;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        UserState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                userRepository = this.this$0.access;
                this.label = 1;
                userGeneral = userRepository.getUserGeneral(this.$idUser, this);
                if (userGeneral == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                userGeneral = obj;
            }
            UserGeneralDTO userGeneralDTO = (UserGeneralDTO) userGeneral;
            this.$navigationViewModel.showProgressBarDialog(false);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r38 & 1) != 0 ? r4.loyaltyStatus : null, (r38 & 2) != 0 ? r4.userGeneral : userGeneralDTO, (r38 & 4) != 0 ? r4.userAddresses : null, (r38 & 8) != 0 ? r4.validateMember : null, (r38 & 16) != 0 ? r4.favorites : null, (r38 & 32) != 0 ? r4.successRevocery : null, (r38 & 64) != 0 ? r4.responseChat : null, (r38 & 128) != 0 ? r4.success : null, (r38 & 256) != 0 ? r4.successDeleteUser : null, (r38 & 512) != 0 ? r4.successChangePass : null, (r38 & 1024) != 0 ? r4.successColorAdd : null, (r38 & 2048) != 0 ? r4.errorScreen : null, (r38 & 4096) != 0 ? r4.progressBar : false, (r38 & 8192) != 0 ? r4.historyPoints : null, (r38 & 16384) != 0 ? r4.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r4.colony : null, (r38 & 65536) != 0 ? r4.countHistory : 0, (r38 & 131072) != 0 ? r4.noMoreResults : false, (r38 & 262144) != 0 ? r4.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
