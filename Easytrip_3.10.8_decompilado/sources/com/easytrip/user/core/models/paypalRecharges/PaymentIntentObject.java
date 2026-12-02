package com.easytrip.user.core.models.paypalRecharges;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentIntentObject.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J[\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006&"}, d2 = {"Lcom/easytrip/user/core/models/paypalRecharges/PaymentIntentObject;", "Ljava/io/Serializable;", "status", "", BaseSheetViewModel.SAVE_AMOUNT, "", FirebaseAnalytics.Param.CURRENCY, "bankCode", "bankName", "clabe", TypedValues.Custom.S_REFERENCE, "hostedInstructionsUrl", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()I", "getBankCode", "()Ljava/lang/String;", "getBankName", "getClabe", "getCurrency", "getHostedInstructionsUrl", "getReference", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentIntentObject implements Serializable {

    @SerializedName(BaseSheetViewModel.SAVE_AMOUNT)
    private final int amount;

    @SerializedName("bank_code")
    private final String bankCode;

    @SerializedName("bank_name")
    private final String bankName;

    @SerializedName("clabe")
    private final String clabe;

    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private final String currency;

    @SerializedName("hosted_instructions_url")
    private final String hostedInstructionsUrl;

    @SerializedName(TypedValues.Custom.S_REFERENCE)
    private final String reference;

    @SerializedName("status")
    private final String status;

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBankCode() {
        return this.bankCode;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getClabe() {
        return this.clabe;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReference() {
        return this.reference;
    }

    /* renamed from: component8, reason: from getter */
    public final String getHostedInstructionsUrl() {
        return this.hostedInstructionsUrl;
    }

    public final PaymentIntentObject copy(String status, int amount, String currency, String bankCode, String bankName, String clabe, String reference, String hostedInstructionsUrl) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(clabe, "clabe");
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(hostedInstructionsUrl, "hostedInstructionsUrl");
        return new PaymentIntentObject(status, amount, currency, bankCode, bankName, clabe, reference, hostedInstructionsUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentIntentObject)) {
            return false;
        }
        PaymentIntentObject paymentIntentObject = (PaymentIntentObject) other;
        return Intrinsics.areEqual(this.status, paymentIntentObject.status) && this.amount == paymentIntentObject.amount && Intrinsics.areEqual(this.currency, paymentIntentObject.currency) && Intrinsics.areEqual(this.bankCode, paymentIntentObject.bankCode) && Intrinsics.areEqual(this.bankName, paymentIntentObject.bankName) && Intrinsics.areEqual(this.clabe, paymentIntentObject.clabe) && Intrinsics.areEqual(this.reference, paymentIntentObject.reference) && Intrinsics.areEqual(this.hostedInstructionsUrl, paymentIntentObject.hostedInstructionsUrl);
    }

    public int hashCode() {
        int hashCode = ((((this.status.hashCode() * 31) + this.amount) * 31) + this.currency.hashCode()) * 31;
        String str = this.bankCode;
        return ((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bankName.hashCode()) * 31) + this.clabe.hashCode()) * 31) + this.reference.hashCode()) * 31) + this.hostedInstructionsUrl.hashCode();
    }

    public String toString() {
        return "PaymentIntentObject(status=" + this.status + ", amount=" + this.amount + ", currency=" + this.currency + ", bankCode=" + this.bankCode + ", bankName=" + this.bankName + ", clabe=" + this.clabe + ", reference=" + this.reference + ", hostedInstructionsUrl=" + this.hostedInstructionsUrl + ")";
    }

    public PaymentIntentObject(String status, int i, String currency, String str, String bankName, String clabe, String reference, String hostedInstructionsUrl) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(clabe, "clabe");
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(hostedInstructionsUrl, "hostedInstructionsUrl");
        this.status = status;
        this.amount = i;
        this.currency = currency;
        this.bankCode = str;
        this.bankName = bankName;
        this.clabe = clabe;
        this.reference = reference;
        this.hostedInstructionsUrl = hostedInstructionsUrl;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getBankCode() {
        return this.bankCode;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getClabe() {
        return this.clabe;
    }

    public final String getReference() {
        return this.reference;
    }

    public final String getHostedInstructionsUrl() {
        return this.hostedInstructionsUrl;
    }
}
