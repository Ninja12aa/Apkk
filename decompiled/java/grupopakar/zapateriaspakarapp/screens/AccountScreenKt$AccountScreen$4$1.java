package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: AccountScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.AccountScreenKt$AccountScreen$4$1", f = "AccountScreen.kt", i = {}, l = {153, 154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class AccountScreenKt$AccountScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $colorSelect$delegate;
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ MutableState<String> $initial$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreenKt$AccountScreen$4$1(DataStoreManager dataStoreManager, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super AccountScreenKt$AccountScreen$4$1> continuation) {
        super(2, continuation);
        this.$dataUser = dataStoreManager;
        this.$initial$delegate = mutableState;
        this.$colorSelect$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountScreenKt$AccountScreen$4$1(this.$dataUser, this.$initial$delegate, this.$colorSelect$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreenKt$AccountScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<String> mutableState;
        MutableState<String> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState = this.$initial$delegate;
            this.L$0 = mutableState;
            this.label = 1;
            obj = FlowKt.first(this.$dataUser.getDataUser(DataStoreManager.INSTANCE.getINICIAL(), ""), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableState2.setValue((String) obj);
                return Unit.INSTANCE;
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((String) obj);
        MutableState<String> mutableState3 = this.$colorSelect$delegate;
        this.L$0 = mutableState3;
        this.label = 2;
        Object first = FlowKt.first(this.$dataUser.getDataUser(DataStoreManager.INSTANCE.getCOLOR_FAV(), ""), this);
        if (first == coroutine_suspended) {
            return coroutine_suspended;
        }
        mutableState2 = mutableState3;
        obj = first;
        mutableState2.setValue((String) obj);
        return Unit.INSTANCE;
    }
}
