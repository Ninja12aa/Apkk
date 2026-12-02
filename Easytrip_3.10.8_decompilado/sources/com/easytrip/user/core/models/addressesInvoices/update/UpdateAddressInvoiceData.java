package com.easytrip.user.core.models.addressesInvoices.update;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAddressInvoiceData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceData;", "", "status", "", "rfcModification", "Lcom/easytrip/user/core/models/addressesInvoices/update/RFCModification;", "remoteStatus", "(Ljava/lang/String;Lcom/easytrip/user/core/models/addressesInvoices/update/RFCModification;Ljava/lang/Object;)V", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcModification", "()Lcom/easytrip/user/core/models/addressesInvoices/update/RFCModification;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateAddressInvoiceData {

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcModification")
    private final RFCModification rfcModification;

    @SerializedName("Status")
    private final String status;

    public static /* synthetic */ UpdateAddressInvoiceData copy$default(UpdateAddressInvoiceData updateAddressInvoiceData, String str, RFCModification rFCModification, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = updateAddressInvoiceData.status;
        }
        if ((i & 2) != 0) {
            rFCModification = updateAddressInvoiceData.rfcModification;
        }
        if ((i & 4) != 0) {
            obj = updateAddressInvoiceData.remoteStatus;
        }
        return updateAddressInvoiceData.copy(str, rFCModification, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final RFCModification getRfcModification() {
        return this.rfcModification;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final UpdateAddressInvoiceData copy(String status, RFCModification rfcModification, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new UpdateAddressInvoiceData(status, rfcModification, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAddressInvoiceData)) {
            return false;
        }
        UpdateAddressInvoiceData updateAddressInvoiceData = (UpdateAddressInvoiceData) other;
        return Intrinsics.areEqual(this.status, updateAddressInvoiceData.status) && Intrinsics.areEqual(this.rfcModification, updateAddressInvoiceData.rfcModification) && Intrinsics.areEqual(this.remoteStatus, updateAddressInvoiceData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        RFCModification rFCModification = this.rfcModification;
        int hashCode2 = (hashCode + (rFCModification == null ? 0 : rFCModification.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "UpdateAddressInvoiceData(status=" + this.status + ", rfcModification=" + this.rfcModification + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public UpdateAddressInvoiceData(String status, RFCModification rFCModification, Object obj) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.rfcModification = rFCModification;
        this.remoteStatus = obj;
    }

    public /* synthetic */ UpdateAddressInvoiceData(String str, RFCModification rFCModification, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : rFCModification, (i & 4) != 0 ? null : obj);
    }

    public final String getStatus() {
        return this.status;
    }

    public final RFCModification getRfcModification() {
        return this.rfcModification;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
