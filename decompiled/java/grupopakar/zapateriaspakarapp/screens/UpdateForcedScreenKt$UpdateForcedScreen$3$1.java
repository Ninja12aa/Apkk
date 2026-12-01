package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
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

/* compiled from: UpdateForcedScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.UpdateForcedScreenKt$UpdateForcedScreen$3$1", f = "UpdateForcedScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UpdateForcedScreenKt$UpdateForcedScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $navHome;
    final /* synthetic */ State<LisProductState> $state$delegate;
    final /* synthetic */ MutableState<String> $url$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateForcedScreenKt$UpdateForcedScreen$3$1(Function0<Unit> function0, State<LisProductState> state, MutableState<String> mutableState, Continuation<? super UpdateForcedScreenKt$UpdateForcedScreen$3$1> continuation) {
        super(2, continuation);
        this.$navHome = function0;
        this.$state$delegate = state;
        this.$url$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateForcedScreenKt$UpdateForcedScreen$3$1(this.$navHome, this.$state$delegate, this.$url$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateForcedScreenKt$UpdateForcedScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState UpdateForcedScreen$lambda$3;
        LisProductState UpdateForcedScreen$lambda$32;
        LisProductState UpdateForcedScreen$lambda$33;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UpdateForcedScreen$lambda$3 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$3(this.$state$delegate);
            if (UpdateForcedScreen$lambda$3.getVersionApp() != null) {
                UpdateForcedScreen$lambda$32 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$3(this.$state$delegate);
                VersionDTO versionApp = UpdateForcedScreen$lambda$32.getVersionApp();
                Intrinsics.checkNotNull(versionApp);
                if (versionApp.getUpdate()) {
                    MutableState<String> mutableState = this.$url$delegate;
                    UpdateForcedScreen$lambda$33 = UpdateForcedScreenKt.UpdateForcedScreen$lambda$3(this.$state$delegate);
                    VersionDTO versionApp2 = UpdateForcedScreen$lambda$33.getVersionApp();
                    Intrinsics.checkNotNull(versionApp2);
                    String url = versionApp2.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    mutableState.setValue(url);
                } else {
                    this.$navHome.invoke();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
