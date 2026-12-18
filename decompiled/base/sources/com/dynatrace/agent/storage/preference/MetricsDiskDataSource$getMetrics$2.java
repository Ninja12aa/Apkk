package com.dynatrace.agent.storage.preference;

import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: MetricsDiskDataSource.kt */
/* loaded from: classes.dex */
final class MetricsDiskDataSource$getMetrics$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MetricsDiskDataSource$getMetrics$2(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
        MetricsDiskDataSource$getMetrics$2 metricsDiskDataSource$getMetrics$2 = new MetricsDiskDataSource$getMetrics$2(continuation);
        metricsDiskDataSource$getMetrics$2.L$0 = th;
        return metricsDiskDataSource$getMetrics$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Utility.devLog("dtxStorage", "reading data: preferences could not be retrieved", (Throwable) this.L$0);
        return Unit.INSTANCE;
    }
}
