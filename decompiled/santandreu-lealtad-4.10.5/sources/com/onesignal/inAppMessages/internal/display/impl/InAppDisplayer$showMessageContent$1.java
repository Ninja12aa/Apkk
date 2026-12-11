package com.onesignal.inAppMessages.internal.display.impl;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InAppDisplayer.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", i = {0, 0, 0, 0, 2, 2, 2}, l = {111, 113, 117, 118}, m = "showMessageContent", n = {"this", "message", "content", "currentActivity", "this", "message", "content"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
final class InAppDisplayer$showMessageContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InAppDisplayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppDisplayer$showMessageContent$1(InAppDisplayer inAppDisplayer, Continuation<? super InAppDisplayer$showMessageContent$1> continuation) {
        super(continuation);
        this.this$0 = inAppDisplayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object showMessageContent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        showMessageContent = this.this$0.showMessageContent(null, null, this);
        return showMessageContent;
    }
}
