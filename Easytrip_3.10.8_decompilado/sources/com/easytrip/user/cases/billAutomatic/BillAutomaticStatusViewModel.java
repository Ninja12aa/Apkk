package com.easytrip.user.cases.billAutomatic;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.billAutomatic.BillAutomaticDatasource;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticStatusResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillAutomaticStatusViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/cases/billAutomatic/BillAutomaticStatusViewModel;", "Landroidx/lifecycle/ViewModel;", "billAutomaticDatasource", "Lcom/easytrip/user/core/datasource/billAutomatic/BillAutomaticDatasource;", "(Lcom/easytrip/user/core/datasource/billAutomatic/BillAutomaticDatasource;)V", "_billAutomaticResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "billAutomaticResource", "Landroidx/lifecycle/LiveData;", "getBillAutomaticResource", "()Landroidx/lifecycle/LiveData;", "getBillAutomaticStatus", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillAutomaticStatusViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<BillAutomaticStatusResponse>>> _billAutomaticResource;
    private final BillAutomaticDatasource billAutomaticDatasource;
    private final LiveData<Event<Resource<BillAutomaticStatusResponse>>> billAutomaticResource;

    public BillAutomaticStatusViewModel(BillAutomaticDatasource billAutomaticDatasource) {
        Intrinsics.checkNotNullParameter(billAutomaticDatasource, "billAutomaticDatasource");
        this.billAutomaticDatasource = billAutomaticDatasource;
        MutableLiveData<Event<Resource<BillAutomaticStatusResponse>>> mutableLiveData = new MutableLiveData<>();
        this._billAutomaticResource = mutableLiveData;
        this.billAutomaticResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<BillAutomaticStatusResponse>>> getBillAutomaticResource() {
        return this.billAutomaticResource;
    }

    public final void getBillAutomaticStatus() {
        this._billAutomaticResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillAutomaticStatusViewModel$getBillAutomaticStatus$1(this, null), 3, null);
    }
}
