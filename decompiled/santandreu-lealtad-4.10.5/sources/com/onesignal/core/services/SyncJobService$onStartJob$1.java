package com.onesignal.core.services;

import android.app.job.JobParameters;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.soloader.Elf64;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: SyncJobService.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.services.SyncJobService$onStartJob$1", f = "SyncJobService.kt", i = {0, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF, Elf64.Ehdr.E_SHENTSIZE}, m = "invokeSuspend", n = {"reschedule", "backgroundService", "reschedule"}, s = {"I$0", "L$0", "I$0"})
/* loaded from: classes4.dex */
final class SyncJobService$onStartJob$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ JobParameters $jobParameters;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SyncJobService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncJobService$onStartJob$1(SyncJobService syncJobService, JobParameters jobParameters, Continuation<? super SyncJobService$onStartJob$1> continuation) {
        super(1, continuation);
        this.this$0 = syncJobService;
        this.$jobParameters = jobParameters;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SyncJobService$onStartJob$1(this.this$0, this.$jobParameters, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((SyncJobService$onStartJob$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.onesignal.core.services.SyncJobService] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "LollipopSyncRunnable:JobFinished needsJobReschedule: "
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L30
            if (r2 == r5) goto L26
            if (r2 != r3) goto L1e
            int r1 = r7.I$0
            java.lang.Object r2 = r7.L$0
            com.onesignal.core.internal.background.IBackgroundManager r2 = (com.onesignal.core.internal.background.IBackgroundManager) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1b
            goto L7b
        L1b:
            r8 = move-exception
            goto La3
        L1e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L26:
            int r2 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2c
            goto L46
        L2c:
            r8 = move-exception
            r1 = r2
            goto La3
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            com.onesignal.core.services.SyncJobService r8 = r7.this$0     // Catch: java.lang.Throwable -> La1
            android.content.Context r8 = (android.content.Context) r8     // Catch: java.lang.Throwable -> La1
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2     // Catch: java.lang.Throwable -> La1
            r7.I$0 = r4     // Catch: java.lang.Throwable -> La1
            r7.label = r5     // Catch: java.lang.Throwable -> La1
            java.lang.Object r8 = com.onesignal.OneSignal.initWithContext(r8, r2)     // Catch: java.lang.Throwable -> La1
            if (r8 != r1) goto L45
            goto L78
        L45:
            r2 = r4
        L46:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L2c
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L2c
            if (r8 != 0) goto L5b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2c
            com.onesignal.core.services.SyncJobService r0 = r7.this$0
            android.app.job.JobParameters r1 = r7.$jobParameters
            if (r2 == 0) goto L57
            r4 = r5
        L57:
            r0.jobFinished(r1, r4)
            return r8
        L5b:
            com.onesignal.OneSignal r8 = com.onesignal.OneSignal.INSTANCE     // Catch: java.lang.Throwable -> L2c
            com.onesignal.common.services.IServiceProvider r8 = r8.getServices()     // Catch: java.lang.Throwable -> L2c
            java.lang.Class<com.onesignal.core.internal.background.IBackgroundManager> r6 = com.onesignal.core.internal.background.IBackgroundManager.class
            java.lang.Object r8 = r8.getService(r6)     // Catch: java.lang.Throwable -> L2c
            com.onesignal.core.internal.background.IBackgroundManager r8 = (com.onesignal.core.internal.background.IBackgroundManager) r8     // Catch: java.lang.Throwable -> L2c
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L2c
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L2c
            r7.I$0 = r2     // Catch: java.lang.Throwable -> L2c
            r7.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = r8.runBackgroundServices(r6)     // Catch: java.lang.Throwable -> L2c
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            r1 = r2
            r2 = r8
        L7b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r2.getNeedsJobReschedule()     // Catch: java.lang.Throwable -> L1b
            java.lang.StringBuilder r8 = r8.append(r0)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L1b
            r0 = 0
            com.onesignal.debug.internal.logging.Logging.debug$default(r8, r0, r3, r0)     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r2.getNeedsJobReschedule()     // Catch: java.lang.Throwable -> L1b
            r2.setNeedsJobReschedule(r4)     // Catch: java.lang.Throwable -> L1b
            com.onesignal.core.services.SyncJobService r8 = r7.this$0
            android.app.job.JobParameters r0 = r7.$jobParameters
            r8.jobFinished(r0, r1)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La1:
            r8 = move-exception
            r1 = r4
        La3:
            com.onesignal.core.services.SyncJobService r0 = r7.this$0
            android.app.job.JobParameters r2 = r7.$jobParameters
            if (r1 == 0) goto Laa
            r4 = r5
        Laa:
            r0.jobFinished(r2, r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.services.SyncJobService$onStartJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
