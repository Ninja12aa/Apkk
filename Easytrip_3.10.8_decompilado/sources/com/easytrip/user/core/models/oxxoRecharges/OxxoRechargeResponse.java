package com.easytrip.user.core.models.oxxoRecharges;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OxxoRechargeResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeData;", "status", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeData;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeData;", "getMessage", "getStatus", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OxxoRechargeResponse {
    private final String code;
    private final OxxoRechargeData data;
    private final String message;
    private final String status;
    private final boolean success;

    public static /* synthetic */ OxxoRechargeResponse copy$default(OxxoRechargeResponse oxxoRechargeResponse, boolean z, String str, String str2, OxxoRechargeData oxxoRechargeData, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = oxxoRechargeResponse.success;
        }
        if ((i & 2) != 0) {
            str = oxxoRechargeResponse.code;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = oxxoRechargeResponse.message;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            oxxoRechargeData = oxxoRechargeResponse.data;
        }
        OxxoRechargeData oxxoRechargeData2 = oxxoRechargeData;
        if ((i & 16) != 0) {
            str3 = oxxoRechargeResponse.status;
        }
        return oxxoRechargeResponse.copy(z, str4, str5, oxxoRechargeData2, str3);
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
    public final OxxoRechargeData getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final OxxoRechargeResponse copy(boolean success, String code, String message, OxxoRechargeData data, String status) {
        return new OxxoRechargeResponse(success, code, message, data, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OxxoRechargeResponse)) {
            return false;
        }
        OxxoRechargeResponse oxxoRechargeResponse = (OxxoRechargeResponse) other;
        return this.success == oxxoRechargeResponse.success && Intrinsics.areEqual(this.code, oxxoRechargeResponse.code) && Intrinsics.areEqual(this.message, oxxoRechargeResponse.message) && Intrinsics.areEqual(this.data, oxxoRechargeResponse.data) && Intrinsics.areEqual(this.status, oxxoRechargeResponse.status);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OxxoRechargeData oxxoRechargeData = this.data;
        int hashCode3 = (hashCode2 + (oxxoRechargeData == null ? 0 : oxxoRechargeData.hashCode())) * 31;
        String str3 = this.status;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OxxoRechargeResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", status=" + this.status + ")";
    }

    public OxxoRechargeResponse(boolean z, String str, String str2, OxxoRechargeData oxxoRechargeData, String str3) {
        this.success = z;
        this.code = str;
        this.message = str2;
        this.data = oxxoRechargeData;
        this.status = str3;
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

    public final OxxoRechargeData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }
}
