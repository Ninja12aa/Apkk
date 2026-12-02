package com.easytrip.user.core.models.loginsocialfacebook;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginResponseFacebook.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/LoginResponseFacebook;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/loginsocialfacebook/DataObjectLoginFacebook;", "errors", "Lcom/easytrip/user/core/models/loginsocialfacebook/ErrorsLoginFacebook;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/loginsocialfacebook/DataObjectLoginFacebook;Lcom/easytrip/user/core/models/loginsocialfacebook/ErrorsLoginFacebook;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/loginsocialfacebook/DataObjectLoginFacebook;", "getErrors", "()Lcom/easytrip/user/core/models/loginsocialfacebook/ErrorsLoginFacebook;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LoginResponseFacebook {
    private final String code;
    private final DataObjectLoginFacebook data;
    private final ErrorsLoginFacebook errors;
    private final String message;
    private final boolean success;

    public static /* synthetic */ LoginResponseFacebook copy$default(LoginResponseFacebook loginResponseFacebook, boolean z, String str, String str2, DataObjectLoginFacebook dataObjectLoginFacebook, ErrorsLoginFacebook errorsLoginFacebook, int i, Object obj) {
        if ((i & 1) != 0) {
            z = loginResponseFacebook.success;
        }
        if ((i & 2) != 0) {
            str = loginResponseFacebook.code;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = loginResponseFacebook.message;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            dataObjectLoginFacebook = loginResponseFacebook.data;
        }
        DataObjectLoginFacebook dataObjectLoginFacebook2 = dataObjectLoginFacebook;
        if ((i & 16) != 0) {
            errorsLoginFacebook = loginResponseFacebook.errors;
        }
        return loginResponseFacebook.copy(z, str3, str4, dataObjectLoginFacebook2, errorsLoginFacebook);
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
    public final DataObjectLoginFacebook getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final ErrorsLoginFacebook getErrors() {
        return this.errors;
    }

    public final LoginResponseFacebook copy(boolean success, String code, String message, DataObjectLoginFacebook data, ErrorsLoginFacebook errors) {
        return new LoginResponseFacebook(success, code, message, data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResponseFacebook)) {
            return false;
        }
        LoginResponseFacebook loginResponseFacebook = (LoginResponseFacebook) other;
        return this.success == loginResponseFacebook.success && Intrinsics.areEqual(this.code, loginResponseFacebook.code) && Intrinsics.areEqual(this.message, loginResponseFacebook.message) && Intrinsics.areEqual(this.data, loginResponseFacebook.data) && Intrinsics.areEqual(this.errors, loginResponseFacebook.errors);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DataObjectLoginFacebook dataObjectLoginFacebook = this.data;
        int hashCode3 = (hashCode2 + (dataObjectLoginFacebook == null ? 0 : dataObjectLoginFacebook.hashCode())) * 31;
        ErrorsLoginFacebook errorsLoginFacebook = this.errors;
        return hashCode3 + (errorsLoginFacebook != null ? errorsLoginFacebook.hashCode() : 0);
    }

    public String toString() {
        return "LoginResponseFacebook(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", errors=" + this.errors + ")";
    }

    public LoginResponseFacebook(boolean z, String str, String str2, DataObjectLoginFacebook dataObjectLoginFacebook, ErrorsLoginFacebook errorsLoginFacebook) {
        this.success = z;
        this.code = str;
        this.message = str2;
        this.data = dataObjectLoginFacebook;
        this.errors = errorsLoginFacebook;
    }

    public /* synthetic */ LoginResponseFacebook(boolean z, String str, String str2, DataObjectLoginFacebook dataObjectLoginFacebook, ErrorsLoginFacebook errorsLoginFacebook, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : dataObjectLoginFacebook, errorsLoginFacebook);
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

    public final DataObjectLoginFacebook getData() {
        return this.data;
    }

    public final ErrorsLoginFacebook getErrors() {
        return this.errors;
    }
}
