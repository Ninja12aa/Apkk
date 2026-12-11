package com.onesignal.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneSignalImp.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.internal.OneSignalImp$loginSuspend$2", f = "OneSignalImp.kt", i = {}, l = {800, 803}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class OneSignalImp$loginSuspend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $externalId;
    final /* synthetic */ String $jwtBearerToken;
    int label;
    final /* synthetic */ OneSignalImp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneSignalImp$loginSuspend$2(String str, String str2, OneSignalImp oneSignalImp, Continuation<? super OneSignalImp$loginSuspend$2> continuation) {
        super(2, continuation);
        this.$externalId = str;
        this.$jwtBearerToken = str2;
        this.this$0 = oneSignalImp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneSignalImp$loginSuspend$2(this.$externalId, this.$jwtBearerToken, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OneSignalImp$loginSuspend$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0086, code lost:
    
        if (r1.enqueueLogin$com_onesignal_core(r7, r6) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r7 == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L89
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.debug.LogLevel r7 = com.onesignal.debug.LogLevel.DEBUG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "login(externalId: "
            r1.<init>(r4)
            java.lang.String r4 = r6.$externalId
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r4 = ", jwtBearerToken: ..."
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r4 = r6.$jwtBearerToken
            if (r4 == 0) goto L42
            r5 = 8
            java.lang.String r4 = kotlin.text.StringsKt.takeLast(r4, r5)
            goto L43
        L42:
            r4 = 0
        L43:
            java.lang.StringBuilder r1 = r1.append(r4)
            r4 = 41
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.onesignal.debug.internal.logging.Logging.log(r7, r1)
            com.onesignal.internal.OneSignalImp r7 = r6.this$0
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.String r3 = "login"
            java.lang.Object r7 = com.onesignal.internal.OneSignalImp.access$suspendUntilInit(r7, r3, r1)
            if (r7 != r0) goto L64
            goto L88
        L64:
            com.onesignal.internal.OneSignalImp r7 = r6.this$0
            com.onesignal.user.internal.LoginHelper r7 = com.onesignal.internal.OneSignalImp.access$getLoginHelper(r7)
            java.lang.String r1 = r6.$externalId
            java.lang.String r3 = r6.$jwtBearerToken
            com.onesignal.user.internal.LoginHelper$LoginEnqueueContext r7 = r7.switchUser$com_onesignal_core(r1, r3)
            if (r7 != 0) goto L77
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L77:
            com.onesignal.internal.OneSignalImp r1 = r6.this$0
            com.onesignal.user.internal.LoginHelper r1 = com.onesignal.internal.OneSignalImp.access$getLoginHelper(r1)
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r7 = r1.enqueueLogin$com_onesignal_core(r7, r3)
            if (r7 != r0) goto L89
        L88:
            return r0
        L89:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.internal.OneSignalImp$loginSuspend$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
