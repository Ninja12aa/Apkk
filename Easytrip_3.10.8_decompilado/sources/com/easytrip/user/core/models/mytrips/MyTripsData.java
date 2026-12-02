package com.easytrip.user.core.models.mytrips;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyTripsData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/MyTripsData;", "Ljava/io/Serializable;", "remoteStatus", "", "getAccountPassageStatus", "", "accountPassageList", "Lcom/easytrip/user/core/models/mytrips/AccountPassageObject;", "tagGet", "Lcom/easytrip/user/core/models/mytrips/TagGetObject;", "(Ljava/lang/Object;Ljava/lang/String;Lcom/easytrip/user/core/models/mytrips/AccountPassageObject;Lcom/easytrip/user/core/models/mytrips/TagGetObject;)V", "getAccountPassageList", "()Lcom/easytrip/user/core/models/mytrips/AccountPassageObject;", "getGetAccountPassageStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "getTagGet", "()Lcom/easytrip/user/core/models/mytrips/TagGetObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MyTripsData implements Serializable {

    @SerializedName("AccountPassageList")
    private final AccountPassageObject accountPassageList;

    @SerializedName("GetAccountPassageStatus")
    private final String getAccountPassageStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("TagGet")
    private final TagGetObject tagGet;

    public static /* synthetic */ MyTripsData copy$default(MyTripsData myTripsData, Object obj, String str, AccountPassageObject accountPassageObject, TagGetObject tagGetObject, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = myTripsData.remoteStatus;
        }
        if ((i & 2) != 0) {
            str = myTripsData.getAccountPassageStatus;
        }
        if ((i & 4) != 0) {
            accountPassageObject = myTripsData.accountPassageList;
        }
        if ((i & 8) != 0) {
            tagGetObject = myTripsData.tagGet;
        }
        return myTripsData.copy(obj, str, accountPassageObject, tagGetObject);
    }

    /* renamed from: component1, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getGetAccountPassageStatus() {
        return this.getAccountPassageStatus;
    }

    /* renamed from: component3, reason: from getter */
    public final AccountPassageObject getAccountPassageList() {
        return this.accountPassageList;
    }

    /* renamed from: component4, reason: from getter */
    public final TagGetObject getTagGet() {
        return this.tagGet;
    }

    public final MyTripsData copy(Object remoteStatus, String getAccountPassageStatus, AccountPassageObject accountPassageList, TagGetObject tagGet) {
        Intrinsics.checkNotNullParameter(getAccountPassageStatus, "getAccountPassageStatus");
        Intrinsics.checkNotNullParameter(accountPassageList, "accountPassageList");
        Intrinsics.checkNotNullParameter(tagGet, "tagGet");
        return new MyTripsData(remoteStatus, getAccountPassageStatus, accountPassageList, tagGet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyTripsData)) {
            return false;
        }
        MyTripsData myTripsData = (MyTripsData) other;
        return Intrinsics.areEqual(this.remoteStatus, myTripsData.remoteStatus) && Intrinsics.areEqual(this.getAccountPassageStatus, myTripsData.getAccountPassageStatus) && Intrinsics.areEqual(this.accountPassageList, myTripsData.accountPassageList) && Intrinsics.areEqual(this.tagGet, myTripsData.tagGet);
    }

    public int hashCode() {
        Object obj = this.remoteStatus;
        return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.getAccountPassageStatus.hashCode()) * 31) + this.accountPassageList.hashCode()) * 31) + this.tagGet.hashCode();
    }

    public String toString() {
        return "MyTripsData(remoteStatus=" + this.remoteStatus + ", getAccountPassageStatus=" + this.getAccountPassageStatus + ", accountPassageList=" + this.accountPassageList + ", tagGet=" + this.tagGet + ")";
    }

    public MyTripsData(Object obj, String getAccountPassageStatus, AccountPassageObject accountPassageList, TagGetObject tagGet) {
        Intrinsics.checkNotNullParameter(getAccountPassageStatus, "getAccountPassageStatus");
        Intrinsics.checkNotNullParameter(accountPassageList, "accountPassageList");
        Intrinsics.checkNotNullParameter(tagGet, "tagGet");
        this.remoteStatus = obj;
        this.getAccountPassageStatus = getAccountPassageStatus;
        this.accountPassageList = accountPassageList;
        this.tagGet = tagGet;
    }

    public /* synthetic */ MyTripsData(Object obj, String str, AccountPassageObject accountPassageObject, TagGetObject tagGetObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, str, accountPassageObject, tagGetObject);
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getGetAccountPassageStatus() {
        return this.getAccountPassageStatus;
    }

    public final AccountPassageObject getAccountPassageList() {
        return this.accountPassageList;
    }

    public final TagGetObject getTagGet() {
        return this.tagGet;
    }
}
