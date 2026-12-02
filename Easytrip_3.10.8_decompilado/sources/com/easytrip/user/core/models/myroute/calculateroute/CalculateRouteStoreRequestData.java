package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalculateRouteStoreRequestData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestData;", "", "status", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalculateRouteStoreRequestData {

    @SerializedName(PaymentMethodOptionsParams.Blik.PARAM_CODE)
    private final String code;

    @SerializedName("status")
    private final String status;

    public static /* synthetic */ CalculateRouteStoreRequestData copy$default(CalculateRouteStoreRequestData calculateRouteStoreRequestData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calculateRouteStoreRequestData.status;
        }
        if ((i & 2) != 0) {
            str2 = calculateRouteStoreRequestData.code;
        }
        return calculateRouteStoreRequestData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final CalculateRouteStoreRequestData copy(String status, String code) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(code, "code");
        return new CalculateRouteStoreRequestData(status, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateRouteStoreRequestData)) {
            return false;
        }
        CalculateRouteStoreRequestData calculateRouteStoreRequestData = (CalculateRouteStoreRequestData) other;
        return Intrinsics.areEqual(this.status, calculateRouteStoreRequestData.status) && Intrinsics.areEqual(this.code, calculateRouteStoreRequestData.code);
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.code.hashCode();
    }

    public String toString() {
        return "CalculateRouteStoreRequestData(status=" + this.status + ", code=" + this.code + ")";
    }

    public CalculateRouteStoreRequestData(String status, String code) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(code, "code");
        this.status = status;
        this.code = code;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getCode() {
        return this.code;
    }
}
