package com.easytrip.user.core.models.rechargeStatus;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransactionRechargeStatus.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/rechargeStatus/TransactionRechargeStatus;", "Ljava/io/Serializable;", "rechargeType", "", "rechargePeriod", "rechargeDay", "paymentType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaymentType", "()Ljava/lang/String;", "getRechargeDay", "getRechargePeriod", "getRechargeType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TransactionRechargeStatus implements Serializable {

    @SerializedName("PaymentType")
    private final String paymentType;

    @SerializedName("RechargeDay")
    private final String rechargeDay;

    @SerializedName("RechargePeriod")
    private final String rechargePeriod;

    @SerializedName("RechargeType")
    private final String rechargeType;

    public TransactionRechargeStatus() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TransactionRechargeStatus copy$default(TransactionRechargeStatus transactionRechargeStatus, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transactionRechargeStatus.rechargeType;
        }
        if ((i & 2) != 0) {
            str2 = transactionRechargeStatus.rechargePeriod;
        }
        if ((i & 4) != 0) {
            str3 = transactionRechargeStatus.rechargeDay;
        }
        if ((i & 8) != 0) {
            str4 = transactionRechargeStatus.paymentType;
        }
        return transactionRechargeStatus.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRechargeType() {
        return this.rechargeType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRechargePeriod() {
        return this.rechargePeriod;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRechargeDay() {
        return this.rechargeDay;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    public final TransactionRechargeStatus copy(String rechargeType, String rechargePeriod, String rechargeDay, String paymentType) {
        return new TransactionRechargeStatus(rechargeType, rechargePeriod, rechargeDay, paymentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionRechargeStatus)) {
            return false;
        }
        TransactionRechargeStatus transactionRechargeStatus = (TransactionRechargeStatus) other;
        return Intrinsics.areEqual(this.rechargeType, transactionRechargeStatus.rechargeType) && Intrinsics.areEqual(this.rechargePeriod, transactionRechargeStatus.rechargePeriod) && Intrinsics.areEqual(this.rechargeDay, transactionRechargeStatus.rechargeDay) && Intrinsics.areEqual(this.paymentType, transactionRechargeStatus.paymentType);
    }

    public int hashCode() {
        String str = this.rechargeType;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rechargePeriod;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rechargeDay;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentType;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "TransactionRechargeStatus(rechargeType=" + this.rechargeType + ", rechargePeriod=" + this.rechargePeriod + ", rechargeDay=" + this.rechargeDay + ", paymentType=" + this.paymentType + ")";
    }

    public TransactionRechargeStatus(String str, String str2, String str3, String str4) {
        this.rechargeType = str;
        this.rechargePeriod = str2;
        this.rechargeDay = str3;
        this.paymentType = str4;
    }

    public /* synthetic */ TransactionRechargeStatus(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getRechargeType() {
        return this.rechargeType;
    }

    public final String getRechargePeriod() {
        return this.rechargePeriod;
    }

    public final String getRechargeDay() {
        return this.rechargeDay;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }
}
