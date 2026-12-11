package com.onesignal.inAppMessages.internal.display.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InAppMessageView.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView$finishAfterDelay$2", f = "InAppMessageView.kt", i = {}, l = {477, 479}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class InAppMessageView$finishAfterDelay$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InAppMessageView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessageView$finishAfterDelay$2(InAppMessageView inAppMessageView, Continuation<? super InAppMessageView$finishAfterDelay$2> continuation) {
        super(2, continuation);
        this.this$0 = inAppMessageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InAppMessageView$finishAfterDelay$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InAppMessageView$finishAfterDelay$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(600, r5) == r0) goto L19;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r3
            r3 = 600(0x258, double:2.964E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L2f
            goto L55
        L2f:
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView r6 = r5.this$0
            boolean r6 = com.onesignal.inAppMessages.internal.display.impl.InAppMessageView.access$getHasBackground$p(r6)
            if (r6 == 0) goto L56
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView r6 = r5.this$0
            android.widget.RelativeLayout r6 = com.onesignal.inAppMessages.internal.display.impl.InAppMessageView.access$getParentRelativeLayout$p(r6)
            if (r6 == 0) goto L56
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView r6 = r5.this$0
            android.widget.RelativeLayout r1 = com.onesignal.inAppMessages.internal.display.impl.InAppMessageView.access$getParentRelativeLayout$p(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.view.View r1 = (android.view.View) r1
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.InAppMessageView.access$animateAndDismissLayout(r6, r1, r3)
            if (r6 != r0) goto L5b
        L55:
            return r0
        L56:
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView r6 = r5.this$0
            com.onesignal.inAppMessages.internal.display.impl.InAppMessageView.access$cleanupViewsAfterDismiss(r6)
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.InAppMessageView$finishAfterDelay$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
