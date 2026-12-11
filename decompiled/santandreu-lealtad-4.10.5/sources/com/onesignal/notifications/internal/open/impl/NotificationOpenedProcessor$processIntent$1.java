package com.onesignal.notifications.internal.open.impl;

import androidx.media3.extractor.ts.TsExtractor;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: NotificationOpenedProcessor.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {107, 113, 119, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m = "processIntent", n = {"this", "context", SDKConstants.PARAM_INTENT, "summaryGroup", "dismissed", "this", "context", SDKConstants.PARAM_INTENT, "summaryGroup", "intentExtras", "dismissed", "this", "context", SDKConstants.PARAM_INTENT, "intentExtras", "dismissed"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"})
/* loaded from: classes4.dex */
final class NotificationOpenedProcessor$processIntent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NotificationOpenedProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationOpenedProcessor$processIntent$1(NotificationOpenedProcessor notificationOpenedProcessor, Continuation<? super NotificationOpenedProcessor$processIntent$1> continuation) {
        super(continuation);
        this.this$0 = notificationOpenedProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object processIntent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        processIntent = this.this$0.processIntent(null, null, this);
        return processIntent;
    }
}
