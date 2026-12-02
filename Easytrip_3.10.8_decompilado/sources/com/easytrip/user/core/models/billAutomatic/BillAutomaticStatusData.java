package com.easytrip.user.core.models.billAutomatic;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillAutomaticStatusData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;", "", "queryAccountBillingAutomaticStatus", "", "rfcNumber", "billingPeriod", "remoteStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBillingPeriod", "()Ljava/lang/String;", "getQueryAccountBillingAutomaticStatus", "getRemoteStatus", "getRfcNumber", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillAutomaticStatusData {

    @SerializedName("BillingPeriod")
    private final String billingPeriod;

    @SerializedName("QueryAccountBillingAutomaticStatus")
    private final String queryAccountBillingAutomaticStatus;

    @SerializedName("RemoteStatus")
    private final String remoteStatus;

    @SerializedName("RfcNumber")
    private final String rfcNumber;

    public static /* synthetic */ BillAutomaticStatusData copy$default(BillAutomaticStatusData billAutomaticStatusData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billAutomaticStatusData.queryAccountBillingAutomaticStatus;
        }
        if ((i & 2) != 0) {
            str2 = billAutomaticStatusData.rfcNumber;
        }
        if ((i & 4) != 0) {
            str3 = billAutomaticStatusData.billingPeriod;
        }
        if ((i & 8) != 0) {
            str4 = billAutomaticStatusData.remoteStatus;
        }
        return billAutomaticStatusData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getQueryAccountBillingAutomaticStatus() {
        return this.queryAccountBillingAutomaticStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRfcNumber() {
        return this.rfcNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBillingPeriod() {
        return this.billingPeriod;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    public final BillAutomaticStatusData copy(String queryAccountBillingAutomaticStatus, String rfcNumber, String billingPeriod, String remoteStatus) {
        Intrinsics.checkNotNullParameter(queryAccountBillingAutomaticStatus, "queryAccountBillingAutomaticStatus");
        return new BillAutomaticStatusData(queryAccountBillingAutomaticStatus, rfcNumber, billingPeriod, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillAutomaticStatusData)) {
            return false;
        }
        BillAutomaticStatusData billAutomaticStatusData = (BillAutomaticStatusData) other;
        return Intrinsics.areEqual(this.queryAccountBillingAutomaticStatus, billAutomaticStatusData.queryAccountBillingAutomaticStatus) && Intrinsics.areEqual(this.rfcNumber, billAutomaticStatusData.rfcNumber) && Intrinsics.areEqual(this.billingPeriod, billAutomaticStatusData.billingPeriod) && Intrinsics.areEqual(this.remoteStatus, billAutomaticStatusData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.queryAccountBillingAutomaticStatus.hashCode() * 31;
        String str = this.rfcNumber;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.billingPeriod;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.remoteStatus;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BillAutomaticStatusData(queryAccountBillingAutomaticStatus=" + this.queryAccountBillingAutomaticStatus + ", rfcNumber=" + this.rfcNumber + ", billingPeriod=" + this.billingPeriod + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public BillAutomaticStatusData(String queryAccountBillingAutomaticStatus, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(queryAccountBillingAutomaticStatus, "queryAccountBillingAutomaticStatus");
        this.queryAccountBillingAutomaticStatus = queryAccountBillingAutomaticStatus;
        this.rfcNumber = str;
        this.billingPeriod = str2;
        this.remoteStatus = str3;
    }

    public /* synthetic */ BillAutomaticStatusData(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getQueryAccountBillingAutomaticStatus() {
        return this.queryAccountBillingAutomaticStatus;
    }

    public final String getRfcNumber() {
        return this.rfcNumber;
    }

    public final String getBillingPeriod() {
        return this.billingPeriod;
    }

    public final String getRemoteStatus() {
        return this.remoteStatus;
    }
}
