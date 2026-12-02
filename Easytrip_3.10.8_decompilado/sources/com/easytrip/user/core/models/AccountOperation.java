package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountOperation.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006$"}, d2 = {"Lcom/easytrip/user/core/models/AccountOperation;", "Ljava/io/Serializable;", "operationId", "", "operationTime", "", "operationType", "paymentType", BaseSheetViewModel.SAVE_AMOUNT, "status", "remoteStatus", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Object;)V", "getAmount", "()I", "getOperationId", "getOperationTime", "()Ljava/lang/String;", "getOperationType", "getPaymentType", "getRemoteStatus", "()Ljava/lang/Object;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountOperation implements Serializable {

    @SerializedName("Amount")
    private final int amount;

    @SerializedName("OperationId")
    private final int operationId;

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

    public static /* synthetic */ AccountOperation copy$default(AccountOperation accountOperation, int i, String str, String str2, String str3, int i2, String str4, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i = accountOperation.operationId;
        }
        if ((i3 & 2) != 0) {
            str = accountOperation.operationTime;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = accountOperation.operationType;
        }
        String str6 = str2;
        if ((i3 & 8) != 0) {
            str3 = accountOperation.paymentType;
        }
        String str7 = str3;
        if ((i3 & 16) != 0) {
            i2 = accountOperation.amount;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            str4 = accountOperation.status;
        }
        String str8 = str4;
        if ((i3 & 64) != 0) {
            obj = accountOperation.remoteStatus;
        }
        return accountOperation.copy(i, str5, str6, str7, i4, str8, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final int getOperationId() {
        return this.operationId;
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
    public final int getAmount() {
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

    public final AccountOperation copy(int operationId, String operationTime, String operationType, String paymentType, int amount, String status, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(status, "status");
        return new AccountOperation(operationId, operationTime, operationType, paymentType, amount, status, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountOperation)) {
            return false;
        }
        AccountOperation accountOperation = (AccountOperation) other;
        return this.operationId == accountOperation.operationId && Intrinsics.areEqual(this.operationTime, accountOperation.operationTime) && Intrinsics.areEqual(this.operationType, accountOperation.operationType) && Intrinsics.areEqual(this.paymentType, accountOperation.paymentType) && this.amount == accountOperation.amount && Intrinsics.areEqual(this.status, accountOperation.status) && Intrinsics.areEqual(this.remoteStatus, accountOperation.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.operationId * 31) + this.operationTime.hashCode()) * 31) + this.operationType.hashCode()) * 31) + this.paymentType.hashCode()) * 31) + this.amount) * 31) + this.status.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "AccountOperation(operationId=" + this.operationId + ", operationTime=" + this.operationTime + ", operationType=" + this.operationType + ", paymentType=" + this.paymentType + ", amount=" + this.amount + ", status=" + this.status + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AccountOperation(int i, String operationTime, String operationType, String paymentType, int i2, String status, Object obj) {
        Intrinsics.checkNotNullParameter(operationTime, "operationTime");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(status, "status");
        this.operationId = i;
        this.operationTime = operationTime;
        this.operationType = operationType;
        this.paymentType = paymentType;
        this.amount = i2;
        this.status = status;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AccountOperation(int i, String str, String str2, String str3, int i2, String str4, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, i2, str4, (i3 & 64) != 0 ? null : obj);
    }

    public final int getOperationId() {
        return this.operationId;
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

    public final int getAmount() {
        return this.amount;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
