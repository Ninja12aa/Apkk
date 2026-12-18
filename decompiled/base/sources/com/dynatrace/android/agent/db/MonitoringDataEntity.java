package com.dynatrace.android.agent.db;

import com.dynatrace.android.agent.comm.MonitoringDataPacket;

/* loaded from: classes.dex */
public class MonitoringDataEntity {
    public final boolean finished;
    public final long lastRowId;
    public final MonitoringDataPacket monitoringData;
    public final int sequenceNumber;
    public final int serverId;
    public final int sessionId;
    public final long visitorId;

    public MonitoringDataEntity(long j, int i, int i2, int i3, long j2, MonitoringDataPacket monitoringDataPacket, boolean z) {
        this.visitorId = j;
        this.sessionId = i;
        this.sequenceNumber = i2;
        this.serverId = i3;
        this.lastRowId = j2;
        this.monitoringData = monitoringDataPacket;
        this.finished = z;
    }
}
