package com.easytrip.user.core.models.registerDevice;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDeviceResponse.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "data", "Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceData;", "status", "message", "errors", "Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceErrors;", "(ZLjava/lang/String;Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceData;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceErrors;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceData;", "getErrors", "()Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceErrors;", "getMessage", "getStatus", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterDeviceResponse {
    private final String code;
    private final RegisterDeviceData data;
    private final RegisterDeviceErrors errors;
    private final String message;
    private final String status;
    private final boolean success;

    public static /* synthetic */ RegisterDeviceResponse copy$default(RegisterDeviceResponse registerDeviceResponse, boolean z, String str, RegisterDeviceData registerDeviceData, String str2, String str3, RegisterDeviceErrors registerDeviceErrors, int i, Object obj) {
        if ((i & 1) != 0) {
            z = registerDeviceResponse.success;
        }
        if ((i & 2) != 0) {
            str = registerDeviceResponse.code;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            registerDeviceData = registerDeviceResponse.data;
        }
        RegisterDeviceData registerDeviceData2 = registerDeviceData;
        if ((i & 8) != 0) {
            str2 = registerDeviceResponse.status;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = registerDeviceResponse.message;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            registerDeviceErrors = registerDeviceResponse.errors;
        }
        return registerDeviceResponse.copy(z, str4, registerDeviceData2, str5, str6, registerDeviceErrors);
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
    public final RegisterDeviceData getData() {
        return this.data;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component6, reason: from getter */
    public final RegisterDeviceErrors getErrors() {
        return this.errors;
    }

    public final RegisterDeviceResponse copy(boolean success, String code, RegisterDeviceData data, String status, String message, RegisterDeviceErrors errors) {
        return new RegisterDeviceResponse(success, code, data, status, message, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterDeviceResponse)) {
            return false;
        }
        RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) other;
        return this.success == registerDeviceResponse.success && Intrinsics.areEqual(this.code, registerDeviceResponse.code) && Intrinsics.areEqual(this.data, registerDeviceResponse.data) && Intrinsics.areEqual(this.status, registerDeviceResponse.status) && Intrinsics.areEqual(this.message, registerDeviceResponse.message) && Intrinsics.areEqual(this.errors, registerDeviceResponse.errors);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        RegisterDeviceData registerDeviceData = this.data;
        int hashCode2 = (hashCode + (registerDeviceData == null ? 0 : registerDeviceData.hashCode())) * 31;
        String str2 = this.status;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RegisterDeviceErrors registerDeviceErrors = this.errors;
        return hashCode4 + (registerDeviceErrors != null ? registerDeviceErrors.hashCode() : 0);
    }

    public String toString() {
        return "RegisterDeviceResponse(success=" + this.success + ", code=" + this.code + ", data=" + this.data + ", status=" + this.status + ", message=" + this.message + ", errors=" + this.errors + ")";
    }

    public RegisterDeviceResponse(boolean z, String str, RegisterDeviceData registerDeviceData, String str2, String str3, RegisterDeviceErrors registerDeviceErrors) {
        this.success = z;
        this.code = str;
        this.data = registerDeviceData;
        this.status = str2;
        this.message = str3;
        this.errors = registerDeviceErrors;
    }

    public /* synthetic */ RegisterDeviceResponse(boolean z, String str, RegisterDeviceData registerDeviceData, String str2, String str3, RegisterDeviceErrors registerDeviceErrors, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : registerDeviceData, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) == 0 ? registerDeviceErrors : null);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final RegisterDeviceData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getMessage() {
        return this.message;
    }

    public final RegisterDeviceErrors getErrors() {
        return this.errors;
    }
}
