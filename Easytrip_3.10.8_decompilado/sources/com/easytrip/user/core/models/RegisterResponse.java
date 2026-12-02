package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterResponse.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/RegisterResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/DataRegistesResponse;", "errors", "Lcom/easytrip/user/core/models/ErrorsRegister;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/DataRegistesResponse;Lcom/easytrip/user/core/models/ErrorsRegister;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/DataRegistesResponse;", "getErrors", "()Lcom/easytrip/user/core/models/ErrorsRegister;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterResponse {
    private final String code;
    private final DataRegistesResponse data;
    private final ErrorsRegister errors;
    private final String message;
    private final boolean success;

    public static /* synthetic */ RegisterResponse copy$default(RegisterResponse registerResponse, boolean z, String str, String str2, DataRegistesResponse dataRegistesResponse, ErrorsRegister errorsRegister, int i, Object obj) {
        if ((i & 1) != 0) {
            z = registerResponse.success;
        }
        if ((i & 2) != 0) {
            str = registerResponse.code;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = registerResponse.message;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            dataRegistesResponse = registerResponse.data;
        }
        DataRegistesResponse dataRegistesResponse2 = dataRegistesResponse;
        if ((i & 16) != 0) {
            errorsRegister = registerResponse.errors;
        }
        return registerResponse.copy(z, str3, str4, dataRegistesResponse2, errorsRegister);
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
    public final DataRegistesResponse getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final ErrorsRegister getErrors() {
        return this.errors;
    }

    public final RegisterResponse copy(boolean success, String code, String message, DataRegistesResponse data, ErrorsRegister errors) {
        return new RegisterResponse(success, code, message, data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterResponse)) {
            return false;
        }
        RegisterResponse registerResponse = (RegisterResponse) other;
        return this.success == registerResponse.success && Intrinsics.areEqual(this.code, registerResponse.code) && Intrinsics.areEqual(this.message, registerResponse.message) && Intrinsics.areEqual(this.data, registerResponse.data) && Intrinsics.areEqual(this.errors, registerResponse.errors);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DataRegistesResponse dataRegistesResponse = this.data;
        int hashCode3 = (hashCode2 + (dataRegistesResponse == null ? 0 : dataRegistesResponse.hashCode())) * 31;
        ErrorsRegister errorsRegister = this.errors;
        return hashCode3 + (errorsRegister != null ? errorsRegister.hashCode() : 0);
    }

    public String toString() {
        return "RegisterResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", errors=" + this.errors + ")";
    }

    public RegisterResponse(boolean z, String str, String str2, DataRegistesResponse dataRegistesResponse, ErrorsRegister errorsRegister) {
        this.success = z;
        this.code = str;
        this.message = str2;
        this.data = dataRegistesResponse;
        this.errors = errorsRegister;
    }

    public /* synthetic */ RegisterResponse(boolean z, String str, String str2, DataRegistesResponse dataRegistesResponse, ErrorsRegister errorsRegister, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : dataRegistesResponse, (i & 16) != 0 ? null : errorsRegister);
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

    public final DataRegistesResponse getData() {
        return this.data;
    }

    public final ErrorsRegister getErrors() {
        return this.errors;
    }
}
