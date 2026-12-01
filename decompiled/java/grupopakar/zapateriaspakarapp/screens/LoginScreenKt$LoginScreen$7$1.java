package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoginState;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$7$1", f = "LoginScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ MutableState<Boolean> $showRecoveryPass$delegate;
    final /* synthetic */ State<LoginState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$7$1(NavigationViewModel navigationViewModel, State<LoginState> state, MutableState<Boolean> mutableState, Continuation<? super LoginScreenKt$LoginScreen$7$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$state$delegate = state;
        this.$showRecoveryPass$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$7$1(this.$navigationViewModel, this.$state$delegate, this.$showRecoveryPass$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoginState LoginScreen$lambda$10;
        LoginState LoginScreen$lambda$102;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$10 = LoginScreenKt.LoginScreen$lambda$10(this.$state$delegate);
            if (LoginScreen$lambda$10.getError() != null) {
                LoginScreen$lambda$102 = LoginScreenKt.LoginScreen$lambda$10(this.$state$delegate);
                if (Intrinsics.areEqual(LoginScreen$lambda$102.getError(), Strings.mensaje_error_cuenta_correo)) {
                    this.$navigationViewModel.hideDialog();
                    NavigationViewModel navigationViewModel = this.$navigationViewModel;
                    final MutableState<Boolean> mutableState = this.$showRecoveryPass$delegate;
                    NavigationViewModel.showDialog$default(navigationViewModel, Strings.titulo_recupera_cuenta, false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$7$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$0;
                            invokeSuspend$lambda$0 = LoginScreenKt$LoginScreen$7$1.invokeSuspend$lambda$0(MutableState.this);
                            return invokeSuspend$lambda$0;
                        }
                    }, null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$726634078$composeApp_release(), 46, null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState mutableState) {
        LoginScreenKt.LoginScreen$lambda$15(mutableState, true);
        return Unit.INSTANCE;
    }
}
