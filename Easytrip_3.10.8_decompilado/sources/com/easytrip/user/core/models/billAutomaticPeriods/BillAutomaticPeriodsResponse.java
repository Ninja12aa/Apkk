package com.easytrip.user.core.models.billAutomaticPeriods;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillAutomaticPeriodsResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/billAutomaticPeriods/BillAutomaticPeriodsResponse;", "", "success", "", "data", "", "", "(ZLjava/util/Map;)V", "getData", "()Ljava/util/Map;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillAutomaticPeriodsResponse {
    private final Map<String, String> data;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillAutomaticPeriodsResponse copy$default(BillAutomaticPeriodsResponse billAutomaticPeriodsResponse, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = billAutomaticPeriodsResponse.success;
        }
        if ((i & 2) != 0) {
            map = billAutomaticPeriodsResponse.data;
        }
        return billAutomaticPeriodsResponse.copy(z, map);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final Map<String, String> component2() {
        return this.data;
    }

    public final BillAutomaticPeriodsResponse copy(boolean success, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new BillAutomaticPeriodsResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillAutomaticPeriodsResponse)) {
            return false;
        }
        BillAutomaticPeriodsResponse billAutomaticPeriodsResponse = (BillAutomaticPeriodsResponse) other;
        return this.success == billAutomaticPeriodsResponse.success && Intrinsics.areEqual(this.data, billAutomaticPeriodsResponse.data);
    }

    public int hashCode() {
        return (Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "BillAutomaticPeriodsResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public BillAutomaticPeriodsResponse(boolean z, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.data = data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final Map<String, String> getData() {
        return this.data;
    }
}
