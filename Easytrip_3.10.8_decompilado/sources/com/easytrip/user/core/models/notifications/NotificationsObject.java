package com.easytrip.user.core.models.notifications;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationsObject.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/notifications/NotificationsObject;", "", "pushId", "", "pushDateSent", "pushText", "remoteStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPushDateSent", "()Ljava/lang/String;", "getPushId", "getPushText", "getRemoteStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NotificationsObject {

    @SerializedName("PushDateSent")
    private final String pushDateSent;

    @SerializedName("PushId")
    private final String pushId;

    @SerializedName("PushText")
    private final String pushText;

    @SerializedName("RemoteStatus")
    private final String remoteStatus;

    public NotificationsObject() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ NotificationsObject copy$default(NotificationsObject notificationsObject, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = notificationsObject.pushId;
        }
        if ((i & 2) != 0) {
            str2 = notificationsObject.pushDateSent;
        }
        if ((i & 4) != 0) {
            str3 = notificationsObject.pushText;
        }
        if ((i & 8) != 0) {
            str4 = notificationsObject.remoteStatus;
        }
        return notificationsObject.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPushId() {
        return this.pushId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPushDateSent() {
        return this.pushDateSent;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPushText() {
        return this.pushText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRemoteStatus() {
        return this.remoteStatus;
    }

    public final NotificationsObject copy(String pushId, String pushDateSent, String pushText, String remoteStatus) {
        return new NotificationsObject(pushId, pushDateSent, pushText, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationsObject)) {
            return false;
        }
        NotificationsObject notificationsObject = (NotificationsObject) other;
        return Intrinsics.areEqual(this.pushId, notificationsObject.pushId) && Intrinsics.areEqual(this.pushDateSent, notificationsObject.pushDateSent) && Intrinsics.areEqual(this.pushText, notificationsObject.pushText) && Intrinsics.areEqual(this.remoteStatus, notificationsObject.remoteStatus);
    }

    public int hashCode() {
        String str = this.pushId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pushDateSent;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pushText;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.remoteStatus;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NotificationsObject(pushId=" + this.pushId + ", pushDateSent=" + this.pushDateSent + ", pushText=" + this.pushText + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public NotificationsObject(String str, String str2, String str3, String str4) {
        this.pushId = str;
        this.pushDateSent = str2;
        this.pushText = str3;
        this.remoteStatus = str4;
    }

    public /* synthetic */ NotificationsObject(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getPushId() {
        return this.pushId;
    }

    public final String getPushDateSent() {
        return this.pushDateSent;
    }

    public final String getPushText() {
        return this.pushText;
    }

    public final String getRemoteStatus() {
        return this.remoteStatus;
    }
}
