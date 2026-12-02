package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalAccountUpdateResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/PersonalAccountUpdateResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "errors", "Lcom/easytrip/user/core/models/ErrorsPersonalAccountUpdate;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/ErrorsPersonalAccountUpdate;)V", "getCode", "()Ljava/lang/String;", "getErrors", "()Lcom/easytrip/user/core/models/ErrorsPersonalAccountUpdate;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PersonalAccountUpdateResponse {
    private final String code;
    private final ErrorsPersonalAccountUpdate errors;
    private final String message;
    private final boolean success;

    public static /* synthetic */ PersonalAccountUpdateResponse copy$default(PersonalAccountUpdateResponse personalAccountUpdateResponse, boolean z, String str, String str2, ErrorsPersonalAccountUpdate errorsPersonalAccountUpdate, int i, Object obj) {
        if ((i & 1) != 0) {
            z = personalAccountUpdateResponse.success;
        }
        if ((i & 2) != 0) {
            str = personalAccountUpdateResponse.code;
        }
        if ((i & 4) != 0) {
            str2 = personalAccountUpdateResponse.message;
        }
        if ((i & 8) != 0) {
            errorsPersonalAccountUpdate = personalAccountUpdateResponse.errors;
        }
        return personalAccountUpdateResponse.copy(z, str, str2, errorsPersonalAccountUpdate);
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
    public final ErrorsPersonalAccountUpdate getErrors() {
        return this.errors;
    }

    public final PersonalAccountUpdateResponse copy(boolean success, String code, String message, ErrorsPersonalAccountUpdate errors) {
        return new PersonalAccountUpdateResponse(success, code, message, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalAccountUpdateResponse)) {
            return false;
        }
        PersonalAccountUpdateResponse personalAccountUpdateResponse = (PersonalAccountUpdateResponse) other;
        return this.success == personalAccountUpdateResponse.success && Intrinsics.areEqual(this.code, personalAccountUpdateResponse.code) && Intrinsics.areEqual(this.message, personalAccountUpdateResponse.message) && Intrinsics.areEqual(this.errors, personalAccountUpdateResponse.errors);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ErrorsPersonalAccountUpdate errorsPersonalAccountUpdate = this.errors;
        return hashCode2 + (errorsPersonalAccountUpdate != null ? errorsPersonalAccountUpdate.hashCode() : 0);
    }

    public String toString() {
        return "PersonalAccountUpdateResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", errors=" + this.errors + ")";
    }

    public PersonalAccountUpdateResponse(boolean z, String str, String str2, ErrorsPersonalAccountUpdate errorsPersonalAccountUpdate) {
        this.success = z;
        this.code = str;
        this.message = str2;
        this.errors = errorsPersonalAccountUpdate;
    }

    public /* synthetic */ PersonalAccountUpdateResponse(boolean z, String str, String str2, ErrorsPersonalAccountUpdate errorsPersonalAccountUpdate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : errorsPersonalAccountUpdate);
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

    public final ErrorsPersonalAccountUpdate getErrors() {
        return this.errors;
    }
}
