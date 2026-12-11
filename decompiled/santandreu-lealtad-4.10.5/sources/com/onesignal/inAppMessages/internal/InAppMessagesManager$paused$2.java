package com.onesignal.inAppMessages.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InAppMessagesManager.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$2", f = "InAppMessagesManager.kt", i = {0}, l = {1119, 206, 207}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class InAppMessagesManager$paused$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InAppMessagesManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessagesManager$paused$2(InAppMessagesManager inAppMessagesManager, Continuation<? super InAppMessagesManager$paused$2> continuation) {
        super(1, continuation);
        this.this$0 = inAppMessagesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InAppMessagesManager$paused$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InAppMessagesManager$paused$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0078, code lost:
    
        if (r8 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7b
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L22:
            java.lang.Object r1 = r7.L$1
            com.onesignal.inAppMessages.internal.InAppMessagesManager r1 = (com.onesignal.inAppMessages.internal.InAppMessagesManager) r1
            java.lang.Object r4 = r7.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L2e:
            kotlin.ResultKt.throwOnFailure(r8)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r8 = r7.this$0
            kotlinx.coroutines.sync.Mutex r8 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$getMessageDisplayQueueMutex$p(r8)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r1 = r7.this$0
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r4 = r8.lock(r5, r6)
            if (r4 != r0) goto L49
            goto L7a
        L49:
            r4 = r8
        L4a:
            java.util.List r8 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$getMessageDisplayQueue$p(r1)     // Catch: java.lang.Throwable -> L7e
            com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$2$1$1 r6 = new com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$2$1$1     // Catch: java.lang.Throwable -> L7e
            r6.<init>()     // Catch: java.lang.Throwable -> L7e
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6     // Catch: java.lang.Throwable -> L7e
            kotlin.collections.CollectionsKt.removeAll(r8, r6)     // Catch: java.lang.Throwable -> L7e
            r4.unlock(r5)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r8 = r7.this$0
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.L$0 = r5
            r7.L$1 = r5
            r7.label = r3
            java.lang.Object r8 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$evaluateInAppMessages(r8, r1)
            if (r8 != r0) goto L6d
            goto L7a
        L6d:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r8 = r7.this$0
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            java.lang.Object r8 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$attemptToShowInAppMessage(r8, r1)
            if (r8 != r0) goto L7b
        L7a:
            return r0
        L7b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L7e:
            r8 = move-exception
            r4.unlock(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.InAppMessagesManager$paused$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
