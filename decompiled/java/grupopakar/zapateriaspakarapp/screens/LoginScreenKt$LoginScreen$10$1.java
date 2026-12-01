package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$10$1", f = "LoginScreen.kt", i = {}, l = {574}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $email$delegate;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<String> $pass$delegate;
    final /* synthetic */ MutableState<String> $passConfirm$delegate;
    final /* synthetic */ State<UserState> $stateUser$delegate;
    final /* synthetic */ MutableState<Boolean> $tokenExist$delegate;
    final /* synthetic */ MutableState<String> $tokenRecovery$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$10$1(NavigationViewModel navigationViewModel, State<UserState> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super LoginScreenKt$LoginScreen$10$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$stateUser$delegate = state;
        this.$tokenRecovery$delegate = mutableState;
        this.$email$delegate = mutableState2;
        this.$pass$delegate = mutableState3;
        this.$passConfirm$delegate = mutableState4;
        this.$tokenExist$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$10$1(this.$navigationViewModel, this.$stateUser$delegate, this.$tokenRecovery$delegate, this.$email$delegate, this.$pass$delegate, this.$passConfirm$delegate, this.$tokenExist$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState LoginScreen$lambda$11;
        UserState LoginScreen$lambda$112;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$11 = LoginScreenKt.LoginScreen$lambda$11(this.$stateUser$delegate);
            if (LoginScreen$lambda$11.getSuccess() != null) {
                this.$tokenRecovery$delegate.setValue("");
                this.$email$delegate.setValue("");
                this.$pass$delegate.setValue("");
                this.$passConfirm$delegate.setValue("");
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LoginScreenKt.LoginScreen$lambda$41(this.$tokenExist$delegate, false);
        this.$navigationViewModel.hideDialog();
        NavigationViewModel navigationViewModel = this.$navigationViewModel;
        LoginScreen$lambda$112 = LoginScreenKt.LoginScreen$lambda$11(this.$stateUser$delegate);
        String success = LoginScreen$lambda$112.getSuccess();
        Intrinsics.checkNotNull(success);
        navigationViewModel.showMessage(success, SnackbarType.SUCCESS);
        return Unit.INSTANCE;
    }
}
