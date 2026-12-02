package com.easytrip.user.core.models.bill;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/bill/BillData;", "", "requestAccountBillingManualStatus", "", "invoiceID", "", "remoteStatus", "(Ljava/lang/String;JLjava/lang/Object;)V", "getInvoiceID", "()J", "getRemoteStatus", "()Ljava/lang/Object;", "getRequestAccountBillingManualStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillData {

    @SerializedName("InvoiceId")
    private final long invoiceID;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RequestAccountBillingManualStatus")
    private final String requestAccountBillingManualStatus;

    public static /* synthetic */ BillData copy$default(BillData billData, String str, long j, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = billData.requestAccountBillingManualStatus;
        }
        if ((i & 2) != 0) {
            j = billData.invoiceID;
        }
        if ((i & 4) != 0) {
            obj = billData.remoteStatus;
        }
        return billData.copy(str, j, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRequestAccountBillingManualStatus() {
        return this.requestAccountBillingManualStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final BillData copy(String requestAccountBillingManualStatus, long invoiceID, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(requestAccountBillingManualStatus, "requestAccountBillingManualStatus");
        return new BillData(requestAccountBillingManualStatus, invoiceID, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillData)) {
            return false;
        }
        BillData billData = (BillData) other;
        return Intrinsics.areEqual(this.requestAccountBillingManualStatus, billData.requestAccountBillingManualStatus) && this.invoiceID == billData.invoiceID && Intrinsics.areEqual(this.remoteStatus, billData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((this.requestAccountBillingManualStatus.hashCode() * 31) + Balance$$ExternalSyntheticBackport0.m(this.invoiceID)) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "BillData(requestAccountBillingManualStatus=" + this.requestAccountBillingManualStatus + ", invoiceID=" + this.invoiceID + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public BillData(String requestAccountBillingManualStatus, long j, Object obj) {
        Intrinsics.checkNotNullParameter(requestAccountBillingManualStatus, "requestAccountBillingManualStatus");
        this.requestAccountBillingManualStatus = requestAccountBillingManualStatus;
        this.invoiceID = j;
        this.remoteStatus = obj;
    }

    public /* synthetic */ BillData(String str, long j, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? null : obj);
    }

    public final String getRequestAccountBillingManualStatus() {
        return this.requestAccountBillingManualStatus;
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
