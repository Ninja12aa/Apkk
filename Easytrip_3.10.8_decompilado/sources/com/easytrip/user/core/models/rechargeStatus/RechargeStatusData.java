package com.easytrip.user.core.models.rechargeStatus;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeStatusData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0092\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u00104\u001a\u00020\bHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "Ljava/io/Serializable;", "queryAccountRechargeAutomaticStatus", "", "rechargeType", "rechargePeriod", "rechargeDay", "minBalance", "", BaseSheetViewModel.SAVE_AMOUNT, "paymentType", "cardID", "remoteStatus", "", "trans", "Lcom/easytrip/user/core/models/rechargeStatus/TransactionRechargeStatus;", "formatted", "Lcom/easytrip/user/core/models/rechargeStatus/FormattedRechargeStatus;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/easytrip/user/core/models/rechargeStatus/TransactionRechargeStatus;Lcom/easytrip/user/core/models/rechargeStatus/FormattedRechargeStatus;)V", "getAmount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCardID", "()Ljava/lang/String;", "getFormatted", "()Lcom/easytrip/user/core/models/rechargeStatus/FormattedRechargeStatus;", "getMinBalance", "getPaymentType", "getQueryAccountRechargeAutomaticStatus", "getRechargeDay", "getRechargePeriod", "getRechargeType", "getRemoteStatus", "()Ljava/lang/Object;", "getTrans", "()Lcom/easytrip/user/core/models/rechargeStatus/TransactionRechargeStatus;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/easytrip/user/core/models/rechargeStatus/TransactionRechargeStatus;Lcom/easytrip/user/core/models/rechargeStatus/FormattedRechargeStatus;)Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargeStatusData implements Serializable {

    @SerializedName("Amount")
    private final Integer amount;

    @SerializedName("CardId")
    private final String cardID;
    private final FormattedRechargeStatus formatted;

    @SerializedName("MinBalance")
    private final Integer minBalance;

    @SerializedName("PaymentType")
    private final String paymentType;

    @SerializedName("QueryAccountRechargeAutomaticStatus")
    private final String queryAccountRechargeAutomaticStatus;

    @SerializedName("RechargeDay")
    private final String rechargeDay;

    @SerializedName("RechargePeriod")
    private final String rechargePeriod;

    @SerializedName("RechargeType")
    private final String rechargeType;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;
    private final TransactionRechargeStatus trans;

    public RechargeStatusData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getQueryAccountRechargeAutomaticStatus() {
        return this.queryAccountRechargeAutomaticStatus;
    }

    /* renamed from: component10, reason: from getter */
    public final TransactionRechargeStatus getTrans() {
        return this.trans;
    }

    /* renamed from: component11, reason: from getter */
    public final FormattedRechargeStatus getFormatted() {
        return this.formatted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRechargeType() {
        return this.rechargeType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRechargePeriod() {
        return this.rechargePeriod;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRechargeDay() {
        return this.rechargeDay;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getMinBalance() {
        return this.minBalance;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    /* renamed from: component9, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final RechargeStatusData copy(String queryAccountRechargeAutomaticStatus, String rechargeType, String rechargePeriod, String rechargeDay, Integer minBalance, Integer amount, String paymentType, String cardID, Object remoteStatus, TransactionRechargeStatus trans, FormattedRechargeStatus formatted) {
        return new RechargeStatusData(queryAccountRechargeAutomaticStatus, rechargeType, rechargePeriod, rechargeDay, minBalance, amount, paymentType, cardID, remoteStatus, trans, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeStatusData)) {
            return false;
        }
        RechargeStatusData rechargeStatusData = (RechargeStatusData) other;
        return Intrinsics.areEqual(this.queryAccountRechargeAutomaticStatus, rechargeStatusData.queryAccountRechargeAutomaticStatus) && Intrinsics.areEqual(this.rechargeType, rechargeStatusData.rechargeType) && Intrinsics.areEqual(this.rechargePeriod, rechargeStatusData.rechargePeriod) && Intrinsics.areEqual(this.rechargeDay, rechargeStatusData.rechargeDay) && Intrinsics.areEqual(this.minBalance, rechargeStatusData.minBalance) && Intrinsics.areEqual(this.amount, rechargeStatusData.amount) && Intrinsics.areEqual(this.paymentType, rechargeStatusData.paymentType) && Intrinsics.areEqual(this.cardID, rechargeStatusData.cardID) && Intrinsics.areEqual(this.remoteStatus, rechargeStatusData.remoteStatus) && Intrinsics.areEqual(this.trans, rechargeStatusData.trans) && Intrinsics.areEqual(this.formatted, rechargeStatusData.formatted);
    }

    public int hashCode() {
        String str = this.queryAccountRechargeAutomaticStatus;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rechargeType;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rechargePeriod;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rechargeDay;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.minBalance;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.amount;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.paymentType;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardID;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.remoteStatus;
        int hashCode9 = (hashCode8 + (obj == null ? 0 : obj.hashCode())) * 31;
        TransactionRechargeStatus transactionRechargeStatus = this.trans;
        int hashCode10 = (hashCode9 + (transactionRechargeStatus == null ? 0 : transactionRechargeStatus.hashCode())) * 31;
        FormattedRechargeStatus formattedRechargeStatus = this.formatted;
        return hashCode10 + (formattedRechargeStatus != null ? formattedRechargeStatus.hashCode() : 0);
    }

    public String toString() {
        return "RechargeStatusData(queryAccountRechargeAutomaticStatus=" + this.queryAccountRechargeAutomaticStatus + ", rechargeType=" + this.rechargeType + ", rechargePeriod=" + this.rechargePeriod + ", rechargeDay=" + this.rechargeDay + ", minBalance=" + this.minBalance + ", amount=" + this.amount + ", paymentType=" + this.paymentType + ", cardID=" + this.cardID + ", remoteStatus=" + this.remoteStatus + ", trans=" + this.trans + ", formatted=" + this.formatted + ")";
    }

    public RechargeStatusData(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, Object obj, TransactionRechargeStatus transactionRechargeStatus, FormattedRechargeStatus formattedRechargeStatus) {
        this.queryAccountRechargeAutomaticStatus = str;
        this.rechargeType = str2;
        this.rechargePeriod = str3;
        this.rechargeDay = str4;
        this.minBalance = num;
        this.amount = num2;
        this.paymentType = str5;
        this.cardID = str6;
        this.remoteStatus = obj;
        this.trans = transactionRechargeStatus;
        this.formatted = formattedRechargeStatus;
    }

    public /* synthetic */ RechargeStatusData(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, Object obj, TransactionRechargeStatus transactionRechargeStatus, FormattedRechargeStatus formattedRechargeStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : obj, (i & 512) != 0 ? null : transactionRechargeStatus, (i & 1024) == 0 ? formattedRechargeStatus : null);
    }

    public final String getQueryAccountRechargeAutomaticStatus() {
        return this.queryAccountRechargeAutomaticStatus;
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

    public final Integer getMinBalance() {
        return this.minBalance;
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final TransactionRechargeStatus getTrans() {
        return this.trans;
    }

    public final FormattedRechargeStatus getFormatted() {
        return this.formatted;
    }
}
