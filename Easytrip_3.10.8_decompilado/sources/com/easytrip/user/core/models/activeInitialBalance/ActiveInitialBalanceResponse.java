package com.easytrip.user.core.models.activeInitialBalance;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveInitialBalanceResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceData;", "status", "remoteStatus", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceData;Ljava/lang/String;Ljava/lang/Object;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceData;", "getMessage", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ActiveInitialBalanceResponse {
    private final String code;
    private final ActiveInitialBalanceData data;
    private final String message;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;
    private final String status;
    private final boolean success;

    public static /* synthetic */ ActiveInitialBalanceResponse copy$default(ActiveInitialBalanceResponse activeInitialBalanceResponse, boolean z, String str, String str2, ActiveInitialBalanceData activeInitialBalanceData, String str3, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = activeInitialBalanceResponse.success;
        }
        if ((i & 2) != 0) {
            str = activeInitialBalanceResponse.code;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = activeInitialBalanceResponse.message;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            activeInitialBalanceData = activeInitialBalanceResponse.data;
        }
        ActiveInitialBalanceData activeInitialBalanceData2 = activeInitialBalanceData;
        if ((i & 16) != 0) {
            str3 = activeInitialBalanceResponse.status;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            obj = activeInitialBalanceResponse.remoteStatus;
        }
        return activeInitialBalanceResponse.copy(z, str4, str5, activeInitialBalanceData2, str6, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component4, reason: from getter */
    public final ActiveInitialBalanceData getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final ActiveInitialBalanceResponse copy(boolean success, String code, String message, ActiveInitialBalanceData data, String status, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new ActiveInitialBalanceResponse(success, code, message, data, status, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveInitialBalanceResponse)) {
            return false;
        }
        ActiveInitialBalanceResponse activeInitialBalanceResponse = (ActiveInitialBalanceResponse) other;
        return this.success == activeInitialBalanceResponse.success && Intrinsics.areEqual(this.code, activeInitialBalanceResponse.code) && Intrinsics.areEqual(this.message, activeInitialBalanceResponse.message) && Intrinsics.areEqual(this.data, activeInitialBalanceResponse.data) && Intrinsics.areEqual(this.status, activeInitialBalanceResponse.status) && Intrinsics.areEqual(this.remoteStatus, activeInitialBalanceResponse.remoteStatus);
    }

    public int hashCode() {
        int m = ((Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.code.hashCode()) * 31;
        String str = this.message;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        ActiveInitialBalanceData activeInitialBalanceData = this.data;
        int hashCode2 = (hashCode + (activeInitialBalanceData == null ? 0 : activeInitialBalanceData.hashCode())) * 31;
        String str2 = this.status;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.remoteStatus;
        return hashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "ActiveInitialBalanceResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", status=" + this.status + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public ActiveInitialBalanceResponse(boolean z, String code, String str, ActiveInitialBalanceData activeInitialBalanceData, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.success = z;
        this.code = code;
        this.message = str;
        this.data = activeInitialBalanceData;
        this.status = str2;
        this.remoteStatus = obj;
    }

    public /* synthetic */ ActiveInitialBalanceResponse(boolean z, String str, String str2, ActiveInitialBalanceData activeInitialBalanceData, String str3, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : activeInitialBalanceData, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : obj);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ActiveInitialBalanceData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
