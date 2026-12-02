package com.easytrip.user.core.models.balance;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalanceData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/core/models/balance/BalanceData;", "", "balance", "", "formattedBalance", "Lcom/easytrip/user/core/models/balance/BalanceDataFormatted;", "(Ljava/lang/Double;Lcom/easytrip/user/core/models/balance/BalanceDataFormatted;)V", "getBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFormattedBalance", "()Lcom/easytrip/user/core/models/balance/BalanceDataFormatted;", "component1", "component2", "copy", "(Ljava/lang/Double;Lcom/easytrip/user/core/models/balance/BalanceDataFormatted;)Lcom/easytrip/user/core/models/balance/BalanceData;", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BalanceData {

    @SerializedName("Balance")
    private final Double balance;

    @SerializedName("formatted")
    private final BalanceDataFormatted formattedBalance;

    /* JADX WARN: Multi-variable type inference failed */
    public BalanceData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BalanceData copy$default(BalanceData balanceData, Double d, BalanceDataFormatted balanceDataFormatted, int i, Object obj) {
        if ((i & 1) != 0) {
            d = balanceData.balance;
        }
        if ((i & 2) != 0) {
            balanceDataFormatted = balanceData.formattedBalance;
        }
        return balanceData.copy(d, balanceDataFormatted);
    }

    /* renamed from: component1, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    /* renamed from: component2, reason: from getter */
    public final BalanceDataFormatted getFormattedBalance() {
        return this.formattedBalance;
    }

    public final BalanceData copy(Double balance, BalanceDataFormatted formattedBalance) {
        return new BalanceData(balance, formattedBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceData)) {
            return false;
        }
        BalanceData balanceData = (BalanceData) other;
        return Intrinsics.areEqual((Object) this.balance, (Object) balanceData.balance) && Intrinsics.areEqual(this.formattedBalance, balanceData.formattedBalance);
    }

    public int hashCode() {
        Double d = this.balance;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        BalanceDataFormatted balanceDataFormatted = this.formattedBalance;
        return hashCode + (balanceDataFormatted != null ? balanceDataFormatted.hashCode() : 0);
    }

    public String toString() {
        return "BalanceData(balance=" + this.balance + ", formattedBalance=" + this.formattedBalance + ")";
    }

    public BalanceData(Double d, BalanceDataFormatted balanceDataFormatted) {
        this.balance = d;
        this.formattedBalance = balanceDataFormatted;
    }

    public /* synthetic */ BalanceData(Double d, BalanceDataFormatted balanceDataFormatted, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : balanceDataFormatted);
    }

    public final Double getBalance() {
        return this.balance;
    }

    public final BalanceDataFormatted getFormattedBalance() {
        return this.formattedBalance;
    }
}
