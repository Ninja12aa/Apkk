package com.easytrip.user.core.models.balance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalanceResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/balance/BalanceResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/balance/BalanceData;", "(Ljava/lang/Boolean;Lcom/easytrip/user/core/models/balance/BalanceData;)V", "getData", "()Lcom/easytrip/user/core/models/balance/BalanceData;", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/easytrip/user/core/models/balance/BalanceData;)Lcom/easytrip/user/core/models/balance/BalanceResponse;", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BalanceResponse {
    private final BalanceData data;
    private final Boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public BalanceResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BalanceResponse copy$default(BalanceResponse balanceResponse, Boolean bool, BalanceData balanceData, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = balanceResponse.success;
        }
        if ((i & 2) != 0) {
            balanceData = balanceResponse.data;
        }
        return balanceResponse.copy(bool, balanceData);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final BalanceData getData() {
        return this.data;
    }

    public final BalanceResponse copy(Boolean success, BalanceData data) {
        return new BalanceResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceResponse)) {
            return false;
        }
        BalanceResponse balanceResponse = (BalanceResponse) other;
        return Intrinsics.areEqual(this.success, balanceResponse.success) && Intrinsics.areEqual(this.data, balanceResponse.data);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        BalanceData balanceData = this.data;
        return hashCode + (balanceData != null ? balanceData.hashCode() : 0);
    }

    public String toString() {
        return "BalanceResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public BalanceResponse(Boolean bool, BalanceData balanceData) {
        this.success = bool;
        this.data = balanceData;
    }

    public /* synthetic */ BalanceResponse(Boolean bool, BalanceData balanceData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : balanceData);
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final BalanceData getData() {
        return this.data;
    }
}
