package com.easytrip.user.core.models.addressesInvoices.create;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAddressInvoiceData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/addressesInvoices/create/CreateAddressInvoiceData;", "", "requestAccountAddressStatus", "", "addressID", "", "rfcCreation", "remoteStatus", "(Ljava/lang/String;JLjava/lang/Object;Ljava/lang/Object;)V", "getAddressID", "()J", "getRemoteStatus", "()Ljava/lang/Object;", "getRequestAccountAddressStatus", "()Ljava/lang/String;", "getRfcCreation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateAddressInvoiceData {

    @SerializedName("AddressId")
    private final long addressID;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RequestAccountAddressStatus")
    private final String requestAccountAddressStatus;

    @SerializedName("RfcCreation")
    private final Object rfcCreation;

    public static /* synthetic */ CreateAddressInvoiceData copy$default(CreateAddressInvoiceData createAddressInvoiceData, String str, long j, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = createAddressInvoiceData.requestAccountAddressStatus;
        }
        if ((i & 2) != 0) {
            j = createAddressInvoiceData.addressID;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            obj = createAddressInvoiceData.rfcCreation;
        }
        Object obj4 = obj;
        if ((i & 8) != 0) {
            obj2 = createAddressInvoiceData.remoteStatus;
        }
        return createAddressInvoiceData.copy(str, j2, obj4, obj2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRequestAccountAddressStatus() {
        return this.requestAccountAddressStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAddressID() {
        return this.addressID;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRfcCreation() {
        return this.rfcCreation;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final CreateAddressInvoiceData copy(String requestAccountAddressStatus, long addressID, Object rfcCreation, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(requestAccountAddressStatus, "requestAccountAddressStatus");
        return new CreateAddressInvoiceData(requestAccountAddressStatus, addressID, rfcCreation, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateAddressInvoiceData)) {
            return false;
        }
        CreateAddressInvoiceData createAddressInvoiceData = (CreateAddressInvoiceData) other;
        return Intrinsics.areEqual(this.requestAccountAddressStatus, createAddressInvoiceData.requestAccountAddressStatus) && this.addressID == createAddressInvoiceData.addressID && Intrinsics.areEqual(this.rfcCreation, createAddressInvoiceData.rfcCreation) && Intrinsics.areEqual(this.remoteStatus, createAddressInvoiceData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((this.requestAccountAddressStatus.hashCode() * 31) + Balance$$ExternalSyntheticBackport0.m(this.addressID)) * 31;
        Object obj = this.rfcCreation;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remoteStatus;
        return hashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "CreateAddressInvoiceData(requestAccountAddressStatus=" + this.requestAccountAddressStatus + ", addressID=" + this.addressID + ", rfcCreation=" + this.rfcCreation + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public CreateAddressInvoiceData(String requestAccountAddressStatus, long j, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(requestAccountAddressStatus, "requestAccountAddressStatus");
        this.requestAccountAddressStatus = requestAccountAddressStatus;
        this.addressID = j;
        this.rfcCreation = obj;
        this.remoteStatus = obj2;
    }

    public /* synthetic */ CreateAddressInvoiceData(String str, long j, Object obj, Object obj2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : obj2);
    }

    public final String getRequestAccountAddressStatus() {
        return this.requestAccountAddressStatus;
    }

    public final long getAddressID() {
        return this.addressID;
    }

    public final Object getRfcCreation() {
        return this.rfcCreation;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
