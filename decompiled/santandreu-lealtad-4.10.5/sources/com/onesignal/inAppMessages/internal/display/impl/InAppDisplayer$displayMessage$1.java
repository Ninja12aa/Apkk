package com.onesignal.inAppMessages.internal.display.impl;

import androidx.core.text.HtmlCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InAppDisplayer.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", i = {0, 0}, l = {54, HtmlCompat.FROM_HTML_MODE_COMPACT}, m = "displayMessage", n = {"this", "message"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class InAppDisplayer$displayMessage$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InAppDisplayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppDisplayer$displayMessage$1(InAppDisplayer inAppDisplayer, Continuation<? super InAppDisplayer$displayMessage$1> continuation) {
        super(continuation);
        this.this$0 = inAppDisplayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.displayMessage(null, this);
    }
}
