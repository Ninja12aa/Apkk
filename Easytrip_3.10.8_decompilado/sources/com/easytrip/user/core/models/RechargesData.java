package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargesData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/core/models/RechargesData;", "Ljava/io/Serializable;", "getAccountOperationStatus", "", "accountOperationList", "", "Lcom/easytrip/user/core/models/AccountOperation;", "remoteStatus", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)V", "getAccountOperationList", "()Ljava/util/List;", "getGetAccountOperationStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargesData implements Serializable {

    @SerializedName("AccountOperationList")
    private final List<AccountOperation> accountOperationList;

    @SerializedName("GetAccountOperationStatus")
    private final String getAccountOperationStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RechargesData copy$default(RechargesData rechargesData, String str, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = rechargesData.getAccountOperationStatus;
        }
        if ((i & 2) != 0) {
            list = rechargesData.accountOperationList;
        }
        if ((i & 4) != 0) {
            obj = rechargesData.remoteStatus;
        }
        return rechargesData.copy(str, list, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountOperationStatus() {
        return this.getAccountOperationStatus;
    }

    public final List<AccountOperation> component2() {
        return this.accountOperationList;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final RechargesData copy(String getAccountOperationStatus, List<AccountOperation> accountOperationList, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getAccountOperationStatus, "getAccountOperationStatus");
        Intrinsics.checkNotNullParameter(accountOperationList, "accountOperationList");
        return new RechargesData(getAccountOperationStatus, accountOperationList, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargesData)) {
            return false;
        }
        RechargesData rechargesData = (RechargesData) other;
        return Intrinsics.areEqual(this.getAccountOperationStatus, rechargesData.getAccountOperationStatus) && Intrinsics.areEqual(this.accountOperationList, rechargesData.accountOperationList) && Intrinsics.areEqual(this.remoteStatus, rechargesData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((this.getAccountOperationStatus.hashCode() * 31) + this.accountOperationList.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "RechargesData(getAccountOperationStatus=" + this.getAccountOperationStatus + ", accountOperationList=" + this.accountOperationList + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public RechargesData(String getAccountOperationStatus, List<AccountOperation> accountOperationList, Object obj) {
        Intrinsics.checkNotNullParameter(getAccountOperationStatus, "getAccountOperationStatus");
        Intrinsics.checkNotNullParameter(accountOperationList, "accountOperationList");
        this.getAccountOperationStatus = getAccountOperationStatus;
        this.accountOperationList = accountOperationList;
        this.remoteStatus = obj;
    }

    public /* synthetic */ RechargesData(String str, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : obj);
    }

    public final String getGetAccountOperationStatus() {
        return this.getAccountOperationStatus;
    }

    public final List<AccountOperation> getAccountOperationList() {
        return this.accountOperationList;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
