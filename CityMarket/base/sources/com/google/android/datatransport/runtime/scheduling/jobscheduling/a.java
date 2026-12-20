package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p100g5.a f17094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Priority, SchedulerConfig.b> f17095b;

    public a(p100g5.a aVar, Map<Priority, SchedulerConfig.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f17094a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f17095b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final p100g5.a a() {
        return this.f17094a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final Map<Priority, SchedulerConfig.b> c() {
        return this.f17095b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f17094a.equals(schedulerConfig.a()) && this.f17095b.equals(schedulerConfig.c());
    }

    public final int hashCode() {
        return ((this.f17094a.hashCode() ^ 1000003) * 1000003) ^ this.f17095b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f17094a + ", values=" + this.f17095b + "}";
    }
}
