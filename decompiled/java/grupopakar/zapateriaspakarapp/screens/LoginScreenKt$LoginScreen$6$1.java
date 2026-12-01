package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$6$1", f = "LoginScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $email$delegate;
    final /* synthetic */ MutableState<String> $lastName$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<String> $pass$delegate;
    final /* synthetic */ MutableState<String> $passConfirm$delegate;
    final /* synthetic */ MutableState<String> $phone$delegate;
    final /* synthetic */ State<AppUiState> $stateNav$delegate;
    final /* synthetic */ MutableState<Boolean> $tokenExist$delegate;
    final /* synthetic */ MutableState<String> $tokenRecovery$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$6$1(State<AppUiState> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<String> mutableState8, Continuation<? super LoginScreenKt$LoginScreen$6$1> continuation) {
        super(2, continuation);
        this.$stateNav$delegate = state;
        this.$name$delegate = mutableState;
        this.$lastName$delegate = mutableState2;
        this.$email$delegate = mutableState3;
        this.$pass$delegate = mutableState4;
        this.$passConfirm$delegate = mutableState5;
        this.$phone$delegate = mutableState6;
        this.$tokenExist$delegate = mutableState7;
        this.$tokenRecovery$delegate = mutableState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$6$1(this.$stateNav$delegate, this.$name$delegate, this.$lastName$delegate, this.$email$delegate, this.$pass$delegate, this.$passConfirm$delegate, this.$phone$delegate, this.$tokenExist$delegate, this.$tokenRecovery$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppUiState LoginScreen$lambda$12;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$12 = LoginScreenKt.LoginScreen$lambda$12(this.$stateNav$delegate);
            if (!LoginScreen$lambda$12.getShowDialog()) {
                this.$name$delegate.setValue("");
                this.$lastName$delegate.setValue("");
                this.$email$delegate.setValue("");
                this.$pass$delegate.setValue("");
                this.$passConfirm$delegate.setValue("");
                this.$phone$delegate.setValue("");
                LoginScreenKt.LoginScreen$lambda$41(this.$tokenExist$delegate, false);
                this.$tokenRecovery$delegate.setValue("");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
