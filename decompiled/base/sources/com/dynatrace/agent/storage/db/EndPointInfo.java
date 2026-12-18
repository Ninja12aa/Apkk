package com.dynatrace.agent.storage.db;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EndPointInfo.kt */
/* loaded from: classes.dex */
public final class EndPointInfo {
    private final String applicationId;
    private final String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndPointInfo)) {
            return false;
        }
        EndPointInfo endPointInfo = (EndPointInfo) obj;
        return Intrinsics.areEqual(this.applicationId, endPointInfo.applicationId) && Intrinsics.areEqual(this.url, endPointInfo.url);
    }

    public int hashCode() {
        return (this.applicationId.hashCode() * 31) + this.url.hashCode();
    }

    public String toString() {
        return "EndPointInfo(applicationId=" + this.applicationId + ", url=" + this.url + ')';
    }

    public EndPointInfo(String applicationId, String url) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.applicationId = applicationId;
        this.url = url;
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final String getUrl() {
        return this.url;
    }
}
