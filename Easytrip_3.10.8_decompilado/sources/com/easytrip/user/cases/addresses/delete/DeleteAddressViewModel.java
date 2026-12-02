package com.easytrip.user.cases.addresses.delete;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.addresses.DeleteAddressDatasource;
import com.easytrip.user.core.models.addresses.delete.DeleteAddressResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: DeleteAddressViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/cases/addresses/delete/DeleteAddressViewModel;", "Landroidx/lifecycle/ViewModel;", "deleteAddressDatasource", "Lcom/easytrip/user/core/datasource/addresses/DeleteAddressDatasource;", "(Lcom/easytrip/user/core/datasource/addresses/DeleteAddressDatasource;)V", "_deleteAddressResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addresses/delete/DeleteAddressResponse;", "deleteAddressResource", "Landroidx/lifecycle/LiveData;", "getDeleteAddressResource", "()Landroidx/lifecycle/LiveData;", "deleteAddress", "", "addressId", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeleteAddressViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<DeleteAddressResponse>>> _deleteAddressResource;
    private final DeleteAddressDatasource deleteAddressDatasource;
    private final LiveData<Event<Resource<DeleteAddressResponse>>> deleteAddressResource;

    public DeleteAddressViewModel(DeleteAddressDatasource deleteAddressDatasource) {
        Intrinsics.checkNotNullParameter(deleteAddressDatasource, "deleteAddressDatasource");
        this.deleteAddressDatasource = deleteAddressDatasource;
        MutableLiveData<Event<Resource<DeleteAddressResponse>>> mutableLiveData = new MutableLiveData<>();
        this._deleteAddressResource = mutableLiveData;
        this.deleteAddressResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<DeleteAddressResponse>>> getDeleteAddressResource() {
        return this.deleteAddressResource;
    }

    public final void deleteAddress(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this._deleteAddressResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DeleteAddressViewModel$deleteAddress$1(this, addressId, null), 3, null);
    }
}
