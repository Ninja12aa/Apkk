package com.onesignal;

import androidx.media3.extractor.ts.TsExtractor;
import com.onesignal.common.AndroidUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: NotificationOpenedActivityHMS.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.NotificationOpenedActivityHMS$processIntent$1", f = "NotificationOpenedActivityHMS.kt", i = {}, l = {84, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class NotificationOpenedActivityHMS$processIntent$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotificationOpenedActivityHMS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationOpenedActivityHMS$processIntent$1(NotificationOpenedActivityHMS notificationOpenedActivityHMS, Continuation<? super NotificationOpenedActivityHMS$processIntent$1> continuation) {
        super(1, continuation);
        this.this$0 = notificationOpenedActivityHMS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NotificationOpenedActivityHMS$processIntent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((NotificationOpenedActivityHMS$processIntent$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r6.handleHMSNotificationOpenIntent(r1, r1.getIntent(), r5) == r0) goto L25;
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
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L1e
            goto L72
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L1e
            goto L3a
        L1e:
            r6 = move-exception
            goto L7f
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            com.onesignal.NotificationOpenedActivityHMS r6 = r5.this$0     // Catch: java.lang.Throwable -> L1e
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L1e
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)     // Catch: java.lang.Throwable -> L1e
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L1e
            r5.label = r3     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = com.onesignal.OneSignal.initWithContext(r6, r1)     // Catch: java.lang.Throwable -> L1e
            if (r6 != r0) goto L3a
            goto L71
        L3a:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L1e
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L1e
            if (r6 != 0) goto L4f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            com.onesignal.NotificationOpenedActivityHMS r0 = r5.this$0
            com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0 r1 = new com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0
            r1.<init>()
            r0.runOnUiThread(r1)
            return r6
        L4f:
            com.onesignal.OneSignal r6 = com.onesignal.OneSignal.INSTANCE     // Catch: java.lang.Throwable -> L1e
            com.onesignal.common.services.IServiceProvider r6 = r6.getServices()     // Catch: java.lang.Throwable -> L1e
            java.lang.Class<com.onesignal.notifications.internal.open.INotificationOpenedProcessorHMS> r1 = com.onesignal.notifications.internal.open.INotificationOpenedProcessorHMS.class
            java.lang.Object r6 = r6.getService(r1)     // Catch: java.lang.Throwable -> L1e
            com.onesignal.notifications.internal.open.INotificationOpenedProcessorHMS r6 = (com.onesignal.notifications.internal.open.INotificationOpenedProcessorHMS) r6     // Catch: java.lang.Throwable -> L1e
            com.onesignal.NotificationOpenedActivityHMS r1 = r5.this$0     // Catch: java.lang.Throwable -> L1e
            r3 = r1
            android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Throwable -> L1e
            android.content.Intent r1 = r1.getIntent()     // Catch: java.lang.Throwable -> L1e
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L1e
            r5.label = r2     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = r6.handleHMSNotificationOpenIntent(r3, r1, r4)     // Catch: java.lang.Throwable -> L1e
            if (r6 != r0) goto L72
        L71:
            return r0
        L72:
            com.onesignal.NotificationOpenedActivityHMS r6 = r5.this$0
            com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0 r0 = new com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0
            r0.<init>()
            r6.runOnUiThread(r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L7f:
            com.onesignal.NotificationOpenedActivityHMS r0 = r5.this$0
            com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0 r1 = new com.onesignal.NotificationOpenedActivityHMS$processIntent$1$$ExternalSyntheticLambda0
            r1.<init>()
            r0.runOnUiThread(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.NotificationOpenedActivityHMS$processIntent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(NotificationOpenedActivityHMS notificationOpenedActivityHMS) {
        AndroidUtils.INSTANCE.finishSafely(notificationOpenedActivityHMS);
    }
}
