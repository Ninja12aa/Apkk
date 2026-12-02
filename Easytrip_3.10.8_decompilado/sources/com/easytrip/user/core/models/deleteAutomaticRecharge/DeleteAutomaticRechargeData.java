package com.easytrip.user.core.models.deleteAutomaticRecharge;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeleteAutomaticRechargeData.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/core/models/deleteAutomaticRecharge/DeleteAutomaticRechargeData;", "", "remoteStatus", "status", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeleteAutomaticRechargeData {

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("Status")
    private final String status;

    public static /* synthetic */ DeleteAutomaticRechargeData copy$default(DeleteAutomaticRechargeData deleteAutomaticRechargeData, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = deleteAutomaticRechargeData.remoteStatus;
        }
        if ((i & 2) != 0) {
            str = deleteAutomaticRechargeData.status;
        }
        return deleteAutomaticRechargeData.copy(obj, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final DeleteAutomaticRechargeData copy(Object remoteStatus, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new DeleteAutomaticRechargeData(remoteStatus, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAutomaticRechargeData)) {
            return false;
        }
        DeleteAutomaticRechargeData deleteAutomaticRechargeData = (DeleteAutomaticRechargeData) other;
        return Intrinsics.areEqual(this.remoteStatus, deleteAutomaticRechargeData.remoteStatus) && Intrinsics.areEqual(this.status, deleteAutomaticRechargeData.status);
    }

    public int hashCode() {
        Object obj = this.remoteStatus;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "DeleteAutomaticRechargeData(remoteStatus=" + this.remoteStatus + ", status=" + this.status + ")";
    }

    public DeleteAutomaticRechargeData(Object obj, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.remoteStatus = obj;
        this.status = status;
    }

    public /* synthetic */ DeleteAutomaticRechargeData(Object obj, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, str);
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getStatus() {
        return this.status;
    }
}
