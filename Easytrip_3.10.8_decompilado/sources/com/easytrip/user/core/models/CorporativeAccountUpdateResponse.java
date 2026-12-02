package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporativeAccountUpdateResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/CorporativeAccountUpdateResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/CorporativeAccountUpdateData;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/CorporativeAccountUpdateData;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/CorporativeAccountUpdateData;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CorporativeAccountUpdateResponse {
    private final String code;
    private final CorporativeAccountUpdateData data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ CorporativeAccountUpdateResponse copy$default(CorporativeAccountUpdateResponse corporativeAccountUpdateResponse, boolean z, String str, String str2, CorporativeAccountUpdateData corporativeAccountUpdateData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = corporativeAccountUpdateResponse.success;
        }
        if ((i & 2) != 0) {
            str = corporativeAccountUpdateResponse.code;
        }
        if ((i & 4) != 0) {
            str2 = corporativeAccountUpdateResponse.message;
        }
        if ((i & 8) != 0) {
            corporativeAccountUpdateData = corporativeAccountUpdateResponse.data;
        }
        return corporativeAccountUpdateResponse.copy(z, str, str2, corporativeAccountUpdateData);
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
    public final CorporativeAccountUpdateData getData() {
        return this.data;
    }

    public final CorporativeAccountUpdateResponse copy(boolean success, String code, String message, CorporativeAccountUpdateData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new CorporativeAccountUpdateResponse(success, code, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporativeAccountUpdateResponse)) {
            return false;
        }
        CorporativeAccountUpdateResponse corporativeAccountUpdateResponse = (CorporativeAccountUpdateResponse) other;
        return this.success == corporativeAccountUpdateResponse.success && Intrinsics.areEqual(this.code, corporativeAccountUpdateResponse.code) && Intrinsics.areEqual(this.message, corporativeAccountUpdateResponse.message) && Intrinsics.areEqual(this.data, corporativeAccountUpdateResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "CorporativeAccountUpdateResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public CorporativeAccountUpdateResponse(boolean z, String str, String str2, CorporativeAccountUpdateData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.code = str;
        this.message = str2;
        this.data = data;
    }

    public /* synthetic */ CorporativeAccountUpdateResponse(boolean z, String str, String str2, CorporativeAccountUpdateData corporativeAccountUpdateData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, corporativeAccountUpdateData);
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

    public final CorporativeAccountUpdateData getData() {
        return this.data;
    }
}
