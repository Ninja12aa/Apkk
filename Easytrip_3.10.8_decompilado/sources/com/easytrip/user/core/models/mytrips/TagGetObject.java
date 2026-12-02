package com.easytrip.user.core.models.mytrips;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagGetObject.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/TagGetObject;", "Ljava/io/Serializable;", "remoteStatus", "", "getAccountTagStatus", "", "accountTagList", "", "Lcom/easytrip/user/core/models/mytrips/AccountTagInsideTagGet;", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;)V", "getAccountTagList", "()Ljava/util/List;", "getGetAccountTagStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagGetObject implements Serializable {

    @SerializedName("AccountTagList")
    private final List<AccountTagInsideTagGet> accountTagList;

    @SerializedName("GetAccountTagStatus")
    private final String getAccountTagStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TagGetObject copy$default(TagGetObject tagGetObject, Object obj, String str, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = tagGetObject.remoteStatus;
        }
        if ((i & 2) != 0) {
            str = tagGetObject.getAccountTagStatus;
        }
        if ((i & 4) != 0) {
            list = tagGetObject.accountTagList;
        }
        return tagGetObject.copy(obj, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getGetAccountTagStatus() {
        return this.getAccountTagStatus;
    }

    public final List<AccountTagInsideTagGet> component3() {
        return this.accountTagList;
    }

    public final TagGetObject copy(Object remoteStatus, String getAccountTagStatus, List<AccountTagInsideTagGet> accountTagList) {
        Intrinsics.checkNotNullParameter(getAccountTagStatus, "getAccountTagStatus");
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        return new TagGetObject(remoteStatus, getAccountTagStatus, accountTagList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagGetObject)) {
            return false;
        }
        TagGetObject tagGetObject = (TagGetObject) other;
        return Intrinsics.areEqual(this.remoteStatus, tagGetObject.remoteStatus) && Intrinsics.areEqual(this.getAccountTagStatus, tagGetObject.getAccountTagStatus) && Intrinsics.areEqual(this.accountTagList, tagGetObject.accountTagList);
    }

    public int hashCode() {
        Object obj = this.remoteStatus;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + this.getAccountTagStatus.hashCode()) * 31) + this.accountTagList.hashCode();
    }

    public String toString() {
        return "TagGetObject(remoteStatus=" + this.remoteStatus + ", getAccountTagStatus=" + this.getAccountTagStatus + ", accountTagList=" + this.accountTagList + ")";
    }

    public TagGetObject(Object obj, String getAccountTagStatus, List<AccountTagInsideTagGet> accountTagList) {
        Intrinsics.checkNotNullParameter(getAccountTagStatus, "getAccountTagStatus");
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        this.remoteStatus = obj;
        this.getAccountTagStatus = getAccountTagStatus;
        this.accountTagList = accountTagList;
    }

    public /* synthetic */ TagGetObject(Object obj, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, str, list);
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getGetAccountTagStatus() {
        return this.getAccountTagStatus;
    }

    public final List<AccountTagInsideTagGet> getAccountTagList() {
        return this.accountTagList;
    }
}
