package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: HelpScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$HelpScreen$4$6$1", f = "HelpScreen.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HelpScreenKt$HelpScreen$4$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnapshotStateList<Pair<Boolean, String>> $chatMessages;
    final /* synthetic */ MutableState<Boolean> $showWriting$delegate;
    final /* synthetic */ State<UserState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HelpScreenKt$HelpScreen$4$6$1(SnapshotStateList<Pair<Boolean, String>> snapshotStateList, State<UserState> state, MutableState<Boolean> mutableState, Continuation<? super HelpScreenKt$HelpScreen$4$6$1> continuation) {
        super(2, continuation);
        this.$chatMessages = snapshotStateList;
        this.$state$delegate = state;
        this.$showWriting$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HelpScreenKt$HelpScreen$4$6$1(this.$chatMessages, this.$state$delegate, this.$showWriting$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HelpScreenKt$HelpScreen$4$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserState HelpScreen$lambda$2;
        UserState HelpScreen$lambda$22;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HelpScreen$lambda$2 = HelpScreenKt.HelpScreen$lambda$2(this.$state$delegate);
            if (HelpScreen$lambda$2.getResponseChat() != null) {
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HelpScreenKt.HelpScreen$lambda$12(this.$showWriting$delegate, false);
        SnapshotStateList<Pair<Boolean, String>> snapshotStateList = this.$chatMessages;
        Boolean boxBoolean = Boxing.boxBoolean(false);
        HelpScreen$lambda$22 = HelpScreenKt.HelpScreen$lambda$2(this.$state$delegate);
        String responseChat = HelpScreen$lambda$22.getResponseChat();
        Intrinsics.checkNotNull(responseChat);
        snapshotStateList.add(TuplesKt.to(boxBoolean, responseChat));
        return Unit.INSTANCE;
    }
}
