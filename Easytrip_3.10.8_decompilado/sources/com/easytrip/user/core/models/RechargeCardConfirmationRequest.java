package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeCardConfirmationRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/RechargeCardConfirmationRequest;", "", "cardID", "", BaseSheetViewModel.SAVE_AMOUNT, "extraCharge", "paymentIntentId", "paymentIntentStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getCardID", "getExtraCharge", "getPaymentIntentId", "getPaymentIntentStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RechargeCardConfirmationRequest {

    @SerializedName(BaseSheetViewModel.SAVE_AMOUNT)
    private final String amount;

    @SerializedName("card_id")
    private final String cardID;

    @SerializedName("extra_charge")
    private final String extraCharge;

    @SerializedName("payment_intent_id")
    private final String paymentIntentId;

    @SerializedName("payment_intent_status")
    private final String paymentIntentStatus;

    public static /* synthetic */ RechargeCardConfirmationRequest copy$default(RechargeCardConfirmationRequest rechargeCardConfirmationRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rechargeCardConfirmationRequest.cardID;
        }
        if ((i & 2) != 0) {
            str2 = rechargeCardConfirmationRequest.amount;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = rechargeCardConfirmationRequest.extraCharge;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = rechargeCardConfirmationRequest.paymentIntentId;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = rechargeCardConfirmationRequest.paymentIntentStatus;
        }
        return rechargeCardConfirmationRequest.copy(str, str6, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExtraCharge() {
        return this.extraCharge;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPaymentIntentId() {
        return this.paymentIntentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPaymentIntentStatus() {
        return this.paymentIntentStatus;
    }

    public final RechargeCardConfirmationRequest copy(String cardID, String amount, String extraCharge, String paymentIntentId, String paymentIntentStatus) {
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(extraCharge, "extraCharge");
        Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
        Intrinsics.checkNotNullParameter(paymentIntentStatus, "paymentIntentStatus");
        return new RechargeCardConfirmationRequest(cardID, amount, extraCharge, paymentIntentId, paymentIntentStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeCardConfirmationRequest)) {
            return false;
        }
        RechargeCardConfirmationRequest rechargeCardConfirmationRequest = (RechargeCardConfirmationRequest) other;
        return Intrinsics.areEqual(this.cardID, rechargeCardConfirmationRequest.cardID) && Intrinsics.areEqual(this.amount, rechargeCardConfirmationRequest.amount) && Intrinsics.areEqual(this.extraCharge, rechargeCardConfirmationRequest.extraCharge) && Intrinsics.areEqual(this.paymentIntentId, rechargeCardConfirmationRequest.paymentIntentId) && Intrinsics.areEqual(this.paymentIntentStatus, rechargeCardConfirmationRequest.paymentIntentStatus);
    }

    public int hashCode() {
        return (((((((this.cardID.hashCode() * 31) + this.amount.hashCode()) * 31) + this.extraCharge.hashCode()) * 31) + this.paymentIntentId.hashCode()) * 31) + this.paymentIntentStatus.hashCode();
    }

    public String toString() {
        return "RechargeCardConfirmationRequest(cardID=" + this.cardID + ", amount=" + this.amount + ", extraCharge=" + this.extraCharge + ", paymentIntentId=" + this.paymentIntentId + ", paymentIntentStatus=" + this.paymentIntentStatus + ")";
    }

    public RechargeCardConfirmationRequest(String cardID, String amount, String extraCharge, String paymentIntentId, String paymentIntentStatus) {
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(extraCharge, "extraCharge");
        Intrinsics.checkNotNullParameter(paymentIntentId, "paymentIntentId");
        Intrinsics.checkNotNullParameter(paymentIntentStatus, "paymentIntentStatus");
        this.cardID = cardID;
        this.amount = amount;
        this.extraCharge = extraCharge;
        this.paymentIntentId = paymentIntentId;
        this.paymentIntentStatus = paymentIntentStatus;
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getExtraCharge() {
        return this.extraCharge;
    }

    public final String getPaymentIntentId() {
        return this.paymentIntentId;
    }

    public final String getPaymentIntentStatus() {
        return this.paymentIntentStatus;
    }
}
