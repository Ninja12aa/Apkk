package com.onesignal.notifications.activities;

import com.facebook.soloader.Elf64;
import com.onesignal.common.AndroidUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: NotificationOpenedActivityBase.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1", f = "NotificationOpenedActivityBase.kt", i = {}, l = {Elf64.Ehdr.E_SHSTRNDX, 67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class NotificationOpenedActivityBase$processIntent$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotificationOpenedActivityBase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationOpenedActivityBase$processIntent$1(NotificationOpenedActivityBase notificationOpenedActivityBase, Continuation<? super NotificationOpenedActivityBase$processIntent$1> continuation) {
        super(1, continuation);
        this.this$0 = notificationOpenedActivityBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NotificationOpenedActivityBase$processIntent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((NotificationOpenedActivityBase$processIntent$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        if (r6.processFromContext(r3, r1, r5) == r0) goto L25;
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
            goto L77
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
            goto L84
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r6 = r5.this$0     // Catch: java.lang.Throwable -> L1e
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L1e
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)     // Catch: java.lang.Throwable -> L1e
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L1e
            r5.label = r3     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = com.onesignal.OneSignal.initWithContext(r6, r1)     // Catch: java.lang.Throwable -> L1e
            if (r6 != r0) goto L3a
            goto L76
        L3a:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L1e
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L1e
            if (r6 != 0) goto L4f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r0 = r5.this$0
            com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0 r1 = new com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0
            r1.<init>()
            r0.runOnUiThread(r1)
            return r6
        L4f:
            com.onesignal.OneSignal r6 = com.onesignal.OneSignal.INSTANCE     // Catch: java.lang.Throwable -> L1e
            com.onesignal.common.services.IServiceProvider r6 = r6.getServices()     // Catch: java.lang.Throwable -> L1e
            java.lang.Class<com.onesignal.notifications.internal.open.INotificationOpenedProcessor> r1 = com.onesignal.notifications.internal.open.INotificationOpenedProcessor.class
            java.lang.Object r6 = r6.getService(r1)     // Catch: java.lang.Throwable -> L1e
            com.onesignal.notifications.internal.open.INotificationOpenedProcessor r6 = (com.onesignal.notifications.internal.open.INotificationOpenedProcessor) r6     // Catch: java.lang.Throwable -> L1e
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r1 = r5.this$0     // Catch: java.lang.Throwable -> L1e
            r3 = r1
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L1e
            android.content.Intent r1 = r1.getIntent()     // Catch: java.lang.Throwable -> L1e
            java.lang.String r4 = "getIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)     // Catch: java.lang.Throwable -> L1e
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L1e
            r5.label = r2     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = r6.processFromContext(r3, r1, r4)     // Catch: java.lang.Throwable -> L1e
            if (r6 != r0) goto L77
        L76:
            return r0
        L77:
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r6 = r5.this$0
            com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0 r0 = new com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0
            r0.<init>()
            r6.runOnUiThread(r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L84:
            com.onesignal.notifications.activities.NotificationOpenedActivityBase r0 = r5.this$0
            com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0 r1 = new com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1$$ExternalSyntheticLambda0
            r1.<init>()
            r0.runOnUiThread(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(NotificationOpenedActivityBase notificationOpenedActivityBase) {
        AndroidUtils.INSTANCE.finishSafely(notificationOpenedActivityBase);
    }
}
