package com.easytrip.user.core.models.activeInitialBalance;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PendingBalanceList.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/easytrip/user/core/models/activeInitialBalance/PendingBalanceList;", "", "pendingBalanceID", "", "orderEmail", "", "orderNumber", "orderTime", BaseSheetViewModel.SAVE_AMOUNT, "remoteStatus", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V", "getAmount", "()J", "getOrderEmail", "()Ljava/lang/String;", "getOrderNumber", "getOrderTime", "getPendingBalanceID", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PendingBalanceList {

    @SerializedName("Amount")
    private final long amount;

    @SerializedName("OrderEmail")
    private final String orderEmail;

    @SerializedName("OrderNumber")
    private final String orderNumber;

    @SerializedName("OrderTime")
    private final String orderTime;

    @SerializedName("pendingBalanceId")
    private final long pendingBalanceID;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    /* renamed from: component1, reason: from getter */
    public final long getPendingBalanceID() {
        return this.pendingBalanceID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderEmail() {
        return this.orderEmail;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOrderTime() {
        return this.orderTime;
    }

    /* renamed from: component5, reason: from getter */
    public final long getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final PendingBalanceList copy(long pendingBalanceID, String orderEmail, String orderNumber, String orderTime, long amount, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(orderEmail, "orderEmail");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(orderTime, "orderTime");
        return new PendingBalanceList(pendingBalanceID, orderEmail, orderNumber, orderTime, amount, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingBalanceList)) {
            return false;
        }
        PendingBalanceList pendingBalanceList = (PendingBalanceList) other;
        return this.pendingBalanceID == pendingBalanceList.pendingBalanceID && Intrinsics.areEqual(this.orderEmail, pendingBalanceList.orderEmail) && Intrinsics.areEqual(this.orderNumber, pendingBalanceList.orderNumber) && Intrinsics.areEqual(this.orderTime, pendingBalanceList.orderTime) && this.amount == pendingBalanceList.amount && Intrinsics.areEqual(this.remoteStatus, pendingBalanceList.remoteStatus);
    }

    public int hashCode() {
        int m = ((((((((Balance$$ExternalSyntheticBackport0.m(this.pendingBalanceID) * 31) + this.orderEmail.hashCode()) * 31) + this.orderNumber.hashCode()) * 31) + this.orderTime.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.amount)) * 31;
        Object obj = this.remoteStatus;
        return m + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "PendingBalanceList(pendingBalanceID=" + this.pendingBalanceID + ", orderEmail=" + this.orderEmail + ", orderNumber=" + this.orderNumber + ", orderTime=" + this.orderTime + ", amount=" + this.amount + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public PendingBalanceList(long j, String orderEmail, String orderNumber, String orderTime, long j2, Object obj) {
        Intrinsics.checkNotNullParameter(orderEmail, "orderEmail");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(orderTime, "orderTime");
        this.pendingBalanceID = j;
        this.orderEmail = orderEmail;
        this.orderNumber = orderNumber;
        this.orderTime = orderTime;
        this.amount = j2;
        this.remoteStatus = obj;
    }

    public /* synthetic */ PendingBalanceList(long j, String str, String str2, String str3, long j2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, j2, (i & 32) != 0 ? null : obj);
    }

    public final long getPendingBalanceID() {
        return this.pendingBalanceID;
    }

    public final String getOrderEmail() {
        return this.orderEmail;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String getOrderTime() {
        return this.orderTime;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
