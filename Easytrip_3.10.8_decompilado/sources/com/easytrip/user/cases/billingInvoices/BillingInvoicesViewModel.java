package com.easytrip.user.cases.billingInvoices;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.billingInvoices.BillingInvoicesDatasource;
import com.easytrip.user.core.models.billingInvoices.BillingInvoicesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillingInvoicesViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J\r\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0017J\r\u0010\u0018\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0019\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000fJ\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0012J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "Landroidx/lifecycle/ViewModel;", "billingInvoicesDatasource", "Lcom/easytrip/user/core/datasource/billingInvoices/BillingInvoicesDatasource;", "(Lcom/easytrip/user/core/datasource/billingInvoices/BillingInvoicesDatasource;)V", "_billingInvoicesResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesResponse;", "billingInvoicesResource", "Landroidx/lifecycle/LiveData;", "getBillingInvoicesResource", "()Landroidx/lifecycle/LiveData;", "from", "", "Ljava/lang/Long;", "lastMonthActive", "", "to", "getBillingInvoices", "", "getFrom", "()Ljava/lang/Long;", "getTo", "isLastMonthActived", "setFrom", "value", "setLastMonthActive", "setTo", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillingInvoicesViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<BillingInvoicesResponse>>> _billingInvoicesResource;
    private final BillingInvoicesDatasource billingInvoicesDatasource;
    private final LiveData<Event<Resource<BillingInvoicesResponse>>> billingInvoicesResource;
    private Long from;
    private boolean lastMonthActive;
    private Long to;

    public BillingInvoicesViewModel(BillingInvoicesDatasource billingInvoicesDatasource) {
        Intrinsics.checkNotNullParameter(billingInvoicesDatasource, "billingInvoicesDatasource");
        this.billingInvoicesDatasource = billingInvoicesDatasource;
        this.lastMonthActive = true;
        MutableLiveData<Event<Resource<BillingInvoicesResponse>>> mutableLiveData = new MutableLiveData<>();
        this._billingInvoicesResource = mutableLiveData;
        this.billingInvoicesResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<BillingInvoicesResponse>>> getBillingInvoicesResource() {
        return this.billingInvoicesResource;
    }

    public final Long getFrom() {
        return this.from;
    }

    public final void setFrom(long value) {
        this.from = Long.valueOf(value);
    }

    public final Long getTo() {
        return this.to;
    }

    public final void setTo(long value) {
        this.to = Long.valueOf(value);
    }

    /* renamed from: isLastMonthActived, reason: from getter */
    public final boolean getLastMonthActive() {
        return this.lastMonthActive;
    }

    public final void setLastMonthActive(boolean value) {
        this.lastMonthActive = value;
    }

    public final void getBillingInvoices() {
        this._billingInvoicesResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillingInvoicesViewModel$getBillingInvoices$1(this, null), 3, null);
    }
}
