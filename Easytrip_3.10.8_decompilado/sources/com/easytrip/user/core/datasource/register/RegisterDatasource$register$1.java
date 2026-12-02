package com.easytrip.user.core.datasource.register;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegisterDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.register.RegisterDatasource", f = "RegisterDatasource.kt", i = {0}, l = {17, 23}, m = "register", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class RegisterDatasource$register$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RegisterDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterDatasource$register$1(RegisterDatasource registerDatasource, Continuation<? super RegisterDatasource$register$1> continuation) {
        super(continuation);
        this.this$0 = registerDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.register(null, this);
    }
}
