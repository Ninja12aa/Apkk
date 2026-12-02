package com.easytrip.user.core.models.invoicesCancelReasons;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvoicesCancelReasonsResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/invoicesCancelReasons/InvoicesCancelReasonsResponse;", "", "success", "", "data", "", "", "(ZLjava/util/Map;)V", "getData", "()Ljava/util/Map;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class InvoicesCancelReasonsResponse {
    private final Map<String, String> data;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoicesCancelReasonsResponse copy$default(InvoicesCancelReasonsResponse invoicesCancelReasonsResponse, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = invoicesCancelReasonsResponse.success;
        }
        if ((i & 2) != 0) {
            map = invoicesCancelReasonsResponse.data;
        }
        return invoicesCancelReasonsResponse.copy(z, map);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final Map<String, String> component2() {
        return this.data;
    }

    public final InvoicesCancelReasonsResponse copy(boolean success, Map<String, String> data) {
        return new InvoicesCancelReasonsResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicesCancelReasonsResponse)) {
            return false;
        }
        InvoicesCancelReasonsResponse invoicesCancelReasonsResponse = (InvoicesCancelReasonsResponse) other;
        return this.success == invoicesCancelReasonsResponse.success && Intrinsics.areEqual(this.data, invoicesCancelReasonsResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        Map<String, String> map = this.data;
        return m + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "InvoicesCancelReasonsResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public InvoicesCancelReasonsResponse(boolean z, Map<String, String> map) {
        this.success = z;
        this.data = map;
    }

    public /* synthetic */ InvoicesCancelReasonsResponse(boolean z, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : map);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final Map<String, String> getData() {
        return this.data;
    }
}
