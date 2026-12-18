package com.dynatrace.agent.events.enrichment;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;

/* compiled from: TimeMetricsSupplier.kt */
/* loaded from: classes.dex */
public final class TimeMetrics {
    private final long duration;
    private final long startTime;

    public /* synthetic */ TimeMetrics(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2);
    }

    public final long component1() {
        return this.startTime;
    }

    /* renamed from: component2-UwyO8pc, reason: not valid java name */
    public final long m176component2UwyO8pc() {
        return this.duration;
    }

    /* renamed from: copy-HG0u8IE, reason: not valid java name */
    public final TimeMetrics m177copyHG0u8IE(long j, long j2) {
        return new TimeMetrics(j, j2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeMetrics)) {
            return false;
        }
        TimeMetrics timeMetrics = (TimeMetrics) obj;
        return this.startTime == timeMetrics.startTime && Duration.m462equalsimpl0(this.duration, timeMetrics.duration);
    }

    public int hashCode() {
        return (Long.hashCode(this.startTime) * 31) + Duration.m476hashCodeimpl(this.duration);
    }

    public String toString() {
        return "TimeMetrics(startTime=" + this.startTime + ", duration=" + ((Object) Duration.m487toStringimpl(this.duration)) + ')';
    }

    private TimeMetrics(long j, long j2) {
        this.startTime = j;
        this.duration = j2;
    }

    /* renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m178getDurationUwyO8pc() {
        return this.duration;
    }

    public final long getStartTime() {
        return this.startTime;
    }
}
