package com.easytrip.user.core.models.speiRecharges;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeiRechargeRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeRequest;", "", BaseSheetViewModel.SAVE_AMOUNT, "", "extraCharge", "reqCancelPreviousBK", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAmount", "()Ljava/lang/String;", "getExtraCharge", "getReqCancelPreviousBK", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SpeiRechargeRequest {
    private final String amount;

    @SerializedName("extra_charge")
    private final String extraCharge;

    @SerializedName("req_CancelPreviousBK")
    private final boolean reqCancelPreviousBK;

    public static /* synthetic */ SpeiRechargeRequest copy$default(SpeiRechargeRequest speiRechargeRequest, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = speiRechargeRequest.amount;
        }
        if ((i & 2) != 0) {
            str2 = speiRechargeRequest.extraCharge;
        }
        if ((i & 4) != 0) {
            z = speiRechargeRequest.reqCancelPreviousBK;
        }
        return speiRechargeRequest.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final String getExtraCharge() {
        return this.extraCharge;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getReqCancelPreviousBK() {
        return this.reqCancelPreviousBK;
    }

    public final SpeiRechargeRequest copy(String amount, String extraCharge, boolean reqCancelPreviousBK) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(extraCharge, "extraCharge");
        return new SpeiRechargeRequest(amount, extraCharge, reqCancelPreviousBK);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeiRechargeRequest)) {
            return false;
        }
        SpeiRechargeRequest speiRechargeRequest = (SpeiRechargeRequest) other;
        return Intrinsics.areEqual(this.amount, speiRechargeRequest.amount) && Intrinsics.areEqual(this.extraCharge, speiRechargeRequest.extraCharge) && this.reqCancelPreviousBK == speiRechargeRequest.reqCancelPreviousBK;
    }

    public int hashCode() {
        return (((this.amount.hashCode() * 31) + this.extraCharge.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.reqCancelPreviousBK);
    }

    public String toString() {
        return "SpeiRechargeRequest(amount=" + this.amount + ", extraCharge=" + this.extraCharge + ", reqCancelPreviousBK=" + this.reqCancelPreviousBK + ")";
    }

    public SpeiRechargeRequest(String amount, String extraCharge, boolean z) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(extraCharge, "extraCharge");
        this.amount = amount;
        this.extraCharge = extraCharge;
        this.reqCancelPreviousBK = z;
    }

    public /* synthetic */ SpeiRechargeRequest(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getExtraCharge() {
        return this.extraCharge;
    }

    public final boolean getReqCancelPreviousBK() {
        return this.reqCancelPreviousBK;
    }
}
