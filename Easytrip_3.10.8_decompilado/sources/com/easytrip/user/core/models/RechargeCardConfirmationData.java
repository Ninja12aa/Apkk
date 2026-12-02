package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeCardConfirmationData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/RechargeCardConfirmationData;", "", "status", "", "paymentIntentJSON", "remoteStatus", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getPaymentIntentJSON", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargeCardConfirmationData {

    @SerializedName("Message")
    private final String message;

    @SerializedName("paymentIntentJSON")
    private final String paymentIntentJSON;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("status")
    private final String status;

    public RechargeCardConfirmationData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RechargeCardConfirmationData copy$default(RechargeCardConfirmationData rechargeCardConfirmationData, String str, String str2, Object obj, String str3, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = rechargeCardConfirmationData.status;
        }
        if ((i & 2) != 0) {
            str2 = rechargeCardConfirmationData.paymentIntentJSON;
        }
        if ((i & 4) != 0) {
            obj = rechargeCardConfirmationData.remoteStatus;
        }
        if ((i & 8) != 0) {
            str3 = rechargeCardConfirmationData.message;
        }
        return rechargeCardConfirmationData.copy(str, str2, obj, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPaymentIntentJSON() {
        return this.paymentIntentJSON;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final RechargeCardConfirmationData copy(String status, String paymentIntentJSON, Object remoteStatus, String message) {
        return new RechargeCardConfirmationData(status, paymentIntentJSON, remoteStatus, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeCardConfirmationData)) {
            return false;
        }
        RechargeCardConfirmationData rechargeCardConfirmationData = (RechargeCardConfirmationData) other;
        return Intrinsics.areEqual(this.status, rechargeCardConfirmationData.status) && Intrinsics.areEqual(this.paymentIntentJSON, rechargeCardConfirmationData.paymentIntentJSON) && Intrinsics.areEqual(this.remoteStatus, rechargeCardConfirmationData.remoteStatus) && Intrinsics.areEqual(this.message, rechargeCardConfirmationData.message);
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paymentIntentJSON;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.remoteStatus;
        int hashCode3 = (hashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.message;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RechargeCardConfirmationData(status=" + this.status + ", paymentIntentJSON=" + this.paymentIntentJSON + ", remoteStatus=" + this.remoteStatus + ", message=" + this.message + ")";
    }

    public RechargeCardConfirmationData(String str, String str2, Object obj, String str3) {
        this.status = str;
        this.paymentIntentJSON = str2;
        this.remoteStatus = obj;
        this.message = str3;
    }

    public /* synthetic */ RechargeCardConfirmationData(String str, String str2, Object obj, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : str3);
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getPaymentIntentJSON() {
        return this.paymentIntentJSON;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getMessage() {
        return this.message;
    }
}
