package com.easytrip.user.core.models.paypalRecharges;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaypalRechargeRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/paypalRecharges/PaypalRechargeRequest;", "", BaseSheetViewModel.SAVE_AMOUNT, "", "extraCharge", "", "paypalClientMetadataId", "(Ljava/lang/String;ZLjava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getExtraCharge", "()Z", "getPaypalClientMetadataId", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaypalRechargeRequest {

    @SerializedName(BaseSheetViewModel.SAVE_AMOUNT)
    private final String amount;

    @SerializedName("extra_charge")
    private final boolean extraCharge;

    @SerializedName("paypal_client_metadata_id")
    private final String paypalClientMetadataId;

    public static /* synthetic */ PaypalRechargeRequest copy$default(PaypalRechargeRequest paypalRechargeRequest, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paypalRechargeRequest.amount;
        }
        if ((i & 2) != 0) {
            z = paypalRechargeRequest.extraCharge;
        }
        if ((i & 4) != 0) {
            str2 = paypalRechargeRequest.paypalClientMetadataId;
        }
        return paypalRechargeRequest.copy(str, z, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getExtraCharge() {
        return this.extraCharge;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPaypalClientMetadataId() {
        return this.paypalClientMetadataId;
    }

    public final PaypalRechargeRequest copy(String amount, boolean extraCharge, String paypalClientMetadataId) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(paypalClientMetadataId, "paypalClientMetadataId");
        return new PaypalRechargeRequest(amount, extraCharge, paypalClientMetadataId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaypalRechargeRequest)) {
            return false;
        }
        PaypalRechargeRequest paypalRechargeRequest = (PaypalRechargeRequest) other;
        return Intrinsics.areEqual(this.amount, paypalRechargeRequest.amount) && this.extraCharge == paypalRechargeRequest.extraCharge && Intrinsics.areEqual(this.paypalClientMetadataId, paypalRechargeRequest.paypalClientMetadataId);
    }

    public int hashCode() {
        return (((this.amount.hashCode() * 31) + Balance$$ExternalSyntheticBackport0.m(this.extraCharge)) * 31) + this.paypalClientMetadataId.hashCode();
    }

    public String toString() {
        return "PaypalRechargeRequest(amount=" + this.amount + ", extraCharge=" + this.extraCharge + ", paypalClientMetadataId=" + this.paypalClientMetadataId + ")";
    }

    public PaypalRechargeRequest(String amount, boolean z, String paypalClientMetadataId) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(paypalClientMetadataId, "paypalClientMetadataId");
        this.amount = amount;
        this.extraCharge = z;
        this.paypalClientMetadataId = paypalClientMetadataId;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final boolean getExtraCharge() {
        return this.extraCharge;
    }

    public final String getPaypalClientMetadataId() {
        return this.paypalClientMetadataId;
    }
}
