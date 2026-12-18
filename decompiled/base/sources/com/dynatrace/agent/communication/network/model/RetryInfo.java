package com.dynatrace.agent.communication.network.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RetryInfo.kt */
/* loaded from: classes.dex */
public final class RetryInfo {
    private final int count;
    private final String reason;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RetryInfo)) {
            return false;
        }
        RetryInfo retryInfo = (RetryInfo) obj;
        return this.count == retryInfo.count && Intrinsics.areEqual(this.reason, retryInfo.reason);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.count) * 31;
        String str = this.reason;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RetryInfo(count=" + this.count + ", reason=" + this.reason + ')';
    }

    public RetryInfo(int i, String str) {
        this.count = i;
        this.reason = str;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getReason() {
        return this.reason;
    }
}
