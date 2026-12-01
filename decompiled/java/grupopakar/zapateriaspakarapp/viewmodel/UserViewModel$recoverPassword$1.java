package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$recoverPassword$1", f = "UserViewModel.kt", i = {1}, l = {281, 284}, m = "invokeSuspend", n = {"successRevocery"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class UserViewModel$recoverPassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$recoverPassword$1(String str, NavigationViewModel navigationViewModel, UserViewModel userViewModel, Continuation<? super UserViewModel$recoverPassword$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = userViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$recoverPassword$1(this.$email, this.$navigationViewModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$recoverPassword$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository userRepository;
        Object recoverPassword;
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
            if (this.$email.length() > 0) {
                NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                userRepository = this.this$0.access;
                this.label = 1;
                recoverPassword = userRepository.recoverPassword(this.$email, this);
                if (recoverPassword == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Strings.mensaje_correo_vacio, SnackbarType.WARNING);
                return Unit.INSTANCE;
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
            recoverPassword = obj;
        }
        MessageDTO messageDTO = (MessageDTO) recoverPassword;
        this.$navigationViewModel.showProgressBarDialog(false);
        mutableStateFlow = this.this$0._state;
        mutableStateFlow2 = this.this$0._state;
        copy = r7.copy((r38 & 1) != 0 ? r7.loyaltyStatus : null, (r38 & 2) != 0 ? r7.userGeneral : null, (r38 & 4) != 0 ? r7.userAddresses : null, (r38 & 8) != 0 ? r7.validateMember : null, (r38 & 16) != 0 ? r7.favorites : null, (r38 & 32) != 0 ? r7.successRevocery : messageDTO.getMensaje(), (r38 & 64) != 0 ? r7.responseChat : null, (r38 & 128) != 0 ? r7.success : null, (r38 & 256) != 0 ? r7.successDeleteUser : null, (r38 & 512) != 0 ? r7.successChangePass : null, (r38 & 1024) != 0 ? r7.successColorAdd : null, (r38 & 2048) != 0 ? r7.errorScreen : null, (r38 & 4096) != 0 ? r7.progressBar : false, (r38 & 8192) != 0 ? r7.historyPoints : null, (r38 & 16384) != 0 ? r7.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r7.colony : null, (r38 & 65536) != 0 ? r7.countHistory : 0, (r38 & 131072) != 0 ? r7.noMoreResults : false, (r38 & 262144) != 0 ? r7.basesPromo : null, (r38 & 524288) != 0 ? ((UserState) mutableStateFlow2.getValue()).showBases : false);
        mutableStateFlow.setValue(copy);
        this.L$0 = SpillingKt.nullOutSpilledVariable(messageDTO);
        this.label = 2;
        if (UserViewModel.clearMessageToast$default(this.this$0, 0L, this, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
