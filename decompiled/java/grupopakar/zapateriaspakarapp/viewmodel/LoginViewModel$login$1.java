package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.core.view.MotionEventCompat;
import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.repository.LoginRepository;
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

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.LoginViewModel$login$1", f = "LoginViewModel.kt", i = {2}, l = {31, MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_15, 50}, m = "invokeSuspend", n = {"e"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class LoginViewModel$login$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Boolean $isFingerPrint;
    final /* synthetic */ UserRegistrationDTO $registrationDTO;
    Object L$0;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$login$1(Boolean bool, LoginViewModel loginViewModel, UserRegistrationDTO userRegistrationDTO, Continuation<? super LoginViewModel$login$1> continuation) {
        super(2, continuation);
        this.$isFingerPrint = bool;
        this.this$0 = loginViewModel;
        this.$registrationDTO = userRegistrationDTO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$login$1(this.$isFingerPrint, this.this$0, this.$registrationDTO, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$login$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0128 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LoginState copy;
        Object clearMessageToast;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        LoginState copy2;
        Object clearMessageToast2;
        LoginRepository loginRepository;
        Object login;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        LoginState copy3;
        Object clearMessageToast3;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        LoginState copy4;
        Object clearMessageToast4;
        MutableStateFlow mutableStateFlow9;
        MutableStateFlow mutableStateFlow10;
        LoginState copy5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r6.copy((r22 & 1) != 0 ? r6.sesion : null, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : e.getMessage(), (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : false, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow2.getValue()).showDatePicker : false);
            mutableStateFlow.setValue(copy);
            this.L$0 = SpillingKt.nullOutSpilledVariable(e);
            this.label = 3;
            clearMessageToast = this.this$0.clearMessageToast(this);
            if (clearMessageToast == coroutine_suspended) {
            }
        }
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                login = obj;
                UserDTO userDTO = (UserDTO) login;
                mutableStateFlow9 = this.this$0._state;
                mutableStateFlow10 = this.this$0._state;
                copy5 = r6.copy((r22 & 1) != 0 ? r6.sesion : userDTO, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : null, (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : false, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow10.getValue()).showDatePicker : false);
                mutableStateFlow9.setValue(copy5);
                return Unit.INSTANCE;
            }
            if (i == 3) {
            } else if (i != 4 && i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Boolean bool = this.$isFingerPrint;
        if (bool != null && !bool.booleanValue()) {
            mutableStateFlow7 = this.this$0._state;
            mutableStateFlow8 = this.this$0._state;
            copy4 = r8.copy((r22 & 1) != 0 ? r8.sesion : null, (r22 & 2) != 0 ? r8.userRegister : null, (r22 & 4) != 0 ? r8.successRegister : null, (r22 & 8) != 0 ? r8.error : null, (r22 & 16) != 0 ? r8.warning : Strings.mensaje_error_sesion_huella, (r22 & 32) != 0 ? r8.progressBar : false, (r22 & 64) != 0 ? r8.dd : null, (r22 & 128) != 0 ? r8.mm : null, (r22 & 256) != 0 ? r8.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow8.getValue()).showDatePicker : false);
            mutableStateFlow7.setValue(copy4);
            this.label = 1;
            clearMessageToast4 = this.this$0.clearMessageToast(this);
            if (clearMessageToast4 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (this.$registrationDTO.getCorreo().length() <= 0) {
            mutableStateFlow3 = this.this$0._state;
            mutableStateFlow4 = this.this$0._state;
            copy2 = r5.copy((r22 & 1) != 0 ? r5.sesion : null, (r22 & 2) != 0 ? r5.userRegister : null, (r22 & 4) != 0 ? r5.successRegister : null, (r22 & 8) != 0 ? r5.error : null, (r22 & 16) != 0 ? r5.warning : Strings.mensaje_valida_campos, (r22 & 32) != 0 ? r5.progressBar : false, (r22 & 64) != 0 ? r5.dd : null, (r22 & 128) != 0 ? r5.mm : null, (r22 & 256) != 0 ? r5.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow4.getValue()).showDatePicker : false);
            mutableStateFlow3.setValue(copy2);
            this.label = 5;
            clearMessageToast2 = this.this$0.clearMessageToast(this);
            if (clearMessageToast2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (this.$registrationDTO.getPassword().length() <= 0 && !this.$registrationDTO.getApiLogin()) {
            mutableStateFlow5 = this.this$0._state;
            mutableStateFlow6 = this.this$0._state;
            copy3 = r5.copy((r22 & 1) != 0 ? r5.sesion : null, (r22 & 2) != 0 ? r5.userRegister : null, (r22 & 4) != 0 ? r5.successRegister : null, (r22 & 8) != 0 ? r5.error : null, (r22 & 16) != 0 ? r5.warning : Strings.mensaje_valida_campos, (r22 & 32) != 0 ? r5.progressBar : false, (r22 & 64) != 0 ? r5.dd : null, (r22 & 128) != 0 ? r5.mm : null, (r22 & 256) != 0 ? r5.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow6.getValue()).showDatePicker : false);
            mutableStateFlow5.setValue(copy3);
            this.label = 4;
            clearMessageToast3 = this.this$0.clearMessageToast(this);
            if (clearMessageToast3 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            loginRepository = this.this$0.access;
            this.label = 2;
            login = loginRepository.login(this.$registrationDTO, this);
            if (login == coroutine_suspended) {
                return coroutine_suspended;
            }
            UserDTO userDTO2 = (UserDTO) login;
            mutableStateFlow9 = this.this$0._state;
            mutableStateFlow10 = this.this$0._state;
            copy5 = r6.copy((r22 & 1) != 0 ? r6.sesion : userDTO2, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : null, (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : false, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow10.getValue()).showDatePicker : false);
            mutableStateFlow9.setValue(copy5);
        }
        return Unit.INSTANCE;
        mutableStateFlow = this.this$0._state;
        mutableStateFlow2 = this.this$0._state;
        copy = r6.copy((r22 & 1) != 0 ? r6.sesion : null, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : e.getMessage(), (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : false, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? ((LoginState) mutableStateFlow2.getValue()).showDatePicker : false);
        mutableStateFlow.setValue(copy);
        this.L$0 = SpillingKt.nullOutSpilledVariable(e);
        this.label = 3;
        clearMessageToast = this.this$0.clearMessageToast(this);
        if (clearMessageToast == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
