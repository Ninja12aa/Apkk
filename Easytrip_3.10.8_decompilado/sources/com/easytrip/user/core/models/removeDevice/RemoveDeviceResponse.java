package com.easytrip.user.core.models.removeDevice;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoveDeviceResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/core/models/removeDevice/RemoveDeviceResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "data", "message", "(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RemoveDeviceResponse {
    private final String code;
    private final Object data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ RemoveDeviceResponse copy$default(RemoveDeviceResponse removeDeviceResponse, boolean z, String str, Object obj, String str2, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = removeDeviceResponse.success;
        }
        if ((i & 2) != 0) {
            str = removeDeviceResponse.code;
        }
        if ((i & 4) != 0) {
            obj = removeDeviceResponse.data;
        }
        if ((i & 8) != 0) {
            str2 = removeDeviceResponse.message;
        }
        return removeDeviceResponse.copy(z, str, obj, str2);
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
    public final Object getData() {
        return this.data;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final RemoveDeviceResponse copy(boolean success, String code, Object data, String message) {
        return new RemoveDeviceResponse(success, code, data, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoveDeviceResponse)) {
            return false;
        }
        RemoveDeviceResponse removeDeviceResponse = (RemoveDeviceResponse) other;
        return this.success == removeDeviceResponse.success && Intrinsics.areEqual(this.code, removeDeviceResponse.code) && Intrinsics.areEqual(this.data, removeDeviceResponse.data) && Intrinsics.areEqual(this.message, removeDeviceResponse.message);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.code;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.data;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.message;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RemoveDeviceResponse(success=" + this.success + ", code=" + this.code + ", data=" + this.data + ", message=" + this.message + ")";
    }

    public RemoveDeviceResponse(boolean z, String str, Object obj, String str2) {
        this.success = z;
        this.code = str;
        this.data = obj;
        this.message = str2;
    }

    public /* synthetic */ RemoveDeviceResponse(boolean z, String str, Object obj, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : str2);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }
}
