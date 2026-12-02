package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporativeAccountUpdateData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/core/models/CorporativeAccountUpdateData;", "", "status", "", "remoteStatus", "(Ljava/lang/String;Ljava/lang/Object;)V", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CorporativeAccountUpdateData {

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("Status")
    private final String status;

    public static /* synthetic */ CorporativeAccountUpdateData copy$default(CorporativeAccountUpdateData corporativeAccountUpdateData, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = corporativeAccountUpdateData.status;
        }
        if ((i & 2) != 0) {
            obj = corporativeAccountUpdateData.remoteStatus;
        }
        return corporativeAccountUpdateData.copy(str, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final CorporativeAccountUpdateData copy(String status, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new CorporativeAccountUpdateData(status, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporativeAccountUpdateData)) {
            return false;
        }
        CorporativeAccountUpdateData corporativeAccountUpdateData = (CorporativeAccountUpdateData) other;
        return Intrinsics.areEqual(this.status, corporativeAccountUpdateData.status) && Intrinsics.areEqual(this.remoteStatus, corporativeAccountUpdateData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "CorporativeAccountUpdateData(status=" + this.status + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public CorporativeAccountUpdateData(String status, Object obj) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.remoteStatus = obj;
    }

    public /* synthetic */ CorporativeAccountUpdateData(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : obj);
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
