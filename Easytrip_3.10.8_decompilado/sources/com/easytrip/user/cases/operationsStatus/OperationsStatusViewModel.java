package com.easytrip.user.cases.operationsStatus;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.operationsStatus.OperationsStatusDatasource;
import com.easytrip.user.core.models.operationsStatus.OperationsStatusResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: OperationsStatusViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/operationsStatus/OperationsStatusViewModel;", "Landroidx/lifecycle/ViewModel;", "operationsStatusDatasource", "Lcom/easytrip/user/core/datasource/operationsStatus/OperationsStatusDatasource;", "(Lcom/easytrip/user/core/datasource/operationsStatus/OperationsStatusDatasource;)V", "_operationsStatusResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/operationsStatus/OperationsStatusResponse;", "operationsStatusKeysList", "", "", "operationsStatusResource", "Landroidx/lifecycle/LiveData;", "getOperationsStatusResource", "()Landroidx/lifecycle/LiveData;", "getOperationsStatus", "", "getOperationsStatusKeysList", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OperationsStatusViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<OperationsStatusResponse>>> _operationsStatusResource;
    private final OperationsStatusDatasource operationsStatusDatasource;
    private List<String> operationsStatusKeysList;
    private final LiveData<Event<Resource<OperationsStatusResponse>>> operationsStatusResource;

    public OperationsStatusViewModel(OperationsStatusDatasource operationsStatusDatasource) {
        Intrinsics.checkNotNullParameter(operationsStatusDatasource, "operationsStatusDatasource");
        this.operationsStatusDatasource = operationsStatusDatasource;
        this.operationsStatusKeysList = new ArrayList();
        MutableLiveData<Event<Resource<OperationsStatusResponse>>> mutableLiveData = new MutableLiveData<>();
        this._operationsStatusResource = mutableLiveData;
        this.operationsStatusResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<OperationsStatusResponse>>> getOperationsStatusResource() {
        return this.operationsStatusResource;
    }

    public final List<String> getOperationsStatusKeysList() {
        return this.operationsStatusKeysList;
    }

    public final void getOperationsStatus() {
        this._operationsStatusResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OperationsStatusViewModel$getOperationsStatus$1(this, null), 3, null);
    }
}
