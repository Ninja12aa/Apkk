package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$AccountScreen$8$1", f = "AccountScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AccountScreenKt$AccountScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $aaaa$delegate;
    final /* synthetic */ MutableState<String> $apellidos$delegate;
    final /* synthetic */ MutableState<String> $correo$delegate;
    final /* synthetic */ MutableState<String> $cp$delegate;
    final /* synthetic */ MutableState<String> $dd$delegate;
    final /* synthetic */ MutableState<String> $genero$delegate;
    final /* synthetic */ MutableState<String> $mm$delegate;
    final /* synthetic */ MutableState<String> $nombre$delegate;
    final /* synthetic */ MutableState<String> $passConfirm$delegate;
    final /* synthetic */ MutableState<String> $passNew$delegate;
    final /* synthetic */ MutableState<String> $passOld$delegate;
    final /* synthetic */ MutableState<String> $rfc$delegate;
    final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;
    final /* synthetic */ State<AppUiState> $stateNav$delegate;
    final /* synthetic */ State<UserState> $stateUser$delegate;
    final /* synthetic */ MutableState<String> $telefono$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreenKt$AccountScreen$8$1(State<AppUiState> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<Boolean> mutableState14, State<UserState> state2, Continuation<? super AccountScreenKt$AccountScreen$8$1> continuation) {
        super(2, continuation);
        this.$stateNav$delegate = state;
        this.$passOld$delegate = mutableState;
        this.$passNew$delegate = mutableState2;
        this.$passConfirm$delegate = mutableState3;
        this.$nombre$delegate = mutableState4;
        this.$apellidos$delegate = mutableState5;
        this.$telefono$delegate = mutableState6;
        this.$rfc$delegate = mutableState7;
        this.$correo$delegate = mutableState8;
        this.$genero$delegate = mutableState9;
        this.$cp$delegate = mutableState10;
        this.$dd$delegate = mutableState11;
        this.$mm$delegate = mutableState12;
        this.$aaaa$delegate = mutableState13;
        this.$showDatePicker$delegate = mutableState14;
        this.$stateUser$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountScreenKt$AccountScreen$8$1(this.$stateNav$delegate, this.$passOld$delegate, this.$passNew$delegate, this.$passConfirm$delegate, this.$nombre$delegate, this.$apellidos$delegate, this.$telefono$delegate, this.$rfc$delegate, this.$correo$delegate, this.$genero$delegate, this.$cp$delegate, this.$dd$delegate, this.$mm$delegate, this.$aaaa$delegate, this.$showDatePicker$delegate, this.$stateUser$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreenKt$AccountScreen$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppUiState AccountScreen$lambda$6;
        UserState AccountScreen$lambda$5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AccountScreen$lambda$6 = AccountScreenKt.AccountScreen$lambda$6(this.$stateNav$delegate);
            if (!AccountScreen$lambda$6.getShowDialog()) {
                this.$passOld$delegate.setValue("");
                this.$passNew$delegate.setValue("");
                this.$passConfirm$delegate.setValue("");
                this.$nombre$delegate.setValue("");
                this.$apellidos$delegate.setValue("");
                this.$telefono$delegate.setValue("");
                this.$rfc$delegate.setValue("");
                this.$correo$delegate.setValue("");
                this.$genero$delegate.setValue("");
                this.$cp$delegate.setValue("");
                this.$dd$delegate.setValue("");
                this.$mm$delegate.setValue("");
                this.$aaaa$delegate.setValue("");
                AccountScreenKt.AccountScreen$lambda$61(this.$showDatePicker$delegate, false);
                AccountScreen$lambda$5 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
                AccountScreen$lambda$5.setUserGeneral(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
