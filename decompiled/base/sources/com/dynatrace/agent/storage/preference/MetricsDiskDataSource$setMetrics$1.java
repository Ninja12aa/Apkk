package com.dynatrace.agent.storage.preference;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MetricsDiskDataSource.kt */
/* loaded from: classes.dex */
public final class MetricsDiskDataSource$setMetrics$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MetricsDiskDataSource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsDiskDataSource$setMetrics$1(MetricsDiskDataSource metricsDiskDataSource, Continuation continuation) {
        super(continuation);
        this.this$0 = metricsDiskDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.setMetrics(null, this);
    }
}
