package com.dynatrace.agent.events.enrichment;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* compiled from: TimeMetricsSupplier.kt */
/* loaded from: classes.dex */
public final class TimeMetricsSupplier implements AttributeSupplier {
    private final TimeMetrics metrics;

    public TimeMetricsSupplier(TimeMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.metrics = metrics;
    }

    @Override // com.dynatrace.agent.events.enrichment.AttributeSupplier
    public List supply() {
        List createListBuilder = CollectionsKt.createListBuilder();
        AttributeSupplierKt.addAttribute(createListBuilder, "start_time", Long.valueOf(this.metrics.getStartTime()));
        AttributeSupplierKt.addAttribute(createListBuilder, "duration", Long.valueOf(Duration.m467getInWholeMillisecondsimpl(this.metrics.m178getDurationUwyO8pc())));
        return CollectionsKt.build(createListBuilder);
    }
}
