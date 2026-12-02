package com.easytrip.user.core.models.addressesInvoices.update;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAddressInvoiceResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceData;", "(ZLcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceData;)V", "getData", "()Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceData;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateAddressInvoiceResponse {
    private final UpdateAddressInvoiceData data;
    private final boolean success;

    public static /* synthetic */ UpdateAddressInvoiceResponse copy$default(UpdateAddressInvoiceResponse updateAddressInvoiceResponse, boolean z, UpdateAddressInvoiceData updateAddressInvoiceData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = updateAddressInvoiceResponse.success;
        }
        if ((i & 2) != 0) {
            updateAddressInvoiceData = updateAddressInvoiceResponse.data;
        }
        return updateAddressInvoiceResponse.copy(z, updateAddressInvoiceData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final UpdateAddressInvoiceData getData() {
        return this.data;
    }

    public final UpdateAddressInvoiceResponse copy(boolean success, UpdateAddressInvoiceData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new UpdateAddressInvoiceResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAddressInvoiceResponse)) {
            return false;
        }
        UpdateAddressInvoiceResponse updateAddressInvoiceResponse = (UpdateAddressInvoiceResponse) other;
        return this.success == updateAddressInvoiceResponse.success && Intrinsics.areEqual(this.data, updateAddressInvoiceResponse.data);
    }

    public int hashCode() {
        return (Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "UpdateAddressInvoiceResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public UpdateAddressInvoiceResponse(boolean z, UpdateAddressInvoiceData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.data = data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final UpdateAddressInvoiceData getData() {
        return this.data;
    }
}
