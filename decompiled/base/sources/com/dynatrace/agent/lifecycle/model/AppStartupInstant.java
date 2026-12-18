package com.dynatrace.agent.lifecycle.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppStartupInstant.kt */
/* loaded from: classes.dex */
public final class AppStartupInstant {
    private final long time;
    private final AppStartupInstantType type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppStartupInstant)) {
            return false;
        }
        AppStartupInstant appStartupInstant = (AppStartupInstant) obj;
        return this.type == appStartupInstant.type && this.time == appStartupInstant.time;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Long.hashCode(this.time);
    }

    public String toString() {
        return "AppStartupInstant(type=" + this.type + ", time=" + this.time + ')';
    }

    public AppStartupInstant(AppStartupInstantType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.time = j;
    }

    public final long getTime() {
        return this.time;
    }

    public final AppStartupInstantType getType() {
        return this.type;
    }
}
