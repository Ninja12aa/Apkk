package com.easytrip.user.core.datasource.login;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.login.LoginDatasource", f = "LoginDatasource.kt", i = {0}, l = {17, 23}, m = FirebaseAnalytics.Event.LOGIN, n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class LoginDatasource$login$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginDatasource$login$1(LoginDatasource loginDatasource, Continuation<? super LoginDatasource$login$1> continuation) {
        super(continuation);
        this.this$0 = loginDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.login(null, this);
    }
}
