package com.easytrip.user.core.models.limitBalance;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LimitBalanceResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/limitBalance/LimitBalanceResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/limitBalance/LimitBalanceData;", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/limitBalance/LimitBalanceData;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/limitBalance/LimitBalanceData;", "getMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LimitBalanceResponse {
    private final String code;
    private final LimitBalanceData data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ LimitBalanceResponse copy$default(LimitBalanceResponse limitBalanceResponse, boolean z, String str, String str2, LimitBalanceData limitBalanceData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = limitBalanceResponse.success;
        }
        if ((i & 2) != 0) {
            str = limitBalanceResponse.code;
        }
        if ((i & 4) != 0) {
            str2 = limitBalanceResponse.message;
        }
        if ((i & 8) != 0) {
            limitBalanceData = limitBalanceResponse.data;
        }
        return limitBalanceResponse.copy(z, str, str2, limitBalanceData);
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
    public final LimitBalanceData getData() {
        return this.data;
    }

    public final LimitBalanceResponse copy(boolean success, String code, String message, LimitBalanceData data) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        return new LimitBalanceResponse(success, code, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LimitBalanceResponse)) {
            return false;
        }
        LimitBalanceResponse limitBalanceResponse = (LimitBalanceResponse) other;
        return this.success == limitBalanceResponse.success && Intrinsics.areEqual(this.code, limitBalanceResponse.code) && Intrinsics.areEqual(this.message, limitBalanceResponse.message) && Intrinsics.areEqual(this.data, limitBalanceResponse.data);
    }

    public int hashCode() {
        return (((((Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.code.hashCode()) * 31) + this.message.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "LimitBalanceResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public LimitBalanceResponse(boolean z, String code, String message, LimitBalanceData data) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.code = code;
        this.message = message;
        this.data = data;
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

    public final LimitBalanceData getData() {
        return this.data;
    }
}
