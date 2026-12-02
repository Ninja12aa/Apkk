package com.easytrip.user.core.models.speiRecharges;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeiRechargeData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeData;", "", "paymentIntent", "Lcom/easytrip/user/core/models/speiRecharges/PaymentIntentObject;", "(Lcom/easytrip/user/core/models/speiRecharges/PaymentIntentObject;)V", "getPaymentIntent", "()Lcom/easytrip/user/core/models/speiRecharges/PaymentIntentObject;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SpeiRechargeData {

    @SerializedName("paymentIntent")
    private final PaymentIntentObject paymentIntent;

    public static /* synthetic */ SpeiRechargeData copy$default(SpeiRechargeData speiRechargeData, PaymentIntentObject paymentIntentObject, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentIntentObject = speiRechargeData.paymentIntent;
        }
        return speiRechargeData.copy(paymentIntentObject);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentIntentObject getPaymentIntent() {
        return this.paymentIntent;
    }

    public final SpeiRechargeData copy(PaymentIntentObject paymentIntent) {
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        return new SpeiRechargeData(paymentIntent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SpeiRechargeData) && Intrinsics.areEqual(this.paymentIntent, ((SpeiRechargeData) other).paymentIntent);
    }

    public int hashCode() {
        return this.paymentIntent.hashCode();
    }

    public String toString() {
        return "SpeiRechargeData(paymentIntent=" + this.paymentIntent + ")";
    }

    public SpeiRechargeData(PaymentIntentObject paymentIntent) {
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        this.paymentIntent = paymentIntent;
    }

    public final PaymentIntentObject getPaymentIntent() {
        return this.paymentIntent;
    }
}
