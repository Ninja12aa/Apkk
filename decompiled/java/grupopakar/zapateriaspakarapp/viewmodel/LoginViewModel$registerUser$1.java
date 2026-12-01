package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.LoginRepository;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.LoginViewModel$registerUser$1", f = "LoginViewModel.kt", i = {1}, l = {60, 76}, m = "invokeSuspend", n = {"e"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class LoginViewModel$registerUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ String $passConfirm;
    final /* synthetic */ UserRegistrationDTO $registrationDTO;
    Object L$0;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$registerUser$1(UserRegistrationDTO userRegistrationDTO, String str, NavigationViewModel navigationViewModel, LoginViewModel loginViewModel, Continuation<? super LoginViewModel$registerUser$1> continuation) {
        super(2, continuation);
        this.$registrationDTO = userRegistrationDTO;
        this.$passConfirm = str;
        this.$navigationViewModel = navigationViewModel;
        this.this$0 = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$registerUser$1(this.$registrationDTO, this.$passConfirm, this.$navigationViewModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$registerUser$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LoginState copy;
        Object clearMessageToast;
        LoginRepository loginRepository;
        Object registerUser;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showProgressBarDialog(false);
            this.$navigationViewModel.showMessageDialog(String.valueOf(e.getMessage()), SnackbarType.ERROR);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r6.copy((r22 & 1) != 0 ? r6.sesion : null, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : e.getMessage(), (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : false, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow2.getValue()).showDatePicker : false);
            mutableStateFlow.setValue(copy);
            this.L$0 = SpillingKt.nullOutSpilledVariable(e);
            this.label = 2;
            clearMessageToast = this.this$0.clearMessageToast(this);
            if (clearMessageToast == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Util.INSTANCE.validateUserRegistration(this.$registrationDTO, this.$passConfirm).getFirst().booleanValue()) {
                NavigationViewModel.showProgressBarDialog$default(this.$navigationViewModel, false, 1, null);
                loginRepository = this.this$0.access;
                this.label = 1;
                registerUser = loginRepository.registerUser(this.$registrationDTO, this);
                if (registerUser == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$navigationViewModel.showMessageDialog(Util.INSTANCE.validateUserRegistration(this.$registrationDTO, this.$passConfirm).getSecond(), SnackbarType.WARNING);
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
            registerUser = obj;
        }
        this.$navigationViewModel.showProgressBarDialog(false);
        this.$navigationViewModel.showMessage(Strings.mensaje_usuario_creado, SnackbarType.SUCCESS);
        this.$navigationViewModel.hideDialog();
        LoginViewModel.login$default(this.this$0, new UserRegistrationDTO("", "", "apiLogin", ((UserDTO) registerUser).getCorreo(), (String) null, (String) null, (String) null, true, 112, (DefaultConstructorMarker) null), null, 2, null);
        return Unit.INSTANCE;
    }
}
