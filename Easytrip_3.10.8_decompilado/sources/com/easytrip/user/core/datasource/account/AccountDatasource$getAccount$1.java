package com.easytrip.user.core.datasource.account;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AccountDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.account.AccountDatasource", f = "AccountDatasource.kt", i = {}, l = {18, 24}, m = "getAccount", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AccountDatasource$getAccount$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccountDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountDatasource$getAccount$1(AccountDatasource accountDatasource, Continuation<? super AccountDatasource$getAccount$1> continuation) {
        super(continuation);
        this.this$0 = accountDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAccount(this);
    }
}
