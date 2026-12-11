package com.onesignal.user.internal.operations.impl.executors;

import androidx.media3.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LoginUserOperationExecutor.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.LoginUserOperationExecutor", f = "LoginUserOperationExecutor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {PsExtractor.PRIVATE_STREAM_1, 247}, m = "createUser", n = {"this", "createUserOperation", "identities", "subscriptionList", "createUserOperation", "identities", "idTranslations", "backendOneSignalId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes4.dex */
final class LoginUserOperationExecutor$createUser$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginUserOperationExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginUserOperationExecutor$createUser$1(LoginUserOperationExecutor loginUserOperationExecutor, Continuation<? super LoginUserOperationExecutor$createUser$1> continuation) {
        super(continuation);
        this.this$0 = loginUserOperationExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createUser;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createUser = this.this$0.createUser(null, null, this);
        return createUser;
    }
}
