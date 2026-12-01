package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LoginViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.LoginViewModel", f = "LoginViewModel.kt", i = {}, l = {97}, m = "clearMessageToast", n = {}, s = {})
/* loaded from: classes3.dex */
final class LoginViewModel$clearMessageToast$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$clearMessageToast$1(LoginViewModel loginViewModel, Continuation<? super LoginViewModel$clearMessageToast$1> continuation) {
        super(continuation);
        this.this$0 = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object clearMessageToast;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        clearMessageToast = this.this$0.clearMessageToast(this);
        return clearMessageToast;
    }
}
