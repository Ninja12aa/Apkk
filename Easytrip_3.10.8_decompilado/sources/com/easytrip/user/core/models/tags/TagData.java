package com.easytrip.user.core.models.tags;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/tags/TagData;", "", "getAccountTagStatus", "", "accountTagObject", "Lcom/easytrip/user/core/models/tags/AccountTagObject;", "remoteStatus", "(Ljava/lang/String;Lcom/easytrip/user/core/models/tags/AccountTagObject;Ljava/lang/Object;)V", "getAccountTagObject", "()Lcom/easytrip/user/core/models/tags/AccountTagObject;", "getGetAccountTagStatus", "()Ljava/lang/String;", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagData {

    @SerializedName("AccountTagList")
    private final AccountTagObject accountTagObject;

    @SerializedName("GetAccountTagStatus")
    private final String getAccountTagStatus;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    public static /* synthetic */ TagData copy$default(TagData tagData, String str, AccountTagObject accountTagObject, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = tagData.getAccountTagStatus;
        }
        if ((i & 2) != 0) {
            accountTagObject = tagData.accountTagObject;
        }
        if ((i & 4) != 0) {
            obj = tagData.remoteStatus;
        }
        return tagData.copy(str, accountTagObject, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGetAccountTagStatus() {
        return this.getAccountTagStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final AccountTagObject getAccountTagObject() {
        return this.accountTagObject;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final TagData copy(String getAccountTagStatus, AccountTagObject accountTagObject, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(getAccountTagStatus, "getAccountTagStatus");
        Intrinsics.checkNotNullParameter(accountTagObject, "accountTagObject");
        return new TagData(getAccountTagStatus, accountTagObject, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagData)) {
            return false;
        }
        TagData tagData = (TagData) other;
        return Intrinsics.areEqual(this.getAccountTagStatus, tagData.getAccountTagStatus) && Intrinsics.areEqual(this.accountTagObject, tagData.accountTagObject) && Intrinsics.areEqual(this.remoteStatus, tagData.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((this.getAccountTagStatus.hashCode() * 31) + this.accountTagObject.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "TagData(getAccountTagStatus=" + this.getAccountTagStatus + ", accountTagObject=" + this.accountTagObject + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public TagData(String getAccountTagStatus, AccountTagObject accountTagObject, Object obj) {
        Intrinsics.checkNotNullParameter(getAccountTagStatus, "getAccountTagStatus");
        Intrinsics.checkNotNullParameter(accountTagObject, "accountTagObject");
        this.getAccountTagStatus = getAccountTagStatus;
        this.accountTagObject = accountTagObject;
        this.remoteStatus = obj;
    }

    public /* synthetic */ TagData(String str, AccountTagObject accountTagObject, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, accountTagObject, (i & 4) != 0 ? null : obj);
    }

    public final String getGetAccountTagStatus() {
        return this.getAccountTagStatus;
    }

    public final AccountTagObject getAccountTagObject() {
        return this.accountTagObject;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
