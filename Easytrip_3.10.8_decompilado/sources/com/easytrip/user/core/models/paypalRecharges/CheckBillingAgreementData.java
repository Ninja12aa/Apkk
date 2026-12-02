package com.easytrip.user.core.models.paypalRecharges;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: CheckBillingAgreementData.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/core/models/paypalRecharges/CheckBillingAgreementData;", "", "hasBillingAgreement", "", "(Z)V", "getHasBillingAgreement", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CheckBillingAgreementData {

    @SerializedName("hasBillingAgreement")
    private final boolean hasBillingAgreement;

    public static /* synthetic */ CheckBillingAgreementData copy$default(CheckBillingAgreementData checkBillingAgreementData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = checkBillingAgreementData.hasBillingAgreement;
        }
        return checkBillingAgreementData.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getHasBillingAgreement() {
        return this.hasBillingAgreement;
    }

    public final CheckBillingAgreementData copy(boolean hasBillingAgreement) {
        return new CheckBillingAgreementData(hasBillingAgreement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckBillingAgreementData) && this.hasBillingAgreement == ((CheckBillingAgreementData) other).hasBillingAgreement;
    }

    public int hashCode() {
        return Balance$$ExternalSyntheticBackport0.m(this.hasBillingAgreement);
    }

    public String toString() {
        return "CheckBillingAgreementData(hasBillingAgreement=" + this.hasBillingAgreement + ")";
    }

    public CheckBillingAgreementData(boolean z) {
        this.hasBillingAgreement = z;
    }

    public final boolean getHasBillingAgreement() {
        return this.hasBillingAgreement;
    }
}
