package com.onesignal.core.internal.config.impl;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: FeatureFlagsRefreshService.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$restartForegroundPolling$1$1", f = "FeatureFlagsRefreshService.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS, 145}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class FeatureFlagsRefreshService$restartForegroundPolling$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FeatureFlagsRefreshService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeatureFlagsRefreshService$restartForegroundPolling$1$1(FeatureFlagsRefreshService featureFlagsRefreshService, Continuation<? super FeatureFlagsRefreshService$restartForegroundPolling$1$1> continuation) {
        super(1, continuation);
        this.this$0 = featureFlagsRefreshService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FeatureFlagsRefreshService$restartForegroundPolling$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FeatureFlagsRefreshService$restartForegroundPolling$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0078, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r6.this$0.getRefreshIntervalMs(), r6) != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r7 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0078 -> B:12:0x0022). Please report as a decompilation issue!!! */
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
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L1f
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            goto L69
        L1b:
            r7 = move-exception
            goto L60
        L1d:
            r7 = move-exception
            goto L68
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
        L22:
            kotlin.coroutines.CoroutineContext r7 = r6.get$context()
            boolean r7 = kotlinx.coroutines.JobKt.isActive(r7)
            if (r7 == 0) goto L7b
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService r7 = r6.this$0
            com.onesignal.core.internal.application.IApplicationService r7 = com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService.access$getApplicationService$p(r7)
            boolean r7 = r7.isInForeground()
            if (r7 != 0) goto L39
            goto L7b
        L39:
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService r7 = r6.this$0
            com.onesignal.core.internal.config.ConfigModelStore r7 = com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService.access$getConfigModelStore$p(r7)
            com.onesignal.common.modeling.Model r7 = r7.getModel()
            com.onesignal.core.internal.config.ConfigModel r7 = (com.onesignal.core.internal.config.ConfigModel) r7
            java.lang.String r7 = r7.getAppId()
            r1 = r7
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L69
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService r1 = r6.this$0     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            r6.label = r3     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            java.lang.Object r7 = com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService.access$fetchAndApply(r1, r7, r4)     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            if (r7 != r0) goto L69
            goto L7a
        L60:
            java.lang.String r1 = "FeatureFlagsRefreshService: fetch failed"
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.onesignal.debug.internal.logging.Logging.warn(r1, r7)
            goto L69
        L68:
            throw r7
        L69:
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService r7 = r6.this$0
            long r4 = r7.getRefreshIntervalMs()
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r0) goto L22
        L7a:
            return r0
        L7b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$restartForegroundPolling$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
