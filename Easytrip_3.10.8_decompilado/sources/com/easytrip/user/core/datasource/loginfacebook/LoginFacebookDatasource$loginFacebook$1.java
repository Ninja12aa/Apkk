package com.easytrip.user.core.datasource.loginfacebook;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginFacebookDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.loginfacebook.LoginFacebookDatasource", f = "LoginFacebookDatasource.kt", i = {0}, l = {17, 23}, m = "loginFacebook", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class LoginFacebookDatasource$loginFacebook$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginFacebookDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFacebookDatasource$loginFacebook$1(LoginFacebookDatasource loginFacebookDatasource, Continuation<? super LoginFacebookDatasource$loginFacebook$1> continuation) {
        super(continuation);
        this.this$0 = loginFacebookDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loginFacebook(null, this);
    }
}
