package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LatestRecharge.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006)"}, d2 = {"Lcom/easytrip/user/core/models/LatestRecharge;", "", "operationID", "", "operationTime", "", "operationType", "paymentType", BaseSheetViewModel.SAVE_AMOUNT, "status", "remoteStatus", "formatted", "Lcom/easytrip/user/core/models/LatestRechargeFormatted;", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Object;Lcom/easytrip/user/core/models/LatestRechargeFormatted;)V", "getAmount", "()J", "getFormatted", "()Lcom/easytrip/user/core/models/LatestRechargeFormatted;", "getOperationID", "getOperationTime", "()Ljava/lang/String;", "getOperationType", "getPaymentType", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LatestRecharge {

    @SerializedName("Amount")
    private final long amount;
    private final LatestRechargeFormatted formatted;

    @SerializedName("OperationId")
    private final long operationID;

    @SerializedName("OperationTime")
    private final String operationTime;

    @SerializedName("OperationType")
    private final String operationType;

    @SerializedName("PaymentType")
    private final String paymentType;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("Status")
    private final String status;

    /* renamed from: component1, reason: from getter */
    public final long getOperationID() {
        return this.operationID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOperationTime() {
        return this.operationTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOperationType() {
        return this.operationType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* renamed from: component5, reason: from getter */
    public final long getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component8, reason: from getter */
    public final LatestRechargeFormatted getFormatted() {
        return this.formatted;
    }

    public final LatestRecharge copy(long operationID, String operationTime, String operationType, String paymentType, long amount, String status, Object remoteStatus, LatestRechargeFormatted formatted) {
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new LatestRecharge(operationID, operationTime, operationType, paymentType, amount, status, remoteStatus, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestRecharge)) {
            return false;
        }
        LatestRecharge latestRecharge = (LatestRecharge) other;
        return this.operationID == latestRecharge.operationID && Intrinsics.areEqual(this.operationTime, latestRecharge.operationTime) && Intrinsics.areEqual(this.operationType, latestRecharge.operationType) && Intrinsics.areEqual(this.paymentType, latestRecharge.paymentType) && this.amount == latestRecharge.amount && Intrinsics.areEqual(this.status, latestRecharge.status) && Intrinsics.areEqual(this.remoteStatus, latestRecharge.remoteStatus) && Intrinsics.areEqual(this.formatted, latestRecharge.formatted);
    }

    public int hashCode() {
        int m = ((((((((((Balance$$ExternalSyntheticBackport0.m(this.operationID) * 31) + this.operationTime.hashCode()) * 31) + this.operationType.hashCode()) * 31) + this.paymentType.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.amount)) * 31) + this.status.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return ((m + (obj == null ? 0 : obj.hashCode())) * 31) + this.formatted.hashCode();
    }

    public String toString() {
        return "LatestRecharge(operationID=" + this.operationID + ", operationTime=" + this.operationTime + ", operationType=" + this.operationType + ", paymentType=" + this.paymentType + ", amount=" + this.amount + ", status=" + this.status + ", remoteStatus=" + this.remoteStatus + ", formatted=" + this.formatted + ")";
    }

    public LatestRecharge(long j, String operationTime, String operationType, String paymentType, long j2, String status, Object obj, LatestRechargeFormatted formatted) {
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.operationID = j;
        this.operationTime = operationTime;
        this.operationType = operationType;
        this.paymentType = paymentType;
        this.amount = j2;
        this.status = status;
        this.remoteStatus = obj;
        this.formatted = formatted;
    }

    public /* synthetic */ LatestRecharge(long j, String str, String str2, String str3, long j2, String str4, Object obj, LatestRechargeFormatted latestRechargeFormatted, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, j2, str4, (i & 64) != 0 ? null : obj, latestRechargeFormatted);
    }

    public final long getOperationID() {
        return this.operationID;
    }

    public final String getOperationTime() {
        return this.operationTime;
    }

    public final String getOperationType() {
        return this.operationType;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final LatestRechargeFormatted getFormatted() {
        return this.formatted;
    }
}
