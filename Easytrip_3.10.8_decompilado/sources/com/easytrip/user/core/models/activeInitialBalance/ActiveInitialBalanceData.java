package com.easytrip.user.core.models.activeInitialBalance;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveInitialBalanceData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceData;", "", "getPendingBalanceStatus", "", "pendingBalanceList", "", "Lcom/easytrip/user/core/models/activeInitialBalance/PendingBalanceList;", "remoteStatus", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)V", "getGetPendingBalanceStatus", "()Ljava/lang/String;", "getPendingBalanceList", "()Ljava/util/List;", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActiveInitialBalanceData {

    @SerializedName("GetPendingBalanceStatus")
    private final String getPendingBalanceStatus;

    @SerializedName("PendingBalanceList")
    private final List<PendingBalanceList> pendingBalanceList;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActiveInitialBalanceData copy$default(ActiveInitialBalanceData activeInitialBalanceData, String str, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = activeInitialBalanceData.getPendingBalanceStatus;
        }
        if ((i & 2) != 0) {
            list = activeInitialBalanceData.pendingBalanceList;
        }
        if ((i & 4) != 0) {
            obj = activeInitialBalanceData.remoteStatus;
        }
        return activeInitialBalanceData.copy(str, list, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetPendingBalanceStatus() {
        return this.getPendingBalanceStatus;
    }

    public final List<PendingBalanceList> component2() {
        return this.pendingBalanceList;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final ActiveInitialBalanceData copy(String getPendingBalanceStatus, List<PendingBalanceList> pendingBalanceList, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getPendingBalanceStatus, "getPendingBalanceStatus");
        return new ActiveInitialBalanceData(getPendingBalanceStatus, pendingBalanceList, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveInitialBalanceData)) {
            return false;
        }
        ActiveInitialBalanceData activeInitialBalanceData = (ActiveInitialBalanceData) other;
        return Intrinsics.areEqual(this.getPendingBalanceStatus, activeInitialBalanceData.getPendingBalanceStatus) && Intrinsics.areEqual(this.pendingBalanceList, activeInitialBalanceData.pendingBalanceList) && Intrinsics.areEqual(this.remoteStatus, activeInitialBalanceData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.getPendingBalanceStatus.hashCode() * 31;
        List<PendingBalanceList> list = this.pendingBalanceList;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "ActiveInitialBalanceData(getPendingBalanceStatus=" + this.getPendingBalanceStatus + ", pendingBalanceList=" + this.pendingBalanceList + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public ActiveInitialBalanceData(String getPendingBalanceStatus, List<PendingBalanceList> list, Object obj) {
        Intrinsics.checkNotNullParameter(getPendingBalanceStatus, "getPendingBalanceStatus");
        this.getPendingBalanceStatus = getPendingBalanceStatus;
        this.pendingBalanceList = list;
        this.remoteStatus = obj;
    }

    public /* synthetic */ ActiveInitialBalanceData(String str, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : obj);
    }

    public final String getGetPendingBalanceStatus() {
        return this.getPendingBalanceStatus;
    }

    public final List<PendingBalanceList> getPendingBalanceList() {
        return this.pendingBalanceList;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
