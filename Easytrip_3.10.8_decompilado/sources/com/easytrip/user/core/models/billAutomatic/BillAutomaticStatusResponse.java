package com.easytrip.user.core.models.billAutomatic;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillAutomaticStatusResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;", "status", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;", "getMessage", "getStatus", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;Ljava/lang/String;)Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillAutomaticStatusResponse {
    private final String code;
    private final BillAutomaticStatusData data;
    private final String message;
    private final String status;
    private final Boolean success;

    public BillAutomaticStatusResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ BillAutomaticStatusResponse copy$default(BillAutomaticStatusResponse billAutomaticStatusResponse, Boolean bool, String str, String str2, BillAutomaticStatusData billAutomaticStatusData, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = billAutomaticStatusResponse.success;
        }
        if ((i & 2) != 0) {
            str = billAutomaticStatusResponse.code;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = billAutomaticStatusResponse.message;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            billAutomaticStatusData = billAutomaticStatusResponse.data;
        }
        BillAutomaticStatusData billAutomaticStatusData2 = billAutomaticStatusData;
        if ((i & 16) != 0) {
            str3 = billAutomaticStatusResponse.status;
        }
        return billAutomaticStatusResponse.copy(bool, str4, str5, billAutomaticStatusData2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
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
    public final BillAutomaticStatusData getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final BillAutomaticStatusResponse copy(Boolean success, String code, String message, BillAutomaticStatusData data, String status) {
        return new BillAutomaticStatusResponse(success, code, message, data, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillAutomaticStatusResponse)) {
            return false;
        }
        BillAutomaticStatusResponse billAutomaticStatusResponse = (BillAutomaticStatusResponse) other;
        return Intrinsics.areEqual(this.success, billAutomaticStatusResponse.success) && Intrinsics.areEqual(this.code, billAutomaticStatusResponse.code) && Intrinsics.areEqual(this.message, billAutomaticStatusResponse.message) && Intrinsics.areEqual(this.data, billAutomaticStatusResponse.data) && Intrinsics.areEqual(this.status, billAutomaticStatusResponse.status);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BillAutomaticStatusData billAutomaticStatusData = this.data;
        int hashCode4 = (hashCode3 + (billAutomaticStatusData == null ? 0 : billAutomaticStatusData.hashCode())) * 31;
        String str3 = this.status;
        return hashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BillAutomaticStatusResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", status=" + this.status + ")";
    }

    public BillAutomaticStatusResponse(Boolean bool, String str, String str2, BillAutomaticStatusData billAutomaticStatusData, String str3) {
        this.success = bool;
        this.code = str;
        this.message = str2;
        this.data = billAutomaticStatusData;
        this.status = str3;
    }

    public /* synthetic */ BillAutomaticStatusResponse(Boolean bool, String str, String str2, BillAutomaticStatusData billAutomaticStatusData, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : billAutomaticStatusData, (i & 16) != 0 ? null : str3);
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final BillAutomaticStatusData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }
}
