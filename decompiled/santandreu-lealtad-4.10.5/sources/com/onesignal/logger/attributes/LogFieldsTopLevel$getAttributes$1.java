package com.onesignal.logger.attributes;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogFields.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.attributes.LogFieldsTopLevel", f = "LogFields.kt", i = {0}, l = {87}, m = "getAttributes", n = {"this"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class LogFieldsTopLevel$getAttributes$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogFieldsTopLevel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogFieldsTopLevel$getAttributes$1(LogFieldsTopLevel logFieldsTopLevel, Continuation<? super LogFieldsTopLevel$getAttributes$1> continuation) {
        super(continuation);
        this.this$0 = logFieldsTopLevel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAttributes(this);
    }
}
