package com.dynatrace.agent.metrics;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MetricsRepository.kt */
/* loaded from: classes.dex */
public final class MetricsRepository$runPeriodicMetricsUpdate$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MetricsRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsRepository$runPeriodicMetricsUpdate$1(MetricsRepository metricsRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = metricsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MetricsRepository$runPeriodicMetricsUpdate$1 metricsRepository$runPeriodicMetricsUpdate$1 = new MetricsRepository$runPeriodicMetricsUpdate$1(this.this$0, continuation);
        metricsRepository$runPeriodicMetricsUpdate$1.L$0 = obj;
        return metricsRepository$runPeriodicMetricsUpdate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MetricsRepository$runPeriodicMetricsUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (kotlinx.coroutines.DelayKt.m497delayVtjQ1oo(r4, r6) != r0) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:6:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2;
        long j;
        Object updateMetrics;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope2;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    MetricsRepository metricsRepository = this.this$0;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    updateMetrics = metricsRepository.updateMetrics(this);
                    if (updateMetrics != coroutine_suspended) {
                        coroutineScope2 = coroutineScope;
                        j = this.this$0.interval;
                        this.L$0 = coroutineScope2;
                        this.label = 2;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            j = this.this$0.interval;
            this.L$0 = coroutineScope2;
            this.label = 2;
        }
    }
}
