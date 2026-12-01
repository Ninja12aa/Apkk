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

/* compiled from: LoginScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.LoginScreenKt$LoginScreen$9$1", f = "LoginScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginScreenKt$LoginScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<UserState> $stateUser$delegate;
    final /* synthetic */ MutableState<Boolean> $tokenExist$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$9$1(NavigationViewModel navigationViewModel, State<UserState> state, MutableState<Boolean> mutableState, Continuation<? super LoginScreenKt$LoginScreen$9$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$stateUser$delegate = state;
        this.$tokenExist$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginScreenKt$LoginScreen$9$1(this.$navigationViewModel, this.$stateUser$delegate, this.$tokenExist$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginScreenKt$LoginScreen$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState LoginScreen$lambda$11;
        UserState LoginScreen$lambda$112;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoginScreen$lambda$11 = LoginScreenKt.LoginScreen$lambda$11(this.$stateUser$delegate);
            if (LoginScreen$lambda$11.getSuccessRevocery() != null) {
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                LoginScreen$lambda$112 = LoginScreenKt.LoginScreen$lambda$11(this.$stateUser$delegate);
                String successRevocery = LoginScreen$lambda$112.getSuccessRevocery();
                Intrinsics.checkNotNull(successRevocery);
                navigationViewModel.showMessageDialog(successRevocery, SnackbarType.SUCCESS);
                LoginScreenKt.LoginScreen$lambda$41(this.$tokenExist$delegate, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
