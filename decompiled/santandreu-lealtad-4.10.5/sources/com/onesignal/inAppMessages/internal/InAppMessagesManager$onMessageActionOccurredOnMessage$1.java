package com.onesignal.inAppMessages.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InAppMessagesManager.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnMessage$1", f = "InAppMessagesManager.kt", i = {}, l = {816, 817, 819, 821}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class InAppMessagesManager$onMessageActionOccurredOnMessage$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ InAppMessageClickResult $action;
    final /* synthetic */ InAppMessage $message;
    int label;
    final /* synthetic */ InAppMessagesManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessagesManager$onMessageActionOccurredOnMessage$1(InAppMessageClickResult inAppMessageClickResult, InAppMessage inAppMessage, InAppMessagesManager inAppMessagesManager, Continuation<? super InAppMessagesManager$onMessageActionOccurredOnMessage$1> continuation) {
        super(1, continuation);
        this.$action = inAppMessageClickResult;
        this.$message = inAppMessage;
        this.this$0 = inAppMessagesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InAppMessagesManager$onMessageActionOccurredOnMessage$1(this.$action, this.$message, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InAppMessagesManager$onMessageActionOccurredOnMessage$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009a, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        if (r9 == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9d
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4d
        L2d:
            kotlin.ResultKt.throwOnFailure(r9)
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r9 = r8.$action
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r8.$message
            boolean r1 = r1.takeActionAsUnique()
            r9.setFirstClick(r1)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r8.$message
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r6 = r8.$action
            r7 = r8
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r8.label = r5
            java.lang.Object r9 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$firePublicClickHandler(r9, r1, r6, r7)
            if (r9 != r0) goto L4d
            goto L9c
        L4d:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r8.$message
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r5 = r8.$action
            java.util.List r5 = r5.getPrompts()
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.label = r4
            java.lang.Object r9 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$beginProcessingPrompts(r9, r1, r5, r6)
            if (r9 != r0) goto L63
            goto L9c
        L63:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r1 = r8.$action
            com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fireClickAction(r9, r1)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r8.$message
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r4 = r8.$action
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.label = r3
            java.lang.Object r9 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fireRESTCallForClick(r9, r1, r4, r5)
            if (r9 != r0) goto L7c
            goto L9c
        L7c:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r1 = r8.$action
            com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fireTagCallForClick(r9, r1)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r9 = r8.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r8.$message
            java.lang.String r1 = r1.getMessageId()
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r3 = r8.$action
            java.util.List r3 = r3.getOutcomes()
            r4 = r8
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r8.label = r2
            java.lang.Object r9 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fireOutcomesForClick(r9, r1, r3, r4)
            if (r9 != r0) goto L9d
        L9c:
            return r0
        L9d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnMessage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
