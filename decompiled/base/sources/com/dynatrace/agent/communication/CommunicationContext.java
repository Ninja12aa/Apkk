package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.api.ServerDataUpdate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationContext {
    private final CommunicationState commState;
    private final ServerDataUpdate serverData;
    private final long waitingTime;

    public /* synthetic */ CommunicationContext(long j, CommunicationState communicationState, ServerDataUpdate serverDataUpdate, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, communicationState, serverDataUpdate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunicationContext)) {
            return false;
        }
        CommunicationContext communicationContext = (CommunicationContext) obj;
        return Duration.m462equalsimpl0(this.waitingTime, communicationContext.waitingTime) && Intrinsics.areEqual(this.commState, communicationContext.commState) && Intrinsics.areEqual(this.serverData, communicationContext.serverData);
    }

    public int hashCode() {
        int m476hashCodeimpl = ((Duration.m476hashCodeimpl(this.waitingTime) * 31) + this.commState.hashCode()) * 31;
        ServerDataUpdate serverDataUpdate = this.serverData;
        return m476hashCodeimpl + (serverDataUpdate == null ? 0 : serverDataUpdate.hashCode());
    }

    public String toString() {
        return "CommunicationContext(waitingTime=" + ((Object) Duration.m487toStringimpl(this.waitingTime)) + ", commState=" + this.commState + ", serverData=" + this.serverData + ')';
    }

    private CommunicationContext(long j, CommunicationState commState, ServerDataUpdate serverDataUpdate) {
        Intrinsics.checkNotNullParameter(commState, "commState");
        this.waitingTime = j;
        this.commState = commState;
        this.serverData = serverDataUpdate;
    }

    /* renamed from: getWaitingTime-UwyO8pc, reason: not valid java name */
    public final long m165getWaitingTimeUwyO8pc() {
        return this.waitingTime;
    }

    public final CommunicationState getCommState() {
        return this.commState;
    }

    public final ServerDataUpdate getServerData() {
        return this.serverData;
    }
}
