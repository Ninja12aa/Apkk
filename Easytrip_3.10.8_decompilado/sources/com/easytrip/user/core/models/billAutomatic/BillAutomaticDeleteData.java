package com.easytrip.user.core.models.billAutomatic;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillAutomaticDeleteData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticDeleteData;", "", "remoteStatus", "", "status", "(Ljava/lang/String;Ljava/lang/String;)V", "getRemoteStatus", "()Ljava/lang/String;", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillAutomaticDeleteData {

    @SerializedName("RemoteStatus")
    private final String remoteStatus;

    @SerializedName("Status")
    private final String status;

    public static /* synthetic */ BillAutomaticDeleteData copy$default(BillAutomaticDeleteData billAutomaticDeleteData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billAutomaticDeleteData.remoteStatus;
        }
        if ((i & 2) != 0) {
            str2 = billAutomaticDeleteData.status;
        }
        return billAutomaticDeleteData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final BillAutomaticDeleteData copy(String remoteStatus, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new BillAutomaticDeleteData(remoteStatus, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillAutomaticDeleteData)) {
            return false;
        }
        BillAutomaticDeleteData billAutomaticDeleteData = (BillAutomaticDeleteData) other;
        return Intrinsics.areEqual(this.remoteStatus, billAutomaticDeleteData.remoteStatus) && Intrinsics.areEqual(this.status, billAutomaticDeleteData.status);
    }

    public int hashCode() {
        String str = this.remoteStatus;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "BillAutomaticDeleteData(remoteStatus=" + this.remoteStatus + ", status=" + this.status + ")";
    }

    public BillAutomaticDeleteData(String str, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.remoteStatus = str;
        this.status = status;
    }

    public /* synthetic */ BillAutomaticDeleteData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2);
    }

    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getStatus() {
        return this.status;
    }
}
