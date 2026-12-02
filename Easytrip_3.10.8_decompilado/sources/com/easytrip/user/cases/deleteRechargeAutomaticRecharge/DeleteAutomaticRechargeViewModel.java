package com.easytrip.user.cases.deleteRechargeAutomaticRecharge;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.deleteAutomaticRecharge.DeleteAutomaticRechargeDatasource;
import com.easytrip.user.core.models.deleteAutomaticRecharge.DeleteAutomaticRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: DeleteAutomaticRechargeViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/cases/deleteRechargeAutomaticRecharge/DeleteAutomaticRechargeViewModel;", "Landroidx/lifecycle/ViewModel;", "deleteAutomaticRechargeDatasource", "Lcom/easytrip/user/core/datasource/deleteAutomaticRecharge/DeleteAutomaticRechargeDatasource;", "(Lcom/easytrip/user/core/datasource/deleteAutomaticRecharge/DeleteAutomaticRechargeDatasource;)V", "_deleteAutomaticRechargeResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/deleteAutomaticRecharge/DeleteAutomaticRechargeResponse;", "deleteautomaticRechargeResource", "Landroidx/lifecycle/LiveData;", "getDeleteautomaticRechargeResource", "()Landroidx/lifecycle/LiveData;", "deleteAutomaticRecharge", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeleteAutomaticRechargeViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<DeleteAutomaticRechargeResponse>>> _deleteAutomaticRechargeResource;
    private final DeleteAutomaticRechargeDatasource deleteAutomaticRechargeDatasource;
    private final LiveData<Event<Resource<DeleteAutomaticRechargeResponse>>> deleteautomaticRechargeResource;

    public DeleteAutomaticRechargeViewModel(DeleteAutomaticRechargeDatasource deleteAutomaticRechargeDatasource) {
        Intrinsics.checkNotNullParameter(deleteAutomaticRechargeDatasource, "deleteAutomaticRechargeDatasource");
        this.deleteAutomaticRechargeDatasource = deleteAutomaticRechargeDatasource;
        MutableLiveData<Event<Resource<DeleteAutomaticRechargeResponse>>> mutableLiveData = new MutableLiveData<>();
        this._deleteAutomaticRechargeResource = mutableLiveData;
        this.deleteautomaticRechargeResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<DeleteAutomaticRechargeResponse>>> getDeleteautomaticRechargeResource() {
        return this.deleteautomaticRechargeResource;
    }

    public final void deleteAutomaticRecharge() {
        this._deleteAutomaticRechargeResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DeleteAutomaticRechargeViewModel$deleteAutomaticRecharge$1(this, null), 3, null);
    }
}
