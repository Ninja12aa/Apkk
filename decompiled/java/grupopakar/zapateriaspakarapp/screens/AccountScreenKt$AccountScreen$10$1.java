package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$AccountScreen$10$1", f = "AccountScreen.kt", i = {}, l = {644}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AccountScreenKt$AccountScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ Function0<Unit> $navigateHome;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<UserState> $stateUser$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreenKt$AccountScreen$10$1(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, Function0<Unit> function0, State<UserState> state, Continuation<? super AccountScreenKt$AccountScreen$10$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$dataUser = dataStoreManager;
        this.$navigateHome = function0;
        this.$stateUser$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountScreenKt$AccountScreen$10$1(this.$navigationViewModel, this.$dataUser, this.$navigateHome, this.$stateUser$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreenKt$AccountScreen$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState AccountScreen$lambda$5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AccountScreen$lambda$5 = AccountScreenKt.AccountScreen$lambda$5(this.$stateUser$delegate);
            if (AccountScreen$lambda$5.getSuccessDeleteUser() != null) {
                this.$navigationViewModel.hideDialog();
                this.label = 1;
                if (DataStoreManager.setDataStore$default(this.$dataUser, null, "", "", "", "", "", "", Boxing.boxInt(0), Boxing.boxBoolean(false), "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, this, 16776193, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$navigateHome.invoke();
        return Unit.INSTANCE;
    }
}
