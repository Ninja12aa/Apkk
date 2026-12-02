package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalculateRouteData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteData;", "", "status", "", "data", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteDataInside;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteDataInside;)V", "getData", "()Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteDataInside;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalculateRouteData {

    @SerializedName("data")
    private final CalculateRouteDataInside data;

    @SerializedName("status")
    private final String status;

    public static /* synthetic */ CalculateRouteData copy$default(CalculateRouteData calculateRouteData, String str, CalculateRouteDataInside calculateRouteDataInside, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calculateRouteData.status;
        }
        if ((i & 2) != 0) {
            calculateRouteDataInside = calculateRouteData.data;
        }
        return calculateRouteData.copy(str, calculateRouteDataInside);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final CalculateRouteDataInside getData() {
        return this.data;
    }

    public final CalculateRouteData copy(String status, CalculateRouteDataInside data) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(data, "data");
        return new CalculateRouteData(status, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateRouteData)) {
            return false;
        }
        CalculateRouteData calculateRouteData = (CalculateRouteData) other;
        return Intrinsics.areEqual(this.status, calculateRouteData.status) && Intrinsics.areEqual(this.data, calculateRouteData.data);
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "CalculateRouteData(status=" + this.status + ", data=" + this.data + ")";
    }

    public CalculateRouteData(String status, CalculateRouteDataInside data) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(data, "data");
        this.status = status;
        this.data = data;
    }

    public final String getStatus() {
        return this.status;
    }

    public final CalculateRouteDataInside getData() {
        return this.data;
    }
}
