package com.dynatrace.agent.metrics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionInformationMetrics.kt */
/* loaded from: classes.dex */
public final class SessionInformationMetrics {
    public static final Companion Companion = new Companion(null);
    public static final SessionInformationMetrics NO_SESSION = new SessionInformationMetrics("", "this is not a session, discard any events", false, false, false, false);
    private final boolean crashReporting;
    private final boolean eventReporting;
    private final String instanceId;
    private final boolean isGrailEventsCanBeCaptured;
    private final boolean sessionActive;
    private final String sessionId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionInformationMetrics)) {
            return false;
        }
        SessionInformationMetrics sessionInformationMetrics = (SessionInformationMetrics) obj;
        return Intrinsics.areEqual(this.instanceId, sessionInformationMetrics.instanceId) && Intrinsics.areEqual(this.sessionId, sessionInformationMetrics.sessionId) && this.isGrailEventsCanBeCaptured == sessionInformationMetrics.isGrailEventsCanBeCaptured && this.crashReporting == sessionInformationMetrics.crashReporting && this.sessionActive == sessionInformationMetrics.sessionActive && this.eventReporting == sessionInformationMetrics.eventReporting;
    }

    public int hashCode() {
        return (((((((((this.instanceId.hashCode() * 31) + this.sessionId.hashCode()) * 31) + Boolean.hashCode(this.isGrailEventsCanBeCaptured)) * 31) + Boolean.hashCode(this.crashReporting)) * 31) + Boolean.hashCode(this.sessionActive)) * 31) + Boolean.hashCode(this.eventReporting);
    }

    public String toString() {
        return "SessionInformationMetrics(instanceId=" + this.instanceId + ", sessionId=" + this.sessionId + ", isGrailEventsCanBeCaptured=" + this.isGrailEventsCanBeCaptured + ", crashReporting=" + this.crashReporting + ", sessionActive=" + this.sessionActive + ", eventReporting=" + this.eventReporting + ')';
    }

    public SessionInformationMetrics(String instanceId, String sessionId, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.instanceId = instanceId;
        this.sessionId = sessionId;
        this.isGrailEventsCanBeCaptured = z;
        this.crashReporting = z2;
        this.sessionActive = z3;
        this.eventReporting = z4;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean isGrailEventsCanBeCaptured() {
        return this.isGrailEventsCanBeCaptured;
    }

    public final boolean getCrashReporting() {
        return this.crashReporting;
    }

    public final boolean getSessionActive() {
        return this.sessionActive;
    }

    public final boolean getEventReporting() {
        return this.eventReporting;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SessionInformationMetrics(long j, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this(r3, r4.toString(), z, z2, z3, z4);
        String valueOf = String.valueOf(j);
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append('_');
        sb.append(i);
        sb.append('-');
        sb.append(i2);
    }

    public final boolean isActiveGrailSession() {
        return this.isGrailEventsCanBeCaptured && this.sessionActive;
    }

    /* compiled from: SessionInformationMetrics.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
