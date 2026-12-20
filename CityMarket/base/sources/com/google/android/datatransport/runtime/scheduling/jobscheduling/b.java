package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import androidx.camera.camera2.pipe.internal.j;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends SchedulerConfig.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<SchedulerConfig.Flag> f17098c;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    public static final class C0223b extends SchedulerConfig.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f17099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f17100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<SchedulerConfig.Flag> f17101c;

        public final b a() {
            String strL = this.f17099a == null ? " delta" : "";
            if (this.f17100b == null) {
                strL = strL.concat(" maxAllowedDelay");
            }
            if (this.f17101c == null) {
                strL = j.l(strL, " flags");
            }
            if (strL.isEmpty()) {
                return new b(this.f17099a.longValue(), this.f17100b.longValue(), this.f17101c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }
    }

    private b(long j10, long j11, Set<SchedulerConfig.Flag> set) {
        this.f17096a = j10;
        this.f17097b = j11;
        this.f17098c = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    public final long a() {
        return this.f17096a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    public final Set<SchedulerConfig.Flag> b() {
        return this.f17098c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    public final long c() {
        return this.f17097b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.b)) {
            return false;
        }
        SchedulerConfig.b bVar = (SchedulerConfig.b) obj;
        return this.f17096a == bVar.a() && this.f17097b == bVar.c() && this.f17098c.equals(bVar.b());
    }

    public final int hashCode() {
        long j10 = this.f17096a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f17097b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f17098c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f17096a + ", maxAllowedDelay=" + this.f17097b + ", flags=" + this.f17098c + "}";
    }
}
