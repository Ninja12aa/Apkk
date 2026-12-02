package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalculateRouteStoreRequestResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestData;", "(Ljava/lang/Boolean;Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestData;)V", "getData", "()Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestData;", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestData;)Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestResponse;", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalculateRouteStoreRequestResponse {

    @SerializedName("data")
    private final CalculateRouteStoreRequestData data;

    @SerializedName("success")
    private final Boolean success;

    public static /* synthetic */ CalculateRouteStoreRequestResponse copy$default(CalculateRouteStoreRequestResponse calculateRouteStoreRequestResponse, Boolean bool, CalculateRouteStoreRequestData calculateRouteStoreRequestData, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = calculateRouteStoreRequestResponse.success;
        }
        if ((i & 2) != 0) {
            calculateRouteStoreRequestData = calculateRouteStoreRequestResponse.data;
        }
        return calculateRouteStoreRequestResponse.copy(bool, calculateRouteStoreRequestData);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final CalculateRouteStoreRequestData getData() {
        return this.data;
    }

    public final CalculateRouteStoreRequestResponse copy(Boolean success, CalculateRouteStoreRequestData data) {
        return new CalculateRouteStoreRequestResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateRouteStoreRequestResponse)) {
            return false;
        }
        CalculateRouteStoreRequestResponse calculateRouteStoreRequestResponse = (CalculateRouteStoreRequestResponse) other;
        return Intrinsics.areEqual(this.success, calculateRouteStoreRequestResponse.success) && Intrinsics.areEqual(this.data, calculateRouteStoreRequestResponse.data);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        CalculateRouteStoreRequestData calculateRouteStoreRequestData = this.data;
        return hashCode + (calculateRouteStoreRequestData != null ? calculateRouteStoreRequestData.hashCode() : 0);
    }

    public String toString() {
        return "CalculateRouteStoreRequestResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public CalculateRouteStoreRequestResponse(Boolean bool, CalculateRouteStoreRequestData calculateRouteStoreRequestData) {
        this.success = bool;
        this.data = calculateRouteStoreRequestData;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final CalculateRouteStoreRequestData getData() {
        return this.data;
    }
}
