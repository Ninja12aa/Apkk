package com.easytrip.user.core.models.appnotices;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppNoticesData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/core/models/appnotices/AppNoticesData;", "Ljava/io/Serializable;", "dashboard", "", "", "operations", "billingInvoices", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBillingInvoices", "()Ljava/util/List;", "getDashboard", "getOperations", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AppNoticesData implements Serializable {

    @SerializedName("billing-invoices")
    private final List<String> billingInvoices;

    @SerializedName("dashboard")
    private final List<String> dashboard;

    @SerializedName("operations")
    private final List<String> operations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppNoticesData copy$default(AppNoticesData appNoticesData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = appNoticesData.dashboard;
        }
        if ((i & 2) != 0) {
            list2 = appNoticesData.operations;
        }
        if ((i & 4) != 0) {
            list3 = appNoticesData.billingInvoices;
        }
        return appNoticesData.copy(list, list2, list3);
    }

    public final List<String> component1() {
        return this.dashboard;
    }

    public final List<String> component2() {
        return this.operations;
    }

    public final List<String> component3() {
        return this.billingInvoices;
    }

    public final AppNoticesData copy(List<String> dashboard, List<String> operations, List<String> billingInvoices) {
        Intrinsics.checkNotNullParameter(dashboard, "dashboard");
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(billingInvoices, "billingInvoices");
        return new AppNoticesData(dashboard, operations, billingInvoices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppNoticesData)) {
            return false;
        }
        AppNoticesData appNoticesData = (AppNoticesData) other;
        return Intrinsics.areEqual(this.dashboard, appNoticesData.dashboard) && Intrinsics.areEqual(this.operations, appNoticesData.operations) && Intrinsics.areEqual(this.billingInvoices, appNoticesData.billingInvoices);
    }

    public int hashCode() {
        return (((this.dashboard.hashCode() * 31) + this.operations.hashCode()) * 31) + this.billingInvoices.hashCode();
    }

    public String toString() {
        return "AppNoticesData(dashboard=" + this.dashboard + ", operations=" + this.operations + ", billingInvoices=" + this.billingInvoices + ")";
    }

    public AppNoticesData(List<String> dashboard, List<String> operations, List<String> billingInvoices) {
        Intrinsics.checkNotNullParameter(dashboard, "dashboard");
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(billingInvoices, "billingInvoices");
        this.dashboard = dashboard;
        this.operations = operations;
        this.billingInvoices = billingInvoices;
    }

    public final List<String> getDashboard() {
        return this.dashboard;
    }

    public final List<String> getOperations() {
        return this.operations;
    }

    public final List<String> getBillingInvoices() {
        return this.billingInvoices;
    }
}
