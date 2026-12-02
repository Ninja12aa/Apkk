package com.easytrip.user.core.models.addresses.update;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAddressData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/addresses/update/UpdateAddressData;", "", "status", "", "rfcModification", "remoteStatus", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getRemoteStatus", "()Ljava/lang/Object;", "getRfcModification", "getStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateAddressData {

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("RfcModification")
    private final Object rfcModification;

    @SerializedName("Status")
    private final String status;

    public UpdateAddressData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UpdateAddressData copy$default(UpdateAddressData updateAddressData, String str, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = updateAddressData.status;
        }
        if ((i & 2) != 0) {
            obj = updateAddressData.rfcModification;
        }
        if ((i & 4) != 0) {
            obj2 = updateAddressData.remoteStatus;
        }
        return updateAddressData.copy(str, obj, obj2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final Object getRfcModification() {
        return this.rfcModification;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final UpdateAddressData copy(String status, Object rfcModification, Object remoteStatus) {
        return new UpdateAddressData(status, rfcModification, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAddressData)) {
            return false;
        }
        UpdateAddressData updateAddressData = (UpdateAddressData) other;
        return Intrinsics.areEqual(this.status, updateAddressData.status) && Intrinsics.areEqual(this.rfcModification, updateAddressData.rfcModification) && Intrinsics.areEqual(this.remoteStatus, updateAddressData.remoteStatus);
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.rfcModification;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remoteStatus;
        return hashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "UpdateAddressData(status=" + this.status + ", rfcModification=" + this.rfcModification + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public UpdateAddressData(String str, Object obj, Object obj2) {
        this.status = str;
        this.rfcModification = obj;
        this.remoteStatus = obj2;
    }

    public /* synthetic */ UpdateAddressData(String str, Object obj, Object obj2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : obj, (i & 4) != 0 ? null : obj2);
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRfcModification() {
        return this.rfcModification;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
