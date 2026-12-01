package com.grupopakar.zapateriaspakarapp.screens;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.grupopakar.zapateriaspakarapp.utils.Util;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: HelpScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.HelpScreenKt$HelpScreen$4$5$1", f = "HelpScreen.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class HelpScreenKt$HelpScreen$4$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnapshotStateList<Pair<Boolean, String>> $chatMessages;
    final /* synthetic */ MutableState<Integer> $numeroPregunta$delegate;
    final /* synthetic */ MutableState<Boolean> $showWriting$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HelpScreenKt$HelpScreen$4$5$1(SnapshotStateList<Pair<Boolean, String>> snapshotStateList, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, Continuation<? super HelpScreenKt$HelpScreen$4$5$1> continuation) {
        super(2, continuation);
        this.$chatMessages = snapshotStateList;
        this.$numeroPregunta$delegate = mutableState;
        this.$showWriting$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HelpScreenKt$HelpScreen$4$5$1(this.$chatMessages, this.$numeroPregunta$delegate, this.$showWriting$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HelpScreenKt$HelpScreen$4$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int HelpScreen$lambda$8;
        int HelpScreen$lambda$82;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HelpScreen$lambda$8 = HelpScreenKt.HelpScreen$lambda$8(this.$numeroPregunta$delegate);
            if (1 <= HelpScreen$lambda$8 && HelpScreen$lambda$8 < 10) {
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
        Util util = Util.INSTANCE;
        HelpScreen$lambda$82 = HelpScreenKt.HelpScreen$lambda$8(this.$numeroPregunta$delegate);
        this.$chatMessages.add(TuplesKt.to(Boxing.boxBoolean(false), util.getRespuestaChat(HelpScreen$lambda$82)));
        HelpScreenKt.HelpScreen$lambda$9(this.$numeroPregunta$delegate, 0);
        return Unit.INSTANCE;
    }
}
