package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.onesignal.notifications.internal.open.INotificationOpenedProcessor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NotificationDismissReceiver.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1", f = "NotificationDismissReceiver.kt", i = {}, l = {50, 59}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class NotificationDismissReceiver$onReceive$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationDismissReceiver$onReceive$1(Context context, BroadcastReceiver.PendingResult pendingResult, Intent intent, Continuation<? super NotificationDismissReceiver$onReceive$1> continuation) {
        super(1, continuation);
        this.$context = context;
        this.$pendingResult = pendingResult;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NotificationDismissReceiver$onReceive$1(this.$context, this.$pendingResult, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((NotificationDismissReceiver$onReceive$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1.AnonymousClass1(r8, r7.$context, r7.$intent, null), r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0035, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7b
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L38
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            android.content.Context r8 = r7.$context
            android.content.Context r8 = r8.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            java.lang.Object r8 = com.onesignal.OneSignal.initWithContext(r8, r1)
            if (r8 != r0) goto L38
            goto L7a
        L38:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r1 = 0
            if (r8 != 0) goto L50
            java.lang.String r8 = "NotificationOpenedReceiver skipped due to failed OneSignal init"
            com.onesignal.debug.internal.logging.Logging.warn$default(r8, r1, r3, r1)
            android.content.BroadcastReceiver$PendingResult r8 = r7.$pendingResult
            if (r8 == 0) goto L4d
            r8.finish()
        L4d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L50:
            com.onesignal.OneSignal r8 = com.onesignal.OneSignal.INSTANCE
            com.onesignal.common.services.IServiceProvider r8 = r8.getServices()
            java.lang.Class<com.onesignal.notifications.internal.open.INotificationOpenedProcessor> r2 = com.onesignal.notifications.internal.open.INotificationOpenedProcessor.class
            java.lang.Object r8 = r8.getService(r2)
            com.onesignal.notifications.internal.open.INotificationOpenedProcessor r8 = (com.onesignal.notifications.internal.open.INotificationOpenedProcessor) r8
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1$1 r4 = new com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1$1
            android.content.Context r5 = r7.$context
            android.content.Intent r6 = r7.$intent
            r4.<init>(r8, r5, r6, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r8)
            if (r8 != r0) goto L7b
        L7a:
            return r0
        L7b:
            android.content.BroadcastReceiver$PendingResult r8 = r7.$pendingResult
            if (r8 == 0) goto L82
            r8.finish()
        L82:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: NotificationDismissReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1$1", f = "NotificationDismissReceiver.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.onesignal.notifications.receivers.NotificationDismissReceiver$onReceive$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ INotificationOpenedProcessor $notificationOpenedProcessor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(INotificationOpenedProcessor iNotificationOpenedProcessor, Context context, Intent intent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$notificationOpenedProcessor = iNotificationOpenedProcessor;
            this.$context = context;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$notificationOpenedProcessor, this.$context, this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$notificationOpenedProcessor.processFromContext(this.$context, this.$intent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
