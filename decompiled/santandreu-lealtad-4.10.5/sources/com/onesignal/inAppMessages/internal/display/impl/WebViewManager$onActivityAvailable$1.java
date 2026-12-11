package com.onesignal.inAppMessages.internal.display.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: WebViewManager.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager$onActivityAvailable$1", f = "WebViewManager.kt", i = {}, l = {339, 344, 348}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class WebViewManager$onActivityAvailable$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $lastActivityName;
    int label;
    final /* synthetic */ WebViewManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebViewManager$onActivityAvailable$1(String str, WebViewManager webViewManager, Continuation<? super WebViewManager$onActivityAvailable$1> continuation) {
        super(1, continuation);
        this.$lastActivityName = str;
        this.this$0 = webViewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebViewManager$onActivityAvailable$1(this.$lastActivityName, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((WebViewManager$onActivityAvailable$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r6 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (r6 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r6 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L73
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = r5.$lastActivityName
            if (r6 != 0) goto L34
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r6 = r5.this$0
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r4
            r2 = 0
            java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$showMessageView(r6, r2, r1)
            if (r6 != r0) goto L73
            goto L72
        L34:
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r1 = r5.this$0
            java.lang.String r1 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$getCurrentActivityName$p(r1)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 != 0) goto L65
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r6 = r5.this$0
            boolean r6 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$getClosing$p(r6)
            if (r6 != 0) goto L73
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r6 = r5.this$0
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView r6 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$getMessageView$p(r6)
            if (r6 == 0) goto L53
            r6.removeAllViews()
        L53:
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r6 = r5.this$0
            java.lang.Integer r1 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$getLastPageHeight$p(r6)
            r2 = r5
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r5.label = r3
            java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$showMessageView(r6, r1, r2)
            if (r6 != r0) goto L73
            goto L72
        L65:
            com.onesignal.inAppMessages.internal.display.impl.WebViewManager r6 = r5.this$0
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.WebViewManager.access$calculateHeightAndShowWebViewAfterNewActivity(r6, r1)
            if (r6 != r0) goto L73
        L72:
            return r0
        L73:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.WebViewManager$onActivityAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
