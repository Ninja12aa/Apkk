package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UserViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel", f = "UserViewModel.kt", i = {0}, l = {571}, m = "clearMessageToast", n = {"time"}, s = {"J$0"})
/* loaded from: classes3.dex */
final class UserViewModel$clearMessageToast$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$clearMessageToast$1(UserViewModel userViewModel, Continuation<? super UserViewModel$clearMessageToast$1> continuation) {
        super(continuation);
        this.this$0 = userViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearMessageToast(0L, this);
    }
}
