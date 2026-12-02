package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelTagResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/CancelTagResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/UpdateTagData;", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "(ZLcom/easytrip/user/core/models/UpdateTagData;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/UpdateTagData;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CancelTagResponse {
    private final String code;
    private final UpdateTagData data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ CancelTagResponse copy$default(CancelTagResponse cancelTagResponse, boolean z, UpdateTagData updateTagData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cancelTagResponse.success;
        }
        if ((i & 2) != 0) {
            updateTagData = cancelTagResponse.data;
        }
        if ((i & 4) != 0) {
            str = cancelTagResponse.code;
        }
        if ((i & 8) != 0) {
            str2 = cancelTagResponse.message;
        }
        return cancelTagResponse.copy(z, updateTagData, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final UpdateTagData getData() {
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

    public final CancelTagResponse copy(boolean success, UpdateTagData data, String code, String message) {
        return new CancelTagResponse(success, data, code, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelTagResponse)) {
            return false;
        }
        CancelTagResponse cancelTagResponse = (CancelTagResponse) other;
        return this.success == cancelTagResponse.success && Intrinsics.areEqual(this.data, cancelTagResponse.data) && Intrinsics.areEqual(this.code, cancelTagResponse.code) && Intrinsics.areEqual(this.message, cancelTagResponse.message);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        UpdateTagData updateTagData = this.data;
        int hashCode = (m + (updateTagData == null ? 0 : updateTagData.hashCode())) * 31;
        String str = this.code;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CancelTagResponse(success=" + this.success + ", data=" + this.data + ", code=" + this.code + ", message=" + this.message + ")";
    }

    public CancelTagResponse(boolean z, UpdateTagData updateTagData, String str, String str2) {
        this.success = z;
        this.data = updateTagData;
        this.code = str;
        this.message = str2;
    }

    public /* synthetic */ CancelTagResponse(boolean z, UpdateTagData updateTagData, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : updateTagData, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final UpdateTagData getData() {
        return this.data;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }
}
