package com.easytrip.user.cases.billAutomaticPeriods;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.billAutomaticPeriods.BillAutomaticPeriodsDatasource;
import com.easytrip.user.core.models.billAutomaticPeriods.BillAutomaticPeriodsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillAutomaticPeriodsViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/billAutomaticPeriods/BillAutomaticPeriodsViewModel;", "Landroidx/lifecycle/ViewModel;", "billAutomaticPeriodsDatasource", "Lcom/easytrip/user/core/datasource/billAutomaticPeriods/BillAutomaticPeriodsDatasource;", "(Lcom/easytrip/user/core/datasource/billAutomaticPeriods/BillAutomaticPeriodsDatasource;)V", "_billingPeriodsResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billAutomaticPeriods/BillAutomaticPeriodsResponse;", "billingPeriodsResource", "Landroidx/lifecycle/LiveData;", "getBillingPeriodsResource", "()Landroidx/lifecycle/LiveData;", "periodsObjMap", "", "", "getBillingPeriods", "", "getPeriodsObjMap", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillAutomaticPeriodsViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<BillAutomaticPeriodsResponse>>> _billingPeriodsResource;
    private final BillAutomaticPeriodsDatasource billAutomaticPeriodsDatasource;
    private final LiveData<Event<Resource<BillAutomaticPeriodsResponse>>> billingPeriodsResource;
    private Map<String, String> periodsObjMap;

    public BillAutomaticPeriodsViewModel(BillAutomaticPeriodsDatasource billAutomaticPeriodsDatasource) {
        Intrinsics.checkNotNullParameter(billAutomaticPeriodsDatasource, "billAutomaticPeriodsDatasource");
        this.billAutomaticPeriodsDatasource = billAutomaticPeriodsDatasource;
        this.periodsObjMap = MapsKt.mutableMapOf(new Pair("", ""));
        MutableLiveData<Event<Resource<BillAutomaticPeriodsResponse>>> mutableLiveData = new MutableLiveData<>();
        this._billingPeriodsResource = mutableLiveData;
        this.billingPeriodsResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<BillAutomaticPeriodsResponse>>> getBillingPeriodsResource() {
        return this.billingPeriodsResource;
    }

    public final Map<String, String> getPeriodsObjMap() {
        return this.periodsObjMap;
    }

    public final void getBillingPeriods() {
        this._billingPeriodsResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillAutomaticPeriodsViewModel$getBillingPeriods$1(this, null), 3, null);
    }
}
