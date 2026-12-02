package com.easytrip.user.core.datasource.logout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LogoutDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.logout.LogoutDatasource", f = "LogoutDatasource.kt", i = {}, l = {18, 24}, m = "logout", n = {}, s = {})
/* loaded from: classes3.dex */
public final class LogoutDatasource$logout$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogoutDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutDatasource$logout$1(LogoutDatasource logoutDatasource, Continuation<? super LogoutDatasource$logout$1> continuation) {
        super(continuation);
        this.this$0 = logoutDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.logout(this);
    }
}
