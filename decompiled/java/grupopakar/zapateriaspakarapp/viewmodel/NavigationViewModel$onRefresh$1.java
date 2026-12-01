package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: NavigationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel$onRefresh$1", f = "NavigationViewModel.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class NavigationViewModel$onRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $action;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationViewModel$onRefresh$1(NavigationViewModel navigationViewModel, Function0<Unit> function0, Continuation<? super NavigationViewModel$onRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = navigationViewModel;
        this.$action = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigationViewModel$onRefresh$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NavigationViewModel$onRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        AppUiState copy;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        AppUiState copy2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiState;
            do {
                value = mutableStateFlow.getValue();
                copy = r5.copy((r36 & 1) != 0 ? r5.idUser : null, (r36 & 2) != 0 ? r5.nombreUser : null, (r36 & 4) != 0 ? r5.progressBar : false, (r36 & 8) != 0 ? r5.labelProgressBar : null, (r36 & 16) != 0 ? r5.isInitialized : false, (r36 & 32) != 0 ? r5.showBottomDialog : false, (r36 & 64) != 0 ? r5.contentBottomDialog : null, (r36 & 128) != 0 ? r5.showDialog : false, (r36 & 256) != 0 ? r5.title : null, (r36 & 512) != 0 ? r5.showProgressBarDialog : false, (r36 & 1024) != 0 ? r5.dismissOnBackPress : false, (r36 & 2048) != 0 ? r5.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r5.onAccept : null, (r36 & 8192) != 0 ? r5.onDismiss : null, (r36 & 16384) != 0 ? r5.content : null, (r36 & 32768) != 0 ? r5.isRefreshing : true, (r36 & 65536) != 0 ? r5.onRefreshAction : null, (r36 & 131072) != 0 ? ((AppUiState) value).showPermissionApp : false);
            } while (!mutableStateFlow.compareAndSet(value, copy));
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$action.invoke();
        mutableStateFlow2 = this.this$0._uiState;
        do {
            value2 = mutableStateFlow2.getValue();
            copy2 = r5.copy((r36 & 1) != 0 ? r5.idUser : null, (r36 & 2) != 0 ? r5.nombreUser : null, (r36 & 4) != 0 ? r5.progressBar : false, (r36 & 8) != 0 ? r5.labelProgressBar : null, (r36 & 16) != 0 ? r5.isInitialized : false, (r36 & 32) != 0 ? r5.showBottomDialog : false, (r36 & 64) != 0 ? r5.contentBottomDialog : null, (r36 & 128) != 0 ? r5.showDialog : false, (r36 & 256) != 0 ? r5.title : null, (r36 & 512) != 0 ? r5.showProgressBarDialog : false, (r36 & 1024) != 0 ? r5.dismissOnBackPress : false, (r36 & 2048) != 0 ? r5.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r5.onAccept : null, (r36 & 8192) != 0 ? r5.onDismiss : null, (r36 & 16384) != 0 ? r5.content : null, (r36 & 32768) != 0 ? r5.isRefreshing : false, (r36 & 65536) != 0 ? r5.onRefreshAction : null, (r36 & 131072) != 0 ? ((AppUiState) value2).showPermissionApp : false);
        } while (!mutableStateFlow2.compareAndSet(value2, copy2));
        return Unit.INSTANCE;
    }
}
