package com.easytrip.user.cases.mytrips;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.mytrips.AddDisputeDatasource;
import com.easytrip.user.core.models.mytrips.AddDisputeRequest;
import com.easytrip.user.core.models.mytrips.AddDisputeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AddDisputeViewModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/cases/mytrips/AddDisputeViewModel;", "Landroidx/lifecycle/ViewModel;", "addDisputeDatasource", "Lcom/easytrip/user/core/datasource/mytrips/AddDisputeDatasource;", "(Lcom/easytrip/user/core/datasource/mytrips/AddDisputeDatasource;)V", "_addDisputeResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/mytrips/AddDisputeResponse;", "addDisputeResource", "Landroidx/lifecycle/LiveData;", "getAddDisputeResource", "()Landroidx/lifecycle/LiveData;", "reason", "", "addDispute", "", "passageId", "addDisputeRequest", "Lcom/easytrip/user/core/models/mytrips/AddDisputeRequest;", "getReason", "setReason", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddDisputeViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<AddDisputeResponse>>> _addDisputeResource;
    private final AddDisputeDatasource addDisputeDatasource;
    private final LiveData<Event<Resource<AddDisputeResponse>>> addDisputeResource;
    private String reason;

    public AddDisputeViewModel(AddDisputeDatasource addDisputeDatasource) {
        Intrinsics.checkNotNullParameter(addDisputeDatasource, "addDisputeDatasource");
        this.addDisputeDatasource = addDisputeDatasource;
        this.reason = "";
        MutableLiveData<Event<Resource<AddDisputeResponse>>> mutableLiveData = new MutableLiveData<>();
        this._addDisputeResource = mutableLiveData;
        this.addDisputeResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<AddDisputeResponse>>> getAddDisputeResource() {
        return this.addDisputeResource;
    }

    public final String getReason() {
        return this.reason;
    }

    public final void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.reason, value)) {
            return;
        }
        this.reason = value;
    }

    public final void addDispute(String passageId, AddDisputeRequest addDisputeRequest) {
        Intrinsics.checkNotNullParameter(passageId, "passageId");
        Intrinsics.checkNotNullParameter(addDisputeRequest, "addDisputeRequest");
        this._addDisputeResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddDisputeViewModel$addDispute$1(this, passageId, addDisputeRequest, null), 3, null);
    }
}
