package com.easytrip.user.cases.carsModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.carsModels.CarsModelsDatasource;
import com.easytrip.user.core.models.CarModel;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CarsModelsViewModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000f\u001a\u00020\u0010R&\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/easytrip/user/cases/carsModels/CarsModelsViewModel;", "Landroidx/lifecycle/ViewModel;", "carsModelsDatasource", "Lcom/easytrip/user/core/datasource/carsModels/CarsModelsDatasource;", "(Lcom/easytrip/user/core/datasource/carsModels/CarsModelsDatasource;)V", "_carsModelsResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "", "Lcom/easytrip/user/core/models/CarModel;", "carsModelsResource", "Landroidx/lifecycle/LiveData;", "getCarsModelsResource", "()Landroidx/lifecycle/LiveData;", "getCarsModels", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CarsModelsViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<List<CarModel>>>> _carsModelsResource;
    private final CarsModelsDatasource carsModelsDatasource;
    private final LiveData<Event<Resource<List<CarModel>>>> carsModelsResource;

    public CarsModelsViewModel(CarsModelsDatasource carsModelsDatasource) {
        Intrinsics.checkNotNullParameter(carsModelsDatasource, "carsModelsDatasource");
        this.carsModelsDatasource = carsModelsDatasource;
        MutableLiveData<Event<Resource<List<CarModel>>>> mutableLiveData = new MutableLiveData<>();
        this._carsModelsResource = mutableLiveData;
        this.carsModelsResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<List<CarModel>>>> getCarsModelsResource() {
        return this.carsModelsResource;
    }

    public final void getCarsModels() {
        this._carsModelsResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CarsModelsViewModel$getCarsModels$1(this, null), 3, null);
    }
}
