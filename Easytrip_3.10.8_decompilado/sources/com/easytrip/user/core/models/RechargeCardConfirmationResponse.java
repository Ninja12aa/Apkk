package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeCardConfirmationResponse.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/RechargeCardConfirmationResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/RechargeCardConfirmationData;", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "errors", "Lcom/easytrip/user/core/models/ErrorsObject;", "(ZLcom/easytrip/user/core/models/RechargeCardConfirmationData;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/ErrorsObject;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/RechargeCardConfirmationData;", "getErrors", "()Lcom/easytrip/user/core/models/ErrorsObject;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargeCardConfirmationResponse {
    private final String code;
    private final RechargeCardConfirmationData data;
    private final ErrorsObject errors;
    private final String message;
    private final boolean success;

    public static /* synthetic */ RechargeCardConfirmationResponse copy$default(RechargeCardConfirmationResponse rechargeCardConfirmationResponse, boolean z, RechargeCardConfirmationData rechargeCardConfirmationData, String str, String str2, ErrorsObject errorsObject, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rechargeCardConfirmationResponse.success;
        }
        if ((i & 2) != 0) {
            rechargeCardConfirmationData = rechargeCardConfirmationResponse.data;
        }
        RechargeCardConfirmationData rechargeCardConfirmationData2 = rechargeCardConfirmationData;
        if ((i & 4) != 0) {
            str = rechargeCardConfirmationResponse.code;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = rechargeCardConfirmationResponse.message;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            errorsObject = rechargeCardConfirmationResponse.errors;
        }
        return rechargeCardConfirmationResponse.copy(z, rechargeCardConfirmationData2, str3, str4, errorsObject);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final RechargeCardConfirmationData getData() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component5, reason: from getter */
    public final ErrorsObject getErrors() {
        return this.errors;
    }

    public final RechargeCardConfirmationResponse copy(boolean success, RechargeCardConfirmationData data, String code, String message, ErrorsObject errors) {
        return new RechargeCardConfirmationResponse(success, data, code, message, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeCardConfirmationResponse)) {
            return false;
        }
        RechargeCardConfirmationResponse rechargeCardConfirmationResponse = (RechargeCardConfirmationResponse) other;
        return this.success == rechargeCardConfirmationResponse.success && Intrinsics.areEqual(this.data, rechargeCardConfirmationResponse.data) && Intrinsics.areEqual(this.code, rechargeCardConfirmationResponse.code) && Intrinsics.areEqual(this.message, rechargeCardConfirmationResponse.message) && Intrinsics.areEqual(this.errors, rechargeCardConfirmationResponse.errors);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        RechargeCardConfirmationData rechargeCardConfirmationData = this.data;
        int hashCode = (m + (rechargeCardConfirmationData == null ? 0 : rechargeCardConfirmationData.hashCode())) * 31;
        String str = this.code;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ErrorsObject errorsObject = this.errors;
        return hashCode3 + (errorsObject != null ? errorsObject.hashCode() : 0);
    }

    public String toString() {
        return "RechargeCardConfirmationResponse(success=" + this.success + ", data=" + this.data + ", code=" + this.code + ", message=" + this.message + ", errors=" + this.errors + ")";
    }

    public RechargeCardConfirmationResponse(boolean z, RechargeCardConfirmationData rechargeCardConfirmationData, String str, String str2, ErrorsObject errorsObject) {
        this.success = z;
        this.data = rechargeCardConfirmationData;
        this.code = str;
        this.message = str2;
        this.errors = errorsObject;
    }

    public /* synthetic */ RechargeCardConfirmationResponse(boolean z, RechargeCardConfirmationData rechargeCardConfirmationData, String str, String str2, ErrorsObject errorsObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : rechargeCardConfirmationData, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : errorsObject);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final RechargeCardConfirmationData getData() {
        return this.data;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ErrorsObject getErrors() {
        return this.errors;
    }
}
