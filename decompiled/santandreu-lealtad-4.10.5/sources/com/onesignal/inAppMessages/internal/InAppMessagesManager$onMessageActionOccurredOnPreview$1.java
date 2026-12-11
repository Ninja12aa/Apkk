package com.onesignal.inAppMessages.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InAppMessagesManager.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnPreview$1", f = "InAppMessagesManager.kt", i = {}, l = {803, 804}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class InAppMessagesManager$onMessageActionOccurredOnPreview$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ InAppMessageClickResult $action;
    final /* synthetic */ InAppMessage $message;
    int label;
    final /* synthetic */ InAppMessagesManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessagesManager$onMessageActionOccurredOnPreview$1(InAppMessageClickResult inAppMessageClickResult, InAppMessage inAppMessage, InAppMessagesManager inAppMessagesManager, Continuation<? super InAppMessagesManager$onMessageActionOccurredOnPreview$1> continuation) {
        super(1, continuation);
        this.$action = inAppMessageClickResult;
        this.$message = inAppMessage;
        this.this$0 = inAppMessagesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InAppMessagesManager$onMessageActionOccurredOnPreview$1(this.$action, this.$message, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InAppMessagesManager$onMessageActionOccurredOnPreview$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (r7 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r7 = r6.$action
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r6.$message
            boolean r1 = r1.takeActionAsUnique()
            r7.setFirstClick(r1)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r7 = r6.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r6.$message
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r4 = r6.$action
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r3
            java.lang.Object r7 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$firePublicClickHandler(r7, r1, r4, r5)
            if (r7 != r0) goto L3e
            goto L53
        L3e:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r7 = r6.this$0
            com.onesignal.inAppMessages.internal.InAppMessage r1 = r6.$message
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r3 = r6.$action
            java.util.List r3 = r3.getPrompts()
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r2
            java.lang.Object r7 = com.onesignal.inAppMessages.internal.InAppMessagesManager.access$beginProcessingPrompts(r7, r1, r3, r4)
            if (r7 != r0) goto L54
        L53:
            return r0
        L54:
            com.onesignal.inAppMessages.internal.InAppMessagesManager r7 = r6.this$0
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r0 = r6.$action
            com.onesignal.inAppMessages.internal.InAppMessagesManager.access$fireClickAction(r7, r0)
            com.onesignal.inAppMessages.internal.InAppMessagesManager r7 = r6.this$0
            com.onesignal.inAppMessages.internal.InAppMessageClickResult r0 = r6.$action
            com.onesignal.inAppMessages.internal.InAppMessagesManager.access$logInAppMessagePreviewActions(r7, r0)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.InAppMessagesManager$onMessageActionOccurredOnPreview$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
