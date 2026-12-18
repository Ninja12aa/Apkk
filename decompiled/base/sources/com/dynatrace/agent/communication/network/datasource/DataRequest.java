package com.dynatrace.agent.communication.network.datasource;

import com.dynatrace.agent.communication.LocalServerData;
import com.dynatrace.agent.communication.network.model.RetryInfo;
import com.dynatrace.agent.storage.db.EndPointInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkDataSource.kt */
/* loaded from: classes.dex */
public final class DataRequest {
    private final String body;
    private final EndPointInfo endPointInfo;
    private final boolean isPriority;
    private final RetryInfo retryInfo;
    private final LocalServerData serverData;
    private final Integer serverId;

    public DataRequest(EndPointInfo endPointInfo, String body, boolean z, LocalServerData serverData, RetryInfo retryInfo, Integer num) {
        Intrinsics.checkNotNullParameter(endPointInfo, "endPointInfo");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        this.endPointInfo = endPointInfo;
        this.body = body;
        this.isPriority = z;
        this.serverData = serverData;
        this.retryInfo = retryInfo;
        this.serverId = num;
    }

    public final EndPointInfo getEndPointInfo() {
        return this.endPointInfo;
    }

    public final String getBody() {
        return this.body;
    }

    public final boolean isPriority() {
        return this.isPriority;
    }

    public final LocalServerData getServerData() {
        return this.serverData;
    }

    public final RetryInfo getRetryInfo() {
        return this.retryInfo;
    }

    public final Integer getServerId() {
        return this.serverId;
    }
}
