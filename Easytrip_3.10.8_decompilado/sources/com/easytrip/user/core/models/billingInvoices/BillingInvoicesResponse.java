package com.easytrip.user.core.models.billingInvoices;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillingInvoicesResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesData;", "(ZLcom/easytrip/user/core/models/billingInvoices/BillingInvoicesData;)V", "getData", "()Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesData;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillingInvoicesResponse {
    private final BillingInvoicesData data;
    private final boolean success;

    public static /* synthetic */ BillingInvoicesResponse copy$default(BillingInvoicesResponse billingInvoicesResponse, boolean z, BillingInvoicesData billingInvoicesData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = billingInvoicesResponse.success;
        }
        if ((i & 2) != 0) {
            billingInvoicesData = billingInvoicesResponse.data;
        }
        return billingInvoicesResponse.copy(z, billingInvoicesData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final BillingInvoicesData getData() {
        return this.data;
    }

    public final BillingInvoicesResponse copy(boolean success, BillingInvoicesData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new BillingInvoicesResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingInvoicesResponse)) {
            return false;
        }
        BillingInvoicesResponse billingInvoicesResponse = (BillingInvoicesResponse) other;
        return this.success == billingInvoicesResponse.success && Intrinsics.areEqual(this.data, billingInvoicesResponse.data);
    }

    public int hashCode() {
        return (Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "BillingInvoicesResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public BillingInvoicesResponse(boolean z, BillingInvoicesData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.data = data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final BillingInvoicesData getData() {
        return this.data;
    }
}
