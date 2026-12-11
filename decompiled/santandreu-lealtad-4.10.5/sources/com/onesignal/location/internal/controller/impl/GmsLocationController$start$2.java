package com.onesignal.location.internal.controller.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GmsLocationController.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.location.internal.controller.impl.GmsLocationController$start$2", f = "GmsLocationController.kt", i = {0, 1}, l = {261, 64}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
final class GmsLocationController$start$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<GmsLocationController> $self;
    final /* synthetic */ Ref.BooleanRef $wasSuccessful;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ GmsLocationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GmsLocationController$start$2(GmsLocationController gmsLocationController, Ref.BooleanRef booleanRef, Ref.ObjectRef<GmsLocationController> objectRef, Continuation<? super GmsLocationController$start$2> continuation) {
        super(2, continuation);
        this.this$0 = gmsLocationController;
        this.$wasSuccessful = booleanRef;
        this.$self = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GmsLocationController$start$2(this.this$0, this.$wasSuccessful, this.$self, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GmsLocationController$start$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.withTimeout(r7, r3, r10) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0058, code lost:
    
        if (r11.lock(null, r10) == r0) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L38
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L18 kotlinx.coroutines.TimeoutCancellationException -> Lac
            goto Lb1
        L18:
            r11 = move-exception
            goto Lbd
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L23:
            java.lang.Object r1 = r10.L$3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r5 = r10.L$2
            kotlin.jvm.internal.Ref$BooleanRef r5 = (kotlin.jvm.internal.Ref.BooleanRef) r5
            java.lang.Object r6 = r10.L$1
            com.onesignal.location.internal.controller.impl.GmsLocationController r6 = (com.onesignal.location.internal.controller.impl.GmsLocationController) r6
            java.lang.Object r7 = r10.L$0
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r7
            goto L5b
        L38:
            kotlin.ResultKt.throwOnFailure(r11)
            com.onesignal.location.internal.controller.impl.GmsLocationController r11 = r10.this$0
            kotlinx.coroutines.sync.Mutex r11 = com.onesignal.location.internal.controller.impl.GmsLocationController.access$getStartStopMutex$p(r11)
            com.onesignal.location.internal.controller.impl.GmsLocationController r6 = r10.this$0
            kotlin.jvm.internal.Ref$BooleanRef r5 = r10.$wasSuccessful
            kotlin.jvm.internal.Ref$ObjectRef<com.onesignal.location.internal.controller.impl.GmsLocationController> r1 = r10.$self
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r10.L$0 = r11
            r10.L$1 = r6
            r10.L$2 = r5
            r10.L$3 = r1
            r10.label = r3
            java.lang.Object r7 = r11.lock(r4, r7)
            if (r7 != r0) goto L5b
            goto Laa
        L5b:
            com.onesignal.location.internal.controller.impl.GoogleApiClientCompatProxy r7 = com.onesignal.location.internal.controller.impl.GmsLocationController.access$getGoogleApiClient$p(r6)     // Catch: java.lang.Throwable -> Lb9
            if (r7 == 0) goto L8c
            android.location.Location r0 = com.onesignal.location.internal.controller.impl.GmsLocationController.access$getLastLocation$p(r6)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto L76
            com.onesignal.common.events.EventProducer r0 = com.onesignal.location.internal.controller.impl.GmsLocationController.access$getEvent$p(r6)     // Catch: java.lang.Throwable -> Lb9
            com.onesignal.location.internal.controller.impl.GmsLocationController$start$2$1$1 r1 = new com.onesignal.location.internal.controller.impl.GmsLocationController$start$2$1$1     // Catch: java.lang.Throwable -> Lb9
            r1.<init>()     // Catch: java.lang.Throwable -> Lb9
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1     // Catch: java.lang.Throwable -> Lb9
            r0.fire(r1)     // Catch: java.lang.Throwable -> Lb9
            goto L7f
        L76:
            android.location.Location r0 = r6.getLastLocation()     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto L7f
            com.onesignal.location.internal.controller.impl.GmsLocationController.access$setLocationAndFire(r6, r0)     // Catch: java.lang.Throwable -> Lb9
        L7f:
            com.onesignal.location.internal.controller.impl.GmsLocationController$LocationUpdateListener r0 = com.onesignal.location.internal.controller.impl.GmsLocationController.access$getLocationUpdateListener$p(r6)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto L88
            r0.refreshRequest$com_onesignal_location(r3)     // Catch: java.lang.Throwable -> Lb9
        L88:
            r5.element = r3     // Catch: java.lang.Throwable -> Lb9
        L8a:
            r0 = r11
            goto Lb1
        L8c:
            com.onesignal.location.internal.controller.impl.GmsLocationController$Companion r3 = com.onesignal.location.internal.controller.impl.GmsLocationController.INSTANCE     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            int r3 = r3.getAPI_FALLBACK_TIME()     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            long r7 = (long) r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            com.onesignal.location.internal.controller.impl.GmsLocationController$start$2$1$2 r3 = new com.onesignal.location.internal.controller.impl.GmsLocationController$start$2$1$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r3.<init>(r1, r6, r5, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r10.L$0 = r11     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r10.L$1 = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r10.L$2 = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r10.L$3 = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            r10.label = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeout(r7, r3, r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> Lab java.lang.Throwable -> Lb9
            if (r1 != r0) goto L8a
        Laa:
            return r0
        Lab:
            r0 = r11
        Lac:
            java.lang.String r11 = "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions."
            com.onesignal.debug.internal.logging.Logging.warn$default(r11, r4, r2, r4)     // Catch: java.lang.Throwable -> L18
        Lb1:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            r0.unlock(r4)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Lb9:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
        Lbd:
            r0.unlock(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.location.internal.controller.impl.GmsLocationController$start$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
