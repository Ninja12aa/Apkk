package com.easytrip.user.core.models.paypalRecharges;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformBillingAgreementResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementData;", "(ZLcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementData;)V", "getData", "()Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementData;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PerformBillingAgreementResponse {

    @SerializedName("data")
    private final PerformBillingAgreementData data;

    @SerializedName("success")
    private final boolean success;

    public static /* synthetic */ PerformBillingAgreementResponse copy$default(PerformBillingAgreementResponse performBillingAgreementResponse, boolean z, PerformBillingAgreementData performBillingAgreementData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = performBillingAgreementResponse.success;
        }
        if ((i & 2) != 0) {
            performBillingAgreementData = performBillingAgreementResponse.data;
        }
        return performBillingAgreementResponse.copy(z, performBillingAgreementData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final PerformBillingAgreementData getData() {
        return this.data;
    }

    public final PerformBillingAgreementResponse copy(boolean success, PerformBillingAgreementData data) {
        return new PerformBillingAgreementResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformBillingAgreementResponse)) {
            return false;
        }
        PerformBillingAgreementResponse performBillingAgreementResponse = (PerformBillingAgreementResponse) other;
        return this.success == performBillingAgreementResponse.success && Intrinsics.areEqual(this.data, performBillingAgreementResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        PerformBillingAgreementData performBillingAgreementData = this.data;
        return m + (performBillingAgreementData == null ? 0 : performBillingAgreementData.hashCode());
    }

    public String toString() {
        return "PerformBillingAgreementResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public PerformBillingAgreementResponse(boolean z, PerformBillingAgreementData performBillingAgreementData) {
        this.success = z;
        this.data = performBillingAgreementData;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final PerformBillingAgreementData getData() {
        return this.data;
    }
}
