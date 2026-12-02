package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashboardResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/core/models/DashboardResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/DashboardData;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/DashboardData;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/DashboardData;", "getMessage", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/DashboardData;)Lcom/easytrip/user/core/models/DashboardResponse;", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DashboardResponse {
    private final String code;
    private final DashboardData data;
    private final String message;
    private final Boolean success;

    public DashboardResponse() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DashboardResponse copy$default(DashboardResponse dashboardResponse, Boolean bool, String str, String str2, DashboardData dashboardData, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = dashboardResponse.success;
        }
        if ((i & 2) != 0) {
            str = dashboardResponse.code;
        }
        if ((i & 4) != 0) {
            str2 = dashboardResponse.message;
        }
        if ((i & 8) != 0) {
            dashboardData = dashboardResponse.data;
        }
        return dashboardResponse.copy(bool, str, str2, dashboardData);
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
    public final DashboardData getData() {
        return this.data;
    }

    public final DashboardResponse copy(Boolean success, String code, String message, DashboardData data) {
        return new DashboardResponse(success, code, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardResponse)) {
            return false;
        }
        DashboardResponse dashboardResponse = (DashboardResponse) other;
        return Intrinsics.areEqual(this.success, dashboardResponse.success) && Intrinsics.areEqual(this.code, dashboardResponse.code) && Intrinsics.areEqual(this.message, dashboardResponse.message) && Intrinsics.areEqual(this.data, dashboardResponse.data);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DashboardData dashboardData = this.data;
        return hashCode3 + (dashboardData != null ? dashboardData.hashCode() : 0);
    }

    public String toString() {
        return "DashboardResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public DashboardResponse(Boolean bool, String str, String str2, DashboardData dashboardData) {
        this.success = bool;
        this.code = str;
        this.message = str2;
        this.data = dashboardData;
    }

    public /* synthetic */ DashboardResponse(Boolean bool, String str, String str2, DashboardData dashboardData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : dashboardData);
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

    public final DashboardData getData() {
        return this.data;
    }
}
