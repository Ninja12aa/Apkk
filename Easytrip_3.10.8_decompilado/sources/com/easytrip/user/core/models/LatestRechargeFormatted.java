package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LatestRechargeFormatted.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/models/LatestRechargeFormatted;", "", BaseSheetViewModel.SAVE_AMOUNT, "", "operationTime", "paymentType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getOperationTime", "getPaymentType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LatestRechargeFormatted {

    @SerializedName("Amount")
    private final String amount;

    @SerializedName("OperationTime")
    private final String operationTime;

    @SerializedName("PaymentType")
    private final String paymentType;

    public static /* synthetic */ LatestRechargeFormatted copy$default(LatestRechargeFormatted latestRechargeFormatted, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = latestRechargeFormatted.amount;
        }
        if ((i & 2) != 0) {
            str2 = latestRechargeFormatted.operationTime;
        }
        if ((i & 4) != 0) {
            str3 = latestRechargeFormatted.paymentType;
        }
        return latestRechargeFormatted.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOperationTime() {
        return this.operationTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    public final LatestRechargeFormatted copy(String amount, String operationTime, String paymentType) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        return new LatestRechargeFormatted(amount, operationTime, paymentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestRechargeFormatted)) {
            return false;
        }
        LatestRechargeFormatted latestRechargeFormatted = (LatestRechargeFormatted) other;
        return Intrinsics.areEqual(this.amount, latestRechargeFormatted.amount) && Intrinsics.areEqual(this.operationTime, latestRechargeFormatted.operationTime) && Intrinsics.areEqual(this.paymentType, latestRechargeFormatted.paymentType);
    }

    public int hashCode() {
        return (((this.amount.hashCode() * 31) + this.operationTime.hashCode()) * 31) + this.paymentType.hashCode();
    }

    public String toString() {
        return "LatestRechargeFormatted(amount=" + this.amount + ", operationTime=" + this.operationTime + ", paymentType=" + this.paymentType + ")";
    }

    public LatestRechargeFormatted(String amount, String operationTime, String paymentType) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        this.amount = amount;
        this.operationTime = operationTime;
        this.paymentType = paymentType;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getOperationTime() {
        return this.operationTime;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }
}
