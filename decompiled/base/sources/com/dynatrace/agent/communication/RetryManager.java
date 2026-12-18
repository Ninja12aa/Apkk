package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.network.model.RetryInfo;
import com.dynatrace.agent.storage.db.EndPointInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RetryManager.kt */
/* loaded from: classes.dex */
public final class RetryManager {
    private final Map retryStateByEndpoint = new LinkedHashMap();

    public final RetryInfo getIncrementedRetryInfo(EndPointInfo endpoint, String reason) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(reason, "reason");
        RetryInfo retryInfo = (RetryInfo) this.retryStateByEndpoint.get(endpoint);
        RetryInfo retryInfo2 = new RetryInfo((retryInfo != null ? retryInfo.getCount() : 0) + 1, reason);
        this.retryStateByEndpoint.put(endpoint, retryInfo2);
        return retryInfo2;
    }

    public final RetryInfo get(EndPointInfo endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return (RetryInfo) this.retryStateByEndpoint.get(endpoint);
    }

    public final void clearRetryState(EndPointInfo endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.retryStateByEndpoint.remove(endpoint);
    }
}
