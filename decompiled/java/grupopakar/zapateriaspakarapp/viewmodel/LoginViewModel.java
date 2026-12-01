package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.NotificationTokenDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.repository.LoginRepository;
import com.grupopakar.zapateriaspakarapp.services.AccessService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0012J\u0015\u0010!\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006%"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/LoginRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "login", "", "registrationDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "isFingerPrint", "", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;Ljava/lang/Boolean;)V", "registerUser", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "passConfirm", "", "setTokenNotification", "notificationTokenDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/NotificationTokenDTO;", "clearMessageToast", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showProgressBar", "showDatePicker", "boolean", "onDateSelected", "millis", "", "(Ljava/lang/Long;)V", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LoginState> _state;
    private final LoginRepository access = new LoginRepository(new AccessService());
    private final StateFlow<LoginState> state;

    public LoginViewModel() {
        MutableStateFlow<LoginState> MutableStateFlow = StateFlowKt.MutableStateFlow(new LoginState(null, null, null, null, null, false, null, null, null, false, 1023, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<LoginState> getState() {
        return this.state;
    }

    public static /* synthetic */ void login$default(LoginViewModel loginViewModel, UserRegistrationDTO userRegistrationDTO, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        loginViewModel.login(userRegistrationDTO, bool);
    }

    public final void login(UserRegistrationDTO registrationDTO, Boolean isFingerPrint) {
        Intrinsics.checkNotNullParameter(registrationDTO, "registrationDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginViewModel$login$1(isFingerPrint, this, registrationDTO, null), 3, null);
    }

    public final void registerUser(NavigationViewModel navigationViewModel, UserRegistrationDTO registrationDTO, String passConfirm) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(registrationDTO, "registrationDTO");
        Intrinsics.checkNotNullParameter(passConfirm, "passConfirm");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginViewModel$registerUser$1(registrationDTO, passConfirm, navigationViewModel, this, null), 3, null);
    }

    public final void setTokenNotification(NotificationTokenDTO notificationTokenDTO) {
        Intrinsics.checkNotNullParameter(notificationTokenDTO, "notificationTokenDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginViewModel$setTokenNotification$1(this, notificationTokenDTO, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearMessageToast(Continuation<? super Unit> continuation) {
        LoginViewModel$clearMessageToast$1 loginViewModel$clearMessageToast$1;
        int i;
        LoginState copy;
        LoginState copy2;
        if (continuation instanceof LoginViewModel$clearMessageToast$1) {
            loginViewModel$clearMessageToast$1 = (LoginViewModel$clearMessageToast$1) continuation;
            if ((loginViewModel$clearMessageToast$1.label & Integer.MIN_VALUE) != 0) {
                loginViewModel$clearMessageToast$1.label -= Integer.MIN_VALUE;
                Object obj = loginViewModel$clearMessageToast$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginViewModel$clearMessageToast$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    loginViewModel$clearMessageToast$1.label = 1;
                    if (DelayKt.delay(1000L, loginViewModel$clearMessageToast$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<LoginState> mutableStateFlow = this._state;
                copy = r1.copy((r22 & 1) != 0 ? r1.sesion : null, (r22 & 2) != 0 ? r1.userRegister : null, (r22 & 4) != 0 ? r1.successRegister : null, (r22 & 8) != 0 ? r1.error : null, (r22 & 16) != 0 ? r1.warning : null, (r22 & 32) != 0 ? r1.progressBar : false, (r22 & 64) != 0 ? r1.dd : null, (r22 & 128) != 0 ? r1.mm : null, (r22 & 256) != 0 ? r1.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow.getValue().showDatePicker : false);
                mutableStateFlow.setValue(copy);
                MutableStateFlow<LoginState> mutableStateFlow2 = this._state;
                copy2 = r1.copy((r22 & 1) != 0 ? r1.sesion : null, (r22 & 2) != 0 ? r1.userRegister : null, (r22 & 4) != 0 ? r1.successRegister : null, (r22 & 8) != 0 ? r1.error : null, (r22 & 16) != 0 ? r1.warning : null, (r22 & 32) != 0 ? r1.progressBar : false, (r22 & 64) != 0 ? r1.dd : null, (r22 & 128) != 0 ? r1.mm : null, (r22 & 256) != 0 ? r1.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow2.getValue().showDatePicker : false);
                mutableStateFlow2.setValue(copy2);
                return Unit.INSTANCE;
            }
        }
        loginViewModel$clearMessageToast$1 = new LoginViewModel$clearMessageToast$1(this, continuation);
        Object obj2 = loginViewModel$clearMessageToast$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginViewModel$clearMessageToast$1.label;
        if (i != 0) {
        }
        MutableStateFlow<LoginState> mutableStateFlow3 = this._state;
        copy = r1.copy((r22 & 1) != 0 ? r1.sesion : null, (r22 & 2) != 0 ? r1.userRegister : null, (r22 & 4) != 0 ? r1.successRegister : null, (r22 & 8) != 0 ? r1.error : null, (r22 & 16) != 0 ? r1.warning : null, (r22 & 32) != 0 ? r1.progressBar : false, (r22 & 64) != 0 ? r1.dd : null, (r22 & 128) != 0 ? r1.mm : null, (r22 & 256) != 0 ? r1.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow3.getValue().showDatePicker : false);
        mutableStateFlow3.setValue(copy);
        MutableStateFlow<LoginState> mutableStateFlow22 = this._state;
        copy2 = r1.copy((r22 & 1) != 0 ? r1.sesion : null, (r22 & 2) != 0 ? r1.userRegister : null, (r22 & 4) != 0 ? r1.successRegister : null, (r22 & 8) != 0 ? r1.error : null, (r22 & 16) != 0 ? r1.warning : null, (r22 & 32) != 0 ? r1.progressBar : false, (r22 & 64) != 0 ? r1.dd : null, (r22 & 128) != 0 ? r1.mm : null, (r22 & 256) != 0 ? r1.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow22.getValue().showDatePicker : false);
        mutableStateFlow22.setValue(copy2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        LoginViewModel$showProgressBar$1 loginViewModel$showProgressBar$1;
        int i;
        LoginState copy;
        LoginState copy2;
        if (continuation instanceof LoginViewModel$showProgressBar$1) {
            loginViewModel$showProgressBar$1 = (LoginViewModel$showProgressBar$1) continuation;
            if ((loginViewModel$showProgressBar$1.label & Integer.MIN_VALUE) != 0) {
                loginViewModel$showProgressBar$1.label -= Integer.MIN_VALUE;
                Object obj = loginViewModel$showProgressBar$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginViewModel$showProgressBar$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<LoginState> mutableStateFlow = this._state;
                    copy = r6.copy((r22 & 1) != 0 ? r6.sesion : null, (r22 & 2) != 0 ? r6.userRegister : null, (r22 & 4) != 0 ? r6.successRegister : null, (r22 & 8) != 0 ? r6.error : null, (r22 & 16) != 0 ? r6.warning : null, (r22 & 32) != 0 ? r6.progressBar : true, (r22 & 64) != 0 ? r6.dd : null, (r22 & 128) != 0 ? r6.mm : null, (r22 & 256) != 0 ? r6.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow.getValue().showDatePicker : false);
                    mutableStateFlow.setValue(copy);
                    loginViewModel$showProgressBar$1.label = 1;
                    if (DelayKt.delay(1000L, loginViewModel$showProgressBar$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<LoginState> mutableStateFlow2 = this._state;
                copy2 = r3.copy((r22 & 1) != 0 ? r3.sesion : null, (r22 & 2) != 0 ? r3.userRegister : null, (r22 & 4) != 0 ? r3.successRegister : null, (r22 & 8) != 0 ? r3.error : null, (r22 & 16) != 0 ? r3.warning : null, (r22 & 32) != 0 ? r3.progressBar : false, (r22 & 64) != 0 ? r3.dd : null, (r22 & 128) != 0 ? r3.mm : null, (r22 & 256) != 0 ? r3.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow2.getValue().showDatePicker : false);
                mutableStateFlow2.setValue(copy2);
                return Unit.INSTANCE;
            }
        }
        loginViewModel$showProgressBar$1 = new LoginViewModel$showProgressBar$1(this, continuation);
        Object obj2 = loginViewModel$showProgressBar$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginViewModel$showProgressBar$1.label;
        if (i != 0) {
        }
        MutableStateFlow<LoginState> mutableStateFlow22 = this._state;
        copy2 = r3.copy((r22 & 1) != 0 ? r3.sesion : null, (r22 & 2) != 0 ? r3.userRegister : null, (r22 & 4) != 0 ? r3.successRegister : null, (r22 & 8) != 0 ? r3.error : null, (r22 & 16) != 0 ? r3.warning : null, (r22 & 32) != 0 ? r3.progressBar : false, (r22 & 64) != 0 ? r3.dd : null, (r22 & 128) != 0 ? r3.mm : null, (r22 & 256) != 0 ? r3.aaaa : null, (r22 & 512) != 0 ? mutableStateFlow22.getValue().showDatePicker : false);
        mutableStateFlow22.setValue(copy2);
        return Unit.INSTANCE;
    }

    public final void showDatePicker(boolean r17) {
        LoginState value;
        LoginState copy;
        MutableStateFlow<LoginState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r22 & 1) != 0 ? r3.sesion : null, (r22 & 2) != 0 ? r3.userRegister : null, (r22 & 4) != 0 ? r3.successRegister : null, (r22 & 8) != 0 ? r3.error : null, (r22 & 16) != 0 ? r3.warning : null, (r22 & 32) != 0 ? r3.progressBar : false, (r22 & 64) != 0 ? r3.dd : null, (r22 & 128) != 0 ? r3.mm : null, (r22 & 256) != 0 ? r3.aaaa : null, (r22 & 512) != 0 ? value.showDatePicker : r17);
        } while (!mutableStateFlow.compareAndSet(value, copy));
    }

    public final void onDateSelected(Long millis) {
        LoginState value;
        LoginState copy;
        if (millis != null) {
            LocalDate date = TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(millis.longValue()), TimeZone.INSTANCE.getUTC()).getDate();
            MutableStateFlow<LoginState> mutableStateFlow = this._state;
            do {
                value = mutableStateFlow.getValue();
                copy = r4.copy((r22 & 1) != 0 ? r4.sesion : null, (r22 & 2) != 0 ? r4.userRegister : null, (r22 & 4) != 0 ? r4.successRegister : null, (r22 & 8) != 0 ? r4.error : null, (r22 & 16) != 0 ? r4.warning : null, (r22 & 32) != 0 ? r4.progressBar : false, (r22 & 64) != 0 ? r4.dd : StringsKt.padStart(String.valueOf(date.getDayOfMonth()), 2, '0'), (r22 & 128) != 0 ? r4.mm : StringsKt.padStart(String.valueOf(date.getMonthNumber()), 2, '0'), (r22 & 256) != 0 ? r4.aaaa : String.valueOf(date.getYear()), (r22 & 512) != 0 ? value.showDatePicker : false);
            } while (!mutableStateFlow.compareAndSet(value, copy));
        }
    }
}
